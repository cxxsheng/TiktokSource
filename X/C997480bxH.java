package X;

import Y.ACListenerS60S0100000_23;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997480bxH {
    public final InterfaceC973680bKt LIZ;
    public final ViewGroup LIZIZ;
    public View LIZJ;
    public C984690bce LIZLLL;
    public final HandlerC276380Ald LJ;
    public ObjectAnimator LJFF;
    public RunnableC997490bxI LJI;
    public int LJII;
    public final C997500bxJ LJIIIIZZ;

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0bxI] */
    public C997480bxH(InterfaceC973680bKt c2Context, ViewGroup rootView) {
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = c2Context;
        this.LIZIZ = rootView;
        HandlerC276380Ald handlerC276380Ald = new HandlerC276380Ald(c2Context.getFragment());
        QmiHandler.setName2(handlerC276380Ald, "NearbyC2BackTop_<init>_handler");
        this.LJ = handlerC276380Ald;
        this.LJII = 3000;
        this.LJIIIIZZ = new C997500bxJ(c2Context.getPageType());
        Context context = rootView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C984690bce c984690bceLIZ = C984980bd7.LIZ((FragmentActivity) context);
        Intrinsics.checkNotNull(c984690bceLIZ);
        this.LIZLLL = c984690bceLIZ;
        View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(R.layout.__res_0x7f0d266f, rootView);
        viewInflate.setVisibility(8);
        this.LIZJ = viewInflate;
        ObjectAnimator duration = ObjectAnimator.ofFloat(viewInflate, (Property<View, Float>) View.ALPHA, 0.5f, 1.0f).setDuration(300L);
        Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
        this.LJFF = duration;
        this.LJI = new Runnable() { // from class: X.0bxI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ObjectAnimator objectAnimator = this.a.LJFF;
                if (objectAnimator == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("anim");
                    objectAnimator = null;
                }
                objectAnimator.start();
            }
        };
        View view = this.LIZJ;
        C984690bce c984690bce = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("backTopBtnView");
            view = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS60S0100000_23(this, 0));
        C984690bce c984690bce2 = this.LIZLLL;
        if (c984690bce2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vm");
            c984690bce2 = null;
        }
        c984690bce2.a.observe(c2Context.getFragment(), new C03G3(new ALambdaS907S0100000_23(this, 28)));
        C984690bce c984690bce3 = this.LIZLLL;
        if (c984690bce3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vm");
            c984690bce3 = null;
        }
        c984690bce3.c.observe(c2Context.getFragment(), new C03G3(new ALambdaS907S0100000_23(this, 29)));
        C984690bce c984690bce4 = this.LIZLLL;
        if (c984690bce4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vm");
        } else {
            c984690bce = c984690bce4;
        }
        c984690bce.b.observe(c2Context.getFragment(), new C03G3(new ALambdaS907S0100000_23(this, 30)));
    }
}
