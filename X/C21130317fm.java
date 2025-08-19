package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21130317fm implements InterfaceC21130917fs {
    public final Map<String, C21131117fu> LIZ;
    public final Class<?> LIZIZ;
    public final LinkedHashMap<String, C21131317fw> LIZJ;

    @Override // X.InterfaceC21130917fs
    public final Map<String, C21131117fu> LIZ() {
        return this.LIZ;
    }

    public C21130317fm(Class serviceCls, Map interfaceInfos) {
        Intrinsics.checkNotNullParameter(interfaceInfos, "interfaceInfos");
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        this.LIZ = interfaceInfos;
        this.LIZIZ = serviceCls;
        this.LIZJ = new LinkedHashMap<>();
    }

    @Override // X.InterfaceC21130917fs
    public final C21131317fw LIZIZ(String interfaceId, String methodId) throws SecurityException {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        if (this.LIZJ.isEmpty()) {
            for (Map.Entry<String, C21131117fu> entry : this.LIZ.entrySet()) {
                C21131117fu value = entry.getValue();
                ArrayList arrayList = new ArrayList();
                Method[] declaredMethods = value.LIZIZ.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                for (Method method : declaredMethods) {
                    BindsRpc bindsRpc = (BindsRpc) method.getAnnotation(BindsRpc.class);
                    if (bindsRpc != null) {
                        String strRpcName = bindsRpc.rpcName();
                        Intrinsics.checkNotNull(method);
                        arrayList.add(new C21131317fw(strRpcName, method));
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C21131317fw c21131317fw = (C21131317fw) it.next();
                    LinkedHashMap<String, C21131317fw> linkedHashMap = this.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(entry.getValue().LIZ);
                    sb.append('.');
                    sb.append(c21131317fw.LIZ);
                    linkedHashMap.put(StringBuilderCache.release(sb), c21131317fw);
                }
            }
        }
        LinkedHashMap<String, C21131317fw> linkedHashMap2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(interfaceId);
        sb2.append('.');
        sb2.append(methodId);
        return linkedHashMap2.get(StringBuilderCache.release(sb2));
    }
}
