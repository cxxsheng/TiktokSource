package X;

import com.bytedance.locallife.tempo2.host.TempoHostDependency;
import com.bytedance.locallife.tempo2.resourceloader.Tempo2DefaultResourceLoader;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870130yem implements InterfaceC1870250yey {
    public static final C1870130yem LIZ = new C1870130yem();

    @Override // X.InterfaceC1870250yey
    public final void LIZ() {
        Tempo2DefaultResourceLoader tempo2DefaultResourceLoader = Tempo2DefaultResourceLoader.LIZ;
        TempoHostDependency tempoHostDependency = TempoHostDependency.LIZ;
        C1870140yen c1870140yen = new C1870140yen(tempo2DefaultResourceLoader);
        if (C1869770yeC.LIZJ.compareAndSet(false, true)) {
            InterfaceC1870210yeu interfaceC1870210yeu = c1870140yen.LIZIZ;
            Intrinsics.checkNotNullParameter(interfaceC1870210yeu, "<set-?>");
            C1870220yev.LIZ = interfaceC1870210yeu;
            C1869770yeC.LIZ = c1870140yen.LIZ;
        }
    }
}
