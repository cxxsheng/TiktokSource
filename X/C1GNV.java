package X;

import Y.AObjectS338S0100000_51;
import com.bytedance.kmp.performance.model.KPerfMemoryData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GNV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNV extends C0WGA<KPerfMemoryData> implements AutoCloseable {
    public final String b;
    public final C1GNY c;

    @Override // java.lang.AutoCloseable
    public final void close() {
        getClass();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1GNY] */
    public C1GNV(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = scene;
        new AObjectS338S0100000_51(this, 0);
        this.c = new AutoCloseable() { // from class: X.1GNY
            @Override // java.lang.AutoCloseable
            public final void close() {
            }
        };
    }
}
