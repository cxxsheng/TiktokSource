package com.byted.mgl.merge.service.api.permission;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MglServerPermissionAuthModel {

    @SerializedName("auth_status")
    public final int authStatus;

    @SerializedName("scope_abbreviation")
    public final String scope;

    private Object[] getObjects() {
        return new Object[]{this.scope, Integer.valueOf(this.authStatus)};
    }

    public final MglServerPermissionAuthModel copy(String scope, int i) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new MglServerPermissionAuthModel(scope, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MglServerPermissionAuthModel) {
            return CheckNpe.checkEqual(((MglServerPermissionAuthModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MglServerPermissionAuthModel:%s,%s", getObjects());
    }

    public final int getAuthStatus() {
        return this.authStatus;
    }

    public final String getScope() {
        return this.scope;
    }

    public MglServerPermissionAuthModel(String scope, int i) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.scope = scope;
        this.authStatus = i;
    }
}
