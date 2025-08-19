package X;

import com.bytedance.helios.statichook.config.ApiHookConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import com.bytedance.timonbase.TMEnv;
import java.util.ArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246140iQL implements TimonSystem {
    public final int LIZ;
    public final /* synthetic */ String LIZIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return LIZ(timonEntity);
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        return LIZ(timonEntity);
    }

    public C1246140iQL(String str) {
        this.LIZIZ = str;
        Integer num = ApiHookConfig.LJ.get(str);
        num = num == null ? 0 : num;
        if (TMEnv.LIZ) {
            Intrinsics.compare(num.intValue(), 0);
        }
        Intrinsics.checkExpressionValueIsNotNull(num, "ApiHookConfig.getPsmMask…)\n            }\n        }");
        this.LIZ = num.intValue();
    }

    public final boolean LIZ(TimonEntity timonEntity) {
        C0ITF c0itfLIZLLL = timonEntity.LIZLLL(C1246130iQK.class);
        if (c0itfLIZLLL != null) {
            C1246130iQK c1246130iQK = (C1246130iQK) c0itfLIZLLL;
            int i = c1246130iQK.i;
            boolean z = true;
            if ((i != 0 || !Intrinsics.areEqual(this.LIZIZ, "sensitive")) && (this.LIZ & i) < 1) {
                z = false;
            }
            if (TMEnv.LIZ) {
                if (z) {
                    C0ITF c0itfLIZIZ = timonEntity.LIZIZ(C1246160iQN.class);
                    if (!(c0itfLIZIZ instanceof C1246160iQN)) {
                        c0itfLIZIZ = null;
                    }
                    C1246160iQN c1246160iQN = (C1246160iQN) c0itfLIZIZ;
                    if (c1246160iQN == null) {
                        c1246160iQN = new C1246160iQN();
                        timonEntity.LIZ(C1246160iQN.class, c1246160iQN);
                    }
                    if (!((ArrayList) c1246160iQN.a).contains(this.LIZIZ)) {
                        ((ArrayList) c1246160iQN.a).add(this.LIZIZ);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("id: ");
                sb.append(c1246130iQK.LIZ());
                sb.append(", idPsmValue: ");
                sb.append(i);
                sb.append(", psmName: ");
                sb.append(this.LIZIZ);
                sb.append(", ");
                sb.append("bitMask: ");
                sb.append(this.LIZ);
                sb.append(", result: ");
                sb.append(z);
                C1243720iMR.LIZ("gaming.dev", StringBuilderCache.release(sb));
            }
            return z;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.helios.api.pipeline.ApiCallInfo");
    }
}
