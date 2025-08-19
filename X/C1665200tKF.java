package X;

import android.app.Activity;
import android.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.FeedSharePlayerViewModel;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.lang.ref.WeakReference;

/* renamed from: X.0tKF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665200tKF {
    public static Pair<WeakReference<Activity>, IPlayerManager> LIZ;

    public static boolean LIZIZ(Activity activity) {
        if (LIZ(activity) != null) {
            return true;
        }
        return false;
    }

    public static IPlayerManager LIZ(Activity activity) {
        if (activity instanceof FragmentActivity) {
            FeedSharePlayerViewModel.Companion.getClass();
            return FeedSharePlayerViewModel.Companion.LIZ((FragmentActivity) activity);
        }
        return null;
    }
}
