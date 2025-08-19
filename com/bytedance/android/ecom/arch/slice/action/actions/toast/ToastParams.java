package com.bytedance.android.ecom.arch.slice.action.actions.toast;

import X.C0CQB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes53.dex */
public final class ToastParams {
    public static final C0CQB LIZJ = new Object() { // from class: X.0CQB
    };

    @SerializedName("msg")
    public final String LIZ;

    @SerializedName("is_long")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ToastParams) {
            return CheckNpe.checkEqual(((ToastParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ToastParams:%s,%s", LIZ());
    }

    public final String getMsg() {
        return this.LIZ;
    }

    public final boolean isLong() {
        return this.LIZIZ;
    }

    public ToastParams() {
        this(null, false);
    }

    public ToastParams(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
