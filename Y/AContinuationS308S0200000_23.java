package Y;

import X.C1024710cfC;
import X.C1024730cfE;
import X.InterfaceC1024680cf9;
import X.InterfaceC1024720cfD;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse;

/* loaded from: classes17.dex */
public class AContinuationS308S0200000_23 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // bolts.Continuation
    public final Object then(Task<PoiSameCityActiveResponse> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$1(AContinuationS308S0200000_23 aContinuationS308S0200000_23, Task task) {
        Aweme aweme;
        if (task != null && (aweme = (Aweme) task.getResult()) != null) {
            ((C1024730cfE) aContinuationS308S0200000_23.l0).LIZIZ.accept(aweme);
            ((InterfaceC1024680cf9) aContinuationS308S0200000_23.l1).LJJJJIZL(aweme);
        }
        return task;
    }

    public static final Object then$2(AContinuationS308S0200000_23 aContinuationS308S0200000_23, Task task) {
        Aweme aweme;
        Aweme aweme2;
        if (((C1024710cfC) aContinuationS308S0200000_23.l0).LIZIZ && task != null && (aweme2 = (Aweme) task.getResult()) != null) {
            C1024710cfC c1024710cfC = (C1024710cfC) aContinuationS308S0200000_23.l0;
            aweme2.appendMobParam("is_outer_push", ProfileManager.VERSION);
            aweme2.appendMobParam("gd_label", c1024710cfC.LIZJ);
            aweme2.appendMobParam("push_id", c1024710cfC.LIZLLL);
        }
        InterfaceC1024720cfD interfaceC1024720cfD = (InterfaceC1024720cfD) aContinuationS308S0200000_23.l1;
        if (task != null) {
            aweme = (Aweme) task.getResult();
        } else {
            aweme = null;
        }
        interfaceC1024720cfD.XS(aweme);
        return task;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object then$0(Y.AContinuationS308S0200000_23 r4, bolts.Task r5) {
        /*
            boolean r0 = r5.isCancelled()
            java.lang.String r3 = "NearbyC2Feed"
            if (r0 == 0) goto Le
            r1 = 4
            java.lang.String r0 = "task cancelled"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r3, r0)
        Le:
            boolean r0 = r5.isFaulted()
            r2 = 0
            if (r0 == 0) goto L33
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "task error"
            r1.append(r0)
            java.lang.Exception r0 = r5.getError()
            if (r0 == 0) goto L8f
            java.lang.String r0 = r0.getMessage()
        L28:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 6
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r3, r1)
        L33:
            boolean r0 = r5.isCompleted()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r4.l0
            X.0bQ4 r0 = (X.AbstractC976890bQ4) r0
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.getPageType()
            int[] r1 = X.C0GA7.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L82
            r0 = 2
            if (r1 == r0) goto L75
            java.lang.Object r0 = r5.getResult()
            com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse r0 = (com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse) r0
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = r0.LJJLIIIJLJLI()
        L5b:
            if (r1 == 0) goto L66
            java.lang.Object r0 = r4.l0
            X.0bQ4 r0 = (X.AbstractC976890bQ4) r0
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean> r0 = r0.a
            r0.setValue(r1)
        L66:
            java.lang.Object r1 = r4.l1
            X.0bKt r1 = (X.InterfaceC973680bKt) r1
            java.lang.String r0 = "c2Context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "homepage_life_login_show"
            X.C985800beR.LIZ(r1, r0)
            return r2
        L75:
            java.lang.Object r0 = r5.getResult()
            com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse r0 = (com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse) r0
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = r0.LJJLIIJ()
            goto L5b
        L82:
            java.lang.Object r0 = r5.getResult()
            com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse r0 = (com.ss.android.ugc.aweme.poi.bean.PoiSameCityActiveResponse) r0
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r1 = r0.LJJLIIIJLLLLLLLZ()
            goto L5b
        L8f:
            r0 = r2
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AContinuationS308S0200000_23.then$0(Y.AContinuationS308S0200000_23, bolts.Task):java.lang.Object");
    }

    public AContinuationS308S0200000_23(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
