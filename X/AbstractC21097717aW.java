package X;

import Y.AObjectS134S0000000_43;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapWithDefaultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17aW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21097717aW {
    public final Map<String, AbstractC21098317ac<?>> LIZ = MapsKt__MapWithDefaultKt.withDefaultMutable(new LinkedHashMap(), new AObjectS134S0000000_43(119));
    public final BehaviorSubject<AbstractC21098417ad<AbstractC21097717aW>> LIZIZ;

    public AbstractC21097717aW() {
        BehaviorSubject<AbstractC21098417ad<AbstractC21097717aW>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.LIZIZ = behaviorSubjectCreate;
    }

    public final boolean LIZ() {
        Boolean boolValueOf;
        Map<String, AbstractC21098317ac<?>> map = this.LIZ;
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<String, AbstractC21098317ac<?>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC21098317ac<?> value = it.next().getValue();
            Intrinsics.checkNotNullParameter(value, "<this>");
            if (value instanceof C21098217ab) {
                boolValueOf = Boolean.valueOf(((C21098217ab) value).LIZIZ);
            } else {
                boolValueOf = null;
            }
            if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                return false;
            }
        }
        return true;
    }

    public final boolean LIZIZ() {
        Map<String, AbstractC21098317ac<?>> map = this.LIZ;
        if (map.isEmpty()) {
            return true;
        }
        Iterator<Map.Entry<String, AbstractC21098317ac<?>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            AbstractC21098317ac<?> value = it.next().getValue();
            Intrinsics.checkNotNullParameter(value, "<this>");
            if (!(value instanceof C21098217ab) && !(value instanceof C21098517ae)) {
                return false;
            }
        }
        return true;
    }

    public final String LIZJ() {
        String simpleName;
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, AbstractC21098317ac<?>> entry : this.LIZ.entrySet()) {
            String key = entry.getKey();
            AbstractC21098317ac<?> value = entry.getValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(key);
            sb2.append('#');
            sb.append(StringBuilderCache.release(sb2));
            if (value instanceof C21098517ae) {
                simpleName = String.valueOf(value);
            } else {
                simpleName = Reflection.getOrCreateKotlinClass(value.getClass()).getSimpleName();
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(simpleName);
            sb3.append(',');
            sb.append(StringBuilderCache.release(sb3));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
