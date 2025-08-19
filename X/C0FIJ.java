package X;

import androidx.compose.ui.text.style.TextForegroundStyle$CC;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FIJ, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FIJ implements C0FID {
    public static final C0FIJ LIZIZ = new C0FIJ();

    @Override // X.C0FID
    public final /* synthetic */ C0FID LIZIZ(C0FID c0fid) {
        return TextForegroundStyle$CC.LIZ(this, c0fid);
    }

    @Override // X.C0FID
    public final float getAlpha() {
        return Float.NaN;
    }

    @Override // X.C0FID
    public final C0F22 getBrush() {
        return null;
    }

    @Override // X.C0FID
    public final long LIZ() {
        int i = C0FBA.LJIIIIZZ;
        return C0FBA.LJII;
    }

    @Override // X.C0FID
    public final C0FID LIZJ(Function0 function0) {
        if (!Intrinsics.areEqual(this, LIZIZ)) {
            return this;
        }
        return (C0FID) function0.invoke();
    }
}
