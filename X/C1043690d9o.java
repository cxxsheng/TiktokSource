package X;

import Y.AActionS413S0200000_24;
import Y.AConsumerS111S0100000_24;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.comment.model.Comment;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0d9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043690d9o {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.0d9r] */
    /* JADX WARN: Type inference failed for: r6v1, types: [T, X.0dZT, java.lang.Object] */
    public static final Observable LIZ(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "<this>");
        InterfaceC1043740d9t interfaceC1043740d9tLIZ = C1043700d9p.LIZ(comment);
        if (interfaceC1043740d9tLIZ != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LIZ = C1043710d9q.LIZ(interfaceC1043740d9tLIZ);
            objectRef.element = LIZ;
            if (LIZ == C1043730d9s.LIZ) {
                ?? c1059600dZT = new C1059600dZT();
                Class<?> cls = interfaceC1043740d9tLIZ.getClass();
                Map<Class<?>, Map<String, InterfaceC1043720d9r<?>>> map = C1043710d9q.LIZ;
                Map linkedHashMap = (Map) ((LinkedHashMap) map).get(cls);
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    map.put(cls, linkedHashMap);
                }
                linkedHashMap.put(((C1041480d6F) interfaceC1043740d9tLIZ).key(), c1059600dZT);
                objectRef.element = c1059600dZT;
            }
            Observable observableDoOnDispose = ((InterfaceC1043720d9r) objectRef.element).LIZ().doAfterNext(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(interfaceC1043740d9tLIZ, (InterfaceC1043740d9t<Object>) 106), 1)).doOnDispose(new AActionS413S0200000_24(objectRef, interfaceC1043740d9tLIZ, 0));
            Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
            return observableDoOnDispose;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Syncable not found for ");
        sb.append(comment.getClass().getSimpleName());
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
