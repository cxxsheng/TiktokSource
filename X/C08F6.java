package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.rvtrack.TrackNodeContainer;

/* renamed from: X.08F6, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08F6 {
    public static TrackNodeContainer LIZ(Context context) {
        FragmentActivity fragmentActivityLIZ;
        if ((!(context instanceof FragmentActivity) || (fragmentActivityLIZ = (FragmentActivity) context) == null) && (context == null || (fragmentActivityLIZ = C300640Bjf.LIZ(context)) == null)) {
            return new TrackNodeContainer();
        }
        return (TrackNodeContainer) ViewModelProviders.of(fragmentActivityLIZ).get(TrackNodeContainer.class);
    }
}
