package X;

import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591070N0c extends MethodFinder {
    public Map<String, ? extends Function1<? super Map<String, ? extends Object>, Unit>> LIZ;
    public final Map<String, IDLXBridgeMethod> LIZIZ = new LinkedHashMap();

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "ec_video";
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final void release() {
        super.release();
        ((LinkedHashMap) this.LIZIZ).clear();
        this.LIZ = null;
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return (IDLXBridgeMethod) ((LinkedHashMap) this.LIZIZ).get(methodName);
    }

    public C591070N0c(Map<String, ? extends Function1<? super Map<String, ? extends Object>, Unit>> map) {
        this.LIZ = map;
        Map<String, ? extends Function1<? super Map<String, ? extends Object>, Unit>> map2 = this.LIZ;
        if (map2 != null) {
            Iterator<Map.Entry<String, ? extends Function1<? super Map<String, ? extends Object>, Unit>>> it = map2.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                this.LIZIZ.put(key, new C591060N0b(key, this));
            }
        }
    }
}
