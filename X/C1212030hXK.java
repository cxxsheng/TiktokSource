package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.swipe.HpSwipeActivityStackBugFixExp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hXK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1212030hXK {
    public static final WeakHashMap<Activity, Boolean> LIZ = new WeakHashMap<>();

    public static Activity LIZ(Activity curActivity) {
        Intrinsics.checkNotNullParameter(curActivity, "curActivity");
        if (((Boolean) HpSwipeActivityStackBugFixExp.LIZ.getValue()).booleanValue()) {
            Activity[] activityStack = ActivityStack.getActivityStack();
            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
            List list = ArraysKt___ArraysKt.toList(activityStack);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((Activity) obj).getTaskId() == curActivity.getTaskId()) {
                    arrayList.add(obj);
                }
            }
            Activity activity = (Activity) CollectionsKt___CollectionsKt.getOrNull(list, arrayList.indexOf(curActivity) - 1);
            if (activity == null) {
                return (Activity) CollectionsKt___CollectionsKt.getOrNull(list, list.indexOf(curActivity) - 1);
            }
            return activity;
        }
        return ActivityStack.getPreviousActivity(curActivity);
    }
}
