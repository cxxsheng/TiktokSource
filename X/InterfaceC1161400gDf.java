package X;

import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.PrefetchRequest;
import java.util.Collection;
import java.util.List;
import java.util.SortedMap;

/* renamed from: X.0gDf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public interface InterfaceC1161400gDf {
    PrefetchProcess LIZIZ(PrefetchRequest prefetchRequest);

    PrefetchProcess LIZJ(PrefetchRequest prefetchRequest);

    List<PrefetchProcess> getCacheByScheme(String str);

    void prefetch(String str);

    void prefetchWithOccasion(String str, SortedMap<String, String> sortedMap);

    void prefetchWithOccasionAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection);

    void prefetchWithScheme(String str, SortedMap<String, String> sortedMap);

    void prefetchWithSchemeAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection);

    void prefetchWithVariables(String str, SortedMap<String, ? extends Object> sortedMap);

    void prefetchWithVariablesAndConfig(String str, SortedMap<String, ? extends Object> sortedMap, Collection<C02N3> collection);
}
