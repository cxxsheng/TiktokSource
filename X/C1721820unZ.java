package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.abtest.ImGroupVoteMiniAppSchemaSettings;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0unZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721820unZ extends AbstractC1718440ui7 {
    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return 20;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.im_ic_entrace_vote;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f11423c;
    }

    @Override // X.AbstractC1718440ui7
    public final int LJIIJ() {
        return R.drawable.im_ic_entrace_vote;
    }

    public final String LJIILL() {
        SessionInfo sessionInfo = this.LIZ.LIZ;
        if (sessionInfo instanceof GroupSessionInfo) {
            return ((GroupSessionInfo) sessionInfo).getGroupType();
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final void LIZIZ() {
        String conversationId = this.LIZ.LIZ.getConversationId();
        String strLJIILL = LJIILL();
        String str = C1848800y6N.LIZ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("group_type", strLJIILL);
        C1866710yZG.LJFF("livesdk_grouppoll_entrance_show", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1721820unZ(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1722200uoB
    public final boolean LJII(Context context, Fragment fragment) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1838840xqJ.LIZIZ.LIZJ().LJIIL(this.LIZ.LIZ.getConversationId())) {
            IMLog.i("GroupVoteChannel", "group is banned");
            C1745020vOz.LJII(context, R.string.__res_0x7f1140b0, 0, 12);
            String conversationId = this.LIZ.LIZ.getConversationId();
            String strLJIILL = LJIILL();
            String str2 = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", conversationId);
            c1849320y7D.LJJIFFI("group_type", strLJIILL);
            C1866710yZG.LJFF("livesdk_grouppoll_entrance_click", c1849320y7D.builder());
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cid", this.LIZ.LIZ.getConversationId());
        jSONObject.put("sec_uid", C568800MCl.LIZJ());
        Lazy lazy = ImGroupVoteMiniAppSchemaSettings.LIZ;
        if (((String) lazy.getValue()).length() == 0) {
            str = "sslocal://microapp?app_id=tted1b9ba67223efaa01&bdp_log=%7B%22launch_from%22%3A%22imcs%22%2C%22location%22%3A%22vote_mp%22%7D&launch_config=%7B%22xscreen_config%22%3A%7B%22capsule_button_type%22%3A0%2C%22dimming%22%3A1%2C%22drag_down%22%3A0%2C%22drag_up%22%3A0%2C%22offset_view_when_keyboard_show%22%3A1%2C%22rate%22%3A0.6%2C%22second_full_screen%22%3A0%2C%22top_nav_bar%22%3A1%2C%22top_radius%22%3A12%7D%7D&launch_mode=hostStack&scene=028001&start_page=pages%2Findex%2Findex&version=v2&version_type=current&bdpsum=480b958";
        } else {
            str = (String) lazy.getValue();
        }
        PlatformAbility.LIZIZ.getMiniApp().LIZ(context, str, jSONObject);
        C1719980ukb.LIZIZ(20, this.LIZ.LIZ.getConversationId());
        String conversationId2 = this.LIZ.LIZ.getConversationId();
        String strLJIILL2 = LJIILL();
        String str3 = C1848800y6N.LIZ;
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LJJIFFI("conversation_id", conversationId2);
        c1849320y7D2.LJJIFFI("group_type", strLJIILL2);
        C1866710yZG.LJFF("livesdk_grouppoll_entrance_click", c1849320y7D2.builder());
        return true;
    }
}
