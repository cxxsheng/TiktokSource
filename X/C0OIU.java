package X;

import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0OIU, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OIU implements AbsBaseParams.Factory {
    public static final C0OIU LIZ = new C0OIU();

    @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams.Factory
    public final <T extends AbsBaseParams> T create(KClass<T> modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        Object objNewInstance = JvmClassMappingKt.getJavaClass((KClass) modelClass).newInstance();
        Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
        return (T) objNewInstance;
    }
}
