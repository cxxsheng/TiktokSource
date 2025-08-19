package X;

import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NDL {
    public final IECNativeHomeHost LIZ;
    public final Map<String, Object> LIZIZ;
    public final Map<String, Object> LIZJ;

    public C0NDL(IECNativeHomeHost host, Map<String, Object> hostQueryMap, Map<String, ? extends Object> schemaParams) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(hostQueryMap, "hostQueryMap");
        Intrinsics.checkNotNullParameter(schemaParams, "schemaParams");
        this.LIZ = host;
        this.LIZIZ = hostQueryMap;
        this.LIZJ = schemaParams;
    }
}
