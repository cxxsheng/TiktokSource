package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draw.model.DrawTrackModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21537719Am implements C19OP {
    public final int LIZ;
    public final int LIZIZ;
    public final DrawTrackModel LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21537719Am)) {
            return false;
        }
        C21537719Am c21537719Am = (C21537719Am) obj;
        return this.LIZ == c21537719Am.LIZ && this.LIZIZ == c21537719Am.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21537719Am.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        DrawTrackModel drawTrackModel = this.LIZJ;
        return i + (drawTrackModel == null ? 0 : drawTrackModel.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PendantInfoV1(reward=");
        sb.append(this.LIZ);
        sb.append(", time=");
        sb.append(this.LIZIZ);
        sb.append(", trackModel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C19OP
    public final boolean isValid() {
        if (this.LIZIZ > 0) {
            return true;
        }
        return false;
    }

    public C21537719Am(int i, int i2, DrawTrackModel drawTrackModel) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = drawTrackModel;
    }
}
