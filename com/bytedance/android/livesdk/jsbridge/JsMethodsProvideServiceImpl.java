package com.bytedance.android.livesdk.jsbridge;

import X.C945750abq;
import X.InterfaceC945740abp;
import android.content.Context;
import com.bytedance.android.livesdkapi.jsb.IJsMethodsProvideService;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class JsMethodsProvideServiceImpl implements IJsMethodsProvideService {
    @Override // com.bytedance.android.livesdkapi.jsb.IJsMethodsProvideService
    public synchronized void unregisterAllFactory() {
        Set<InterfaceC945740abp> set = C945750abq.LIZ;
        ((HashSet) C945750abq.LIZ).clear();
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IJsMethodsProvideService
    public synchronized void registerFactory(InterfaceC945740abp factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Set<InterfaceC945740abp> set = C945750abq.LIZ;
        ((HashSet) C945750abq.LIZ).add(factory);
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IJsMethodsProvideService
    public synchronized void unregisterFactory(InterfaceC945740abp factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        Set<InterfaceC945740abp> set = C945750abq.LIZ;
        ((HashSet) C945750abq.LIZ).remove(factory);
    }

    @Override // com.bytedance.android.livesdkapi.jsb.IJsMethodsProvideService
    public Map<String, IJavaMethod> provideIJavaMethods(WeakReference<Context> weakReference, IESJsBridge iESJsBridge) {
        HashMap map = new HashMap();
        Set<InterfaceC945740abp> set = C945750abq.LIZ;
        Set<InterfaceC945740abp> set2 = C945750abq.LIZ;
        if (!set2.isEmpty()) {
            Iterator<InterfaceC945740abp> it = set2.iterator();
            while (it.hasNext()) {
                Map<String, IJavaMethod> mapLIZ = it.next().LIZ(weakReference, iESJsBridge);
                if (mapLIZ != null) {
                    map.putAll(mapLIZ);
                }
            }
        }
        return map;
    }
}
