package com.bytedance.android.ec.common.api.jump.model;

import X.C0OP6;
import com.bytedance.android.ec.common.api.jump.model.AbsBaseParams;
import com.bytedance.android.ec.model.response.StandardEventTrack;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes7.dex */
public final class PromotionParams extends AbsBaseParams {
    public final C0OP6 a;

    @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams
    public final Map<String, String> chainParams() {
        StandardEventTrack standardEventTrack = this.a.getStandardEventTrack();
        if (standardEventTrack != null) {
            return standardEventTrack.getChainParamsMap();
        }
        return null;
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PromotionParams:%s", this.a);
    }

    public static final class Factory implements AbsBaseParams.Factory {
        public final C0OP6 LIZ;

        public Factory(C0OP6 promotion) {
            Intrinsics.checkNotNullParameter(promotion, "promotion");
            this.LIZ = promotion;
        }

        @Override // com.bytedance.android.ec.common.api.jump.model.AbsBaseParams.Factory
        public final <T extends AbsBaseParams> T create(KClass<T> modelClass) throws IllegalAccessException, InstantiationException {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            if (Intrinsics.areEqual(modelClass, Reflection.getOrCreateKotlinClass(PromotionParams.class))) {
                return new PromotionParams(this.LIZ);
            }
            Object objNewInstance = JvmClassMappingKt.getJavaClass((KClass) modelClass).newInstance();
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            return (T) objNewInstance;
        }
    }

    public PromotionParams(C0OP6 promotion) {
        Intrinsics.checkNotNullParameter(promotion, "promotion");
        this.a = promotion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionParams)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((PromotionParams) obj).a}, new Object[]{this.a});
    }
}
