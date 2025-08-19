package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.optimize.preload.forecast.press.SearchPreloadForecastPressOpt;
import com.ss.android.ugc.aweme.search.preload.AbstractPreloadForecastContext;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gL2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165970gL2 {
    public static final ConcurrentHashMap<String, AbstractPreloadForecastContext> LIZ = new ConcurrentHashMap<>();
    public static final boolean LIZIZ = ((Boolean) SearchPreloadForecastPressOpt.LIZ.getValue()).booleanValue();

    public static void LIZ(String missedPredictId) {
        Object next;
        Intrinsics.checkNotNullParameter(missedPredictId, "missedPredictId");
        Collection<AbstractPreloadForecastContext> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((AbstractPreloadForecastContext) next).getPredictId(), missedPredictId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        AbstractPreloadForecastContext abstractPreloadForecastContext = (AbstractPreloadForecastContext) next;
        if (abstractPreloadForecastContext != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyPredictMiss, predictId: ");
            sb.append(missedPredictId);
            C1181130gjU.LIZJ("PreloadForecastManager", StringBuilderCache.release(sb));
            LIZ.remove(LIZIZ(abstractPreloadForecastContext.getScene(), abstractPreloadForecastContext.getKeyword(), abstractPreloadForecastContext.getSearchSource()));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("notifyPredictMiss, prefetchContext not found, predictId: ");
        sb2.append(missedPredictId);
        C1181130gjU.LIZJ("PreloadForecastManager", StringBuilderCache.release(sb2));
    }

    public static String LIZIZ(String scene, String keyword, String searchSource) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append('#');
        sb.append(keyword);
        sb.append('#');
        sb.append(searchSource);
        return StringBuilderCache.release(sb);
    }
}
