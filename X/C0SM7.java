package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SM7, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SM7 {
    public final DiffType LIZ;
    public final String LIZIZ;
    public final NLETrackType LIZJ;
    public final NLETrack LIZLLL;
    public final NLETrack LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SM7)) {
            return false;
        }
        C0SM7 c0sm7 = (C0SM7) obj;
        return this.LIZ == c0sm7.LIZ && Intrinsics.areEqual(this.LIZIZ, c0sm7.LIZIZ) && this.LIZJ == c0sm7.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0sm7.LIZLLL) && Intrinsics.areEqual(this.LJ, c0sm7.LJ) && Intrinsics.areEqual(this.LJFF, c0sm7.LJFF) && Intrinsics.areEqual(this.LJI, c0sm7.LJI) && Intrinsics.areEqual(this.LJII, c0sm7.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NLETrackDiffModel(changeType=");
        sb.append(this.LIZ);
        sb.append(", trackId=");
        sb.append(this.LIZIZ);
        sb.append(", trackType=");
        sb.append(this.LIZJ);
        sb.append(", newNode=");
        sb.append(this.LIZLLL);
        sb.append(", originNode=");
        sb.append(this.LJ);
        sb.append(", stickerType=");
        sb.append(this.LJFF);
        sb.append(", audioType=");
        sb.append(this.LJI);
        sb.append(", effectType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0SM7(DiffType changeType, String trackId, NLETrackType trackType, NLETrack newNode, NLETrack originNode, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        Intrinsics.checkNotNullParameter(newNode, "newNode");
        Intrinsics.checkNotNullParameter(originNode, "originNode");
        this.LIZ = changeType;
        this.LIZIZ = trackId;
        this.LIZJ = trackType;
        this.LIZLLL = newNode;
        this.LJ = originNode;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = str3;
    }
}
