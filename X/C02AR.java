package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02AR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AR {

    @SerializedName("service")
    public final String LIZ;

    @SerializedName("group")
    public final String LIZIZ;

    @SerializedName("params")
    public final String LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02AR) {
            return CheckNpe.checkEqual(((C02AR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EvaluatorConfigV2:%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C02AR() {
        this("smart_content_evaluate", "", "target_aweme_list", "client_smart_content");
    }

    public C02AR(String serviceName, String groupName, String paramsName, String name) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(paramsName, "paramsName");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = serviceName;
        this.LIZIZ = groupName;
        this.LIZJ = paramsName;
        this.LIZLLL = name;
    }
}
