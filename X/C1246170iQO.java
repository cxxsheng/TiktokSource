package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0iQO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246170iQO {
    public static final TimonSystem LIZ(final TimonSystem timonSystem, TimonSystem.InvokeType invokeType) {
        int i = C1246180iQP.LIZ[invokeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                return timonSystem;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(timonSystem.name());
            sb.append("_OnlyPost");
            final String strRelease = StringBuilderCache.release(sb);
            return new TimonSystem(strRelease, timonSystem) { // from class: X.0iQQ
                public final String LIZ;
                public final TimonSystem LIZIZ;

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean preInvoke(TimonEntity timonEntity) {
                    return false;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final String name() {
                    return this.LIZ;
                }

                @Override // com.bytedance.timon.pipeline.TimonSystem
                public final boolean postInvoke(TimonEntity timonEntity) {
                    return this.LIZIZ.postInvoke(timonEntity);
                }

                {
                    this.LIZ = strRelease;
                    this.LIZIZ = timonSystem;
                }
            };
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(timonSystem.name());
        sb2.append("_OnlyPre");
        final String strRelease2 = StringBuilderCache.release(sb2);
        return new TimonSystem(strRelease2, timonSystem) { // from class: X.0iQR
            public final String LIZ;
            public final TimonSystem LIZIZ;

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean postInvoke(TimonEntity timonEntity) {
                return false;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final String name() {
                return this.LIZ;
            }

            @Override // com.bytedance.timon.pipeline.TimonSystem
            public final boolean preInvoke(TimonEntity timonEntity) {
                return this.LIZIZ.preInvoke(timonEntity);
            }

            {
                this.LIZ = strRelease2;
                this.LIZIZ = timonSystem;
            }
        };
    }
}
