package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.changemusic.EditMusicStruct;
import com.ss.android.ugc.aweme.changemusic.EditOriginalAudioStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C721530SBw {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final EditMusicStruct LIZLLL;
    public final EditOriginalAudioStruct LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C721530SBw)) {
            return false;
        }
        C721530SBw c721530SBw = (C721530SBw) obj;
        return Intrinsics.areEqual(this.LIZ, c721530SBw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c721530SBw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c721530SBw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c721530SBw.LIZLLL) && Intrinsics.areEqual(this.LJ, c721530SBw.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        EditMusicStruct editMusicStruct = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (editMusicStruct == null ? 0 : editMusicStruct.hashCode())) * 31;
        EditOriginalAudioStruct editOriginalAudioStruct = this.LJ;
        return iHashCode4 + (editOriginalAudioStruct != null ? editOriginalAudioStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChangeBanMusicNextStepModel(awemeId=");
        sb.append(this.LIZ);
        sb.append(", videoId=");
        sb.append(this.LIZIZ);
        sb.append(", coverURL=");
        sb.append(this.LIZJ);
        sb.append(", musicStruct=");
        sb.append(this.LIZLLL);
        sb.append(", voiceStruct=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C721530SBw(String str, String str2, String str3, EditMusicStruct editMusicStruct, EditOriginalAudioStruct editOriginalAudioStruct) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = editMusicStruct;
        this.LJ = editOriginalAudioStruct;
    }
}
