package X;

import com.bytedance.android.ug.legacy.material.MaterialSchemaLauncher;
import com.bytedance.dt.trace.base.MethodTraceConfig;
import com.bytedance.ies.popviewmanager.CPopViewManagerTask$isAsyncExecutable$2;
import com.bytedance.ies.popviewmanager.CPopViewManagerTask$showPopView$1;
import com.bytedance.ies.popviewmanager.MobHelper;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.android.ugc.aweme.account.service.VcdService$passportApi$2;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenModeGuideDialogUtils$observeHomeActivityDestroyed$1;
import com.ss.android.ugc.aweme.degrade.experiment.HPModeEntranceCtrlAB$isOpen$2;
import com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$videoPlaySafetyCheck$1;
import com.ss.android.ugc.aweme.feed.tc21.Tc21VideoTimerUtils$renderFirstFrame$1;
import com.ss.android.ugc.aweme.main.PrivacyPolicyDialog;
import com.ss.android.ugc.aweme.metrics.CommonMetricsEvent;
import com.ss.android.ugc.aweme.metrics.VideoPlayEvent;
import com.ss.android.ugc.aweme.opt.ad.PreloadClassAB;
import com.ss.android.ugc.aweme.opt.ad.PreloadClassAB$config$2;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData$mMergedCommonLocalLogData$2;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData$mMergedCommonLogData$2;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData$mMergedServerLogData$2;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam$listItemIdProvider$1;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam$searchRequestIdProvider$1;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam$searchResultIdProvider$1;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam$searchResultPageProvider$1;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam$searchThirdItemIdProvider$1;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.DisposeOnCancel;
import kotlinx.coroutines.ResumeOnCompletion;

/* renamed from: X.1DgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266321DgR implements IClassPreloadContainer {
    @Override // com.ss.android.ugc.bytex.class_preloader_api.IClassPreloadContainer
    public final Class<?>[] doPreloadClasses() {
        return new Class[]{InterfaceC944270aZS.class, C944250aZQ.class, C944260aZR.class, CallableC20016713Dm.class, C3092011r.class, C0Y1L.class, C20128913ie.class, C2266291DgO.class, C1087750eIs.class, C2266301DgP.class, C2266311DgQ.class, RunnableC284830AzG.class, InterfaceC2266371DgW.class, C878160YQh.class, C0YR1.class, AbstractC878150YQg.class, C0YQZ.class, C878130YQe.class, C874690YCy.class, C874490YCe.class, C874670YCw.class, C877430YNm.class, C0YO9.class, C0YOA.class, C878140YQf.class, C874660YCv.class, C0YIA.class, C878240YQp.class, C0YI9.class, C874500YCf.class, C0YEA.class, C878260YQr.class, C0YIF.class, C0YIE.class, C878220YQn.class, C878180YQj.class, C878250YQq.class, AbstractC878310YQw.class, C878330YQy.class, C878320YQx.class, C878300YQv.class, C878340YQz.class, C0YQT.class, C0YR0.class, InterfaceC621280OIh.class, ItemMobParam.class, AbstractActivityC336610D1k.class, C0L1M.class, InterfaceC1181330gjo.class, SearchResultActivity.class, C0YI8.class, ItemMobParam$searchResultIdProvider$1.class, ItemMobParam$listItemIdProvider$1.class, ItemMobParam$searchThirdItemIdProvider$1.class, ItemMobParam$searchResultPageProvider$1.class, ItemMobParam$searchRequestIdProvider$1.class, ChannelLogData.class, C888760Yn1.class, ChannelLogData$mMergedServerLogData$2.class, ChannelLogData$mMergedCommonLocalLogData$2.class, ChannelLogData$mMergedCommonLogData$2.class, CommonMetricsEvent.class, VideoPlayEvent.class, InterfaceC1067480dmB.class, C1067490dmC.class, C1025960chD.class, AnonymousClass0343.class, C1667410tNo.class, C2255051D8a.class, C1345260l0D.class, C1345270l0E.class, C0YC6.class, C0YC7.class, C19891212lP.class, PlayerFirstFrameEvent.class, C0IIL.class, MethodTraceConfig.class, C1046320dE3.class, C1046310dE2.class, HPModeEntranceCtrlAB$isOpen$2.class, C19893212lj.class, RunnableC1288700jWz.class, C708902iy.class, PreloadClassAB.class, C334901Bo.class, PreloadClassAB$config$2.class, C1140850fgW.class, C2266351DgU.class, C01A8.class, C086L.class, Tc21VideoTimerUtils$renderFirstFrame$1.class, C086K.class, InterfaceC20107513fC.class, C1653430t1G.class, CurPlayVideoRecord.class, C13P7.class, C13P9.class, C13P8.class, C13OS.class, C19889512l8.class, RunnableC19890012lD.class, InterfaceC2266361DgV.class, C1FQE.class, InterfaceC20032613Jp.class, SafetyControlManager$videoPlaySafetyCheck$1.class, C3094011t.class, C0IMV.class, C856620XcH.class, C2266341DgT.class, PrivacyPolicyDialog.class, MobHelper.class, C1115680f1v.class, C1315920kEt.class, TeenModeGuideDialogUtils$observeHomeActivityDestroyed$1.class, C808500Vgr.class, C1670960tTX.class, C1670970tTY.class, MaterialSchemaLauncher.class, MaterialSchemaLauncher.AnonymousClass1.class, C183700gS.class, CPopViewManagerTask$isAsyncExecutable$2.class, AwaitKt.class, AwaitKt.AnonymousClass1.class, ResumeOnCompletion.class, DisposeOnCancel.class, C815890Vsm.class, VcdService.class, C0VLR.class, VcdService$passportApi$2.class, C400101aG.class, C400201aH.class, C808280VgV.class, C808390Vgg.class, C808420Vgj.class, C113200Oh.class, C3250017t.class, C0VM7.class, C1091650ePA.class, C0WV9.class, C20643515jS.class, CPopViewManagerTask$showPopView$1.class};
    }
}
