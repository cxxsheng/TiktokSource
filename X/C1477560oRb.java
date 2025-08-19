package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0oRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477560oRb {
    public static final C1477560oRb LJFF = new C1477560oRb();

    @SerializedName("enable_eglcontext")
    public boolean LIZIZ;

    @SerializedName("enable_halve_video_frame")
    public boolean LIZLLL;

    @SerializedName("extra_to_server")
    public Map<String, String> LIZ = MapsKt__MapsKt.emptyMap();

    @SerializedName("video_frame_format")
    public int LIZJ = 1;

    @SerializedName("video_simulcast")
    public String LJ = "";

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJ;
    }
}
