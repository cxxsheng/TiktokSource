package X;

import Y.ASListenerS6S0101000_46;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180301AEn<Item> {
    public final C2180061ADp<Item, ?, ?> LIZ;
    public final C1AE8<Item> LIZIZ;
    public final LogConfig<Item> LIZJ;
    public final Map<Integer, C2180301AEn<Item>.b> LIZLLL;
    public RecyclerView LJ;
    public OrientationHelper LJFF;
    public final Map<Integer, C14SG> LJI;
    public final ASListenerS6S0101000_46 LJII;

    /* renamed from: X.1AEn$b */
    public final class b {
        public boolean LIZ;

        public final boolean LIZ() {
            this.LIZ = true;
            return true;
        }
    }

    public final OrientationHelper LIZ(RecyclerView.LayoutManager layoutManager) {
        OrientationHelper orientationHelperCreateHorizontalHelper = this.LJFF;
        if (orientationHelperCreateHorizontalHelper == null || orientationHelperCreateHorizontalHelper.LIZ != layoutManager) {
            if (layoutManager.canScrollVertically()) {
                orientationHelperCreateHorizontalHelper = OrientationHelper.createVerticalHelper(layoutManager);
            } else {
                orientationHelperCreateHorizontalHelper = OrientationHelper.createHorizontalHelper(layoutManager);
            }
            Intrinsics.checkNotNull(orientationHelperCreateHorizontalHelper);
            this.LJFF = orientationHelperCreateHorizontalHelper;
        }
        return orientationHelperCreateHorizontalHelper;
    }

    public final void LIZIZ(int i, Integer num) {
        int iIntValue;
        for (C14SG c14sg : ((LinkedHashMap) this.LJI).values()) {
            LogConfig<?> logConfig = c14sg.LIZ;
            if (logConfig != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Holder 监控，start(");
                sb.append(i);
                sb.append(", requestType: ");
                sb.append(num);
                sb.append(')');
                logConfig.LIZ("FluentHolderMonitor", StringBuilderCache.release(sb));
            }
            if (num == null) {
                iIntValue = i;
            } else {
                iIntValue = (num.intValue() * 10) + i;
            }
            Map<Integer, Map<String, Object>> map = c14sg.LIZIZ;
            Integer numValueOf = Integer.valueOf(iIntValue);
            LinkedHashMap linkedHashMap = (LinkedHashMap) map;
            Object linkedHashMap2 = linkedHashMap.get(numValueOf);
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                linkedHashMap.put(numValueOf, linkedHashMap2);
            }
            Map map2 = (Map) linkedHashMap2;
            if (!map2.isEmpty()) {
                LogConfig<?> logConfig2 = c14sg.LIZ;
                if (logConfig2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("开始监控 params 不为空，params: [");
                    sb2.append(CollectionsKt___CollectionsKt.joinToString$default(MapsKt___MapsKt.toList(map2), null, null, null, 0, null, null, 63, null));
                    sb2.append(']');
                    logConfig2.LIZ("FluentHolderMonitor", StringBuilderCache.release(sb2));
                }
            } else {
                map2.put("render_type", Integer.valueOf(i));
                if (num != null) {
                    map2.put("request_type", Integer.valueOf(num.intValue()));
                }
                map2.put("total_time", Long.valueOf(System.currentTimeMillis()));
            }
        }
    }

    public final void LIZJ(int i, Integer num) {
        int iIntValue;
        Long l;
        for (C14SG c14sg : ((LinkedHashMap) this.LJI).values()) {
            LogConfig<?> logConfig = c14sg.LIZ;
            if (logConfig != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Holder 监控，stop(");
                sb.append(i);
                sb.append(", requestType: ");
                sb.append(num);
                sb.append(')');
                logConfig.LIZ("FluentHolderMonitor", StringBuilderCache.release(sb));
            }
            if (num == null) {
                iIntValue = i;
            } else {
                iIntValue = (num.intValue() * 10) + i;
            }
            Map map = (Map) ((LinkedHashMap) c14sg.LIZIZ).get(Integer.valueOf(iIntValue));
            if (map != null && !map.isEmpty()) {
                Object obj = map.get("total_time");
                if ((obj instanceof Long) && (l = (Long) obj) != null) {
                    map.put("total_time", Long.valueOf(System.currentTimeMillis() - l.longValue()));
                } else {
                    LogConfig<?> logConfig2 = c14sg.LIZ;
                    if (logConfig2 != null) {
                        logConfig2.LIZ("FluentHolderMonitor", "Holder 监控异常，total_time 没有开始时间");
                    }
                }
                C14SG.LIZ("onCreateViewHolder_count", "onCreateViewHolder_avg", "onCreateViewHolder_max", (List) ((LinkedHashMap) c14sg.LIZJ).get(Integer.valueOf(iIntValue)), map);
                C14SG.LIZ("onBindViewHolder_count", "onBindViewHolder_avg", "onBindViewHolder_max", (List) ((LinkedHashMap) c14sg.LIZLLL).get(Integer.valueOf(iIntValue)), map);
                MapsKt__MapsKt.toMap(map);
                throw null;
            }
            LogConfig<?> logConfig3 = c14sg.LIZ;
            if (logConfig3 != null) {
                logConfig3.LIZ("FluentHolderMonitor", "结束监控异常，params 为空");
            }
            List list = (List) ((LinkedHashMap) c14sg.LIZJ).get(Integer.valueOf(iIntValue));
            if (list != null) {
                list.clear();
            }
            List list2 = (List) ((LinkedHashMap) c14sg.LIZLLL).get(Integer.valueOf(iIntValue));
            if (list2 != null) {
                list2.clear();
            }
        }
    }

    public C2180301AEn(C2180061ADp eventDispatcher, C1AE8 uiConfig, ListCache cache, LifecycleOwner lifecycleOwner, LogConfig logConfig) {
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = eventDispatcher;
        this.LIZIZ = uiConfig;
        this.LIZJ = logConfig;
        this.LIZLLL = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = new ASListenerS6S0101000_46(this, 1);
    }
}
