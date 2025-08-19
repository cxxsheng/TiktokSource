package X;

import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.dito.baseview.RoundFrameLayout;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.096G, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C096G extends RoundFrameLayout {
    public final View c;
    public final View d;
    public final DuxTextView e;
    public final View f;
    public final View g;
    public final View h;
    public final View i;
    public final View j;
    public final View k;
    public DitoViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public C1015720cQh f1317m;
    public int n;

    public final C1015720cQh getEtKit() {
        return this.f1317m;
    }

    public final DitoViewModel getViewModel() {
        return this.l;
    }

    public final void setEtKit(C1015720cQh c1015720cQh) {
        this.f1317m = c1015720cQh;
    }

    public final void setViewModel(DitoViewModel ditoViewModel) {
        this.l = ditoViewModel;
    }

    @Override // com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.p.poi.con.com3.v.PoiExpCollectShareLayout", "com_bytedance_locallife_poi_poidetail_container_component_view_PoiExpCollectShareLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setCardPadding(int[] padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        View view = this.c;
        if (view != null) {
            view.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[0], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[1], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[2], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, padding[3], GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C096G(android.content.Context r5, X.C1018920cVr r6) {
        /*
            r4 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = 0
            r0 = 0
            r4.<init>(r5, r2, r0)
            if (r6 == 0) goto Lac
            r0 = 2131569967(0x7f0d2d2f, float:1.8765575E38)
            android.view.View r3 = r6.LIZ(r5, r0, r4)
            if (r3 == 0) goto Lad
            r0 = 2131369211(0x7f0a1cfb, float:1.8358394E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L1c:
            r4.c = r0
            if (r3 == 0) goto La9
            r0 = 2131398548(0x7f0a8f94, float:1.8417896E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L27:
            r4.d = r0
            if (r3 == 0) goto La7
            r0 = 2131395215(0x7f0a828f, float:1.8411136E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            com.bytedance.dux.text.DuxTextView r0 = (com.bytedance.dux.text.DuxTextView) r0
        L34:
            r4.e = r0
            if (r3 == 0) goto La5
            r0 = 2131401949(0x7f0a9cdd, float:1.8424794E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            android.widget.TextView r1 = (android.widget.TextView) r1
            if (r1 == 0) goto L48
            r0 = 1097859072(0x41700000, float:15.0)
            X.C09FK.LIZ(r1, r0)
        L48:
            if (r3 == 0) goto La5
            r0 = 2131369371(0x7f0a1d9b, float:1.8358718E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L51:
            r4.f = r0
            if (r3 == 0) goto La3
            r0 = 2131364006(0x7f0a08a6, float:1.8347837E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L5c:
            r4.g = r0
            if (r3 == 0) goto La1
            r0 = 2131361996(0x7f0a00cc, float:1.834376E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L67:
            r4.h = r0
            if (r3 == 0) goto L9f
            r0 = 2131411034(0x7f0ac05a, float:1.844322E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L72:
            r4.i = r0
            if (r3 == 0) goto L9d
            r0 = 2131405970(0x7f0aac92, float:1.843295E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L7d:
            r4.j = r0
            if (r3 == 0) goto L88
            r0 = 2131400404(0x7f0a96d4, float:1.842166E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
        L88:
            r4.k = r2
            boolean r0 = com.bytedance.locallife.poi.experiment.PoiBigFontExperiment.LIZ()
            if (r0 == 0) goto L99
            if (r2 == 0) goto L99
            r1 = 165(0xa5, float:2.31E-43)
            r0 = 36
            X.C1111104Gc.LIZ(r1, r0, r2)
        L99:
            r4.addView(r3)
            return
        L9d:
            r0 = r2
            goto L7d
        L9f:
            r0 = r2
            goto L72
        La1:
            r0 = r2
            goto L67
        La3:
            r0 = r2
            goto L5c
        La5:
            r0 = r2
            goto L51
        La7:
            r0 = r2
            goto L34
        La9:
            r0 = r2
            goto L27
        Lac:
            r3 = r2
        Lad:
            r0 = r2
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C096G.<init>(android.content.Context, X.0cVr):void");
    }
}
