package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.172t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210080172t {
    public static final boolean LIZ(IBattleConfigSetting iBattleConfigSetting, IBattleConfigSetting iBattleConfigSetting2) {
        long type;
        String name;
        String name2;
        if (iBattleConfigSetting == null) {
            iBattleConfigSetting = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting.setModType(PkBaseDataContext.PKModType.Default.getType());
        }
        if (iBattleConfigSetting2 == null) {
            iBattleConfigSetting2 = (IBattleConfigSetting) ((FlexModel) C21248617yr.LIZLLL(IBattleConfigSetting.class));
            iBattleConfigSetting2.setModType(PkBaseDataContext.PKModType.Default.getType());
        }
        if (iBattleConfigSetting.getModType() != iBattleConfigSetting2.getModType()) {
            return false;
        }
        IBattleShellConfig shellConfig = iBattleConfigSetting.getShellConfig();
        long type2 = 0;
        if (shellConfig != null) {
            type = shellConfig.getType();
        } else {
            type = 0;
        }
        IBattleShellConfig shellConfig2 = iBattleConfigSetting2.getShellConfig();
        if (shellConfig2 != null) {
            type2 = shellConfig2.getType();
        }
        if (type != type2) {
            return false;
        }
        IBattleShellConfig shellConfig3 = iBattleConfigSetting.getShellConfig();
        String str = "";
        if (shellConfig3 == null || (name = shellConfig3.getName()) == null) {
            name = "";
        }
        IBattleShellConfig shellConfig4 = iBattleConfigSetting2.getShellConfig();
        if (shellConfig4 != null && (name2 = shellConfig4.getName()) != null) {
            str = name2;
        }
        return Intrinsics.areEqual(name, str);
    }
}
