package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Gq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C348101Gq {

    @SerializedName(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)
    public final String LIZ;

    @SerializedName("back_to")
    public final String LIZIZ;

    @SerializedName("refactor_enable")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C348101Gq) {
            return CheckNpe.checkEqual(((C348101Gq) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BackSettingsList$DeepLinkRefactorModel:%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public C348101Gq(String className, String backTo, boolean z) {
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(backTo, "backTo");
        this.LIZ = className;
        this.LIZIZ = backTo;
        this.LIZJ = z;
    }
}
