package X;

import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.model.response.ExtendInfoContent;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.0OMM, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OMM implements AbsBaseParams.Factory {
    public final FromType LIZ;
    public final Function0<ExtendInfoContent> LIZIZ;
    public final Function0<Boolean> LIZJ;

    @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams.Factory
    public final <T extends AbsBaseParams> T create(KClass<T> modelClass) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (Intrinsics.areEqual(modelClass, Reflection.getOrCreateKotlinClass(C0OML.class))) {
            return new C0OML(this.LIZ, this.LIZIZ, this.LIZJ);
        }
        Object objNewInstance = JvmClassMappingKt.getJavaClass((KClass) modelClass).newInstance();
        Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
        return (T) objNewInstance;
    }

    public C0OMM(FromType fromType, Function0<ExtendInfoContent> function0, Function0<Boolean> isShowBottomBtnAnimation) {
        Intrinsics.checkNotNullParameter(fromType, "fromType");
        Intrinsics.checkNotNullParameter(isShowBottomBtnAnimation, "isShowBottomBtnAnimation");
        this.LIZ = fromType;
        this.LIZIZ = function0;
        this.LIZJ = isShowBottomBtnAnimation;
    }
}
