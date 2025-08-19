package X;

import android.content.Context;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use extra?.let {\n            BaseInfoUtils.fillHprofType(it, type)\n        }Sweep.getInstance().getCollector(SweepConfig.TypeHprof)?.let {\n            it.dump(context, block, extra)\n        }")
/* renamed from: X.0ilB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259060ilB {
    public static final ExecutorService LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(1);
    public static final String LIZIZ = "HprofDumper";

    static {
        new LinkedHashMap();
    }

    @JvmStatic
    public static final Map<String, String> LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sub_type", scene);
        return linkedHashMap;
    }

    @Deprecated(message = "use Sweep.getInstance().getC")
    @JvmStatic
    public static final void LIZIZ(Context context, int i, boolean z, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1262850irI.LIZJ(i, map);
        InterfaceC1262660iqz interfaceC1262660iqzLIZ = C1262610iqu.LIZIZ.LIZ(2);
        if (interfaceC1262660iqzLIZ != null) {
            interfaceC1262660iqzLIZ.LIZJ(context, map, z);
        }
    }
}
