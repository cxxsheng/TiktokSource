package X;

import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.AudioSubtitleContent;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1954407eN extends C1904207Rd {
    public final InterfaceC1950507dk r;
    public boolean s;

    @Override // X.C1904207Rd
    public final void LJFF() {
        super.LJFF();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_FIRST_SHOW;
        if (!pluginProperty.LIZ().booleanValue()) {
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
    }

    @Override // X.C1904207Rd
    public final boolean LIZJ(boolean z) {
        if (this.s) {
            return true;
        }
        return false;
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, final boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (this.s) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11a2e3));
            return;
        }
        this.n = z;
        this.s = true;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.anchorAudioSubtitleSwitchSetting(z, "more", new InterfaceC316000CKd() { // from class: X.07eM
                @Override // X.InterfaceC316000CKd
                public final void LIZ(boolean z2, CustomApiServerException customApiServerException) {
                    String strLJJIII;
                    this.LIZ.s = false;
                    if (z2) {
                        if (z) {
                            LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().setStatus(AudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue());
                            return;
                        } else {
                            LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().setStatus(AudioSubtitleContent.SwitchStatus.SWITCH_OFF.getValue());
                            return;
                        }
                    }
                    if (customApiServerException == null || (strLJJIII = C1428350nAE.LIZIZ(customApiServerException)) == null) {
                        strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2e2);
                    }
                    ToastUtil.centerToast(strLJJIII);
                    C849740XEz c849740XEzListAdapter = this.LIZ.r.listAdapter();
                    if (c849740XEzListAdapter == null) {
                        return;
                    }
                    C07RS.LIZIZ(c849740XEzListAdapter, this.LIZ, !z);
                }
            });
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1954407eN(Room room, InterfaceC1950507dk ability) {
        boolean z;
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2de);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a2df);
        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
        if (LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_NEW.LIZ().getStatus() == AudioSubtitleContent.SwitchStatus.SWITCH_ON.getValue()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !LivePluginProperties.LINKMIC_SUBTITLE_ANCHOR_SETTING_FIRST_SHOW.LIZ().booleanValue();
        boolean z3 = !((Boolean) ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).subtitleExceptPlayModeOpen().first).booleanValue();
        Object second = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).subtitleExceptPlayModeOpen().second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        super(z, z2, z3, strLJJIII, strLJJIII2, (String) second, 64);
        this.r = ability;
    }
}
