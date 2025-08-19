package X;

import androidx.compose.ui.text.style.TextForegroundStyle$CC;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FII, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FII implements C0FID {
    public final C0F4T LIZIZ;
    public final float LIZJ;

    @Override // X.C0FID
    public final /* synthetic */ C0FID LIZIZ(C0FID c0fid) {
        return TextForegroundStyle$CC.LIZ(this, c0fid);
    }

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZIZ, Float.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FII) {
            return CheckNpe.checkEqual(((C0FII) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BrushStyle:%s,%s", LIZLLL());
    }

    @Override // X.C0FID
    public final float getAlpha() {
        return this.LIZJ;
    }

    @Override // X.C0FID
    public final C0F22 getBrush() {
        return this.LIZIZ;
    }

    @Override // X.C0FID
    public final long LIZ() {
        int i = C0FBA.LJIIIIZZ;
        return C0FBA.LJII;
    }

    @Override // X.C0FID
    public final C0FID LIZJ(Function0 function0) {
        if (!Intrinsics.areEqual(this, C0FIJ.LIZIZ)) {
            return this;
        }
        return (C0FID) function0.invoke();
    }

    public C0FII(C0F4T c0f4t, float f) {
        this.LIZIZ = c0f4t;
        this.LIZJ = f;
    }
}
