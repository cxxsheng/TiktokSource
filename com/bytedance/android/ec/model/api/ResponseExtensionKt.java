package com.bytedance.android.ec.model.api;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ResponseExtensionKt {
    public static final boolean isResponseSuccess(CommerceBaseResponse commerceBaseResponse) {
        Intrinsics.checkNotNullParameter(commerceBaseResponse, "<this>");
        if (commerceBaseResponse.getStatusCode() == 0) {
            return true;
        }
        return false;
    }
}
