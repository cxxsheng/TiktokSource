package X;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.core.content.ContextCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.DiggAnimationViewV2;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Vt1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816040Vt1 implements InterfaceC21610819b5 {
    public static C816040Vt1 LIZJ;
    public C1ERC LIZ;
    public InterfaceC880280YYl LIZIZ;

    public final InterfaceC880280YYl LIZLLL() {
        return this.LIZIZ;
    }

    public final void LJ(C2267731Dii c2267731Dii) {
        this.LIZIZ = c2267731Dii;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, android.graphics.drawable.Drawable] */
    @Override // X.InterfaceC21610819b5
    public final Drawable LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = ContextCompat.getDrawable(context, R.drawable.__res_0x7f0841eb);
        }
        return (Drawable) callScope.getCallResult().value;
    }

    @Override // X.InterfaceC21610819b5
    public final void LIZJ(View v, DiggAnimationViewV2 diggView) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        C1006503ps.LIZ(v);
    }

    @Override // X.InterfaceC21610819b5
    public final void LIZ(View v, final DiggAnimationViewV2 diggView) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(diggView, "diggView");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = "anim_likes_explode_target_douyin";
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "anim_likes_explode";
        }
        callScope.getCallResult();
        diggView.animate().scaleY(0.0f).scaleX(0.0f).setDuration(120L).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new Runnable() { // from class: X.1E7o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2280451E7s c2280451E7s = C2280431E7q.LIZ;
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                final DiggAnimationViewV2 diggAnimationViewV2 = diggView;
                final C816040Vt1 c816040Vt1 = this;
                c2280451E7s.LIZ(applicationContext, "anim_likes_explode", new InterfaceC2280441E7r() { // from class: X.1E7d
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v18, types: [X.1Dii] */
                    /* JADX WARN: Type inference failed for: r0v34, types: [T, android.graphics.drawable.Drawable] */
                    @Override // X.InterfaceC2280441E7r
                    public final void LIZ(C2285481ERb c2285481ERb) {
                        DiggAnimationViewV2 diggAnimationViewV22 = diggAnimationViewV2;
                        CallScope callScope2 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            callScope2.getCallResult().value = ContextCompat.getDrawable(diggAnimationViewV22.getContext(), R.drawable.__res_0x7f084217);
                        }
                        T t2 = callScope2.getCallResult().value;
                        Drawable drawable = (Drawable) t2;
                        if (drawable != null) {
                            C816040Vt1 c816040Vt12 = c816040Vt1;
                            drawable.setBounds(0, 0, 120, 120);
                            C2280321E7f c2280321E7f = new C2280321E7f();
                            c2280321E7f.LIZ = c2285481ERb;
                            C2280361E7j c2280361E7j = c2280321E7f.LIZIZ;
                            c2280361E7j.LIZIZ(Pair.create("keyframes", Pair.create(t2, new Matrix())));
                            c816040Vt12.LIZ = c2280361E7j.LIZ();
                        }
                        if (C471180ISz.LIZJ()) {
                            diggAnimationViewV2.animate().scaleX(1.25f).scaleY(1.25f).setDuration(1L).start();
                        } else {
                            diggAnimationViewV2.animate().scaleX(1.0f).scaleY(1.0f).setDuration(1L).start();
                        }
                        diggAnimationViewV2.setVisibility(0);
                        diggAnimationViewV2.setLayerType(1, null);
                        diggAnimationViewV2.setImageDrawable(c816040Vt1.LIZ);
                        diggAnimationViewV2.setImageAlpha(0);
                        C1ERC c1erc = c816040Vt1.LIZ;
                        if (c1erc != null) {
                            c1erc.LIZIZ();
                        }
                        C1ERC c1erc2 = c816040Vt1.LIZ;
                        if (c1erc2 != null) {
                            c1erc2.e.e = true;
                        }
                        final WeakReference weakReference = new WeakReference(diggAnimationViewV2);
                        c816040Vt1.LJ(new InterfaceC880280YYl() { // from class: X.1Dii
                            @Override // X.InterfaceC880280YYl
                            public final void onAnimationEnd() {
                                DiggAnimationViewV2 diggAnimationViewV23 = weakReference.get();
                                if (diggAnimationViewV23 != null) {
                                    final WeakReference<DiggAnimationViewV2> weakReference2 = weakReference;
                                    TimonTransmit.android_view_View_post(diggAnimationViewV23, new Runnable() { // from class: X.1Dij
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            DiggAnimationViewV2 diggAnimationViewV24 = weakReference2.get();
                                            if (diggAnimationViewV24 != null) {
                                                diggAnimationViewV24.setImageAlpha(254);
                                                diggAnimationViewV24.LIZJ();
                                            }
                                        }
                                    });
                                }
                            }
                        });
                        C816040Vt1 c816040Vt13 = c816040Vt1;
                        C1ERC c1erc3 = c816040Vt13.LIZ;
                        if (c1erc3 != null) {
                            c1erc3.n = new WeakReference<>(c816040Vt13.LIZLLL());
                        }
                    }
                }, false);
            }
        }).start();
    }
}
