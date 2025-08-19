package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewWidgetPreloadExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926030a62 {
    public static C926040a63 LIZ() {
        FragmentActivity fragmentActivity;
        C926040a63 c926040a63 = (C926040a63) C183P.LJ(C926040a63.class, "PreviewWidgetProvider");
        if (c926040a63 == null) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) mainActivity;
            } else {
                fragmentActivity = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create provider, mainActivity: ");
            sb.append(fragmentActivity);
            LIZIZ(StringBuilderCache.release(sb));
            if (fragmentActivity == null) {
                return null;
            }
            C926040a63 c926040a632 = (C926040a63) C183P.LIZJ(fragmentActivity, null).LIZ(C926040a63.class);
            C183Q.LIZ("PreviewWidgetProvider", c926040a632);
            return c926040a632;
        }
        return c926040a63;
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (LivePreviewWidgetPreloadExp.LIZ().LIZ()) {
            C1EWD.LIZJ(4, "PreviewWidgetProvider", msg);
        } else {
            C1EWD.LIZJ(3, "PreviewWidgetProvider", msg);
        }
    }
}
