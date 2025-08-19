package com.bytedance.android.format.live.feedcard.cloudplay;

import X.C0LPT;
import X.C1637570sbg;
import X.C1E02;
import X.C1E03;
import X.C1E04;
import X.C1E07;
import X.C1E0A;
import X.C1E0O;
import X.C1E0Z;
import X.C1E1A;
import X.C2271241DoN;
import X.C2277901Dz7;
import X.C2278361Dzr;
import X.C945080aal;
import X.InterfaceC2278411Dzw;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.feedcard.FormatFeedRtcManager;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveMessageTyper;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.format.utils.ConstValue$LinkStatus;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS173S1100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveCloudPlayManager implements C0LPT {
    public CompositeDisposable LIZ;
    public Context LIZIZ;
    public final HashMap<String, Integer> LIZJ = new HashMap<>();
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(27));
    public final int LJ = C1E0O.LIZ().LIZJ();

    @Override // X.C0LPT
    public final void LJJIIZ() {
        if (this.LIZJ.isEmpty()) {
            return;
        }
        LIZLLL();
    }

    @Override // X.C0LPT
    public final void onDestroy() {
        CompositeDisposable compositeDisposable = this.LIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.LIZ = null;
        LIZLLL();
    }

    public final void LIZLLL() {
        Iterator<Map.Entry<String, Integer>> it = this.LIZJ.entrySet().iterator();
        while (it.hasNext()) {
            LJFF(it.next().getKey());
        }
    }

    @Override // X.C0LPT
    public final void F2() {
        C1E04 c1e04;
        if (this.LIZJ.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Integer> entry : this.LIZJ.entrySet()) {
            C1E0A c1e0aLJIIIZ = C2278361Dzr.LJIIIZ(entry.getKey());
            if (c1e0aLJIIIZ == null || (c1e04 = c1e0aLJIIIZ.LJFF) == null || !c1e04.LIZLLL) {
                int iIntValue = entry.getValue().intValue() - 1;
                this.LIZJ.put(entry.getKey(), Integer.valueOf(iIntValue));
                if (iIntValue <= 0) {
                    LJFF(entry.getKey());
                }
            }
        }
    }

    @Override // X.C0LPT
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new CompositeDisposable();
        this.LIZIZ = context;
    }

    @Override // X.C0LPT
    public final boolean LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (key.length() == 0) {
            return false;
        }
        return this.LIZJ.containsKey(key);
    }

    public final void LJFF(String key) {
        FormatLiveMessageTyper formatLiveMessageTyper;
        C1E02 c1e02;
        Intrinsics.checkNotNullParameter(key, "key");
        C1E0A c1e0aLJIIIZ = C2278361Dzr.LJIIIZ(key);
        if (c1e0aLJIIIZ != null) {
            FormatFeedRtcManager formatFeedRtcManager = c1e0aLJIIIZ.LIZ;
            if (formatFeedRtcManager != null) {
                formatFeedRtcManager.LIZ();
            }
            InterfaceC2278411Dzw interfaceC2278411Dzw = c1e0aLJIIIZ.LIZIZ;
            if (interfaceC2278411Dzw != null) {
                interfaceC2278411Dzw.LIZIZ();
            }
            C1E04 c1e04 = c1e0aLJIIIZ.LJFF;
            if (c1e04 != null && (c1e02 = c1e04.LIZIZ) != null) {
                c1e02.destroy();
            }
            C1E1A c1e1a = c1e0aLJIIIZ.LJI;
            if (c1e1a != null && (formatLiveMessageTyper = c1e1a.LJIJ) != null) {
                formatLiveMessageTyper.LIZIZ();
            }
            C1E1A c1e1a2 = c1e0aLJIIIZ.LJI;
            if (c1e1a2 != null) {
                c1e1a2.LJIILLIIL = null;
                FormatLiveMessageTyper formatLiveMessageTyper2 = c1e1a2.LJIJ;
                if (formatLiveMessageTyper2 != null) {
                    formatLiveMessageTyper2.LIZJ = null;
                }
            }
        }
        C2278361Dzr.LJIIJ(key);
        this.LIZJ.remove(key);
    }

    public static void LJ(String str, ConstValue$LinkStatus constValue$LinkStatus) {
        C1E04 c1e04;
        C1E0A c1e0aLJIIIZ = C2278361Dzr.LJIIIZ(str);
        if (c1e0aLJIIIZ != null && (c1e04 = c1e0aLJIIIZ.LJFF) != null) {
            Intrinsics.checkNotNullParameter(constValue$LinkStatus, "<set-?>");
            c1e04.LIZJ = constValue$LinkStatus;
            int[] iArr = C1E07.LIZ;
            constValue$LinkStatus.ordinal();
        }
    }

    @Override // X.C0LPT
    public final void LIZJ(String cacheKey, HashMap<String, String> params) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(params, "params");
        C1E0Z c1e0z = (C1E0Z) this.LIZLLL.getValue();
        if ((c1e0z != null && c1e0z.isExistCloudGameInstance()) || cacheKey.length() == 0) {
            return;
        }
        C1E03.LIZ.getClass();
        String str = params.get("play_id");
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = params.get("room_id");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = params.get("item_id");
        if (str4 == null) {
            str4 = "";
        }
        String str5 = params.get("avatar_info");
        if (str5 == null) {
            str5 = "";
        }
        String str6 = params.get("avatar_recmd_extra");
        if (str6 != null) {
            str2 = str6;
        }
        C1E0A c1e0a = new C1E0A();
        C1E04 c1e04 = c1e0a.LJFF;
        c1e04.LIZ = this;
        c1e04.LJI = System.currentTimeMillis();
        C1E04 c1e042 = c1e0a.LJFF;
        c1e042.getClass();
        c1e042.LJFF = str;
        C2278361Dzr.LIZ(cacheKey, c1e0a);
        this.LIZJ.put(cacheKey, Integer.valueOf(this.LJ));
        FormatApi formatApi = C2277901Dz7.LIZ;
        Observable observableLIZ = C2277901Dz7.LIZ(new C2271241DoN(str, "homepage_hot", "live_cell", str3, str4, str5, FormatLiveRoomType.SINGLE.getValue(), str2, new HashMap()));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableLIZ.compose(new C945080aal()).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS173S1100000_49(this, cacheKey, 0), 11), new AConsumerS136S0100000_49((Function1) new ALambdaS173S1100000_49(this, cacheKey, 1), 11)), this.LIZ);
    }
}
