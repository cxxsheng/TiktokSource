package X;

import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F0P, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F0P {
    public final ParcelableSnapshotMutableIntState LIZ;
    public final ParcelableSnapshotMutableIntState LIZIZ;
    public boolean LIZJ;
    public Object LIZLLL;
    public final C387210F0a LJ;

    public C0F0P(int i, int i2) {
        this.LIZ = C0F07.LIZ(i);
        this.LIZIZ = C0F07.LIZ(i2);
        this.LJ = new C387210F0a(i, 30, 100);
    }

    public final void LIZ(int i, int i2) {
        if (i >= 0.0f) {
            this.LIZ.LJ(i);
            this.LJ.LJI(i);
            this.LIZIZ.LJ(i2);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Index should be non-negative (");
            sb.append(i);
            sb.append(')');
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
    }
}
