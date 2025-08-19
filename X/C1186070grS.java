package X;

import X.C1186070grS;
import android.app.Activity;
import android.provider.Settings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.coremedia.iso.boxes.FreeBox;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityRecordHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0grS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186070grS {
    public static final /* synthetic */ int LIZ = 0;

    public final void LIZIZ(Activity activity) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!activity.isFinishing()) {
            final long j = Runtime.getRuntime().totalMemory();
            final long jFreeMemory = Runtime.getRuntime().freeMemory();
            final long j2 = j - jFreeMemory;
            final long jMaxMemory = Runtime.getRuntime().maxMemory();
            final float f = j2 / jMaxMemory;
            final LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("activity", activity.getClass().getName());
            final LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            final LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            final Ref.IntRef intRef = new Ref.IntRef();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            objectRef2.element = "";
            ActivityRecordHelper activityRecordHelper = ActivityRecordHelper.Companion.get();
            if (activityRecordHelper != null) {
                activityRecordHelper.forEachAllActivities(new Function1<Activity, Unit>() { // from class: com.ss.android.ugc.aweme.helper.mermory.activity.SearchActivityInfoMonitor$appendActivitiesInfo$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Object] */
                    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Activity activity2) {
                        Activity it = activity2;
                        Intrinsics.checkNotNullParameter(it, "it");
                        String name = it.getClass().getName();
                        intRef.element++;
                        Ref.ObjectRef<String> objectRef3 = objectRef;
                        C1186070grS c1186070grS = this;
                        Map<String, Integer> map = linkedHashMap2;
                        String str = objectRef3.element;
                        c1186070grS.getClass();
                        objectRef3.element = C1186070grS.LIZ(map, name, str);
                        if (it.isDestroyed() && it.isFinishing()) {
                            intRef2.element++;
                            Ref.ObjectRef<String> objectRef4 = objectRef2;
                            C1186070grS c1186070grS2 = this;
                            Map<String, Integer> map2 = linkedHashMap3;
                            String str2 = objectRef4.element;
                            c1186070grS2.getClass();
                            objectRef4.element = C1186070grS.LIZ(map2, name, str2);
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
            linkedHashMap.put("unRecycled_activity_count", String.valueOf(intRef.element));
            linkedHashMap.put("top_unRecycled_activity", objectRef.element);
            Integer num = (Integer) linkedHashMap2.get(objectRef.element);
            int iIntValue2 = 0;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            linkedHashMap.put("top_unRecycled_activity_count", String.valueOf(iIntValue));
            linkedHashMap.put("unRecycled_destroyed_activity_count", String.valueOf(intRef2.element));
            linkedHashMap.put("top_unRecycled_destroyed_activity", objectRef2.element);
            Integer num2 = (Integer) linkedHashMap3.get(objectRef2.element);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            linkedHashMap.put("top_unRecycled_destroyed_activity_count", String.valueOf(iIntValue2));
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0hFI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    linkedHashMap.put("total", String.valueOf(j / 1048576.0f));
                    linkedHashMap.put(FreeBox.TYPE, String.valueOf(jFreeMemory / 1048576.0f));
                    linkedHashMap.put("alloc", String.valueOf(j2 / 1048576.0f));
                    linkedHashMap.put("max", String.valueOf(jMaxMemory / 1048576.0f));
                    linkedHashMap.put("ratio", String.valueOf(f));
                    linkedHashMap.put("always_finish_activities", String.valueOf(Settings.Global.getInt(AppContextManager.INSTANCE.getApplicationContext().getContentResolver(), "always_finish_activities", 0)));
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("activity_info_of_search", linkedHashMap, "com.ss.android.ugc.aweme.helper.mermory.activity.SearchActivityInfoMonitor", "com.ss.android.ugc.aweme.helper.mermory.activity.SearchActivityInfoMonitor$reportActivityInfoOfSearch$1", "run", "()V", "0");
                    C1181120gjT.LIZLLL("search_activity_info_monitor", linkedHashMap.toString());
                }
            });
        }
    }

    public static Object LIZ(Map map, Object obj, Object obj2) {
        int iIntValue;
        int iIntValue2;
        Integer num = (Integer) map.get(obj);
        int iIntValue3 = 0;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        map.put(obj, Integer.valueOf(iIntValue + 1));
        Integer num2 = (Integer) map.get(obj);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        Integer num3 = (Integer) map.get(obj2);
        if (num3 != null) {
            iIntValue3 = num3.intValue();
        }
        if (iIntValue2 > iIntValue3) {
            return obj;
        }
        return obj2;
    }
}
