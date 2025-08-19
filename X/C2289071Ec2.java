package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ec2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289071Ec2 extends C2289061Ec1 {
    public OrientationHelper LIZLLL;

    public C2289071Ec2() {
        this(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2289071Ec2(Function0<Unit> mobDirectNextApply) {
        super(mobDirectNextApply);
        Intrinsics.checkNotNullParameter(mobDirectNextApply, "mobDirectNextApply");
    }

    public /* synthetic */ C2289071Ec2(int i) {
        this(AFLambdaS347S0000000_49.get$arr$(169));
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final View findSnapView(RecyclerView.LayoutManager layoutManager) {
        int i;
        int iAbs;
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager.canScrollHorizontally()) {
            int childCount = layoutManager.getChildCount();
            View view = null;
            if (childCount == 0) {
                return null;
            }
            if (this.LIZLLL == null) {
                this.LIZLLL = OrientationHelper.createHorizontalHelper(layoutManager);
            }
            OrientationHelper orientationHelper = this.LIZLLL;
            if (orientationHelper == null) {
                return null;
            }
            int startAfterPadding = orientationHelper.getStartAfterPadding() + (orientationHelper.getTotalSpace() / 2);
            int i2 = UserPublishActiveness.INVALID_VALUE;
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = layoutManager.getChildAt(i4);
                if (childAt != null && (iAbs = Math.abs((childAt.getLeft() + ((childAt.getRight() - childAt.getLeft()) / 2)) - startAfterPadding)) < i2) {
                    i3 = i4;
                    view = childAt;
                    i2 = iAbs;
                }
            }
            if ((view == null || (view.getTag() instanceof C772010UAa)) && i3 - 1 >= 0) {
                return layoutManager.getChildAt(i);
            }
            return view;
        }
        return super.findSnapView(layoutManager);
    }

    @Override // androidx.recyclerview.widget.LinearSnapHelper, androidx.recyclerview.widget.SnapHelper
    public final int findTargetSnapPosition(RecyclerView.LayoutManager layoutManager, int i, int i2) {
        View viewFindViewByPosition;
        int iFindTargetSnapPosition = super.findTargetSnapPosition(layoutManager, i, i2);
        if (iFindTargetSnapPosition == -1 || (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(iFindTargetSnapPosition)) != null && !(viewFindViewByPosition.getTag() instanceof C772010UAa))) {
            return iFindTargetSnapPosition;
        }
        return iFindTargetSnapPosition - 1;
    }
}
