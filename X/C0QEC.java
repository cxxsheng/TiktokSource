package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0QEC, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QEC {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;

    public static final C1586000rGV LIZ() {
        return (C1586000rGV) LIZIZ.getValue(null, LIZ[0]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C0QEC.class, "COMMENT_GIFT_GUIDE_CONFIG", "getCOMMENT_GIFT_GUIDE_CONFIG()Lcom/bytedance/android/livesdk/gift/guide/model/RevCommentGiftGuideConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("comment_gift_guide_config", new C1586000rGV(), TypesJVMKt.getJavaType(Reflection.typeOf(C1586000rGV.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
    }
}
