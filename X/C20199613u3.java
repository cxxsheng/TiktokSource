package X;

import Y.AObjectS177S0100000_40;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13u3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20199613u3 extends ListenAwemeBasePresenter {
    public ViewGroup i;
    public LottieAnimationView j;
    public long k;
    public final ViewOnLayoutChangeListenerC20199713u4 l;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f4117m;
    public View n;
    public final AObjectS177S0100000_40 o;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1400400mR9 c1400400mR9Y;
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bha);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.removeOnLayoutChangeListener(this.l);
        }
        if (getFragment() != null && (c1400400mR9Y = Y()) != null && (mutableLiveData = c1400400mR9Y.b) != null) {
            mutableLiveData.removeObserver(this.o);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.13u4] */
    public C20199613u3(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.l = new View.OnLayoutChangeListener() { // from class: X.13u4
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                this.a.d0(view);
            }
        };
        this.o = new AObjectS177S0100000_40(this, 61);
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public void Z(C20140813kZ c20140813kZ) {
        C1400400mR9 c1400400mR9Y;
        MutableLiveData<Boolean> mutableLiveData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.bha);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(this.l);
        }
        this.i = (ViewGroup) getQuery().find(R.id.n4h).viewNullable();
        LottieAnimationView lottieAnimationView = (LottieAnimationView) getQuery().find(R.id.n4g).viewNullable();
        this.j = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("listen_aweme_fast_forward_lottie.json");
        }
        this.f4117m = (ViewGroup) getQuery().find(R.id.bha).viewNullable();
        this.n = getQuery().find(R.id.n5l).viewNullable();
        Fragment fragment = getFragment();
        if (fragment != null && (c1400400mR9Y = Y()) != null && (mutableLiveData = c1400400mR9Y.b) != null) {
            mutableLiveData.observe(fragment, this.o);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e0 A[PHI: r5
      0x00e0: PHI (r5v3 java.lang.Number) = (r5v2 java.lang.Number), (r5v8 java.lang.Number) binds: [B:37:0x00dd, B:27:0x0092] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00e4 A[PHI: r1 r5
      0x00e4: PHI (r1v1 java.lang.Number) = (r1v0 java.lang.Number), (r1v8 java.lang.Number) binds: [B:40:0x00e1, B:30:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r5v4 java.lang.Number) = (r5v3 java.lang.Number), (r5v7 java.lang.Number) binds: [B:40:0x00e1, B:30:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d0(android.view.View r9) {
        /*
            r8 = this;
            r5 = 0
            java.lang.Long r7 = java.lang.Long.valueOf(r5)
            r2 = 2131385958(0x7f0a5e66, float:1.839236E38)
            if (r9 == 0) goto L16
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r2)
            if (r0 == 0) goto L16
            int r0 = r0.getRight()
            long r5 = (long) r0
        L16:
            long r3 = r8.k
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L3a
            r8.k = r5
            float r0 = com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt.LIZ
            boolean r0 = X.C14KV.LIZLLL()
            if (r0 != 0) goto L3a
            boolean r0 = com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment.LIZ()
            if (r0 != 0) goto L3b
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L3b
        L3a:
            return
        L3b:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r4 = 2131362668(0x7f0a036c, float:1.8345123E38)
            if (r0 == 0) goto L78
            r3 = 2
        L4d:
            if (r9 == 0) goto L3a
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2 = 0
            com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt.LJIIIIZZ(r1, r0, r2)
            r0 = 2131362669(0x7f0a036d, float:1.8345125E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt.LJIIIIZZ(r1, r0, r2)
            r0 = 2131362670(0x7f0a036e, float:1.8345127E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt.LJIIIIZZ(r1, r0, r2)
            return
        L78:
            if (r9 == 0) goto Ldc
            r0 = 2131385967(0x7f0a5e6f, float:1.839238E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            if (r0 == 0) goto Ldc
            int r0 = r0.getWidth()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L8b:
            r0 = 2131365379(0x7f0a0e03, float:1.8350622E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            if (r0 == 0) goto Le0
            int r0 = r0.getRight()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L9c:
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r2)
            if (r0 == 0) goto Le4
            int r0 = r0.getRight()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
        Laa:
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r4)
            if (r0 == 0) goto Lb8
            int r0 = r0.getWidth()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r0)
        Lb8:
            int r2 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZ(r7)
            int r1 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZ(r1)
            int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZ(r3)
            int r1 = r1 - r0
            int r0 = com.bytedance.dux.tools.DuxUnitExtensionKt.LIZ(r5)
            int r1 = r1 - r0
            int r0 = r1 + (-32)
            int r0 = r0 / 3
            int r2 = r2 + r0
            r0 = 10
            int r1 = kotlin.ranges.RangesKt.coerceAtMost(r2, r0)
            r0 = 1
            int r3 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            goto L4d
        Ldc:
            r5 = r7
            if (r9 == 0) goto Le0
            goto L8b
        Le0:
            r1 = r7
            if (r9 == 0) goto Le4
            goto L9c
        Le4:
            r3 = r7
            if (r9 == 0) goto Lb8
            goto Laa
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20199613u3.d0(android.view.View):void");
    }
}
