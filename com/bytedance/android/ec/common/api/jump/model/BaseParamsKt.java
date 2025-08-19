package com.bytedance.android.ec.common.api.jump.model;

/* loaded from: classes7.dex */
public final class BaseParamsKt {
    public static final AbsBaseParams orEmpty(AbsBaseParams absBaseParams) {
        if (absBaseParams == null) {
            return BaseParams.INSTANCE;
        }
        return absBaseParams;
    }
}
