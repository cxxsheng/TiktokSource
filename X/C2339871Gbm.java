package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2339871Gbm {
    public static long LIZ;
    public static long LIZIZ;
    public static final Map<String, WeakReference<FragmentActivity>> LIZJ = new LinkedHashMap();

    public static FragmentActivity LIZIZ() {
        Activity activityPrevious;
        List<Activity> activityStack = LiveLifeSaaSUtil.LIZLLL().getActivityStack();
        ListIterator<Activity> listIterator = activityStack.listIterator(activityStack.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                activityPrevious = listIterator.previous();
                Activity activity = activityPrevious;
                if ((activity instanceof FragmentActivity) && HostServiceUtilsKt.LJJIIJ().LIZIZ(activity)) {
                    break;
                }
            } else {
                activityPrevious = null;
                break;
            }
        }
        if (!(activityPrevious instanceof FragmentActivity)) {
            return null;
        }
        return (FragmentActivity) activityPrevious;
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
