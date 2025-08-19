package X;

import com.bytedance.lynx.hybrid.LynxKitView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0WCI, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WCI {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C0WCI.class), "sessionId2Containers", "getSessionId2Containers()Ljava/util/Map;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static Map LIZ() {
        Lazy lazy = LynxKitView.k;
        KProperty[] kPropertyArr = LIZ;
        return (Map) lazy.getValue();
    }
}
