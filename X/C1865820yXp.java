package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSettingV2;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.FacialGuessShootInfo;
import com.ss.android.ugc.aweme.im.IMShootTogetherFaceDetectConfig;
import com.ss.android.ugc.aweme.im.abtest.ABIMBizAccountOtherFilterLight;
import com.ss.android.ugc.aweme.im.abtest.ABIMReplaceLight;
import com.ss.android.ugc.aweme.im.abtest.IMFixLabelCacheExp;
import com.ss.android.ugc.aweme.im.abtest.IMFullyReleaseSlideBarEntranceSetting;
import com.ss.android.ugc.aweme.im.abtest.IMIncentiveOutShareSetting;
import com.ss.android.ugc.aweme.im.abtest.IMInteractiveEmojiUseFresco;
import com.ss.android.ugc.aweme.im.abtest.IMLazyDownloadResources;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.abtest.IMNewTitleBarRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.IMOnceSeeEnduranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMOnlySeeOnceExperiment;
import com.ss.android.ugc.aweme.im.abtest.IMRecentUseEmojiUnifySetting;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteExp;
import com.ss.android.ugc.aweme.im.abtest.IMReplyChatTextSettings;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlExp;
import com.ss.android.ugc.aweme.im.abtest.IMSendMsgWithNlSetting;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMuteGroupSortExp;
import com.ss.android.ugc.aweme.im.compatible.ChatRoomExternalServiceImpl;
import com.ss.android.ugc.aweme.im.external.IChatRoomExternalService;
import com.ss.android.ugc.aweme.im.incentive_chat.api.services.ActivityType;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.IMIncentiveMangoControlSettings;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABHintColorReVerify;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMLivePip;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImDiskOptimize;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABMangoOutShareInfoSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestShareGoodsOptimize;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestUnReadFeedExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMSetReadStateSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShootTogetherFaceDetectExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfFireConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPetElfGameSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushGuideExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushInLiveExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPushTimeOptSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushExp;
import com.ss.android.ugc.aweme.im.sdk.chat.input.gifsearch.GifRecommendNameSetting;
import com.ss.android.ugc.aweme.im.sdk.setting.IMAdjustTabClickMobEventSetting;
import com.ss.android.ugc.aweme.im.sdk.setting.IMWebShareLocalImageSetting;
import com.ss.android.ugc.aweme.im.sdk.setting.InPushEnable;
import com.ss.android.ugc.aweme.im.sdk.username.IMUserNameUseSettings;
import com.ss.android.ugc.aweme.im.sdk.username.ImMonitorUserNameModel;
import com.ss.android.ugc.aweme.im.sdk.username.ImMonitorUserNameRuleModel;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.NoticeManagementSyncExp;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1865820yXp implements InterfaceC2246511Cpa {
    public final IChatRoomExternalService LIZ;
    public InterfaceC575780MbN LIZIZ;

    @Override // X.InterfaceC2246511Cpa
    public final void LJI() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJIILIIL() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJIJ() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJIL() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJLIIIJILLIZJL() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJLIIL() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LLIIJLIL() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void isVideoUploadOptEnable() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJIFFI() {
    }

    @Override // X.InterfaceC2246511Cpa
    public final InterfaceC575780MbN LJJJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJJIL() {
        return C195600iN.LIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJLJJLL() {
        return C231900oE.LIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LIZJ() {
        return C1299250jo0.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final C13332053n LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIIL() {
        return IMMsgTabUIOptExp.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIJJ() {
        return IMRecoverMsgDeleteExp.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJIIJ() {
        return C1839400xrD.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJIIJZLJL() {
        boolean z = C393101Xy.LIZ;
        return C393101Xy.LIZJ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJIIZ() {
        Lazy lazy = ABImDiskOptimize.LIZ;
        return ABImDiskOptimize.LIZIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJJI() {
        return IMNewTitleBarRefactorExp.LIZIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJJJJ() {
        return IMSharePanelMuteGroupSortExp.LIZIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJJJZI() {
        return ABIMLivePip.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final int LJJJLL() {
        return IMSetReadStateSettings.LIZJ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJL() {
        return IMSendMsgWithNlExp.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final long LJJLI() {
        return ImLightFriendActivePushAniTimeSetting.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJLIIIIJ() {
        return IMDBReconstructSettingV2.INSTANCE.ignoreIntervalToRepairDB();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJLIIIJJIZ() {
        return GifRecommendNameSetting.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJLJ() {
        ImPushGuideExperiment.LIZ(2);
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJZZI() {
        C1730050v0q.LIZ().getClass();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJLJI() {
        boolean z = C393101Xy.LIZ;
        return C393101Xy.LIZIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJLJLJ() {
        return ABIMBizAccountOtherFilterLight.LIZLLL();
    }

    @Override // X.InterfaceC2246511Cpa
    public final int LJLLLL() {
        return ABHintColorReVerify.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJZI() {
        return IMFullyReleaseSlideBarEntranceSetting.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final int LLFZ() {
        String str = C1720520ulT.LIZ;
        return C1720520ulT.LIZLLL;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIIII() {
        String str = C1720520ulT.LIZ;
        return C1720520ulT.LIZJ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIIIILZ() {
        return ABIMBizAccountOtherFilterLight.LIZLLL();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIIIL() {
        boolean z = C393101Xy.LIZ;
        return C393101Xy.LIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIIL() {
        return IMLazyDownloadResources.LIZ();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIILZL() {
        C0UTB c0utb = C0UTA.LIZ;
        return C0UTA.LIZIZ;
    }

    public C1865820yXp() {
        IChatRoomExternalService iChatRoomExternalServiceLIZIZ = ChatRoomExternalServiceImpl.LIZIZ();
        Intrinsics.checkNotNullExpressionValue(iChatRoomExternalServiceLIZIZ, "getService(...)");
        this.LIZ = iChatRoomExternalServiceLIZIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJII() {
        return ((Boolean) ImPushTimeOptSetting.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIIIZ() {
        return ((Boolean) ABIMReplaceLight.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJI() {
        return ((Boolean) NoticeManagementSyncExp.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJIJLIJ() {
        return ((Boolean) IMWebShareLocalImageSetting.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJJJJL() {
        Lazy lazy = IMAdjustTabClickMobEventSetting.LIZ;
        return ((Boolean) IMAdjustTabClickMobEventSetting.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJJJZ() {
        Lazy lazy = InPushEnable.LIZ;
        return ((Boolean) InPushEnable.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJJLIIL() {
        return ((Boolean) IMSetReadStateExp.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final FacialGuessShootInfo LJJLIIIJLLLLLLLZ() {
        return SpringFacialSettings.LIZ().getFacialGuessShootInfo();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJLIIJ() {
        return SettingsManager.getInstance().getBooleanValue("loading_web_origin_info_settings", true);
    }

    @Override // X.InterfaceC2246511Cpa
    public final IMShootTogetherFaceDetectConfig LJJLIL() {
        IMShootTogetherFaceDetectConfig iMShootTogetherFaceDetectConfig = IMShootTogetherFaceDetectExp.LIZ;
        return (IMShootTogetherFaceDetectConfig) IMShootTogetherFaceDetectExp.LIZIZ.getValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final String LJLIL() {
        return (String) IMReplyChatTextSettings.LIZ.getValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJLLILLLL() {
        return ((Boolean) IMIncentiveOutShareSetting.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJLLLLLL() {
        return ((Boolean) IMInteractiveEmojiUseFresco.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLII() {
        if (IMSetReadStateExp.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIIIJ() {
        return ((Boolean) ABIMReplaceLight.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIIIZ() {
        if ((ImReplyFriendsPushExp.LIZ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLIILII() {
        Lazy lazy = IMFixLabelCacheExp.LIZ;
        return ((Boolean) IMFixLabelCacheExp.LIZ.getValue()).booleanValue();
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIILL() {
        AbTestUnReadFeedExp abTestUnReadFeedExp = AbTestUnReadFeedExp.LIZ;
        if (((C1865830yXq) AbTestUnReadFeedExp.LIZJ.getValue()).LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIJI() {
        if ((((Number) AbTestShareGoodsOptimize.LIZ.getValue()).intValue() & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJIJIIJI() {
        DefaultFlavorService.LIZIZ().isImReduction();
        if (!C1754140vdh.LIZJ(null)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJIZ() {
        AbTestUnReadFeedExp abTestUnReadFeedExp = AbTestUnReadFeedExp.LIZ;
        if (((C1865830yXq) AbTestUnReadFeedExp.LIZJ.getValue()).LIZJ() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final String LJJJJ() {
        String strLIZ = ((C19904112nU) IMSendMsgWithNlSetting.LIZIZ.getValue()).LIZ();
        if (strLIZ == null) {
            return "";
        }
        return strLIZ;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJZ() {
        if (((Number) ImPushInLiveExperiment.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final String LJLLL() {
        C967750bBK c967750bBKLJIIJ = ImPetElfFireConfig.LIZ().LJIIJ();
        if (c967750bBKLJIIJ != null) {
            return c967750bBKLJIIJ.LIZ();
        }
        return null;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LLD() {
        if (((Number) IMRecentUseEmojiUnifySetting.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean isStorageSpaceSensitiveUser() {
        if (C1754270vdu.LIZ().getProxy().imDiskCacheOptEnable() && C1754270vdu.LIZ().getProxy().isStorageSpaceSensitiveUser()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIJJLI() {
        if (C1855070yGU.LIZIZ.LIZJ().LJJII(ActivityType.Private)) {
            IMIncentiveMangoControlSettings iMIncentiveMangoControlSettings = IMIncentiveMangoControlSettings.LIZ;
            long jLIZIZ = PlatformAbility.LIZIZ.getIncentive().LIZIZ();
            iMIncentiveMangoControlSettings.getClass();
            if (IMIncentiveMangoControlSettings.LIZIZ(jLIZIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final Long LJJLL() {
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        JsonObject jsonObject = (JsonObject) ImPetElfGameSetting.LIZIZ.getValue();
        if (jsonObject == null || (jsonElement = jsonObject.get("emoji_settings")) == null || (asJsonObject = jsonElement.getAsJsonObject()) == null || (jsonElement2 = asJsonObject.get("default_emoji_version")) == null) {
            return null;
        }
        return Long.valueOf(jsonElement2.getAsLong());
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJLI() {
        List<String> listEmptyList;
        ImMonitorUserNameRuleModel imMonitorUserNameRuleModelLIZJ;
        ImMonitorUserNameRuleModel imMonitorUserNameRuleModelLIZJ2;
        List<String> listLIZIZ;
        List<String> listLIZ;
        IMUserNameUseSettings iMUserNameUseSettings = IMUserNameUseSettings.LIZ;
        IMUserNameUseSettings.LIZ.getClass();
        Lazy lazy = IMUserNameUseSettings.LIZIZ;
        ImMonitorUserNameModel imMonitorUserNameModel = (ImMonitorUserNameModel) lazy.getValue();
        if ((imMonitorUserNameModel != null && (listLIZ = imMonitorUserNameModel.LIZ()) != null && listLIZ.contains("feed.reply.bottom_action")) || 0 != 0) {
            return false;
        }
        ImMonitorUserNameModel imMonitorUserNameModel2 = (ImMonitorUserNameModel) lazy.getValue();
        if (imMonitorUserNameModel2 != null && (imMonitorUserNameRuleModelLIZJ2 = imMonitorUserNameModel2.LIZJ()) != null && (listLIZIZ = imMonitorUserNameRuleModelLIZJ2.LIZIZ()) != null && listLIZIZ.contains("feed.reply.bottom_action")) {
            return false;
        }
        ImMonitorUserNameModel imMonitorUserNameModel3 = (ImMonitorUserNameModel) lazy.getValue();
        if (imMonitorUserNameModel3 == null || (imMonitorUserNameRuleModelLIZJ = imMonitorUserNameModel3.LIZJ()) == null || (listEmptyList = imMonitorUserNameRuleModelLIZJ.LIZ()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        listEmptyList.contains("feed.reply.bottom_action");
        return true;
    }

    @Override // X.InterfaceC2246511Cpa
    public final String LJLJJI() {
        C504070Jj0 c504070Jj0LIZ;
        try {
            C504060Jiz[] c504060JizArr = (C504060Jiz[]) SettingsManager.getInstance().getValue("familiar_group_conversation_flow_text", C504060Jiz[].class);
            if (c504060JizArr != null) {
                ArrayList arrayList = new ArrayList();
                int length = c504060JizArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    C504060Jiz c504060Jiz = c504060JizArr[i];
                    int i3 = i2 + 1;
                    boolean z = true;
                    if (i2 != 1) {
                        z = false;
                    }
                    if (z) {
                        arrayList.add(c504060Jiz);
                    }
                    i++;
                    i2 = i3;
                }
                C504060Jiz c504060Jiz2 = (C504060Jiz) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
                if (c504060Jiz2 != null && (c504070Jj0LIZ = c504060Jiz2.LIZ()) != null) {
                    return c504070Jj0LIZ.LIZ();
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.fam39", "concon2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJJJIZL(InterfaceC575780MbN interfaceC575780MbN) {
        this.LIZIZ = interfaceC575780MbN;
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LIZIZ(String str) {
        return C1754140vdh.LIZJ(str);
    }

    @Override // X.InterfaceC2246511Cpa
    public final Map<String, String> LIZLLL(String str) {
        return ABMangoOutShareInfoSetting.LIZIZ(str);
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean canShootOnlySeeOnceMedia(boolean z) {
        boolean z2 = C779700UbV.LIZ;
        IMKevaConfig.Companion.getClass();
        if (Intrinsics.areEqual(C1750190vXK.LIZ().getSeeOnceProxyExp(), Boolean.TRUE) && C779700UbV.LIZ) {
            C0USG c0usg = IMOnceSeeEnduranceSettings.LIZ;
            if (z) {
                if ((((C0USG) IMOnceSeeEnduranceSettings.LIZIZ.getValue()).LIZIZ() & 2) > 0) {
                    return true;
                }
                return false;
            }
            if ((((C0USG) IMOnceSeeEnduranceSettings.LIZIZ.getValue()).LIZIZ() & 1) > 0) {
                return true;
            }
            return false;
        }
        Lazy lazy = IMOnlySeeOnceExperiment.LIZ;
        if (z) {
            if ((IMOnlySeeOnceExperiment.LIZ() & 2) > 0) {
                return true;
            }
            return false;
        }
        if ((IMOnlySeeOnceExperiment.LIZ() & 1) > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJL(int i, long j) {
        IMSetReadStateSettings.LIZLLL(i, j);
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIIZILJ(String str, String str2) {
        ABIMBizAccountOtherFilterLight aBIMBizAccountOtherFilterLight = ABIMBizAccountOtherFilterLight.LIZ;
        return ABIMBizAccountOtherFilterLight.LIZJ(str, str2);
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJJLJLI(Aweme aweme, String str) {
        return AbTestUnReadFeedExp.LIZ.LIZ(aweme, str);
    }

    @Override // X.InterfaceC2246511Cpa
    public final Long LLFII(Aweme aweme, String str) {
        return AbTestUnReadFeedExp.LIZ.LIZIZ(aweme, str);
    }

    @Override // X.InterfaceC2246511Cpa
    public final void LJJLIIIJ(List<String> keys, List<String> secUids) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        Intrinsics.checkNotNullParameter(secUids, "secUids");
        C1754140vdh.LIZLLL(null, keys, secUids);
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIJ(long j, File file, boolean z) {
        Intrinsics.checkNotNullParameter(file, "file");
        return C0IFA.LIZ(j, file, z);
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJLIIIL(String str, boolean z, boolean z2) {
        return AbTestUnReadFeedExp.LJ(AbTestUnReadFeedExp.LIZ, null, str, z, z2, 16);
    }

    @Override // X.InterfaceC2246511Cpa
    public final boolean LJIIIIZZ(Aweme aweme, String str, Function1 function1, boolean z, boolean z2) {
        AbTestUnReadFeedExp abTestUnReadFeedExp = AbTestUnReadFeedExp.LIZ;
        if (AbTestUnReadFeedExp.LIZLLL(aweme, function1)) {
            if (!z && !Intrinsics.areEqual(str, "homepage_hot") && !Intrinsics.areEqual(str, "homepage_familiar")) {
                if (function1 != null) {
                    function1.invoke("referstring_error");
                }
            } else {
                return AbTestUnReadFeedExp.LIZJ(aweme, str, function1, z2);
            }
        }
        return false;
    }
}
