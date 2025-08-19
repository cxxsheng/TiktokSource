package com.bytedance.android.live.base.model;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ModelUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    @Deprecated(message = "Do not use unless necessary")
    public static final <T> T callCastToWithoutTypeChecking(FlexModel<?> flexModel, Class<T> type) {
        Intrinsics.checkNotNullParameter(flexModel, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        return (T) flexModel.castToOrNull(type);
    }

    @Deprecated(message = "该扩展方法极易误用，请确认实际需求后使用替代方案：若要在 FlexModel 和 ModelExtension 之间转换，请使用其castTo方法；其他情况请使用 Kotlin 的 as 关键字。")
    public static final Object LIZ(Class clazz, Object obj) {
        FlexModel flexModel;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (obj == null) {
            return null;
        }
        if (clazz.isInstance(obj)) {
            return obj;
        }
        if (!FlexModel.class.isAssignableFrom(clazz) && !InterfaceC21248217yn.class.isAssignableFrom(clazz)) {
            return null;
        }
        if (obj instanceof InterfaceC21248217yn) {
            Object flexInstance = ((InterfaceC21248217yn) obj).getFlexInstance();
            Intrinsics.checkNotNull(flexInstance, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<*>");
            flexModel = (FlexModel) flexInstance;
        } else {
            flexModel = (FlexModel) obj;
        }
        if (InterfaceC21248217yn.class.isAssignableFrom(clazz)) {
            if (!flexModel.getClass().isAssignableFrom(clazz)) {
                return null;
            }
            return callCastToWithoutTypeChecking(flexModel, clazz);
        }
        if (!Intrinsics.areEqual(flexModel.getClass(), clazz)) {
            return null;
        }
        return flexModel;
    }
}
