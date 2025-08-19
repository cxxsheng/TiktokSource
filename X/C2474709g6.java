package X;

import com.bytedance.android.ec.core.message.ECProtobufService;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2474709g6 {
    public final ConcurrentHashMap<Class<?>, IProtoDecoder<?>> LIZ() {
        if (!ECProtobufService.LIZJ) {
            synchronized (this) {
                if (!ECProtobufService.LIZJ) {
                    Iterator it = ((ArrayList) ECProtobufService.LIZIZ).iterator();
                    while (it.hasNext()) {
                        ECProtobufService.LIZLLL.putAll((Map) ((Function0) it.next()).invoke());
                    }
                    if (Intrinsics.areEqual("modelx", "modelx")) {
                        C260180A1l.LJ.LIZIZ();
                    }
                    C2421809Uf.LJ.LIZIZ();
                    ECProtobufService.LIZJ = true;
                }
            }
        }
        return ECProtobufService.LIZLLL;
    }
}
