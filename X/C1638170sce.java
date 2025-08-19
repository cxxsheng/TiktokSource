package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638170sce {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    static {
        String str;
        String str2;
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1638170sce.class, "DH_LIVE_FANS_GROUP_URL", "getDH_LIVE_FANS_GROUP_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1638170sce.class, "DH_LIVE_FANS_GROUP_ANCHOR_URL", "getDH_LIVE_FANS_GROUP_ANCHOR_URL()Ljava/lang/String;", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        if (C1641000shD.LIZ()) {
            str = "https://webcast.amemv.com/falcon/webcast_douyin/page/fansclub_2020/fansclub_user/index.html";
        } else {
            str = "https://webcast.huoshan.com/falcon/webcast_huoshan/page/fansclub_2020/fansclub_user/index.html";
        }
        C0Q60 c0q60 = new C0Q60("live_fans_group_url", str, TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        if (C1641000shD.LIZ()) {
            str2 = "https://webcast.amemv.com/falcon/webcast_douyin/page/fansclub_2020/fansclub_anchor/index.html";
        } else {
            str2 = "https://webcast.huoshan.com/falcon/webcast_huoshan/page/fansclub_2020/fansclub_anchor/index.html";
        }
        C0Q60 c0q602 = new C0Q60("live_fans_group_anchor_url", str2, TypesJVMKt.getJavaType(Reflection.typeOf(String.class)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
