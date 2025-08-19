package X;

import com.bytedance.jedi.model.traceable.ITracePoint;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Die, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350970Die {
    public static final <T> void onEvent(InterfaceC350920DiZ<T> interfaceC350920DiZ, ITracePoint<T> tracePoint) {
        Intrinsics.checkNotNullParameter(interfaceC350920DiZ, "<this>");
        Intrinsics.checkNotNullParameter(tracePoint, "tracePoint");
        C350980Dif.LIZ.getClass();
        if (C350980Dif.LIZIZ && interfaceC350920DiZ.LIZIZ() != null) {
            Iterator<T> it = C350980Dif.LIZJ.iterator();
            while (it.hasNext()) {
                ((InterfaceC350990Dig) it.next()).onEvent(tracePoint, interfaceC350920DiZ);
            }
        }
    }
}
