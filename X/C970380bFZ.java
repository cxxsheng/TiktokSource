package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970380bFZ {

    @SerializedName("enter_log")
    public final String LIZ;

    @SerializedName("exit_log")
    public final String LIZIZ;

    @SerializedName("target_param_key")
    public final String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C970380bFZ) {
            return CheckNpe.checkEqual(((C970380bFZ) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterIdConfig:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C970380bFZ() {
        this("", "", "");
    }

    public C970380bFZ(String enterLog, String exitLog, String targetParamKey) {
        Intrinsics.checkNotNullParameter(enterLog, "enterLog");
        Intrinsics.checkNotNullParameter(exitLog, "exitLog");
        Intrinsics.checkNotNullParameter(targetParamKey, "targetParamKey");
        this.LIZ = enterLog;
        this.LIZIZ = exitLog;
        this.LIZJ = targetParamKey;
    }
}
