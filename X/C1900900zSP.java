package X;

import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zSP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900900zSP {
    public final C0S1H LIZ;
    public final VEVideoEncodeSettings LIZIZ;
    public final String LIZJ;
    public final CopyOnWriteArraySet<InterfaceC1900930zSS> LIZLLL;
    public final CopyOnWriteArraySet<InterfaceC1900920zSR> LJ;
    public final CopyOnWriteArraySet<InterfaceC1900940zST> LJFF;
    public final AtomicBoolean LJI;

    public C1900900zSP(C0S1H veEditor, VEVideoEncodeSettings encodeSettings, String outputVideoPath) {
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        Intrinsics.checkNotNullParameter(encodeSettings, "encodeSettings");
        Intrinsics.checkNotNullParameter(outputVideoPath, "outputVideoPath");
        this.LIZ = veEditor;
        this.LIZIZ = encodeSettings;
        this.LIZJ = outputVideoPath;
        this.LIZLLL = new CopyOnWriteArraySet<>();
        this.LJ = new CopyOnWriteArraySet<>();
        this.LJFF = new CopyOnWriteArraySet<>();
        this.LJI = new AtomicBoolean(false);
    }
}
