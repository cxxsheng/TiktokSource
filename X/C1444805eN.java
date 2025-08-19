package X;

import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.action.IDuxInfoPanelActionView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.05eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1444805eN extends ConstraintLayout {
    public final DuxTextView a;
    public final DuxTextView b;
    public View c;
    public final ViewGroup d;
    public final ViewGroup e;

    public final void setTitle(CharSequence title) {
        Intrinsics.checkNotNullParameter(title, "title");
        DuxTextView duxTextView = this.a;
        if (duxTextView != null) {
            duxTextView.setText(title);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.CommentContentPanelView", "com_ss_android_ugc_aweme_comment_util_CommentContentPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setDesc(CharSequence charSequence) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (charSequence == null) {
            DuxTextView duxTextView = this.b;
            if (duxTextView != null) {
                ViewExtensionsKt.makeGone(duxTextView);
            }
            DuxTextView duxTextView2 = this.b;
            ViewGroup.LayoutParams layoutParams = null;
            if (duxTextView2 != null) {
                layoutParams = duxTextView2.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = 0;
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.b;
        if (duxTextView3 != null) {
            duxTextView3.setText(charSequence);
        }
        DuxTextView duxTextView4 = this.b;
        if (duxTextView4 == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(duxTextView4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1444805eN(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewGroup.inflate(context, R.layout.__res_0x7f0d04a8, this);
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_title);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_desc);
        duxTextView.setLineHeight(MathKt__MathJVMKt.roundToInt(duxTextView.getTextSize() * 1.4d));
        this.b = duxTextView;
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_container);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.fhs);
    }

    public final void setBottomActionView(IDuxInfoPanelActionView view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        View view2 = view.getView();
        this.c = view2;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.bottomToBottom = 0;
        ViewGroup viewGroup = this.d;
        if (viewGroup != null) {
            layoutParams.topToBottom = viewGroup.getId();
            layoutParams.verticalBias = 1.0f;
            layoutParams.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            addView(view2, layoutParams);
        }
    }
}
