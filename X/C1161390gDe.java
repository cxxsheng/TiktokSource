package X;

import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.IPrefetchMethodStub;
import com.bytedance.ies.tools.prefetch.IPrefetchProcessor;
import com.bytedance.ies.tools.prefetch.IPrefetchResultListener;
import com.bytedance.ies.tools.prefetch.PrefetchProcess;
import com.bytedance.ies.tools.prefetch.PrefetchRequest;
import com.bytedance.ies.tools.prefetch.ProcessListener;
import com.bytedance.ies.tools.prefetch.ies.IESPrefetchProcessor;
import java.util.Collection;
import java.util.List;
import java.util.SortedMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161390gDe implements IPrefetchProcessor {
    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void prefetch(String str) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.prefetch(str);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void updateConfig(IConfigProvider iConfigProvider) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.updateConfig(iConfigProvider);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final IPrefetchMethodStub createMethodStub(IPrefetchResultListener iPrefetchResultListener) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor == null) {
            Intrinsics.throwNpe();
        }
        return iESPrefetchProcessor.createMethodStub(iPrefetchResultListener);
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final List<PrefetchProcess> getCacheByScheme(String str) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            return iESPrefetchProcessor.getCacheByScheme(str);
        }
        return null;
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void prefetchWithOccasion(String str, SortedMap<String, String> sortedMap) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.prefetchWithOccasion(str, sortedMap);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void prefetchWithScheme(String str, SortedMap<String, String> sortedMap) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.prefetchWithScheme(str, sortedMap);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void prefetchWithVariables(String str, SortedMap<String, ? extends Object> sortedMap) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.prefetchWithVariables(str, sortedMap);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final PrefetchProcess get(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        PrefetchProcess prefetchProcess;
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            prefetchProcess = iESPrefetchProcessor.get(prefetchRequest, processListener);
            if (prefetchProcess == null) {
            }
            return prefetchProcess;
        }
        prefetchProcess = null;
        Intrinsics.throwNpe();
        return prefetchProcess;
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final PrefetchProcess getIgnoreCache(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        PrefetchProcess ignoreCache;
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            ignoreCache = iESPrefetchProcessor.getIgnoreCache(prefetchRequest, processListener);
            if (ignoreCache == null) {
            }
            return ignoreCache;
        }
        ignoreCache = null;
        Intrinsics.throwNpe();
        return ignoreCache;
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void prefetchWithOccasionAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.prefetchWithOccasionAndConfig(str, sortedMap, collection);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void prefetchWithSchemeAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.prefetchWithSchemeAndConfig(str, sortedMap, collection);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public final void prefetchWithVariablesAndConfig(String str, SortedMap<String, ? extends Object> sortedMap, Collection<C02N3> collection) {
        IESPrefetchProcessor iESPrefetchProcessor = IESPrefetchProcessor.LIZ;
        if (iESPrefetchProcessor != null) {
            iESPrefetchProcessor.prefetchWithVariablesAndConfig(str, sortedMap, collection);
        }
    }
}
