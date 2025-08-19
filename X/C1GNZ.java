package X;

import com.bytedance.kmp.performance.model.PerformanceMetrics;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GNZ, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GNZ extends C0WGA<PerformanceMetrics> implements AutoCloseable {
    public final String b;
    public int c;
    public PerformanceMetrics d;
    public int e;
    public C0WGB f;
    public long g;
    public long h;
    public C1GNX i;
    public long j;

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        C1GNX c1gnx = this.i;
        if (c1gnx != null) {
            c1gnx.close();
        }
        ((ArrayList) this.a).clear();
    }

    public C1GNZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = scene;
        this.d = new PerformanceMetrics(null);
    }
}
