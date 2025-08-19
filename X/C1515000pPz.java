package X;

import com.bytedance.ies.android.rifle.utils.RifleEventCenter;
import kotlin.Lazy;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0pPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1515000pPz {
    public static final /* synthetic */ KProperty[] LIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C1515000pPz.class), "instance", "getInstance()Lcom/bytedance/ies/android/rifle/utils/RifleEventCenter;");
        Reflection.property1(propertyReference1Impl);
        LIZ = new KProperty[]{propertyReference1Impl};
    }

    public static RifleEventCenter LIZ() {
        Lazy lazy = RifleEventCenter.LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (RifleEventCenter) lazy.getValue();
    }
}
