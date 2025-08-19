package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.UIUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.ABIMLiveAudioFixSetting;
import com.ss.android.ugc.aweme.im.abtest.ABIMWatchLiveAudioFixSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.service.experiment.ImStrangerDetailOptSetting;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ujQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1719250ujQ extends AbstractC1718440ui7 {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final int LJIIJ;

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_selector_audio_btn_ui_opt;
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1719250ujQ(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJ = 5;
    }

    @Override // X.AbstractC1718440ui7
    public final C1718500uiD LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABIMExperienceOptPart1.LJFF()) {
            return new C1718500uiD(ZoomUtils.LJI(context, 32), ZoomUtils.LJI(context, 32), ZoomUtils.LJI(context, 1));
        }
        return null;
    }

    @Override // X.AbstractC1718440ui7
    public final boolean LJIIIIZZ(String str, Activity activity) {
        boolean z;
        if (str == null || str.length() == 0) {
            return true;
        }
        IMUser singleChatFromUser = this.LIZ.LIZ.getSingleChatFromUser();
        if (singleChatFromUser != null && singleChatFromUser.isEnterprise()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        if (this.LIZ.LJIIIIZZ && z2) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1712650uYm.LIZ(this.LIZ)) {
            UIUtils.displayToast(context, ImStrangerDetailOptSetting.LIZ());
            return false;
        }
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getXrtcAwemeService().LIZ()) {
            UIUtils.displayToast(context, R.string.__res_0x7f11babb);
            return false;
        }
        if (platformAbility.getFeedLiveShare().LIZIZ()) {
            UIUtils.displayToast(context, R.string.__res_0x7f114df7);
            return false;
        }
        if (platformAbility.getLive().isLiveTalkRoomFloatWindowShowing()) {
            UIUtils.displayToast(context, R.string.__res_0x7f11babd);
            return false;
        }
        if (((Boolean) ABIMLiveAudioFixSetting.LIZ.getValue()).booleanValue() && platformAbility.getLive().isStreaming()) {
            UIUtils.displayToast(context, R.string.__res_0x7f11babe);
            return false;
        }
        if (((Boolean) ABIMWatchLiveAudioFixSetting.LIZ.getValue()).booleanValue() && platformAbility.getLive().inLivingRoom()) {
            UIUtils.displayToast(context, R.string.__res_0x7f11babf);
            return false;
        }
        return true;
    }
}
