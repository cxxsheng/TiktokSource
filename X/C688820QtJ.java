package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688820QtJ {
    public final boolean LIZ;
    public final RecordPresetResource LIZIZ;
    public final C688800QtH LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C688820QtJ)) {
            return false;
        }
        C688820QtJ c688820QtJ = (C688820QtJ) obj;
        return this.LIZ == c688820QtJ.LIZ && Intrinsics.areEqual(this.LIZIZ, c688820QtJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c688820QtJ.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        RecordPresetResource recordPresetResource = this.LIZIZ;
        int iHashCode = (i + (recordPresetResource == null ? 0 : recordPresetResource.hashCode())) * 31;
        C688800QtH c688800QtH = this.LIZJ;
        return iHashCode + (c688800QtH != null ? c688800QtH.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchInfo(firstInit=");
        sb.append(this.LIZ);
        sb.append(", switchToRecordRootPresetResource=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C688820QtJ(boolean z, RecordPresetResource recordPresetResource, C688800QtH c688800QtH) {
        this.LIZ = z;
        this.LIZIZ = recordPresetResource;
        this.LIZJ = c688800QtH;
    }
}
