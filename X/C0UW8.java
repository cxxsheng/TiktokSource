package X;

import com.ss.android.ugc.aweme.homepage.tab.monitor.HomeMonitorExp;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0UW8, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UW8 {
    public static final Map<Integer, List<Integer>> LIZ;
    public static final Map<Integer, List<Integer>> LIZIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(11, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 1, 0}));
        linkedHashMap.put(15, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{14, 30}));
        linkedHashMap.put(30, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{11, 14, 16}));
        linkedHashMap.put(17, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{11, 14, 16, 30, 32}));
        linkedHashMap.put(31, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{24, 30}));
        linkedHashMap.put(32, CollectionsKt__CollectionsJVMKt.listOf(33));
        linkedHashMap.put(33, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{24, 31}));
        linkedHashMap.put(34, CollectionsKt__CollectionsJVMKt.listOf(32));
        linkedHashMap.put(36, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{24, 32, 35, 34}));
        linkedHashMap.put(40, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 35}));
        linkedHashMap.put(60, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 38, 39, 40, 59}));
        Lazy lazy = HomeMonitorExp.LIZIZ;
        if (((C0UW9) lazy.getValue()).LIZJ()) {
            linkedHashMap.put(39, CollectionsKt__CollectionsJVMKt.listOf(36));
        }
        LIZ = linkedHashMap;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put(3, CollectionsKt__CollectionsJVMKt.listOf(0));
        linkedHashMap2.put(15, CollectionsKt__CollectionsJVMKt.listOf(3));
        linkedHashMap2.put(30, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 51}));
        linkedHashMap2.put(17, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 16, 30, 32}));
        linkedHashMap2.put(31, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{24, 51}));
        linkedHashMap2.put(32, CollectionsKt__CollectionsJVMKt.listOf(33));
        linkedHashMap2.put(33, CollectionsKt__CollectionsJVMKt.listOf(31));
        linkedHashMap2.put(34, CollectionsKt__CollectionsJVMKt.listOf(32));
        linkedHashMap2.put(37, CollectionsKt__CollectionsJVMKt.listOf(51));
        linkedHashMap2.put(36, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 35, 34, 51}));
        linkedHashMap2.put(40, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 35}));
        linkedHashMap2.put(60, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{32, 38, 39, 40, 59, 51}));
        if (((C0UW9) lazy.getValue()).LIZJ()) {
            linkedHashMap2.put(39, CollectionsKt__CollectionsJVMKt.listOf(36));
        }
        LIZIZ = linkedHashMap2;
    }
}
