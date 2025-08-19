package X;

import com.bytedance.ies.android.rifle.container.loader.ViewStubCacheManager;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0q8L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542500q8L {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1542500q8L.class), "INSTANCE", "getINSTANCE()Lcom/bytedance/ies/android/rifle/container/loader/ViewStubCacheManager;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static ViewStubCacheManager LIZ() {
        Lazy lazy = ViewStubCacheManager.LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (ViewStubCacheManager) lazy.getValue();
    }
}
