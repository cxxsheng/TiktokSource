package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RQZ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RQZ {

    @SerializedName("name")
    public String LIZIZ;

    @SerializedName("value")
    public String LIZJ;

    @SerializedName("id")
    public String LIZ = "0";

    @SerializedName("resource")
    public ToolsUrlModel LIZLLL = new ToolsUrlModel();

    @SerializedName("saveDir")
    public String LJ = "";

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final ToolsUrlModel LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJIIIZ(String str) {
        this.LIZJ = str;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }

    public final void LJII(ToolsUrlModel toolsUrlModel) {
        Intrinsics.checkNotNullParameter(toolsUrlModel, "<set-?>");
        this.LIZLLL = toolsUrlModel;
    }

    public final void LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }
}
