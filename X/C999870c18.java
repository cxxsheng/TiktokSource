package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999870c18 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final C999850c16 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try send event ");
        sb.append(event);
        StringBuilderCache.release(sb);
        Task.delay(event.LIZJ).continueWith(new Continuation() { // from class: X.0c17
            @Override // bolts.Continuation
            public final Object then(Task task) {
                Map<String, Map<String, List<C0WXG>>> map = C999560c0d.LIZJ;
                C999850c16 c999850c16 = event;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    if (c999850c16.LIZIZ.contains(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                C999850c16 c999850c162 = event;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("event [");
                    sb2.append(c999850c162.LIZ.getName());
                    sb2.append("] find target scene ");
                    sb2.append((String) entry2.getKey());
                    StringBuilderCache.release(sb2);
                    List<C0WXG> list = (List) ((Map) entry2.getValue()).get(c999850c162.LIZ.getName());
                    if (list != null) {
                        for (C0WXG c0wxg : list) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("event [");
                            sb3.append(c999850c162.LIZ.getName());
                            sb3.append("] find target action and call ");
                            sb3.append(c0wxg);
                            StringBuilderCache.release(sb3);
                            c0wxg.LIZIZ();
                            if (c0wxg instanceof AbstractC993470bqo) {
                                ((AbstractC993470bqo) c0wxg).LIZJ(c999850c162.LIZ.getName(), c999850c162.LIZ.getParams());
                            } else {
                                c0wxg.LIZIZ();
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, Task.BACKGROUND_EXECUTOR);
    }
}
