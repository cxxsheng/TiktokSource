package X;

import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624480sGZ {
    public final int LIZ;
    public final ImageRecognitionEntry LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1624480sGZ)) {
            return false;
        }
        C1624480sGZ c1624480sGZ = (C1624480sGZ) obj;
        return this.LIZ == c1624480sGZ.LIZ && this.LIZIZ == c1624480sGZ.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1624480sGZ.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageRecognitionEvent(scene=");
        sb.append(this.LIZ);
        sb.append(", entry=");
        sb.append(this.LIZIZ);
        sb.append(", btmToken=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1624480sGZ(int i, ImageRecognitionEntry entry, String str) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.LIZ = i;
        this.LIZIZ = entry;
        this.LIZJ = str;
    }
}
