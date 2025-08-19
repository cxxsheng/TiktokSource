package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Optional;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R8W, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R8W {
    public final Optional<AVMusicWaveBean> LIZ;
    public final Optional<MultiEditVideoStatusRecordData> LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R8W)) {
            return false;
        }
        C0R8W c0r8w = (C0R8W) obj;
        return Intrinsics.areEqual(this.LIZ, c0r8w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r8w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0r8w.LIZJ);
    }

    public final int hashCode() {
        Optional<AVMusicWaveBean> optional = this.LIZ;
        int iHashCode = (optional == null ? 0 : optional.hashCode()) * 31;
        Optional<MultiEditVideoStatusRecordData> optional2 = this.LIZIZ;
        return ((iHashCode + (optional2 != null ? optional2.hashCode() : 0)) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoNextData(avMusicWaveBean=");
        sb.append(this.LIZ);
        sb.append(", multiEditVideoStatusRecordData=");
        sb.append(this.LIZIZ);
        sb.append(", concatFinishedEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R8W(Optional<AVMusicWaveBean> optional, Optional<MultiEditVideoStatusRecordData> optional2, Object concatFinishedEvent) {
        Intrinsics.checkNotNullParameter(concatFinishedEvent, "concatFinishedEvent");
        this.LIZ = optional;
        this.LIZIZ = optional2;
        this.LIZJ = concatFinishedEvent;
    }
}
