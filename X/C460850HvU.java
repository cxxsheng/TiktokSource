package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.main.HomePageAppEventTrackerConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460850HvU {
    public static final C460850HvU LIZ = new C460850HvU();
    public static final Queue<JSONObject> LIZIZ = new ConcurrentLinkedQueue();

    public final void onAppLogEvent(String eventName, JSONObject jSONObject) throws JSONException {
        Set<String> setEmptySet;
        Lazy lazy = HomePageAppEventTrackerConfig.LIZIZ;
        if (!Intrinsics.areEqual(((C319920CZf) lazy.getValue()).LIZ(), Boolean.TRUE)) {
            return;
        }
        int iIntValue = 0;
        if (eventName != null && eventName.length() != 0) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            if (HomePageAppEventTrackerConfig.LIZJ == null) {
                List<String> listLIZJ = ((C319920CZf) lazy.getValue()).LIZJ();
                if (listLIZJ == null || (setEmptySet = CollectionsKt___CollectionsKt.toHashSet(listLIZJ)) == null) {
                    setEmptySet = SetsKt__SetsKt.emptySet();
                }
                HomePageAppEventTrackerConfig.LIZJ = setEmptySet;
            }
            Set<String> set = HomePageAppEventTrackerConfig.LIZJ;
            if (set != null && set.contains(eventName)) {
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (curUserId == null) {
                    curUserId = "0";
                }
                JSONObject jSONObject2 = FormatExtensionKtKt.toJSONObject(new C2081807yv(eventName, new C2081707yu(Long.valueOf(System.currentTimeMillis()), curUserId)));
                jSONObject2.put("params", jSONObject);
                ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) LIZIZ;
                concurrentLinkedQueue.offer(jSONObject2);
                int size = concurrentLinkedQueue.size();
                Integer numLIZIZ = ((C319920CZf) lazy.getValue()).LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() > 0) {
                    iIntValue = numLIZIZ.intValue();
                }
                if (size > iIntValue) {
                    concurrentLinkedQueue.poll();
                }
            }
        }
    }
}
