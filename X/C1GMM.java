package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMM, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMM {

    @SerializedName("cancel_title")
    public final String LIZ;

    @SerializedName("confirm_title")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1GMM) {
            return CheckNpe.checkEqual(((C1GMM) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AITemplateLeftBackWindowText$WindowText:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1GMM() {
        this("取消并返回", "完成后通知我");
    }

    public C1GMM(String cancelTitle, String confirmTitle) {
        Intrinsics.checkNotNullParameter(cancelTitle, "cancelTitle");
        Intrinsics.checkNotNullParameter(confirmTitle, "confirmTitle");
        this.LIZ = cancelTitle;
        this.LIZIZ = confirmTitle;
    }
}
