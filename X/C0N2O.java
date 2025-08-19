package X;

import Y.AUListenerS199S0100000_14;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCard;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0N2O, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N2O extends C0N2N implements InterfaceC591590N2c {
    public final /* synthetic */ InterfaceC591590N2c i;
    public final C0N17 j;
    public IECLynxCard k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakReference<C0N1J> f1817m;
    public final C0N16 n;
    public final C0N2T o;
    public final C0N2U p;
    public final AUListenerS199S0100000_14 q;

    @Override // X.C0N2N, X.C0N2V
    public final int LIZ() {
        return this.i.LIZ();
    }

    @Override // X.C0N2N, X.C0N2V
    public final boolean LIZJ() {
        return this.i.LIZJ();
    }

    @Override // X.C0N2N, X.C0N2V
    public final int LIZLLL() {
        return this.i.LIZLLL();
    }

    @Override // X.C0N2N, X.C0N2V
    public final boolean LJ() {
        return this.i.LJ();
    }

    @Override // X.C0N2N, X.C0N2V
    public final int LJFF() {
        return this.i.LJFF();
    }

    @Override // X.C0N2N, X.C0N2V
    public final boolean LJI() {
        return this.i.LJI();
    }

    @Override // X.C0N2N, X.C0N2V
    public final boolean LJII() {
        return this.i.LJII();
    }

    @Override // X.C0N2N, X.C0N2V
    public final boolean LJIIIIZZ() {
        return this.i.LJIIIIZZ();
    }

    @Override // X.C0N2N, X.C0N2V
    public final boolean LJIIIZ() {
        return this.i.LJIIIZ();
    }

    @Override // X.C0N2N, X.C0N2V
    public final JSONObject getBcm() {
        return this.i.getBcm();
    }

    @Override // X.C0N2N, X.C0N2V
    public final String getBtm() {
        return this.i.getBtm();
    }

    @Override // X.InterfaceC591590N2c
    public final String getData() {
        return this.i.getData();
    }

    @Override // X.InterfaceC591590N2c
    public final String getSchema() {
        return this.i.getSchema();
    }

    @Override // X.C0N2N, X.C0N2V
    public final int getType() {
        return this.i.getType();
    }

    @Override // X.C0N2N, X.C0N2I
    public final long stop() {
        FrameLayout frameLayoutLIZIZ;
        long jStop = super.stop();
        if (!LJI()) {
            C0N2H c0n2h = this.g;
            if (c0n2h != null && (frameLayoutLIZIZ = c0n2h.LIZIZ()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLIZIZ);
            }
            IECLynxCard iECLynxCard = this.k;
            if (iECLynxCard != null) {
                iECLynxCard.release();
            }
            this.k = null;
            return jStop;
        }
        LJIIJJI(false);
        return jStop;
    }

    @Override // X.C0N2N, X.C0N2I
    public final boolean start() {
        int i;
        ViewTreeObserver viewTreeObserver;
        Lazy lazy = ECMallLogUtil.LIZ;
        C589400MxL c589400MxL = C589400MxL.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxCardPopupTask start: ");
        sb.append(getSchema());
        ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb));
        boolean zStart = super.start();
        C0N2H c0n2h = this.g;
        if (c0n2h == null) {
            return false;
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ec.popup_dismiss", new C585800MrX(this.b, this)));
        FrameLayout frameLayout = new FrameLayout(c0n2h.LIZIZ().getContext());
        this.l = frameLayout;
        c0n2h.LIZIZ().addView(frameLayout, new ViewGroup.LayoutParams(LJIIL(LIZ(), c0n2h.LIZIZ(), true), LJIIL(LIZLLL(), c0n2h.LIZIZ(), false)));
        C0N1J c0n1j = this.f1817m.get();
        if (c0n1j == null) {
            return false;
        }
        String schema = getSchema();
        String data = getData();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (LJIIIIZZ()) {
            i = 80;
        } else {
            i = 17;
        }
        layoutParams.gravity = i;
        this.k = c0n1j.Hp(frameLayout, schema, data, null, layoutParams, this.n, mapMutableMapOf);
        if (LJI()) {
            FrameLayout frameLayout2 = this.l;
            if (frameLayout2 != null) {
                frameLayout2.setAlpha(0.0f);
            }
            FrameLayout frameLayout3 = this.l;
            if (frameLayout3 != null && (viewTreeObserver = frameLayout3.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.o);
            }
        } else {
            FrameLayout frameLayout4 = this.l;
            if (frameLayout4 != null) {
                frameLayout4.setAlpha(1.0f);
                return zStart;
            }
        }
        return zStart;
    }

    public final void LJIIJJI(boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (z) {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(this.q);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.addUpdateListener(this.q);
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, this.p);
        }
        valueAnimatorOfFloat.start();
    }

    public static int LJIIL(int i, ViewGroup viewGroup, boolean z) {
        int measuredHeight;
        if (i != 0) {
            if (i != 100) {
                if (z) {
                    measuredHeight = viewGroup.getMeasuredWidth();
                } else {
                    measuredHeight = viewGroup.getMeasuredHeight();
                }
                return (int) (measuredHeight * (i / 100.0d));
            }
            return -1;
        }
        return -2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0N16] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0N2T] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0N2U] */
    public C0N2O(final C0N15 manager, C0N2L taskConfig, InterfaceC591590N2c popupConfig, C0N1J lynxCardLoader, C0N17 c0n17) {
        super(manager, taskConfig, popupConfig);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(popupConfig, "popupConfig");
        Intrinsics.checkNotNullParameter(lynxCardLoader, "lynxCardLoader");
        this.i = popupConfig;
        this.j = c0n17;
        this.f1817m = new WeakReference<>(lynxCardLoader);
        final IECLynxCard iECLynxCard = this.k;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popup ");
        sb.append(popupConfig.getSchema());
        final String strRelease = StringBuilderCache.release(sb);
        this.n = new C590460Mz3(iECLynxCard, strRelease) { // from class: X.0N16
            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadSuccess() {
                super.onLoadSuccess();
                C0N17 c0n172 = this.d.j;
                if (c0n172 != null) {
                    c0n172.onLoadSuccess();
                }
            }

            @Override // X.C590460Mz3, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                super.onLoadFailed(type, num, str);
                C0N17 c0n172 = this.d.j;
                if (c0n172 != null) {
                    c0n172.onLoadFailed(str);
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                C589400MxL c589400MxL = C589400MxL.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PopupCard Load failed code-");
                sb2.append(num);
                sb2.append(" msg-");
                sb2.append(str);
                ECMallLogUtil.LIZLLL(c589400MxL, StringBuilderCache.release(sb2));
                manager.LIZLLL(this.d);
            }
        };
        this.o = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0N2T
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                FrameLayout frameLayout = this.a.l;
                if (frameLayout != null && frameLayout.getMeasuredWidth() > 0 && frameLayout.getMeasuredHeight() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(frameLayout.getViewTreeObserver(), this);
                    if (this.a.LJIIIIZZ()) {
                        frameLayout.setAlpha(1.0f);
                        frameLayout.setTranslationY(frameLayout.getMeasuredHeight());
                        this.a.LJIIJJI(true);
                    }
                }
            }
        };
        this.p = new AnimatorListenerAdapter() { // from class: X.0N2U
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                FrameLayout frameLayoutLIZIZ;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                C0N2O c0n2o = this.a;
                C0N2H c0n2h = c0n2o.g;
                if (c0n2h != null && (frameLayoutLIZIZ = c0n2h.LIZIZ()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutLIZIZ);
                }
                IECLynxCard iECLynxCard2 = c0n2o.k;
                if (iECLynxCard2 != null) {
                    iECLynxCard2.release();
                }
                c0n2o.k = null;
            }
        };
        this.q = new AUListenerS199S0100000_14(this, 38);
    }
}
