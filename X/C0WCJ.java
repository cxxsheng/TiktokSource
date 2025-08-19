package X;

import com.bytedance.lynx.hybrid.resource.pipeline.ResourceLoaderChain;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0WCJ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WCJ {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C0WCJ.class), "CACHE_POOL", "getCACHE_POOL()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static Map LIZ() {
        Lazy lazy = ResourceLoaderChain.LJI;
        KProperty[] kPropertyArr = LIZ;
        return (Map) lazy.getValue();
    }
}
