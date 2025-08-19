package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TO9, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TO9 {

    @SerializedName("uploadId")
    public final String LIZ;

    @SerializedName("trackType")
    public int LIZIZ;

    @SerializedName("trackIndex")
    public int LIZJ;

    @SerializedName("effectPath")
    public String LIZLLL;

    @SerializedName("effectTag")
    public String LJ;

    @SerializedName("seqIn")
    public int LJFF;

    @SerializedName("seqOut")
    public int LJI;

    @SerializedName("challenge")
    public AVChallenge LJII;

    @SerializedName("is_voice_conversion")
    public int LJIIIIZZ;

    @SerializedName("voice_conversion_audio_path")
    public String LJIIIZ;

    @SerializedName("select_from_voice_tab")
    public String LJIIJ;

    public final String toString() {
        return "DraftVEAudioEffectParam(uploadId=" + this.LIZ + ", trackType=" + this.LIZIZ + ", trackIndex=" + this.LIZJ + ", effectPath=" + this.LIZLLL + ", effectTag=" + this.LJ + ", seqIn=" + this.LJFF + ", seqOut=" + this.LJI + ", challenge=" + this.LJII + ", isVoiceConversion=" + this.LJIIIIZZ + ", voiceConversionAudioPath=" + this.LJIIIZ + ", selectVoiceTab=" + this.LJIIJ + ')';
    }

    public final AVChallenge LJIIJJI() {
        return this.LJII;
    }

    public final String LJIIL() {
        return this.LIZLLL;
    }

    public final String LJIILIIL() {
        return this.LJ;
    }

    public final String LJIILJJIL() {
        return this.LJIIJ;
    }

    public final int LJIILL() {
        return this.LJFF;
    }

    public final int LJIILLIIL() {
        return this.LJI;
    }

    public final int LJIIZILJ() {
        return this.LIZJ;
    }

    public final int LJIJ() {
        return this.LIZIZ;
    }

    public final String LJIJI() {
        return this.LIZ;
    }

    public final String LJIJJ() {
        return this.LJIIIZ;
    }

    public final int LJIJJLI() {
        return this.LJIIIIZZ;
    }

    public C0TO9() {
        this("", 0, 0, "", "", 0, 0, null, 0, "", "");
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.LIZIZ * 31;
        String str = this.LIZ;
        int iHashCode3 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (((i + iHashCode) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        String str3 = this.LJ;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        }
        return ((((((i3 + iHashCode3) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJIIIZ.hashCode();
    }

    public final void LJIL(String str) {
        this.LIZLLL = str;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        AVChallenge aVChallenge;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0TO9.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.draft.model.DraftVEAudioEffectParam");
        C0TO9 c0to9 = (C0TO9) obj;
        if (this.LIZIZ == c0to9.LIZIZ && Intrinsics.areEqual(this.LIZ, c0to9.LIZ) && this.LIZJ == c0to9.LIZJ && StringsKt__StringsJVMKt.equals$default(this.LIZLLL, c0to9.LIZLLL, false, 2, null) && StringsKt__StringsJVMKt.equals$default(this.LJ, c0to9.LJ, false, 2, null) && this.LJFF == c0to9.LJFF && this.LJI == c0to9.LJI) {
            AVChallenge aVChallenge2 = this.LJII;
            if (((aVChallenge2 != null && (aVChallenge = c0to9.LJII) != null && Intrinsics.areEqual(aVChallenge2, aVChallenge)) || (this.LJII == null && c0to9.LJII == null)) && this.LJIIIIZZ == c0to9.LJIIIIZZ && Intrinsics.areEqual(this.LJIIIZ, c0to9.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0to9.LJIIJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C0TO9(String str, int i, int i2, String str2, String str3, int i3, int i4, AVChallenge aVChallenge, int i5, String voiceConversionAudioPath, String selectVoiceTab) {
        Intrinsics.checkNotNullParameter(voiceConversionAudioPath, "voiceConversionAudioPath");
        Intrinsics.checkNotNullParameter(selectVoiceTab, "selectVoiceTab");
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = i3;
        this.LJI = i4;
        this.LJII = aVChallenge;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = voiceConversionAudioPath;
        this.LJIIJ = selectVoiceTab;
    }
}
