package X;

import android.util.SparseArray;
import com.bytedance.ies.android.rifle.container.RifleContainerFragment;
import com.bytedance.ies.android.rifle.container.loader.RifleContainerFragmentLoader;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0q7K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1541870q7K {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1541870q7K.class), "rifleFragmentCacheSparseArray", "getRifleFragmentCacheSparseArray()Landroid/util/SparseArray;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static SparseArray LIZIZ() {
        Lazy lazy = RifleContainerFragmentLoader.LIZ;
        KProperty[] kPropertyArr = LIZ;
        return (SparseArray) lazy.getValue();
    }

    public static void LIZ(int i, String str, RifleContainerFragment rifleContainerFragment) {
        synchronized (LIZIZ()) {
            RifleContainerFragmentLoader.LIZIZ.getClass();
            Map linkedHashMap = (Map) LIZIZ().get(i);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap();
                LIZIZ().put(i, linkedHashMap);
            }
            linkedHashMap.put(str, new WeakReference(rifleContainerFragment));
        }
    }
}
