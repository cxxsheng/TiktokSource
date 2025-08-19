package com.bytedance.android.livesdk.gift.platform.core.giftlist;

import X.C0Q60;
import X.C13L2;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes37.dex */
public final class RevenueImageUrlServiceKt {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final Lazy LIZJ;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(RevenueImageUrlServiceKt.class, "LIVE_REVENUE_RICH_CONTENT_IMAGE_OPT", "getLIVE_REVENUE_RICH_CONTENT_IMAGE_OPT()Lcom/bytedance/android/livesdk/gift/platform/core/giftlist/RevRichContentImageOpt;", 1);
        Reflection.property0(propertyReference0Impl);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_revenue_rich_content_image_opt", new C13L2(), TypesJVMKt.getJavaType(Reflection.typeOf(C13L2.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(4));
    }
}
