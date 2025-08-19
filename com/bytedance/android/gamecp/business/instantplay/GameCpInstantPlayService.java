package com.bytedance.android.gamecp.business.instantplay;

import X.AbstractC19782212Lh;
import X.C12CK;
import X.C192197100y;
import X.C19548911To;
import X.C19604111gC;
import X.C19612611hZ;
import X.C19613811hl;
import X.C19613911hm;
import Y.AConsumerS125S0100000_38;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.gamecp.base.core.service.IGameCpInstantPlayService;
import com.bytedance.android.gamecp.business.instantplay.api.InstantApi;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS120S1200000_39;
import kotlin.jvm.internal.ALambdaS6S3200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes35.dex */
public final class GameCpInstantPlayService implements IGameCpInstantPlayService {
    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpInstantPlayService
    public final void openInteractionMobileGame(Context context, String str, Bundle bundle) {
        String string;
        if (context != null && str != null) {
            String str2 = (String) ((HashMap) C19548911To.LJ(str)).get("play_id");
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = (String) ((HashMap) C19548911To.LJ(str)).get("room_id");
            if (str4 == null) {
                str4 = "";
            }
            if (bundle != null && (string = bundle.getString("game_id")) != null) {
                str3 = string;
            }
            ((InstantApi) C12CK.LIZ().LIZIZ(InstantApi.class)).getInteractionConfig(str2).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS6S3200000_39(this, context, str2, str4, str3, 1), 1), new AConsumerS125S0100000_38((Function1) new ALambdaS923S0100000_39(this, 286), 1));
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpInstantPlayService
    public final void openTeamPlayMobileGame(Context context, String str, Bundle bundle) {
        if (context != null && str != null) {
            String str2 = (String) ((HashMap) C19548911To.LJ(str)).get("play_id");
            if (str2 == null) {
                str2 = "";
            }
            ((InstantApi) C12CK.LIZ().LIZIZ(InstantApi.class)).getTeamPlayConfig(str2).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS120S1200000_39(this, context, str2, 4), 1), new AConsumerS125S0100000_38((Function1) new ALambdaS923S0100000_39(this, 287), 1));
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IGameCpInstantPlayService
    public final void openTeamPlayPanel(Context context, String str, Bundle bundle) {
        if (!HostProxy.getHostService().getUserService().user().isLogin()) {
            HostProxy.getHostService().getUserService().user().LIZIZ(context, new C19604111gC(new C19612611hZ())).observeOn(AndroidSchedulers.mainThread()).subscribe(C19613911hm.LIZIZ, C19613911hm.LIZ);
            return;
        }
        if (context != null && str != null) {
            String str2 = (String) ((HashMap) C19548911To.LJ(str)).get("play_id");
            if (str2 == null) {
                str2 = "";
            }
            Uri uriBuild = Uri.parse(new SettingKey<C19613811hl>() { // from class: X.11hk
                {
                    new C19613811hl();
                    new C19613811hl();
                }
            }.getValue().LIZ()).buildUpon().appendQueryParameter("play_id", str2).build();
            Intrinsics.checkNotNull(uriBuild);
            HostProxy.getHostService().getBrowserService().showHybridDialog(context, uriBuild, new CommonLifecycle() { // from class: X.0BIp
                public final /* synthetic */ String LIZ = "";

                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final boolean onFallback(int i, String errorMessage) {
                    Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                    return TextUtils.isEmpty(this.LIZ);
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, io.reactivex.disposables.Disposable] */
    public final void LIZ(PlayType playType, String str, String str2, String str3, SchemeLaunchStatus schemeLaunchStatus) {
        Observable<AbstractC19782212Lh<Object>> observableReportTeamPlayEnterGame;
        int i = C192197100y.LIZ[playType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                observableReportTeamPlayEnterGame = ((InstantApi) C12CK.LIZ().LIZIZ(InstantApi.class)).reportInteractionPlayEnterGame(str, str2, PlayGameEnterType.MOBILE_GAME.getValue(), str3, schemeLaunchStatus.getValue(), null, null);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            observableReportTeamPlayEnterGame = ((InstantApi) C12CK.LIZ().LIZIZ(InstantApi.class)).reportTeamPlayEnterGame(str, str2, PlayGameEnterType.MOBILE_GAME.getValue(), str3, schemeLaunchStatus.getValue(), null, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = observableReportTeamPlayEnterGame.subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS120S1200000_39(this, (GameCpInstantPlayService) str, (String) objectRef, (Ref.ObjectRef<Disposable>) 5), 1), new AConsumerS125S0100000_38((Function1) new ALambdaS120S1200000_39(this, (GameCpInstantPlayService) str, (String) objectRef, (Ref.ObjectRef<Disposable>) 6), 1));
    }
}
