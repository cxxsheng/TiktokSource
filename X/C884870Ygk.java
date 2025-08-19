package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.gamecp.base.cache.LruCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.search.mob.SearchClientQueryTagsMobEvent;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ygk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C884870Ygk extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final LruCache<String, Set<String>> a = new LruCache<>();

    public final void Yk1(String enterFrom, String searchId, List<String> list) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        if (list != null && !list.isEmpty()) {
            Set setLIZIZ = this.a.LIZIZ(searchId);
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            if (setLIZIZ != null && !setLIZIZ.isEmpty()) {
                for (Object obj : list) {
                    if (!setLIZIZ.contains(obj)) {
                        linkedHashSet.add(obj);
                    }
                }
                setLIZIZ.addAll(linkedHashSet);
            } else {
                linkedHashSet.addAll(list);
                this.a.LIZJ(searchId, linkedHashSet);
            }
            if (linkedHashSet.isEmpty()) {
                return;
            }
            String params = GsonProtectorUtils.toJson(new Gson(), linkedHashSet);
            SearchClientQueryTagsMobEvent searchClientQueryTagsMobEvent = new SearchClientQueryTagsMobEvent();
            searchClientQueryTagsMobEvent.LJJIJIIJI(enterFrom);
            searchClientQueryTagsMobEvent.LJJLL(searchId);
            Intrinsics.checkNotNull(params);
            Intrinsics.checkNotNullParameter(params, "params");
            searchClientQueryTagsMobEvent.LJJI("tags", params);
            searchClientQueryTagsMobEvent.post();
        }
    }
}
