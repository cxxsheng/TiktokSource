package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237981Cbp {
    public String LIZ;

    @SerializedName("StreamTTSSpkID")
    public String LIZIZ;

    @SerializedName("speakerID")
    public String LIZJ;

    @SerializedName("isCustomVoice")
    public boolean LIZLLL;

    public final void LIZJ() {
        this.LIZLLL = true;
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public C2237981Cbp() {
        this("", "", "", false);
    }

    public final void LIZLLL(String str) {
        this.LIZJ = str;
    }

    public C2237981Cbp(String speakerName, String str, String str2, boolean z) {
        Intrinsics.checkNotNullParameter(speakerName, "speakerName");
        this.LIZ = speakerName;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
    }
}
