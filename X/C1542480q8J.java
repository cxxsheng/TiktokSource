package X;

import android.util.SparseArray;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.container.loader.RifleContainerViewByDynamicAddLoader;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0q8J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542480q8J {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1542480q8J.class), "rifleViewCacheMap", "getRifleViewCacheMap()Landroid/util/SparseArray;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static SparseArray LIZIZ() {
        Lazy lazy = RifleContainerViewByDynamicAddLoader.LIZ;
        KProperty[] kPropertyArr = LIZ;
        return (SparseArray) lazy.getValue();
    }

    public static void LIZ(int i, RifleContainerView rifleContainerView) {
        synchronized (LIZIZ()) {
            RifleContainerViewByDynamicAddLoader.LIZIZ.getClass();
            LIZIZ().put(i, new WeakReference(rifleContainerView));
        }
    }
}
