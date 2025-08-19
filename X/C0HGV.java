package X;

import android.hardware.display.DisplayManager;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HGV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HGV {
    public static final /* synthetic */ int LJ = 0;
    public final DisplayManager LIZ;
    public C0HGU LIZIZ;
    public final Set<Integer> LIZJ;
    public boolean LIZLLL;

    public C0HGV(DisplayManager displayManager) {
        Intrinsics.checkNotNullParameter(displayManager, "displayManager");
        this.LIZ = displayManager;
        this.LIZJ = new HashSet();
    }
}
