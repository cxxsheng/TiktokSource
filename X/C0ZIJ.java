package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZIJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZIJ {
    @JvmStatic
    public static ScrollBackgroundManager LIZIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (ScrollBackgroundManager) ViewModelProviders.of(context).get(ScrollBackgroundManager.class);
    }

    public static SearchBackgroundConfig LIZ(FragmentActivity fragmentActivity, SearchBackgroundConfig searchBackgroundConfig, String str) {
        if (searchBackgroundConfig == null) {
            if (fragmentActivity != null && str != null) {
                return (SearchBackgroundConfig) ((HashMap) LIZIZ(fragmentActivity).j).get(new C901560ZIh(str));
            }
            return null;
        }
        return searchBackgroundConfig;
    }
}
