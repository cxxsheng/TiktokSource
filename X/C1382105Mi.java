package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05Mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1382105Mi extends FrameLayout {
    public final C1381805Mf a;
    public boolean b;
    public int c;
    public final SmartImageView d;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C1381805Mf c1381805Mf = this.a;
        if (c1381805Mf != null) {
            c1381805Mf.LIZJ();
        }
        super.onDetachedFromWindow();
    }

    public final void setRes(int i) {
        this.c = i;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.w.SearchSkeletonDiagramView", "com_ss_android_ugc_aweme_search_vision_widget_SearchSkeletonDiagramView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0) {
            if (!this.b) {
                this.b = true;
                SmartImageView smartImageView = this.d;
                if (smartImageView != null) {
                    smartImageView.setPlaceholderImage(this.c);
                }
            }
            C1381805Mf c1381805Mf = this.a;
            if (c1381805Mf != null) {
                c1381805Mf.LIZIZ();
            }
        } else {
            C1381805Mf c1381805Mf2 = this.a;
            if (c1381805Mf2 != null) {
                c1381805Mf2.LIZJ();
            }
        }
        super.setVisibility(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1382105Mi(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = R.drawable.__res_0x7f084ba8;
        SmartImageView smartImageView = new SmartImageView(context);
        this.d = smartImageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, new FrameLayout.LayoutParams(-1, -1));
        addView(smartImageView);
        C1381805Mf c1381805Mf = new C1381805Mf(context);
        this.a = c1381805Mf;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1381805Mf, layoutParams);
        addView(c1381805Mf);
    }
}
