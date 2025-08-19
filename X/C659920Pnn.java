package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659920Pnn implements InterfaceC660150PoA {
    public Bitmap LIZ;
    public boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C659920Pnn)) {
            return false;
        }
        C659920Pnn c659920Pnn = (C659920Pnn) obj;
        return Intrinsics.areEqual(this.LIZ, c659920Pnn.LIZ) && this.LIZIZ == c659920Pnn.LIZIZ;
    }

    public final int hashCode() {
        Bitmap bitmap = this.LIZ;
        return ((bitmap == null ? 0 : bitmap.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    @Override // X.InterfaceC660150PoA
    public final void setSelected() {
        this.LIZIZ = false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadImgDataType(bitmap=");
        sb.append(this.LIZ);
        sb.append(", isSelected=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C659920Pnn(Bitmap bitmap, boolean z) {
        this.LIZ = bitmap;
        this.LIZIZ = z;
    }
}
