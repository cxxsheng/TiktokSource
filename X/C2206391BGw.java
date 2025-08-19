package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206391BGw {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("expired_time")
    public final long LIZIZ;

    @SerializedName("c2_preload_type")
    public final String LIZJ;

    @SerializedName("only_update_user_cache")
    public final boolean LIZLLL;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public C2206391BGw() {
        this(false, 604800000L, C2PreloadType.COLD_LAUNCH_IDLE.getType(), false);
    }

    public C2206391BGw(boolean z, long j, String c2PreloadType, boolean z2) {
        Intrinsics.checkNotNullParameter(c2PreloadType, "c2PreloadType");
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = c2PreloadType;
        this.LIZLLL = z2;
    }
}
