package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.ModelExtensionBase;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.17yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21247217yd {
    public static final /* synthetic */ int LIZ = 0;

    public static final AObjectS332S0100000_43 LIZIZ(KClass kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return new AObjectS332S0100000_43(kClass, 34);
    }

    public static final <T> InterfaceC21248117ym<T> LIZJ(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        InterfaceC21248117ym<T> interfaceC21248117ymLIZ = C21247417yf.LIZ.LIZ(cls);
        if (interfaceC21248117ymLIZ != null) {
            return interfaceC21248117ymLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("required meta not found for ");
        sb.append(cls);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> FlexDataNode LIZ(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        if (t2 instanceof InterfaceC2508409lX) {
            return ((InterfaceC2508409lX) t2).getDataNode();
        }
        if (t2 instanceof FlexModel.Delegated) {
            return ((FlexModel.Delegated) t2).getDelegate().getDataNode();
        }
        if (t2 instanceof SerializableObjectBase) {
            return ((SerializableObjectBase) t2).getDataNode();
        }
        if (t2 instanceof ModelExtensionBase) {
            return ((ModelExtensionBase) t2).getDataNode();
        }
        if (t2 instanceof FlexDataNode) {
            return (FlexDataNode) t2;
        }
        if (C21247417yf.LIZ.LIZ(t2.getClass()) != null) {
            return new ReflectiveFlexDataNode(t2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to require FlexDataNode: ");
        sb.append(t2);
        sb.append(", type: ");
        sb.append(t2.getClass());
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }
}
