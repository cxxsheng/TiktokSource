package X;

import Y.ACallableS406S0100000_19;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform;
import com.ss.android.ugc.aweme.poi.model.PoiPatchStruct;

/* renamed from: X.08c4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2194908c4 extends FeedKtAsyncPresenter {
    public ValueAnimator q;
    public InterfaceC2159608Rj r;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Task.call(new ACallableS406S0100000_19(this, 31), MobClickHelper.getExecutorService());
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        getQuery().LJIIJ(R.id._51_res_0x7f0a0554).LJJIJLIJ(8);
        InterfaceC2159608Rj interfaceC2159608Rj = this.r;
        if (interfaceC2159608Rj != null) {
            ((POISearchLynxPlatform) interfaceC2159608Rj).LIZLLL();
        }
        this.r = null;
    }

    public final void LJJJJLI() {
        PoiPatchStruct poiPatchStruct;
        Aweme awemeLJJIJLIJ;
        PoiPatchStruct poiPatchStruct2;
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (poiPatchStruct = awemeLJJIJLIJ2.poiPatchStruct) != null && poiPatchStruct.isShowByOperator() && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (poiPatchStruct2 = awemeLJJIJLIJ.poiPatchStruct) != null) {
            poiPatchStruct2.setPoiPromptMark(1);
        }
    }

    public final void LJJJJLL() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._51_res_0x7f0a0554);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 8) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight(), 0.0f);
        this.q = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 148));
        }
        ValueAnimator valueAnimator = this.q;
        if (valueAnimator != null) {
            valueAnimator.setDuration(300L);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().alpha(0.0f).setDuration(300L).start();
        ValueAnimator valueAnimator2 = this.q;
        if (valueAnimator2 != null) {
            valueAnimator2.start();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        if (LJJJ()) {
            this.g = LJJIZ().getAweme();
        }
        getQuery().LJIIJ(R.id._50_res_0x7f0a0553).LJJIJLIJ(8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Type inference failed for: r0v16, types: [kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(android.view.View r10, com.ss.android.ugc.aweme.kiwi.model.QModel r11) {
        /*
            r9 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.LJJIJLIJ()
            if (r0 != 0) goto Lc
            return
        Lc:
            com.ss.android.ugc.aweme.poi.IPoiSearchService r0 = com.ss.android.ugc.aweme.poi.services.PoiSearchService.LJII()
            r8 = 0
            if (r0 == 0) goto L55
            com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform r0 = r0.LJI()
        L17:
            r9.r = r0
            if (r0 == 0) goto L1e
            r0.LIZJ()
        L1e:
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r9.getQuery()
            r0 = 2131369326(0x7f0a1d6e, float:1.8358627E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r2 = r1.LJIIJ(r0)
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
            r0 = 281(0x119, float:3.94E-43)
            r1.<init>(r9, r0)
            r2.LJFF(r1)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r2 = r9.getQuery()
            Y.ACListenerS42S0100000_4 r1 = new Y.ACListenerS42S0100000_4
            r0 = 282(0x11a, float:3.95E-43)
            r1.<init>(r9, r0)
            r2.LJFF(r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.LJJIJLIJ()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.poi.model.PoiPatchStruct r0 = r0.poiPatchStruct
            if (r0 == 0) goto L53
            java.lang.String r0 = r0.getExtraStr()
        L4f:
            r3 = 0
            if (r0 == 0) goto L7b
            goto L57
        L53:
            r0 = r8
            goto L4f
        L55:
            r0 = r8
            goto L17
        L57:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L71
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "prompt_text"
            java.lang.String r5 = r1.optString(r0)     // Catch: java.lang.Throwable -> L71
            java.lang.String r0 = "prompt_button_text"
            java.lang.String r8 = r1.optString(r0)     // Catch: java.lang.Throwable -> L74
            boolean r7 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r5)     // Catch: java.lang.Throwable -> L74
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L85
            r2 = r8
            r8 = r0
            goto L7e
        L71:
            r6 = move-exception
            r0 = r8
            goto L77
        L74:
            r6 = move-exception
            r0 = r8
            r8 = r5
        L77:
            r7 = 0
            r5 = r8
            r8 = r0
            goto L86
        L7b:
            r5 = r8
            r2 = r8
            r7 = 0
        L7e:
            kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> L82
            goto L99
        L82:
            r6 = move-exception
            r8 = r2
            goto L86
        L85:
            r6 = move-exception
        L86:
            java.lang.String r4 = "c.s.a.u.aw.f.q.pre.p.fee370"
            java.lang.String r2 = "oasbi"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r4, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r6)
            kotlin.Result.m1866constructorimpl(r0)
            r2 = r8
        L99:
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r9.getQuery()
            r0 = 2131363156(0x7f0a0554, float:1.8346113E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)
            r0.LJJIJLIJ(r3)
            r1 = 2131363157(0x7f0a0555, float:1.8346115E38)
            if (r7 == 0) goto Ld1
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r9.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r1)
            r0.LJJIII(r5)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r9.getQuery()
            r1 = 2131363155(0x7f0a0553, float:1.834611E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r1)
            r0.LJJIII(r2)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r9.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r1)
            r0.LJJIJLIJ(r3)
            return
        Ld1:
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r9.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r2 = r0.LJIIJ(r1)
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r9.getQContext()
            android.content.Context r0 = r0.context()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131847300(0x7f116884, float:1.9328074E38)
            java.lang.String r0 = r1.getString(r0)
            r2.LJJIII(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2194908c4.LJJJIL(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
