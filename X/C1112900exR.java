package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1112900exR {

    @SerializedName("session")
    public String LIZIZ;

    @SerializedName("install_channel")
    public String LIZLLL;

    @SerializedName("scene_extra")
    public C1112910exS LJFF;

    @SerializedName("last_click_red_dot_time")
    public String LJI;

    @SerializedName("has_new_mall")
    public Boolean LJII;

    @SerializedName("widget_config_key")
    public String LIZ = "";

    @SerializedName("install_time")
    public Long LIZJ = 0L;

    @SerializedName("last_click_time")
    public String LJ = "0";

    public final void LIZ(Boolean bool) {
        this.LJII = bool;
    }

    public final void LIZIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZJ(Long l) {
        this.LIZJ = l;
    }

    public final void LIZLLL(String str) {
        this.LJI = str;
    }

    public final void LJFF(C1112910exS c1112910exS) {
        this.LJFF = c1112910exS;
    }

    public final void LJI(String str) {
        this.LIZIZ = str;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }

    public final void LJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJ = str;
    }
}
