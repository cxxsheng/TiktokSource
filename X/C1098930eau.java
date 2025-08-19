package X;

import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1098930eau {
    public final String LIZ;
    public final String LIZIZ;
    public final InterfaceC1098970eay LIZJ;
    public final VEEditor LIZLLL;
    public boolean LJ;

    public final void LIZ() {
        VEEditor vEEditor;
        if (!this.LJ && (vEEditor = this.LIZLLL) != null) {
            synchronized (vEEditor) {
                if (!this.LJ) {
                    this.LIZLLL.destroy();
                    InterfaceC1098970eay interfaceC1098970eay = this.LIZJ;
                    if (interfaceC1098970eay != null) {
                        interfaceC1098970eay.onCancel(this.LIZ, this.LIZIZ);
                    }
                    this.LJ = true;
                }
            }
        }
    }

    public C1098930eau(String inputPath, String outputPath, InterfaceC1098970eay interfaceC1098970eay, VEEditor vEEditor) {
        Intrinsics.checkNotNullParameter(inputPath, "inputPath");
        Intrinsics.checkNotNullParameter(outputPath, "outputPath");
        this.LIZ = inputPath;
        this.LIZIZ = outputPath;
        this.LIZJ = interfaceC1098970eay;
        this.LIZLLL = vEEditor;
        this.LJ = false;
    }
}
