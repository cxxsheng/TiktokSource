package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0vAZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736080vAZ {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final C1736630vBS LIZIZ;
    public static final C1736620vBR LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1736080vAZ.class, "specialLastMsgExt", "getSpecialLastMsgExt(Lcom/bytedance/im/core/model/Message;)Z", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1736080vAZ.class, "specialSelfExt", "getSpecialSelfExt(Lcom/bytedance/im/core/model/Message;)Z", 1);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
        LIZIZ = new C1736630vBS();
        LIZJ = new C1736620vBR();
    }

    public static final boolean LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "<this>");
        C1736630vBS c1736630vBS = LIZIZ;
        KProperty<Object> property = LIZ[0];
        c1736630vBS.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return Boolean.valueOf(c1736630vBS.a).booleanValue();
    }
}
