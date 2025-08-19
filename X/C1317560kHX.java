package X;

import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.reminder.implement.RemindFrequencyController;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317560kHX {
    public final InterfaceC1317430kHK LIZ;
    public final RemindFrequencyController LIZIZ;
    public final C1317600kHb LIZJ;
    public final AtomicBoolean LIZLLL;
    public C1317570kHY LJ;

    public final void LIZ() {
        if (this.LIZLLL.get()) {
            return;
        }
        synchronized (this.LIZLLL) {
            if (!this.LIZLLL.get()) {
                C1317600kHb c1317600kHb = this.LIZJ;
                c1317600kHb.LIZ();
                this.LJ = c1317600kHb.LJJIJIIJIL;
                this.LIZLLL.set(true);
            }
        }
    }

    public C1317560kHX(InterfaceC1317430kHK configProvider, RemindFrequencyController frequencyController, C1317600kHb persistence) {
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(frequencyController, "frequencyController");
        Intrinsics.checkNotNullParameter(persistence, "persistence");
        this.LIZ = configProvider;
        this.LIZIZ = frequencyController;
        this.LIZJ = persistence;
        this.LIZLLL = new AtomicBoolean(false);
    }
}
