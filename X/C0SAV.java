package X;

import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SAV, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SAV {
    public final C0S1H LIZ;
    public final int LIZIZ;

    public C0SAV(C0S1H veEditor) {
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        this.LIZ = veEditor;
        this.LIZIZ = 20000;
    }

    public static VEAlgorithmPath LIZ(VEAlgorithmPath vEAlgorithmPath) {
        VEAlgorithmPath vEAlgorithmPath2 = new VEAlgorithmPath();
        vEAlgorithmPath2.setVeBeatsPath(vEAlgorithmPath.getVeBeatsPath());
        vEAlgorithmPath2.setDownBeatsPath(vEAlgorithmPath.getDownBeatsPath());
        vEAlgorithmPath2.setNoStrengthBeatsPath(vEAlgorithmPath.getNoStrengthBeatsPath());
        vEAlgorithmPath2.setManMadePath(vEAlgorithmPath.getManMadePath());
        vEAlgorithmPath2.setOnlineBeatsPath(vEAlgorithmPath.getOnlineBeatsPath());
        vEAlgorithmPath2.setMode(vEAlgorithmPath.getMode());
        vEAlgorithmPath2.setType(vEAlgorithmPath.getType());
        return vEAlgorithmPath2;
    }
}
