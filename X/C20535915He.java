package X;

import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.graphics.PointF;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.AnimationSet;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15He, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20535915He implements InterfaceC20804816Mp {
    public final Context LIZ;
    public final FeedItem LIZIZ;
    public final C20538015Hz LIZJ;
    public final C15C1 LIZLLL;
    public View LJ;
    public TextView LJFF;
    public TextView LJI;
    public Button LJII;
    public Button LJIIIIZZ;

    @Override // X.InterfaceC20804816Mp
    public final void LIZJ() {
        View view = this.LJ;
        if (view != null) {
            view.clearAnimation();
        }
        View view2 = this.LJ;
        if (view2 != null) {
            view2.setVisibility(4);
        }
    }

    @Override // X.InterfaceC20804816Mp
    public final void LIZIZ() {
        AnimationSet animationSetLIZ;
        View view = this.LJ;
        if (view != null) {
            animationSetLIZ = C291700BOr.LIZ(view, TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(1.0f)), TuplesKt.to(new PointF(0.0f, UIUtils.dip2Px(this.LIZ, 10.0f)), new PointF(0.0f, 0.0f)), PathInterpolatorCompat.create(0.0f, 0.0f, 0.2f, 1.0f));
        } else {
            animationSetLIZ = null;
        }
        View view2 = this.LJ;
        if (view2 != null) {
            view2.startAnimation(animationSetLIZ);
        }
        View view3 = this.LJ;
        if (view3 != null) {
            view3.setVisibility(0);
        }
    }

    @Override // X.InterfaceC20804816Mp
    public final void onViewCreated() {
        final ConstraintLayout constraintLayout;
        String str;
        String str2;
        C15C3 c15c3;
        String str3;
        C15C3 c15c32;
        Button button = this.LJII;
        String str4 = null;
        if (button != null) {
            C15C1 c15c1 = this.LIZLLL;
            if (c15c1 != null && (c15c32 = c15c1.LIZJ) != null) {
                str3 = c15c32.LIZ;
            } else {
                str3 = null;
            }
            button.setText(str3);
        }
        Button button2 = this.LJIIIIZZ;
        if (button2 != null) {
            C15C1 c15c12 = this.LIZLLL;
            if (c15c12 != null && (c15c3 = c15c12.LIZLLL) != null) {
                str2 = c15c3.LIZ;
            } else {
                str2 = null;
            }
            button2.setText(str2);
        }
        Button button3 = this.LJII;
        if (button3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button3, new ACListenerS79S0100000_42(this, 3));
        }
        Button button4 = this.LJIIIIZZ;
        if (button4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button4, new ACListenerS79S0100000_42(this, 4));
        }
        TextView textView = this.LJFF;
        if (textView != null) {
            C15C1 c15c13 = this.LIZLLL;
            if (c15c13 != null) {
                str = c15c13.LIZ;
            } else {
                str = null;
            }
            textView.setText(str);
        }
        TextView textView2 = this.LJI;
        if (textView2 != null) {
            C15C1 c15c14 = this.LIZLLL;
            if (c15c14 != null) {
                str4 = c15c14.LIZIZ;
            }
            textView2.setText(str4);
        }
        View view = this.LJ;
        if ((view instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) view) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(constraintLayout.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.15Hf
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver;
                    View view2 = this.a.LJ;
                    if ((view2 instanceof ConstraintLayout) && view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                    }
                    C20535915He c20535915He = this.a;
                    ConstraintLayout constraintLayout2 = constraintLayout;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.kel);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    Guideline guideline = (Guideline) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    c20535915He.getClass();
                    int height = constraintLayout2.getHeight();
                    if (height > 0) {
                        float fullScreenHeight = (0.6f / ScreenUtils.getFullScreenHeight(constraintLayout2.getContext())) * height;
                        if (fullScreenHeight > 0.0f && fullScreenHeight < 1.0f) {
                            guideline.setGuidelinePercent(fullScreenHeight);
                        }
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC20804816Mp
    public final void LIZ(ViewGroup container) throws Throwable {
        TextView textView;
        TextView textView2;
        Button button;
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d37c7, container, true);
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Button button2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._25r_res_0x7f0abd0c);
        } else {
            textView = null;
        }
        this.LJFF = textView;
        View view = this.LJ;
        if (view != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._25q_res_0x7f0abd0b);
        } else {
            textView2 = null;
        }
        this.LJI = textView2;
        View view2 = this.LJ;
        if (view2 != null) {
            button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.cm4);
        } else {
            button = null;
        }
        this.LJII = button;
        View view3 = this.LJ;
        if (view3 != null) {
            button2 = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.cm3);
        }
        this.LJIIIIZZ = button2;
        View view4 = this.LJ;
        if (view4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.kel);
        }
    }

    public C20535915He(Context context, FeedItem feedItem, C20538015Hz c20538015Hz, C15C1 c15c1) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = feedItem;
        this.LIZJ = c20538015Hz;
        this.LIZLLL = c15c1;
    }
}
