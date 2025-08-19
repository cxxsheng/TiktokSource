package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0LxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563970LxQ {

    @SerializedName("accessibilityFrameworkEnable")
    public Boolean LIZ;

    @SerializedName("accessibilityBaseSolutionType")
    public Integer LIZIZ;

    @SerializedName("accessibilityBaseSolutionSupportList")
    public String[] LIZJ;

    @SerializedName("accessibilityDebugLog")
    public Boolean LIZLLL;

    @SerializedName("accessibilityEnableBuildTag")
    public Boolean LJ;

    @SerializedName("accessibilityEnableReleaseHttp")
    public Boolean LJFF;

    @SerializedName("accessibilityEnableMonitorAppWindows")
    public Boolean LJI;

    @SerializedName("accessibilityEnableAddGlobalLayoutListener")
    public Boolean LJII;

    public final Boolean LIZ() {
        return this.LJII;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final Boolean LIZJ() {
        return this.LJI;
    }

    public final Boolean LIZLLL() {
        return this.LJFF;
    }

    public final Boolean LJ() {
        return this.LIZ;
    }

    public C563970LxQ() {
        Boolean bool = Boolean.TRUE;
        this.LIZ = bool;
        this.LIZIZ = 1;
        this.LIZJ = new String[0];
        Boolean bool2 = Boolean.FALSE;
        this.LIZLLL = bool2;
        this.LJ = bool2;
        this.LJFF = bool2;
        this.LJI = bool;
        this.LJII = bool2;
    }
}
