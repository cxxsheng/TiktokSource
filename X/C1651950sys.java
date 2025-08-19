package X;

import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickGiftPanelIcon;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.LongClickGiftPanelIcon;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.LongClickGiftPanelIconContinue;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnClickGiftPanelIconKeyUp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnComboSingleClickStart;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnDialogFullyShowed;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnGiftComboCountDownFinish;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;

/* renamed from: X.0sys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651950sys {
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final ReadOnlyProperty LIZIZ;
    public static final ReadOnlyProperty LIZJ;
    public static final ReadOnlyProperty LIZLLL;
    public static final ReadOnlyProperty LJ;
    public static final ReadOnlyProperty LJFF;
    public static final ReadOnlyProperty LJI;

    static {
        PropertyReference0Impl propertyReference0Impl = new PropertyReference0Impl(C1651950sys.class, "LiveGiftPanelDiffOptimizeSwitch", "getLiveGiftPanelDiffOptimizeSwitch()Z", 1);
        Reflection.property0(propertyReference0Impl);
        PropertyReference0Impl propertyReference0Impl2 = new PropertyReference0Impl(C1651950sys.class, "LiveAnyaMemoryLeakSwitch", "getLiveAnyaMemoryLeakSwitch()Z", 1);
        Reflection.property0(propertyReference0Impl2);
        PropertyReference0Impl propertyReference0Impl3 = new PropertyReference0Impl(C1651950sys.class, "LiveAnyaUseIoScheduler", "getLiveAnyaUseIoScheduler()Z", 1);
        Reflection.property0(propertyReference0Impl3);
        PropertyReference0Impl propertyReference0Impl4 = new PropertyReference0Impl(C1651950sys.class, "LiveAnyaViewModelMemoryLeakSwitch", "getLiveAnyaViewModelMemoryLeakSwitch()Z", 1);
        Reflection.property0(propertyReference0Impl4);
        PropertyReference0Impl propertyReference0Impl5 = new PropertyReference0Impl(C1651950sys.class, "LiveAnyaComputingLayoutCrashFix", "getLiveAnyaComputingLayoutCrashFix()Z", 1);
        Reflection.property0(propertyReference0Impl5);
        PropertyReference0Impl propertyReference0Impl6 = new PropertyReference0Impl(C1651950sys.class, "LiveAnyaFrequentALogOpt", "getLiveAnyaFrequentALogOpt()Z", 1);
        Reflection.property0(propertyReference0Impl6);
        KProperty<?>[] kPropertyArr = {propertyReference0Impl, propertyReference0Impl2, propertyReference0Impl3, propertyReference0Impl4, propertyReference0Impl5, propertyReference0Impl6};
        LIZ = kPropertyArr;
        Boolean bool = Boolean.FALSE;
        Class cls = Boolean.TYPE;
        C0Q60 c0q60 = new C0Q60("live_gift_panel_diff_optimize_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZIZ = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, kPropertyArr[0]);
        C0Q60 c0q602 = new C0Q60("live_anya_memory_leak_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZJ = UltraSettingsManager.LIZ().LIZ(c0q602.LIZ, c0q602.LIZIZ, c0q602.LIZJ, c0q602.LIZLLL, kPropertyArr[1]);
        C0Q60 c0q603 = new C0Q60("live_anya_use_io_scheduler", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LIZLLL = UltraSettingsManager.LIZ().LIZ(c0q603.LIZ, c0q603.LIZIZ, c0q603.LIZJ, c0q603.LIZLLL, kPropertyArr[2]);
        C0Q60 c0q604 = new C0Q60("live_anya_view_model_memory_leak_switch", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJ = UltraSettingsManager.LIZ().LIZ(c0q604.LIZ, c0q604.LIZIZ, c0q604.LIZJ, c0q604.LIZLLL, kPropertyArr[3]);
        C0Q60 c0q605 = new C0Q60("live_anya_computing_layout_crash_fix", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJFF = UltraSettingsManager.LIZ().LIZ(c0q605.LIZ, c0q605.LIZIZ, c0q605.LIZJ, c0q605.LIZLLL, kPropertyArr[4]);
        C0Q60 c0q606 = new C0Q60("live_anya_frequent_alog_opt", bool, TypesJVMKt.getJavaType(Reflection.typeOf(cls)), false);
        LJI = UltraSettingsManager.LIZ().LIZ(c0q606.LIZ, c0q606.LIZIZ, c0q606.LIZJ, c0q606.LIZLLL, kPropertyArr[5]);
    }

    public static final boolean LIZJ(GiftAction giftAction) {
        Intrinsics.checkNotNullParameter(giftAction, "<this>");
        if (!(giftAction instanceof ClickGiftPanelIcon) && !(giftAction instanceof LongClickGiftPanelIcon) && !(giftAction instanceof OnDialogFullyShowed) && !(giftAction instanceof LongClickGiftPanelIconContinue) && !(giftAction instanceof OnClickGiftPanelIconKeyUp) && !(giftAction instanceof OnComboSingleClickStart) && !(giftAction instanceof OnGiftComboCountDownFinish)) {
            return false;
        }
        return true;
    }

    public static final Set<Integer> LIZIZ(IntRange range, IntRange rangeB) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(rangeB, "rangeB");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int first = rangeB.getFirst();
        int last = rangeB.getLast();
        if (first <= last) {
            while (true) {
                if (!range.contains(first)) {
                    linkedHashSet.add(Integer.valueOf(first));
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        return linkedHashSet;
    }

    public static final Set<Integer> LIZ(IntRange range, IntRange rangeB) {
        Intrinsics.checkNotNullParameter(range, "range");
        Intrinsics.checkNotNullParameter(rangeB, "rangeB");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int first = rangeB.getFirst();
        int last = rangeB.getLast();
        if (first <= last) {
            while (true) {
                if (!range.contains(first) && first != -1) {
                    linkedHashSet.add(Integer.valueOf(first));
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        int first2 = range.getFirst();
        int last2 = range.getLast();
        if (first2 <= last2) {
            while (true) {
                if (!rangeB.contains(first2) && first2 != -1) {
                    linkedHashSet.add(Integer.valueOf(first2));
                }
                if (first2 == last2) {
                    break;
                }
                first2++;
            }
        }
        return linkedHashSet;
    }
}
