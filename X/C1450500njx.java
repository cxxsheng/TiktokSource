package X;

import com.google.gson.annotations.SerializedName;

/* renamed from: X.0njx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450500njx {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_report")
    public boolean LIZIZ;

    @SerializedName("enable_call_back")
    public boolean LIZJ;

    @SerializedName("audio_page_config")
    public C1450490njw LIZLLL = new C1450490njw();

    @SerializedName("video_page_config")
    public C1450490njw LJ = new C1450490njw();

    @SerializedName("other_page_config")
    public C1450490njw LJFF = new C1450490njw();

    public final C1450490njw LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final C1450490njw LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZIZ;
    }

    public final C1450490njw LJFF() {
        return this.LJ;
    }
}
