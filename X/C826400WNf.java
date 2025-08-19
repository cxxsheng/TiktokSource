package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0WNf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826400WNf {

    @SerializedName("feed_photos_presenter_opt")
    public final boolean LIZ;

    @SerializedName("enable_photos_state")
    public final boolean LIZIZ;

    @SerializedName("state_config")
    public final C826390WNe LIZJ;

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final C826390WNe LIZIZ() {
        return this.LIZJ;
    }

    public C826400WNf() {
        this(false, false, null);
    }

    public C826400WNf(boolean z, boolean z2, C826390WNe c826390WNe) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c826390WNe;
    }
}
