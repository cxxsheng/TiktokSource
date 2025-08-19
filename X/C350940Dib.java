package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350940Dib {
    public static final Map<ITracePoint<?>, Map<?, InterfaceC350920DiZ<?>>> LIZ;

    static {
        Map<ITracePoint<?>, Map<?, InterfaceC350920DiZ<?>>> mapSynchronizedMap = Collections.synchronizedMap(new WeakHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(WeakHashMap())");
        LIZ = mapSynchronizedMap;
    }
}
