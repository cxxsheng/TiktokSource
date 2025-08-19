package X;

import Y.ACListenerS55S0100000_18;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ui.debug.DebugSwitcher;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CRI, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRI {
    public static final void LIZ(CommonItemView commonItemView, final String key, String title) {
        Intrinsics.checkNotNullParameter(commonItemView, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(title, "title");
        commonItemView.setLeftText(title);
        commonItemView.setRightUIMode(1);
        DmtSettingSwitch switchRight = commonItemView.getSwitchRight();
        if (switchRight != null) {
            switchRight.setChecked(((Keva) DebugSwitcher.LIZ.getValue()).getBoolean(key, false));
            switchRight.u = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(switchRight, new ACListenerS55S0100000_18(switchRight, 29));
            switchRight.setOnCheckedChangeListener(new DmtSettingSwitch.OnCheckedChangeListener() { // from class: X.1CRJ
                @Override // com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch.OnCheckedChangeListener
                public final void onCheckedChanged(DmtSettingSwitch dmtSettingSwitch, boolean z) {
                    ((Keva) DebugSwitcher.LIZ.getValue()).storeBoolean(key, z);
                }
            });
        }
    }
}
