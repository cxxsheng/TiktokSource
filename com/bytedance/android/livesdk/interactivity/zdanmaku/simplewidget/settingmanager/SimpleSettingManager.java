package com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager;

import X.C1600670reA;
import X.C1602310rgo;
import X.C1602370rgu;
import X.C289910BHu;
import X.InterfaceC1584170rDY;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.barrage.ChangeSettingSource;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SimpleSettingManager {
    public static final PluginProperty<Integer> LIZ = new PluginProperty<>("live_user_operate_base_simple_danmaku_setting_state", 0);
    public static final PluginProperty<Boolean> LIZIZ = new PluginProperty<>("live_danmaku_checked_old_version", Boolean.FALSE);
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(389));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(390));

    public static Observable LIZLLL() {
        Observable map = RxBus.LIZJ().LIZIZ(C1602370rgu.class).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS464S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(310), 45));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01d1 A[PHI: r9
      0x01d1: PHI (r9v2 boolean) = (r9v0 boolean), (r9v3 boolean) binds: [B:69:0x01cf, B:19:0x0071] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1602310rgo LIZIZ() {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.settingmanager.SimpleSettingManager.LIZIZ():X.0rgo");
    }

    public static boolean LIZJ(C1602310rgo c1602310rgo, C1602310rgo c1602310rgo2) {
        if (c1602310rgo.LIZJ() != c1602310rgo2.LIZJ() || c1602310rgo.LJ() != c1602310rgo2.LJ() || c1602310rgo.LIZIZ() != c1602310rgo2.LIZIZ() || c1602310rgo.LIZ() != c1602310rgo2.LIZ()) {
            return false;
        }
        return true;
    }

    public static void LJ(C1602310rgo danmakuSetting, ChangeSettingSource source) {
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        Intrinsics.checkNotNullParameter(source, "source");
        if (source.isBaseSetting()) {
            PluginProperty<Integer> pluginProperty = LIZ;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, 1);
        }
        if (source == ChangeSettingSource.SETTING_PANEL_RESET) {
            PluginProperty<Integer> pluginProperty2 = LIZ;
            pluginProperty2.getClass();
            C289910BHu.LJ(pluginProperty2, 2);
        }
        PluginProperty<Boolean> pluginProperty3 = InterfaceC1584170rDY.LJJIFFI;
        Boolean bool = Boolean.TRUE;
        pluginProperty3.getClass();
        C289910BHu.LJ(pluginProperty3, bool);
        PluginProperty<C1602310rgo> pluginProperty4 = InterfaceC1584170rDY.LJJI;
        pluginProperty4.getClass();
        C289910BHu.LJ(pluginProperty4, danmakuSetting);
    }

    public static C1600670reA LIZ(C1602310rgo danmakuSetting, int i) {
        boolean z;
        boolean z2;
        float fLJIIIZ;
        int iLJIIJ;
        int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(60);
        Intrinsics.checkNotNullParameter(danmakuSetting, "danmakuSetting");
        boolean zLJFF = danmakuSetting.LJFF();
        int iLIZJ = danmakuSetting.LIZJ();
        float fLIZIZ = danmakuSetting.LIZIZ();
        if (fLIZIZ == 0.8f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(17);
        } else if (fLIZIZ == 0.9f) {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(12);
        } else {
            if (fLIZIZ == 1.0f) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(21);
            } else if (fLIZIZ == 1.2f) {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(24);
            } else if (fLIZIZ == 1.4f) {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(29);
            } else {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(21);
            }
        }
        if (danmakuSetting.LIZIZ() < 1.0f) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(6);
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(4);
        }
        return new C1600670reA(zLJFF, i, iLIZJ, fLJIIIZ, iLJIIJ, iLJIIJ2, (UtilityKotlinExtentionsKt.LJIIIZ(52) * danmakuSetting.LJ()) / 1000.0f, danmakuSetting.LIZ(), UtilityKotlinExtentionsKt.LJIIIZ(15.0f) * danmakuSetting.LIZIZ());
    }
}
