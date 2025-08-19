package X;

import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040090d40 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return false;
        }
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager.findFragmentByTag("comment_feed_page") instanceof CommentFeedFragment;
    }
}
