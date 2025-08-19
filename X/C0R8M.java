package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8M, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R8M {
    public AVMusicWaveBean LIZ;
    public MultiEditVideoStatusRecordData LIZIZ;
    public final C695040R7z LIZJ;
    public AbstractC695140R8j<?> LIZLLL;

    /* JADX WARN: Multi-variable type inference failed */
    public C0R8M() {
        this(null, 0 == true ? 1 : 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R8M)) {
            return false;
        }
        C0R8M c0r8m = (C0R8M) obj;
        return Intrinsics.areEqual(this.LIZ, c0r8m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r8m.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0r8m.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0r8m.LIZLLL);
    }

    public final int hashCode() {
        AVMusicWaveBean aVMusicWaveBean = this.LIZ;
        int iHashCode = (aVMusicWaveBean == null ? 0 : aVMusicWaveBean.hashCode()) * 31;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.LIZIZ;
        int iHashCode2 = (iHashCode + (multiEditVideoStatusRecordData == null ? 0 : multiEditVideoStatusRecordData.hashCode())) * 31;
        C695040R7z c695040R7z = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c695040R7z == null ? 0 : c695040R7z.hashCode())) * 31;
        AbstractC695140R8j<?> abstractC695140R8j = this.LIZLLL;
        return iHashCode3 + (abstractC695140R8j != null ? abstractC695140R8j.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactResult(bean=");
        sb.append(this.LIZ);
        sb.append(", recordData=");
        sb.append(this.LIZIZ);
        sb.append(", ev=");
        sb.append(this.LIZJ);
        sb.append(", pageAction=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R8M(AVMusicWaveBean aVMusicWaveBean, MultiEditVideoStatusRecordData multiEditVideoStatusRecordData, C695040R7z c695040R7z, AbstractC695140R8j<?> abstractC695140R8j) {
        this.LIZ = aVMusicWaveBean;
        this.LIZIZ = multiEditVideoStatusRecordData;
        this.LIZJ = c695040R7z;
        this.LIZLLL = abstractC695140R8j;
    }
}
