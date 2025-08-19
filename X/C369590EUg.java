package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0EUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C369590EUg {
    public float LIZ = 0.0f;
    public float LIZIZ = 0.0f;
    public float LIZJ = 0.0f;
    public float LIZLLL = 0.0f;

    public final boolean LIZIZ() {
        if (this.LIZ < this.LIZJ && this.LIZIZ < this.LIZLLL) {
            return false;
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutableRect(");
        sb.append(C372580EcP.LIZ(this.LIZ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZIZ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZJ));
        sb.append(", ");
        sb.append(C372580EcP.LIZ(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }

    public final void LIZ(float f, float f2, float f3, float f4) {
        this.LIZ = Math.max(f, this.LIZ);
        this.LIZIZ = Math.max(f2, this.LIZIZ);
        this.LIZJ = Math.min(f3, this.LIZJ);
        this.LIZLLL = Math.min(f4, this.LIZLLL);
    }
}
