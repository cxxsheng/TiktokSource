package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GQE {

    @SerializedName("template_id")
    public final String LIZ;

    @SerializedName("template_name")
    public String LIZIZ;

    @SerializedName("template_str")
    public String LIZJ;

    @SerializedName("mv_source")
    public String LIZLLL;

    @SerializedName("task_id")
    public final String LJ;

    @SerializedName("aigc_request")
    public final C0GYJ LJFF;

    @SerializedName("aigc_request_resource")
    public final List<C425050Geq> LJI;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GQE) {
            return CheckNpe.checkEqual(((C0GQE) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateAigcRequestModel:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final C0GYJ LIZ() {
        return this.LJFF;
    }

    public final List<C425050Geq> LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LIZJ;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public final void LJIIIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LJIIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public C0GQE(String templateId, String templateName, String templateStr, String mvSource, String taskId, C0GYJ aigcRequest, List<C425050Geq> aigcRequestResource) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        Intrinsics.checkNotNullParameter(templateStr, "templateStr");
        Intrinsics.checkNotNullParameter(mvSource, "mvSource");
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(aigcRequest, "aigcRequest");
        Intrinsics.checkNotNullParameter(aigcRequestResource, "aigcRequestResource");
        this.LIZ = templateId;
        this.LIZIZ = templateName;
        this.LIZJ = templateStr;
        this.LIZLLL = mvSource;
        this.LJ = taskId;
        this.LJFF = aigcRequest;
        this.LJI = aigcRequestResource;
    }
}
