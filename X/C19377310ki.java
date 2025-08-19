package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bigcard.experiment.FeedRecommendUserCardInsertSettings;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.RelationFeedSharePanelLocalSortEnableSettings;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelAddContactExperiment;
import com.ss.android.ugc.aweme.bizlogic.diffusion.sharepanel.SharePanelAddWeChatFriendExperiment;
import com.ss.android.ugc.aweme.bizlogic.profileinfo.OtherProfileStrengthMsgLightInteractionSourceSettings;
import com.ss.android.ugc.aweme.bizlogic.profileinfo.ProfileEditFlowTitleSuffixSetting;
import com.ss.android.ugc.aweme.experiment.FriendCountMigrateToUCSettings;
import com.ss.android.ugc.aweme.experiment.ProfileAddMateTimeExp;
import com.ss.android.ugc.aweme.feed.experiments.FamiliarItemNotFollowBtnDisableHoursSetting;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableFriendEnableExperiments;
import com.ss.android.ugc.aweme.usercenter.experiment.UcTableUserEnableExperiments;
import java.text.SimpleDateFormat;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19377310ki implements InterfaceC19325910cQ {
    public static final C19377310ki LIZ = new C19377310ki();

    @Override // X.InterfaceC19325910cQ
    public final void LIZJ() {
    }

    @Override // X.InterfaceC19325910cQ
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LIZLLL() {
        return C378730EmK.LIZ();
    }

    @Override // X.InterfaceC19325910cQ
    public final int LJFF() {
        return C19381510lO.LIZIZ();
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJI() {
        return C378730EmK.LIZIZ();
    }

    @Override // X.InterfaceC19325910cQ
    public final int LJIIJJI() {
        return SharePanelAddWeChatFriendExperiment.LIZIZ();
    }

    @Override // X.InterfaceC19325910cQ
    public final int LJIIL() {
        return SharePanelAddContactExperiment.LIZIZ();
    }

    @Override // X.InterfaceC19325910cQ
    public final String LJIL() {
        return FeedRecommendUserCardInsertSettings.LIZ();
    }

    @Override // X.InterfaceC19325910cQ
    public final String LIZIZ() {
        Lazy lazy = OtherProfileStrengthMsgLightInteractionSourceSettings.LIZ;
        return (String) OtherProfileStrengthMsgLightInteractionSourceSettings.LIZ.getValue();
    }

    @Override // X.InterfaceC19325910cQ
    public final String LJIIIIZZ() {
        Lazy lazy = ProfileEditFlowTitleSuffixSetting.LIZ;
        return (String) ProfileEditFlowTitleSuffixSetting.LIZ.getValue();
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIIJ() {
        return ABManager.getInstance().getBooleanValue(true, "fans_relation_show_follow_back", 31744, false);
    }

    @Override // X.InterfaceC19325910cQ
    public final long LJIILIIL() {
        return SettingsManager.getInstance().getLongValue("remark_name_dialog_request_max_time", 500L);
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIILJJIL() {
        return RelationService.INSTANCE.qrService().LIZJ();
    }

    @Override // X.InterfaceC19325910cQ
    public final long LJIILL() {
        Lazy lazy = FamiliarItemNotFollowBtnDisableHoursSetting.LIZ;
        return ((Number) FamiliarItemNotFollowBtnDisableHoursSetting.LIZ.getValue()).intValue();
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIIZILJ() {
        return !((Boolean) UcTableFriendEnableExperiments.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIJI() {
        return ABManager.getInstance().getBooleanValue(true, "profile_show_follow_back", 31744, false);
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIJJ() {
        return ABManager.getInstance().getBooleanValue(true, "use_numerical_add_friends_dot", 31744, false);
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIJJLI() {
        return ABManager.getInstance().getBooleanValue(true, "user_cell_follow_button_no_follow_back", 31744, false);
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJJI() {
        return !((Boolean) UcTableUserEnableExperiments.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJJII() {
        Lazy lazy = FriendCountMigrateToUCSettings.LIZ;
        return ((Boolean) FriendCountMigrateToUCSettings.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJJIIJ() {
        Lazy lazy = RelationFeedSharePanelLocalSortEnableSettings.LIZ;
        return ((Boolean) RelationFeedSharePanelLocalSortEnableSettings.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJJIIJZLJL() {
        return !SettingsManager.getInstance().getBooleanValue("uc_table_follow_enable", false);
    }

    @Override // X.InterfaceC19325910cQ
    public final C19377510kk getButtonText() {
        C19377510kk c19377510kk = C19377410kj.LIZ;
        C19377510kk c19377510kk2 = C19377410kj.LIZIZ;
        if (c19377510kk2 == null) {
            return C19377410kj.LIZ;
        }
        return c19377510kk2;
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJII() {
        int i = C971390bHC.LIZ;
        if (SettingsManager.getInstance().getIntValue("douyin_mutual_all_t1", -1) != -1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIIIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "fans_notice_show_follow_button", 31744, false) || !ABManager.getInstance().getBooleanValue(true, "user_cell_follow_button_no_follow_back", 31744, false)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJJ() {
        if (((Boolean) ProfileAddMateTimeExp.LIZ.getValue()).booleanValue() && C19362310iI.LIZIZ.LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJJIII() {
        if (ABManager.getInstance().getBooleanValue(true, "fans_notice_show_follow_button", 31744, false) || ABManager.getInstance().getBooleanValue(true, "user_cell_show_follow_button", 31744, false)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19325910cQ
    public final int LJ() {
        Map<Integer, Integer> map = C192185100m.LIZ;
        int i = 0;
        if (!map.isEmpty()) {
            Iterator it = ((LinkedHashMap) map).entrySet().iterator();
            i = 0;
            while (it.hasNext()) {
                if (((Number) ((Map.Entry) it.next()).getValue()).intValue() == 6099) {
                    i++;
                }
            }
        }
        return i;
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LIZ(int i) {
        int intValue = SettingsManager.getInstance().getIntValue("big_rec_card_swipe_hint_loop_count", 3);
        if (intValue >= 0) {
            if (intValue != 0 && i < intValue) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC19325910cQ
    public final boolean LJIJ(String str) {
        if (!Intrinsics.areEqual(str, "homepage_hot") && !Intrinsics.areEqual(str, "homepage_familiar")) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC19325910cQ
    public final String LJIILLIIL(String str) {
        boolean z;
        String str2 = C19377610kl.LIZ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMusicURLV2: uniqueKey is empty, result=");
            String str3 = C19377610kl.LIZ;
            sb.append(str3);
            String msg = StringBuilderCache.release(sb);
            SimpleDateFormat simpleDateFormat = C192315105m.LIZ;
            Intrinsics.checkNotNullParameter(msg, "msg");
            ALog.i("logRecUserLargeCardMusic", msg);
            return str3;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) C19377610kl.LIZIZ;
        Object objLIZIZ = linkedHashMap.get(str);
        if (objLIZIZ == null) {
            objLIZIZ = FeedRecommendUserCardInsertSettings.LIZIZ();
            linkedHashMap.put(str, objLIZIZ);
        }
        String str4 = (String) objLIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getMusicURLV2: uniqueKey=");
        sb2.append(str);
        sb2.append(", result=");
        sb2.append(C19377610kl.LIZ);
        String msg2 = StringBuilderCache.release(sb2);
        SimpleDateFormat simpleDateFormat2 = C192315105m.LIZ;
        Intrinsics.checkNotNullParameter(msg2, "msg");
        ALog.i("logRecUserLargeCardMusic", msg2);
        return str4;
    }
}
