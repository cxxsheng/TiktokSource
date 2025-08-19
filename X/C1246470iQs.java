package X;

import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;

/* renamed from: X.0iQs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246470iQs implements TimonSystem {
    public static final C1246430iQo LIZIZ = new C1246430iQo();
    public final boolean LIZ = false;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "CacheReportSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        C1246430iQo c1246430iQo = LIZIZ;
        boolean z = this.LIZ;
        c1246430iQo.getClass();
        C1246430iQo.LIZIZ(timonEntity, z);
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        C1246430iQo c1246430iQo = LIZIZ;
        boolean z = this.LIZ;
        c1246430iQo.getClass();
        C1246430iQo.LIZIZ(timonEntity, z);
        return true;
    }
}
