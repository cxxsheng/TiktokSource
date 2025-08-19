package X;

import com.bytedance.ies.ugc.aweme.dito.request.ChunkHandler;
import com.bytedance.ies.ugc.aweme.dito.request.DowngradeReason;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0znE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913810znE implements ChunkHandler {
    public static final C1913810znE LIZIZ = new C1913810znE();

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0UmV] */
    @Override // com.bytedance.ies.ugc.aweme.dito.request.ChunkHandler
    public final C786520UmV LIZ(TypedInput typedInput) {
        return new InterfaceC1293700jf3(typedInput) { // from class: X.0UmV
            public final TypedInput LIZ;
            public final Map<String, Object> LIZIZ = new LinkedHashMap();

            @Override // X.InterfaceC1293700jf3
            public final void LIZ(DowngradeReason reason) {
                Intrinsics.checkNotNullParameter(reason, "reason");
            }

            @Override // X.InterfaceC1293700jf3
            public final void enable() {
            }

            @Override // X.C0JY6
            public final Map<String, Object> getExtra() {
                return this.LIZIZ;
            }

            {
                this.LIZ = typedInput;
                DowngradeReason downgradeReason = DowngradeReason.NOT_OPEN;
                new ArrayList();
            }
        };
    }
}
