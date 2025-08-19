package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810570VkC {
    public static final Activity LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        try {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNull(fragmentActivityRequireActivity);
            return fragmentActivityRequireActivity;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ut.pad7", "safgac", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("PAD_EXT", O.C("get fragment attached activity error:", e.getMessage()));
            Activity validTopActivity = ActivityStack.getValidTopActivity();
            Intrinsics.checkNotNull(validTopActivity);
            return validTopActivity;
        }
    }

    public static final Context LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        try {
            Context contextRequireContext = fragment.requireContext();
            Intrinsics.checkNotNull(contextRequireContext);
            return contextRequireContext;
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.ut.pad7", "safgcon5", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C109X.LIZIZ("PAD_EXT", O.C("get fragment context error:", e.getMessage()));
            return AppContextManager.INSTANCE.getApplicationContext();
        }
    }
}
