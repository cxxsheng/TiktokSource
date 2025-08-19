package X;

import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleSelfSettingRate;

/* renamed from: X.16lS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20910716lS {
    public static final int LIZ(InterfaceC20910516lQ interfaceC20910516lQ) {
        IBattleConfigSetting battleConfigSetting;
        IBattleSelfSettingRate selfSettingRate;
        if (interfaceC20910516lQ != null && (battleConfigSetting = interfaceC20910516lQ.getBattleConfigSetting()) != null && (selfSettingRate = battleConfigSetting.getSelfSettingRate()) != null) {
            return (int) selfSettingRate.getPkVIPRate();
        }
        return 0;
    }
}
