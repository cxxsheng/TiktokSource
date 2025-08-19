package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.android.cachalot.api.TaskInfo;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895330Yxc {
    public static final Map<Integer, Boolean> LIZ = new ConcurrentHashMap();
    public static final Set<Integer> LIZIZ = new LinkedHashSet();
    public static final HashMap<RecyclerView, HashMap<Integer, TaskInfo>> LIZJ = new HashMap<>();
    public static RecyclerView LIZLLL;

    public static HashMap LIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        HashMap<RecyclerView, HashMap<Integer, TaskInfo>> map = LIZJ;
        HashMap<Integer, TaskInfo> map2 = map.get(recyclerView);
        if (map2 == null) {
            map2 = new HashMap<>();
            map.put(recyclerView, map2);
        }
        return map2;
    }
}
