package X;

import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0scV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638080scV {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;

    public static final long LIZ() {
        if (C1646450sq0.LJ() == 0) {
            return 6000L;
        }
        return C1646450sq0.LJ() * 1000;
    }

    public static final boolean LJ() {
        if (!C0QF5.LIZIZ().getEnable() && !((Boolean) C1646450sq0.LJJJJJL.getValue(null, C1646450sq0.LIZ[46])).booleanValue()) {
            return false;
        }
        return true;
    }

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1638080scV.class, "LIVE_BIG_GIFT_COMBO_CLICK_AREA_OPT", "getLIVE_BIG_GIFT_COMBO_CLICK_AREA_OPT()I", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1638080scV.class, "LIVE_BIG_GIFT_COMBO_ANIM_LEAK_FIX", "getLIVE_BIG_GIFT_COMBO_ANIM_LEAK_FIX()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2};
        LIZ = kPropertyArr;
        C0Q60 c0q60 = new C0Q60("live_big_gift_combo_click_area_opt", 0, TypesJVMKt.getJavaType(Reflection.typeOf(Integer.TYPE)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_big_gift_combo_anim_leak_fix", Boolean.FALSE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
    }

    public static final boolean LIZLLL(NormalGiftMessage message) {
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C0QF5.LIZ() || (iGiftMessageLJIILLIIL = message.LJIILLIIL()) == null || (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) == null || trayInfo.getTrayGroupMode() != 0) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(NormalGiftMessage normalGiftMessage) {
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        if (C0QF5.LIZ()) {
            if (normalGiftMessage == null || (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) == null || (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) == null || trayInfo.getTrayGroupMode() != 2) {
                return true;
            }
            return false;
        }
        return C0QF5.LIZIZ().getEnable();
    }

    public static final boolean LIZJ(IGiftMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (C0QF5.LIZ()) {
            GiftTrayInfo trayInfo = message.getTrayInfo();
            if (trayInfo == null || trayInfo.getTrayGroupMode() != 2) {
                return true;
            }
            return false;
        }
        return C0QF5.LIZIZ().getEnable();
    }
}
