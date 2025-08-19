package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.17zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21251017zF {
    public final Class<?> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public C21251017zF(Class<?> jvmClass) {
        Intrinsics.checkNotNullParameter(jvmClass, "jvmClass");
        this.LIZ = jvmClass;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new AObjectS521S0100000_43(this, 12));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 13));
    }

    public static Sequence LIZIZ(Class cls) {
        if (cls.getSuperclass() != null && !Intrinsics.areEqual(cls.getSuperclass(), Object.class)) {
            Sequence sequenceSequenceOf = SequencesKt__SequencesKt.sequenceOf(cls);
            Class superclass = cls.getSuperclass();
            Intrinsics.checkNotNullExpressionValue(superclass, "getSuperclass(...)");
            return SequencesKt___SequencesKt.plus(sequenceSequenceOf, LIZIZ(superclass));
        }
        return SequencesKt__SequencesKt.sequenceOf(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, java.lang.Object] */
    public final <V> C21250817zD<V> LIZ(String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        C21251117zG c21251117zG = (C21251117zG) this.LIZIZ.getValue();
        c21251117zG.getClass();
        Object second = ((ConcurrentHashMap) c21251117zG.LIZIZ).get(fieldName);
        Object obj = C21251117zG.LIZLLL;
        if (second != obj) {
            if (second == null && !c21251117zG.LIZJ) {
                synchronized (c21251117zG) {
                    second = ((ConcurrentHashMap) c21251117zG.LIZIZ).get(fieldName);
                    if (second == null && !c21251117zG.LIZJ) {
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ?? Invoke = c21251117zG.LIZ.invoke();
                        objectRef.element = Invoke;
                        if (Invoke != 0) {
                            while (true) {
                                T t2 = objectRef.element;
                                if (t2 == 0) {
                                    break;
                                }
                                ((ConcurrentHashMap) c21251117zG.LIZIZ).put(((Pair) t2).getFirst(), ((Pair) objectRef.element).getSecond());
                                if (Intrinsics.areEqual(((Pair) objectRef.element).getFirst(), fieldName)) {
                                    second = ((Pair) objectRef.element).getSecond();
                                    break;
                                }
                                objectRef.element = c21251117zG.LIZ.invoke();
                            }
                        } else {
                            c21251117zG.LIZJ = true;
                        }
                        ((ConcurrentHashMap) c21251117zG.LIZIZ).put(fieldName, C21251117zG.LIZLLL);
                        second = null;
                    } else if (second == obj) {
                        second = null;
                    }
                }
            }
        } else {
            second = null;
        }
        C21250817zD<V> c21250817zD = (C21250817zD) second;
        if (c21250817zD != null) {
            return c21250817zD;
        }
        Class<? super Object> superclass = this.LIZ.getSuperclass();
        if (superclass == null) {
            return null;
        }
        ReflectiveFlexDataNode.Companion.getClass();
        C21251017zF c21251017zFLIZ = C21250917zE.LIZ(superclass);
        if (c21251017zFLIZ == null) {
            return null;
        }
        return c21251017zFLIZ.LIZ(fieldName);
    }
}
