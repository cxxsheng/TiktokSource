package com.alibaba.gaiax.adapter;

import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXIExpression;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GXExtensionMultiVersionExpression implements GXRegisterCenterApi.GXIExtensionExpression {
    @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionExpression
    public boolean isTrue(String str, Object obj) {
        return GaiaXExpression.Companion.isCondition(obj);
    }

    @Override // com.alibaba.gaiax.api.GXRegisterCenterApi.GXIExtensionExpression
    public GXIExpression create(String str, Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return GaiaXExpression.Companion.create(value);
    }
}
