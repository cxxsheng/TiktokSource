package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0dWF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057600dWF extends CommentOrientationViewModel {
    public Integer h;

    @Override // com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel
    public final void gl1(final View bgView) {
        Intrinsics.checkNotNullParameter(bgView, "bgView");
        if (!dl1() && !this.e) {
            float fDp2px = UnitUtils.dp2px(8.0d);
            Drawable background = bgView.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setCornerRadii(new float[]{fDp2px, fDp2px, fDp2px, fDp2px, 0.0f, 0.0f, 0.0f, 0.0f});
            return;
        }
        TimonTransmit.android_view_View_postDelayed(bgView, new Runnable() { // from class: X.0Ber
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Drawable background2 = bgView.getBackground();
                Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
                ((GradientDrawable) background2).setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f});
            }
        }, 100L);
    }

    @Override // com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel
    public final int bl1(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        return super.bl1(context, true);
    }

    @Override // com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel
    public final boolean fl1(FragmentActivity activity, VideoCommentPageParam param) {
        boolean zLJIIJ;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(activity, "activity");
        C2396821IlR c2396821IlR = C2396821IlR.LIZIZ;
        if (!c2396821IlR.LJIIIIZZ() && !c2396821IlR.LJIIIZ()) {
            if (activity.getResources().getConfiguration().orientation == 2) {
                zLJIIJ = true;
            } else {
                zLJIIJ = false;
            }
        } else {
            zLJIIJ = IPadMultiScreenDelegate.INSTANCE.LJIIJ(null);
        }
        this.e = zLJIIJ;
        return zLJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel
    public final void il1(FragmentActivity context, CommentNestedLayout commentNestedLayout) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        super.il1(context, commentNestedLayout);
        if (this.h == null) {
            if (commentNestedLayout != null) {
                numValueOf = Integer.valueOf(commentNestedLayout.getPaddingTop());
            } else {
                numValueOf = null;
            }
            this.h = numValueOf;
        }
        int iIntValue = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (context.isInMultiWindowMode()) {
                if (commentNestedLayout != null) {
                    int paddingLeft = commentNestedLayout.getPaddingLeft();
                    Integer num = this.h;
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    commentNestedLayout.setPadding(paddingLeft, iIntValue, commentNestedLayout.getPaddingRight(), commentNestedLayout.getPaddingBottom());
                    return;
                }
                return;
            }
        }
        if (!dl1() && !this.e) {
            if (commentNestedLayout == null) {
                return;
            }
            int paddingLeft2 = commentNestedLayout.getPaddingLeft();
            Integer num2 = this.h;
            if (num2 != null) {
                iIntValue = num2.intValue();
            }
            commentNestedLayout.setPadding(paddingLeft2, iIntValue, commentNestedLayout.getPaddingRight(), commentNestedLayout.getPaddingBottom());
            return;
        }
        int statusBarHeight = UIUtils.getStatusBarHeight(context);
        if (commentNestedLayout == null) {
            return;
        }
        commentNestedLayout.setPadding(commentNestedLayout.getPaddingLeft(), statusBarHeight, commentNestedLayout.getPaddingRight(), commentNestedLayout.getPaddingBottom());
    }
}
