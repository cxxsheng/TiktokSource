package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21285618Bn {
    public static long LIZ;
    public static long LIZIZ;
    public static final Map<String, WeakReference<FragmentActivity>> LIZJ = new LinkedHashMap();

    public static FragmentActivity LIZIZ() {
        Activity activity;
        List<Class> allLiveActivity;
        Activity[] activityStack = ActivityStack.getActivityStack();
        Intrinsics.checkNotNull(activityStack);
        int length = activityStack.length - 1;
        if (length >= 0) {
            loop0: while (true) {
                int i = length - 1;
                activity = activityStack[length];
                if ((activity instanceof FragmentActivity) && (allLiveActivity = LiveHostOuterService.LJ().getAllLiveActivity()) != null) {
                    Iterator<Class> it = allLiveActivity.iterator();
                    while (it.hasNext()) {
                        if (it.next().isInstance(activity)) {
                            break loop0;
                        }
                    }
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            activity = null;
        } else {
            activity = null;
        }
        if (!(activity instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) activity;
    }

    public static FragmentActivity LIZ(String uniqueKey) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Reference reference = (Reference) ((LinkedHashMap) LIZJ).get(uniqueKey);
        if (reference != null) {
            return (FragmentActivity) reference.get();
        }
        return null;
    }
}
