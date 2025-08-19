package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import javax.microedition.khronos.egl.EGLContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Og3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629640Og3 implements InterfaceC629630Og2 {
    public final EGLContext LIZ;
    public final android.opengl.EGLContext LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final float[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C629640Og3)) {
            return false;
        }
        C629640Og3 c629640Og3 = (C629640Og3) obj;
        return Intrinsics.areEqual(this.LIZ, c629640Og3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c629640Og3.LIZIZ) && this.LIZJ == c629640Og3.LIZJ && this.LIZLLL == c629640Og3.LIZLLL && Intrinsics.areEqual(this.LJ, c629640Og3.LJ);
    }

    public final int hashCode() {
        EGLContext eGLContext = this.LIZ;
        int iHashCode = (eGLContext == null ? 0 : eGLContext.hashCode()) * 31;
        android.opengl.EGLContext eGLContext2 = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (eGLContext2 == null ? 0 : eGLContext2.hashCode())) * 31) + this.LIZJ) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        float[] fArr = this.LJ;
        return iHashCode2 + (fArr != null ? Arrays.hashCode(fArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TexFrameData(eglContext=");
        sb.append(this.LIZ);
        sb.append(", eglContext14=");
        sb.append(this.LIZIZ);
        sb.append(", texId=");
        sb.append(this.LIZJ);
        sb.append(", isOES=");
        sb.append(this.LIZLLL);
        sb.append(", texMatrix=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C629640Og3(EGLContext eGLContext, android.opengl.EGLContext eGLContext2, int i, boolean z, float[] fArr) {
        this.LIZ = eGLContext;
        this.LIZIZ = eGLContext2;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = fArr;
    }
}
