package com.byted.mgl.merge.service.api.privacy.permission;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class PermitResult {
    public final boolean neverAsk;
    public final String permission;
    public final Type resultType;

    public enum Type {
        GRANTED,
        DENIED,
        NOT_FOUND
    }

    public PermitResult(String permission, Type resultType, boolean z) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        this.permission = permission;
        this.resultType = resultType;
        this.neverAsk = z;
    }
}
