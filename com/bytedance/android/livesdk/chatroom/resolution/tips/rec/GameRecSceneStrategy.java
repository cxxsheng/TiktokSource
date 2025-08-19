package com.bytedance.android.livesdk.chatroom.resolution.tips.rec;

import X.C06N3;
import X.C1946907dA;
import X.C1948407dP;
import X.C2359291HGy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1946407d5;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.resolution.AutoResolutionManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class GameRecSceneStrategy implements InterfaceC1946407d5 {
    public final C1946907dA LIZIZ;
    public Disposable LIZJ;

    @Override // X.InterfaceC1946407d5
    public final void LJZL() {
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public static void LIZJ() {
        ALogger.d("PlayerTipsLog", "GameRecSceneStrategy hideTips");
        C1948407dP.LIZJ(new C06N3(2, 0, 126));
    }

    public final void LJ() {
        boolean zLIZLLL;
        String strLIZ;
        AudienceVideoResolutionManager.LIZ.getClass();
        if (AudienceVideoResolutionManager.LJIJJLI != null) {
            zLIZLLL = AutoResolutionManager.LIZLLL();
        } else {
            zLIZLLL = false;
        }
        boolean zLJIILIIL = AudienceVideoResolutionManager.LJIILIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecSceneStrategy showTips hasAuto ");
        sb.append(zLIZLLL);
        sb.append(" isAutoOn ");
        sb.append(zLJIILIIL);
        ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb));
        if (zLIZLLL && !zLJIILIIL && (strLIZ = this.LIZIZ.LIZ()) != null && strLIZ.length() > 0) {
            String strLIZ2 = this.LIZIZ.LIZ();
            if (strLIZ2 == null) {
                strLIZ2 = "";
            }
            boolean zLIZJ = C1948407dP.LIZJ(new C06N3(1, 2, strLIZ2, "切换", true, new ALambdaS834S0100000_3(this, 192), new ALambdaS834S0100000_3(this, 193)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GameRecSceneStrategy post res:");
            sb2.append(zLIZJ);
            ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb2));
            if (zLIZJ) {
                LIZLLL("livesdk_resolution_toast_show");
                long jLIZIZ = this.LIZIZ.LIZIZ();
                Disposable disposable = this.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.LIZJ = Observable.timer(jLIZIZ, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 397), 206));
            }
        }
    }

    public GameRecSceneStrategy(C1946907dA config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZIZ = config;
    }

    @Override // X.InterfaceC1946407d5
    public final void LIZIZ(NetworkUtils.NetworkType networkType) {
        Intrinsics.checkNotNullParameter(networkType, "networkType");
        ALogger.d("PlayerTipsLog", "GameRecSceneStrategy onNetworkChanged");
        if (this.LIZIZ.LIZJ() == 1 && CollectionsKt__CollectionsKt.listOf((Object[]) new NetworkUtils.NetworkType[]{NetworkUtils.NetworkType.MOBILE, NetworkUtils.NetworkType.MOBILE_2G, NetworkUtils.NetworkType.MOBILE_3G, NetworkUtils.NetworkType.MOBILE_4G, NetworkUtils.NetworkType.MOBILE_5G}).contains(networkType)) {
            ALogger.d("PlayerTipsLog", "GameRecSceneStrategy onNetworkChanged on mobile");
            LJ();
        }
    }

    public final void LIZLLL(String str) {
        Object objValueOf;
        String idString;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUser currentUser;
        Pair[] pairArr = new Pair[2];
        if (this.LIZIZ.LIZJ() == 1) {
            objValueOf = "notwifi";
        } else {
            objValueOf = Integer.valueOf(this.LIZIZ.LIZJ());
        }
        pairArr[0] = TuplesKt.to("type", String.valueOf(objValueOf));
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUser = interfaceC1485280oe3User.getCurrentUser()) != null) {
            idString = currentUser.getIdString();
        } else {
            idString = null;
        }
        pairArr[1] = TuplesKt.to("user_id", idString);
        C2359291HGy.LIZLLL().sendLog(str, MapsKt__MapsKt.mapOf(pairArr), Room.class);
    }

    @Override // X.InterfaceC1946407d5
    public final void LIZ(Context ctx, TokenCert cert) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(cert, "cert");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameRecSceneStrategy isMobile:");
        sb.append(NetworkUtils.LIZJ(ctx, cert));
        ALogger.d("PlayerTipsLog", StringBuilderCache.release(sb));
        if (this.LIZIZ.LIZJ() == 1 && NetworkUtils.LIZJ(ctx, cert)) {
            LJ();
        } else {
            LJ();
        }
    }
}
