package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.announcement.AnnouncementViewModel;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0o0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460660o0L {
    public static AnnouncementViewModel LIZ(Context context) {
        if (context != null && (context instanceof FragmentActivity)) {
            AnnouncementViewModel announcementViewModel = (AnnouncementViewModel) ViewModelProviders.of((FragmentActivity) context).get(AnnouncementViewModel.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get announce view model instance : ");
            sb.append(announcementViewModel);
            ALogger.d("announcement", StringBuilderCache.release(sb));
            return announcementViewModel;
        }
        ALogger.d("announcement", "get announce view model with error context");
        return null;
    }
}
