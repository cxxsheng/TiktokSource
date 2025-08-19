package X;

import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hwi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1227770hwi {
    public static final VideoItemParams LIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "<this>");
        try {
            return ((FeedItemFragmentVM) ViewModelProviders.of(videoItemParams.feedItemFragment).get(FeedItemFragmentVM.class)).H0.getValue();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.ut.DetailPagePanelExtensionsKt", "getCopyParams", "java/lang/IllegalStateException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final void LJFF(FeedPlayerContext feedPlayerContext, Aweme aweme) {
        Intrinsics.checkNotNullParameter(feedPlayerContext, "<this>");
        if (C1692520u2J.LIZIZ.LJFF(aweme) || feedPlayerContext.LJIJI(aweme)) {
            return;
        }
        feedPlayerContext.LJJIJIL(aweme, true);
    }

    public static final void LJI(Aweme aweme, FeedPlayerContext feedPlayerContext) {
        if (aweme == null || feedPlayerContext == null || C1692520u2J.LIZIZ.LJFF(aweme) || feedPlayerContext.LJIJJLI(aweme)) {
            return;
        }
        feedPlayerContext.LJJIL(aweme);
    }

    public static final int[] LIZIZ(View view, View view2) {
        View view3;
        int[] iArr = new int[2];
        if (view == null) {
            return iArr;
        }
        while (!Intrinsics.areEqual(view, view2)) {
            Object parent = view.getParent();
            if (parent instanceof View) {
                view3 = (View) parent;
            } else {
                view3 = null;
            }
            iArr[0] = iArr[0] + view.getLeft();
            iArr[1] = iArr[1] + view.getTop();
            view = view3;
            if (view == null) {
                break;
            }
        }
        return iArr;
    }

    public static final boolean LIZJ(float f, float f2, View view) {
        if (view == null || f < view.getLeft() || f > view.getRight() || f2 < view.getTop() || f2 > view.getBottom()) {
            return false;
        }
        return true;
    }

    public static final boolean LIZLLL(float f, int i, View view, boolean z) {
        if (view == null) {
            return false;
        }
        if (z) {
            return view.getLocalVisibleRect(new Rect());
        }
        Rect rect = new Rect();
        view.getLocalVisibleRect(rect);
        if (i != 0) {
            if (i != 1) {
                return false;
            }
            float height = f * view.getHeight();
            if (rect.top != 0 || rect.bottom < height) {
                return false;
            }
        } else {
            float width = f * view.getWidth();
            if (rect.left != 0 || rect.right < width) {
                return false;
            }
        }
        return true;
    }
}
