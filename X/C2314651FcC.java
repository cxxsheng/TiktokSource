package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.effectplatform.EffectConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314651FcC {
    public final EffectConfig LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public long LIZLLL;
    public final List<String> LJ;
    public C1793080weV LJFF;

    public final void LIZ() {
        long jLIZ = C2314461Fbt.LIZ() - this.LIZJ;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[预加载][下载][全部][Mob][");
        sb.append(this.LIZIZ);
        sb.append("][");
        Object[] array = ((ArrayList) this.LJ).toArray(new String[0]);
        if (array != null) {
            sb.append(C2315421FdR.LIZIZ((String[]) array));
            sb.append("][耗时:");
            sb.append(jLIZ);
            sb.append("][大小:");
            sb.append(this.LIZLLL);
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZLLL("JKL", strRelease);
            InterfaceC965670b7y interfaceC965670b7y = this.LIZ.LJJ.LIZ;
            if (interfaceC965670b7y != null) {
                String businessKey = this.LIZIZ;
                Object[] array2 = ((ArrayList) this.LJ).toArray(new String[0]);
                if (array2 != null) {
                    String[] resourceKeyList = (String[]) array2;
                    long j = this.LIZLLL;
                    Intrinsics.checkNotNullParameter(businessKey, "businessKey");
                    Intrinsics.checkNotNullParameter(resourceKeyList, "resourceKeyList");
                    interfaceC965670b7y.monitorStatusRate("resource_provider_preload", 0, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("busi_key", businessKey), TuplesKt.to("resource_key_list", C2315421FdR.LIZIZ(resourceKeyList)), TuplesKt.to("load_time", Long.valueOf(jLIZ)), TuplesKt.to("size", Long.valueOf(j))));
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public C2314651FcC(EffectConfig effectConfig, String businessKey) {
        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
        Intrinsics.checkNotNullParameter(businessKey, "businessKey");
        this.LIZ = effectConfig;
        this.LIZIZ = businessKey;
        this.LIZJ = C2314461Fbt.LIZ();
        this.LJ = new ArrayList();
    }
}
