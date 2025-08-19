package X;

import com.bytedance.lynx.hybrid.service.impl.HybridService;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0qgn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1563860qgn {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1563860qgn.class), "service", "getService()Lcom/bytedance/lynx/hybrid/service/impl/HybridService;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static HybridService LIZIZ() {
        Lazy lazy = HybridService.LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (HybridService) lazy.getValue();
    }

    public static C1563870qgo LIZ(String str, ConcurrentHashMap concurrentHashMap) {
        C1563870qgo c1563870qgo = (C1563870qgo) concurrentHashMap.get(str);
        if (c1563870qgo == null) {
            C1563880qgp c1563880qgp = new C1563880qgp();
            c1563880qgp.LIZIZ = str;
            C1563870qgo c1563870qgo2 = new C1563870qgo(c1563880qgp);
            concurrentHashMap.put(str, c1563870qgo2);
            return c1563870qgo2;
        }
        return c1563870qgo;
    }
}
