package X;

import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.14we, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20470514we {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public static final C17NX LIZ() {
        return (C17NX) LIZIZ.getValue(null, LIZ[0]);
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C20470514we.class, "LIVE_VOTE_CONFIG", "getLIVE_VOTE_CONFIG()Lcom/bytedance/android/live/profit/vote/LiveVoteConfig;", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C20470514we.class, "LIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH", "getLIVE_GIFT_CLOSE_ANCHOR_BLOCK_SWITCH()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_gift_vote_config", new C17NX(), TypesJVMKt.getJavaType(Reflection.typeOf(C17NX.class)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_gift_close_anchor_block_switch", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }
}
