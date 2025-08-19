package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.ui.longpress.CommentLongPressItemModel;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08KP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08KP extends ConstraintLayout {
    public CommentLongPressItemModel a;
    public final List<View> b;

    public final CommentLongPressItemModel getModel() {
        CommentLongPressItemModel commentLongPressItemModel = this.a;
        if (commentLongPressItemModel != null) {
            return commentLongPressItemModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("model");
        return null;
    }

    public final void setModel(CommentLongPressItemModel commentLongPressItemModel) {
        Intrinsics.checkNotNullParameter(commentLongPressItemModel, "<set-?>");
        this.a = commentLongPressItemModel;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.lon14.CommentLongPressItemView", "com_ss_android_ugc_aweme_comment_ui_longpress_CommentLongPressItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setGrayedMode(boolean z) {
        if (z) {
            for (View view : this.b) {
                if (view != null) {
                    view.setAlpha(0.5f);
                }
            }
            return;
        }
        for (View view2 : this.b) {
            if (view2 != null) {
                view2.setAlpha(1.0f);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08KP(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList();
    }
}
