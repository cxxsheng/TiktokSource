package X;

import Y.AComparatorS78S0000000_25;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bd.im.model.share.MobParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.hardware.Hardware;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.im.platform.aweme.ug.IShareAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMBanFloatingTipSetting;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbImShareCandidateReduceExp;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareGroupParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareIconFlipExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMSharePanelAddFlow;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.IMShareVideoSupportMarkTimeReceiverSwitch;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelFragment;
import com.ss.android.ugc.aweme.im.share.group.CreateGroupShareDialog;
import com.ss.android.ugc.aweme.praise.PraiseDialogSpi;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.WebSharePackage;
import com.ss.android.ugc.aweme.share.MobEventMap;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.action.QrCodeSharePlatformAction;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.LongVideoSharePackage;
import com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage;
import com.ss.android.ugc.aweme.share.service.IShareUtilService;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y5C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1848070y5C implements IShareAbility {
    public static final C1848070y5C LIZ = new C1848070y5C();
    public static final int LIZIZ = ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey();
    public static final String LIZJ = "group_invite_panel";
    public static final String LIZLLL = "share_im_load_time";

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getKEY_COLLECTION_ID() {
        return "collection_id";
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getKEY_TAB_ID() {
        return "multitab_select_tabid";
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getREPLAY_ID() {
        return "replay_id";
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getGroupSharePackage_ENTER_METHOD() {
        return LIZJ;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final int getLANDSCAPE_UI_TYPE_V2() {
        return LIZIZ;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getSHARE_IM_LOAD_TIME() {
        return LIZLLL;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean enableElderMode() {
        return C20647415k5.LIZIZ.enableElderMode();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean enableMarkTimeShare() {
        return IMShareVideoSupportMarkTimeExp.LIZ();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final int getActionCacheCount() {
        return C1088190eJa.LIZIZ.getActionCacheCount();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final int getFriendCacheCount() {
        return C1088190eJa.LIZIZ.getFriendCacheCount();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getMicroGameScene() {
        return C12KL.LIZ();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final IMContact getSharePanelFlowContact() {
        return C1846690y2y.LIZIZ.getSharePanelFlowContact();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isMarkTimeShareReceiverEnable() {
        return IMShareVideoSupportMarkTimeReceiverSwitch.LIZ();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isSharePanelFlowFollowRecent() {
        return IMSharePanelAddFlow.LIZ();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void contactIsNull() {
        C1089900eML.f2932m = true;
        C1089900eML.a.LIZ();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isDialogB() {
        return ShareExperimentImpl.LJIILIIL().isDialogB();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean needCheckReport() {
        if (C1089900eML.c > 0) {
            return true;
        }
        return false;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean supportAutoSelectContact() {
        return IMShareIconFlipExp.LIZ().LIZ();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final List<String> getRecentShareGroupsList() {
        IMChatShareHelper.LIZ.getClass();
        IMKevaConfig.Companion.getClass();
        List<String> recentShareGroupConvIdList = C1750190vXK.LIZ().getRecentShareGroupConvIdList();
        if (recentShareGroupConvIdList == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return recentShareGroupConvIdList;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final float getBigFontScale() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ == null || (fontMode = iLargeFontModeServiceLIZ.getFontMode()) == null) {
            return 1.0f;
        }
        float fontScale = fontMode.getFontScale();
        if (fontScale > 1.15f) {
            return 1.3f;
        }
        if (fontScale <= 1.0f) {
            return 1.0f;
        }
        return 1.15f;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isShareImBan() {
        List<Long> listLJ;
        if (((C1846110y22) IMBanFloatingTipSetting.LIZIZ.getValue()).LIZ()) {
            C970330bFU c970330bFULIZ = ImBanInfoManager.LIZ();
            if (c970330bFULIZ != null) {
                listLJ = c970330bFULIZ.LJ();
            } else {
                listLJ = null;
            }
            if (C1748690vUu.LIZIZ(listLJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void onContactLoadEnd() {
        if (C1089900eML.c > 0 && C1089900eML.e > 0) {
            C1089900eML.f = SystemClock.uptimeMillis();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickStartTime=");
        sb.append(C1089900eML.c);
        sb.append(", startContactLoadTime=");
        sb.append(C1089900eML.e);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void onContactRendEnd() {
        if (C1089900eML.c > 0 && C1089900eML.f > 0) {
            C1089900eML.g = SystemClock.uptimeMillis();
            C1089900eML.a.LIZ();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clickStartTime=");
        sb.append(C1089900eML.c);
        sb.append(", contactLoadEndTime=");
        sb.append(C1089900eML.f);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void onStartContactLoad() {
        if (C1089900eML.c <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadStartTime=");
            sb.append(C1089900eML.c);
            sb.append(", startShowPanelTime=");
            sb.append(C1089900eML.d);
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        C1089900eML.e = SystemClock.uptimeMillis();
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isAwemeSharePackage(SharePackage sharePackage) {
        return sharePackage instanceof AwemeSharePackage;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isLiveSharePackage(SharePackage sharePackage) {
        return sharePackage instanceof LiveSharePackage;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isMiniLunaSharePackage(SharePackage sharePackage) {
        return sharePackage instanceof MiniLunaSharePackage;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void enterLikeList(int i) {
        PraiseDialogSpi.LIZIZ().enterLikeList(i);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isLongVideoSharePackage(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return sharePackage instanceof LongVideoSharePackage;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isWebSharePackage(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return sharePackage instanceof WebSharePackage;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void tryShowLikeDialog(Context context) {
        PraiseDialogSpi.LIZIZ().tryShowLikeDialog(context);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Aweme extractAwemeFromSharePackage(SharePackage sharePackage) {
        return ShareUtilImpl.LJJJLIIL().extractAwemeFromSharePackage(sharePackage);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getChannelForIncentive(int i) {
        ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
        if (shareServiceLIZIZ != null) {
            return shareServiceLIZIZ.getChannelForIncentive(i);
        }
        return null;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Map<String, String> getExtraLogParams(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return C20655115lK.LIZIZ(sharePackage);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final String getExtraMobEventMapForChannelClick(SharePackage sharePackage) {
        MobEventMap mobEventMapLIZJ;
        if (sharePackage != null && (mobEventMapLIZJ = C20655115lK.LIZJ(sharePackage)) != null) {
            return mobEventMapLIZJ.getUgChannelClick();
        }
        return null;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Object getShareCallbackInMiniLunaSharePackage(SharePackage sharePackage) {
        MiniLunaSharePackage miniLunaSharePackage;
        if (!(sharePackage instanceof MiniLunaSharePackage) || (miniLunaSharePackage = (MiniLunaSharePackage) sharePackage) == null) {
            return null;
        }
        return miniLunaSharePackage.c;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isContactListContainFlow(List<? extends IMContact> list) {
        return IMProxy.get().getShareService().isContactListContainFlow(list);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final boolean isFlowContact(IMContact iMContact) {
        return IMProxy.get().getShareService().isFlowContact(iMContact);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void recordLastShareType(String shareType) {
        Intrinsics.checkNotNullParameter(shareType, "shareType");
        ShareUtilImpl.LJJJLIIL().recordLastShareType(shareType);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void screenStart(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C20648415kF.LJFF(eventName);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Boolean isLiveAnnounceBullet(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        boolean z;
        if (!(sharePackage instanceof LiveSharePackage) || (liveSharePackage = (LiveSharePackage) sharePackage) == null) {
            return null;
        }
        if (liveSharePackage.a.getShareSubScene() == ShareSubScene.LiveAnnouncement) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final C1848080y5D extractLiveFromSharePackage(SharePackage sharePackage) {
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        if (sharePackage == null) {
            sharePackage = null;
        }
        ShareParams shareParamsExtractLiveFromSharePackage = iShareUtilServiceLJJJLIIL.extractLiveFromSharePackage(sharePackage);
        if (shareParamsExtractLiveFromSharePackage == null) {
            return null;
        }
        C1848080y5D c1848080y5D = new C1848080y5D();
        c1848080y5D.LIZ.putAll(shareParamsExtractLiveFromSharePackage.getExtraParams());
        c1848080y5D.LIZIZ.putAll(shareParamsExtractLiveFromSharePackage.getExtras());
        return c1848080y5D;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final List<IMContact> getMixRecentShareList(boolean z) {
        IMChatShareHelper.LIZ.getClass();
        List<C1845030y0I> listLIZJ = C1845010y0G.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (C1845030y0I c1845030y0I : listLIZJ) {
            String strLJ = c1845030y0I.LJ();
            String strLIZIZ = c1845030y0I.LIZIZ();
            ArrayList arrayList2 = new ArrayList();
            IMContact iMContactLIZLLL = C1839710xri.LIZ.LIZLLL(strLJ, c1845030y0I.LIZ(), z, arrayList2, strLIZIZ);
            if (iMContactLIZLLL != null) {
                arrayList.add(iMContactLIZLLL);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Pair<List<IMContact>, List<Long>> getMixRecentShareListV2(boolean z) {
        IMChatShareHelper.LIZ.getClass();
        List<C1845030y0I> listLIZJ = C1845010y0G.LIZJ();
        if (listLIZJ == null) {
            listLIZJ = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (C1845030y0I c1845030y0I : listLIZJ) {
            String strLJ = c1845030y0I.LJ();
            String strLIZIZ = c1845030y0I.LIZIZ();
            ArrayList arrayList3 = new ArrayList();
            IMContact iMContactLIZLLL = C1839710xri.LIZ.LIZLLL(strLJ, c1845030y0I.LIZ(), z, arrayList3, strLIZIZ);
            if (iMContactLIZLLL == null) {
                String strLIZIZ2 = c1845030y0I.LIZIZ();
                if (strLIZIZ2 != null && strLIZIZ2.length() != 0 && c1845030y0I.LIZJ() == 2) {
                    try {
                        arrayList2.add(Long.valueOf(Long.parseLong(strLIZIZ2)));
                    } catch (Exception unused) {
                        IMLog2.LIZJ(IMModuleTag.NEW_SHARE_PANEL, "convId error");
                    }
                }
            } else {
                arrayList.add(iMContactLIZLLL);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final List<IMContact> getRecentShareUserWithShareTimes(boolean z) {
        IMContact iMContactLIZ;
        IMChatShareHelper.LIZ.getClass();
        List<C1845040y0J> listLIZLLL = C1845010y0G.LIZLLL(Boolean.valueOf(z));
        if (listLIZLLL == null) {
            listLIZLLL = CollectionsKt__CollectionsKt.emptyList();
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZLLL, new AComparatorS78S0000000_25(87));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSortedWith) {
            C1845040y0J c1845040y0J = (C1845040y0J) obj;
            if (z) {
                if (c1845040y0J.LIZ() != null) {
                    arrayList.add(obj);
                }
            } else if (c1845040y0J.LIZLLL() >= AbImShareCandidateReduceExp.LIZ().LIZIZ()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1845040y0J c1845040y0J2 = (C1845040y0J) it.next();
            Intrinsics.checkNotNullParameter(c1845040y0J2, "<this>");
            if (C1748690vUu.LIZ(c1845040y0J2.LIZJ())) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZIZ = c1845040y0J2.LIZJ();
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "RecommendDataSource";
                iMContactLIZ = IMUserRepository.LJIILJJIL(userRequestParam, null);
            } else {
                iMContactLIZ = C1839710xri.LIZ.LIZ(c1845040y0J2.LIZ(), C710302jC.LIZIZ());
            }
            if (iMContactLIZ != null) {
                arrayList2.add(iMContactLIZ);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0162  */
    @Override // com.im.platform.aweme.ug.IShareAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addVideoMsgResponseMobParams(X.InterfaceC1842810xwi r14) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848070y5C.addVideoMsgResponseMobParams(X.0xwi):void");
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void setSharePanelImage(RemoteImageView remoteImageView, SharePackage sharePackage) {
        ShareUtilImpl.LJJJLIIL().LJJJJL(remoteImageView, sharePackage);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final UrlModel getAwemeCover(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ShareServiceImpl.LIZIZ().getAwemeCover(context, aweme);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void resizeTextSizeForLargeFontMode(TextView textView, Float f) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        C20647315k4.LIZJ(textView, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void executeSharePlatformQRCodeAction(Context context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        new QrCodeSharePlatformAction(42, sharePackage, null, 0 == true ? 1 : 0, 12).execute(context, sharePackage);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Boolean needDownloadAction(Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ShareExtService shareExtServiceExtService = ShareProxyService.extService();
        if (shareExtServiceExtService != null) {
            return Boolean.valueOf(shareExtServiceExtService.needDownloadAction(aweme, ""));
        }
        return null;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Dialog openSharePanel(FragmentActivity activity, C1089860eMH sharePanelConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(sharePanelConfig, "sharePanelConfig");
        SharePanelFragment.Companion.getClass();
        return C1089870eMI.LIZ(activity, sharePanelConfig);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void saveImgFileName(Context context, String command) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(command, "command");
        ShareUtilImpl.LJJJLIIL().saveImgFileName(context, command);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void fillLogParams(SharePackage sharePackage, Map<String, String> params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        ShareParams shareParamsExtractLiveFromSharePackage = ShareUtilImpl.LJJJLIIL().extractLiveFromSharePackage(sharePackage);
        if (shareParamsExtractLiveFromSharePackage != null && shareParamsExtractLiveFromSharePackage.getLogExtraParams() != null) {
            HashMap<String, String> logExtraParams = shareParamsExtractLiveFromSharePackage.getLogExtraParams();
            Intrinsics.checkNotNullExpressionValue(logExtraParams, "getLogExtraParams(...)");
            params.putAll(logExtraParams);
            if (shareParamsExtractLiveFromSharePackage.getShareSubScene() == ShareSubScene.LiveQuickShot) {
                str = "pic";
            } else if (shareParamsExtractLiveFromSharePackage.getShareSubScene() == ShareSubScene.LiveQuickRecord) {
                str = UGCMonitor.TYPE_VIDEO;
            } else {
                str = "link";
            }
            params.put("share_type", str);
        }
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void openMicroGame(Context context, String schema, String location) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(location, "location");
        C12KL.LIZIZ(context, schema, location);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void downloadSticker(Context context, String stickerId, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        InterfaceC1342010kuy interfaceC1342010kuyLIZIZ = ShareExtServiceImpl.LJJIJL().LIZIZ(context, "share_card", null);
        interfaceC1342010kuyLIZIZ.setEnterFrom("chat");
        C688270QsQ.LIZ = "chat";
        C688270QsQ.LIZIZ = "chat_sticker_shoot";
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(stickerId);
        interfaceC1342010kuyLIZIZ.LJJIII(arrayList, null, true, true, false, z, null, null);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void parseLiveShareMediaPath(SharePackage sharePackage, Function1<? super String, Unit> pictureCallback, Function1<? super String, Unit> videoCallback) {
        Intrinsics.checkNotNullParameter(pictureCallback, "pictureCallback");
        Intrinsics.checkNotNullParameter(videoCallback, "videoCallback");
        ShareParams shareParamsExtractLiveFromSharePackage = ShareUtilImpl.LJJJLIIL().extractLiveFromSharePackage(sharePackage);
        if (shareParamsExtractLiveFromSharePackage != null) {
            if (shareParamsExtractLiveFromSharePackage.getShareSubScene() == ShareSubScene.LiveQuickShot) {
                pictureCallback.invoke(shareParamsExtractLiveFromSharePackage.getExtras().getString("quickShotPath"));
            } else {
                if (shareParamsExtractLiveFromSharePackage.getShareSubScene() != ShareSubScene.LiveQuickRecord) {
                    return;
                }
                videoCallback.invoke(shareParamsExtractLiveFromSharePackage.getExtras().getString("quickRecordPath"));
            }
        }
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void showSocialActionsPanel(Aweme aweme, Context context, Fragment fragment, String from) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(from, "from");
        C1090860eNt c1090860eNt = new C1090860eNt(context, aweme, fragment, from);
        Bundle bundle = c1090860eNt.LJII;
        if (bundle != null) {
            bundle.putInt("dialog_style", R.style.__res_0x7f1208c6);
        }
        ShareProxyService.shareService().showSocialActionsPanel(c1090860eNt);
        if (ShareExtServiceImpl.LJJIJL().LJIIJJI()) {
            AhaUtil.Companion.getClass();
            Hardware.LIZ.vibrate().getClass();
            C559490LqC.LIZIZ(35L);
        }
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void resizeViewWidthOrHeight(View view, Integer num, Integer num2, Integer num3, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        C20647315k4.LIZLLL(view, num, num2, num3, z);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final SharePackage parseAweme(Context activity, Aweme aweme, int i, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return ShareServiceImpl.LIZIZ().parseAweme(activity, aweme, i, str, str2);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void showCreateGroupShareQrCodeDialog(Context context, Object obj, Object obj2, Object obj3, Function0<Unit> function0) {
        com.ss.android.ugc.aweme.im.service.model.ShareParams shareParams;
        CreateGroupParams createGroupParams;
        Intrinsics.checkNotNullParameter(context, "context");
        ChatEnterParams chatEnterParams = null;
        if (obj instanceof com.ss.android.ugc.aweme.im.service.model.ShareParams) {
            shareParams = (com.ss.android.ugc.aweme.im.service.model.ShareParams) obj;
        } else {
            shareParams = null;
        }
        if (obj2 instanceof CreateGroupParams) {
            createGroupParams = (CreateGroupParams) obj2;
        } else {
            createGroupParams = null;
        }
        if (obj3 instanceof ChatEnterParams) {
            chatEnterParams = (ChatEnterParams) obj3;
        }
        if (shareParams == null && createGroupParams == null && chatEnterParams == null) {
            return;
        }
        CreateGroupShareDialog.Companion.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CreateGroupShareDialog(context, shareParams, createGroupParams, chatEnterParams, function0));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r2
      0x003e: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:7:0x0032, B:9:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0041 A[PHI: r1 r2
      0x0041: PHI (r1v1 java.lang.String) = (r1v3 java.lang.String), (r1v5 java.lang.String) binds: [B:11:0x003f, B:9:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x0041: PHI (r2v1 java.lang.String) = (r2v3 java.lang.String), (r2v4 java.lang.String) binds: [B:11:0x003f, B:9:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034 A[PHI: r2
      0x0034: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v6 java.lang.String) binds: [B:7:0x0032, B:5:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.im.platform.aweme.ug.IShareAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void startRecordMVTemplate(android.app.Activity r7, java.lang.String r8, java.lang.String r9, java.lang.Integer r10, java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            r6 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            java.lang.String r0 = "mv_id"
            com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.put(r1, r0, r8)
            java.lang.String r0 = "mv_loki_id"
            com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.put(r1, r0, r9)
            java.lang.String r0 = "mv_type"
            com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt.put(r1, r0, r10)
            com.ss.android.ugc.aweme.share.ShareExtService r0 = com.ss.android.ugc.aweme.share.ShareExtServiceImpl.LJJIJL()
            X.0kqx r5 = r0.LIZJ(r7, r1)
            X.0keu r4 = new X.0keu
            java.lang.String r3 = ""
            if (r11 == 0) goto L31
            java.lang.String r0 = "shoot_way"
            java.lang.Object r2 = r11.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L34
        L31:
            r2 = r3
            if (r11 == 0) goto L3e
        L34:
            java.lang.String r0 = "enter_from"
            java.lang.Object r1 = r11.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L41
        L3e:
            r1 = r3
            if (r11 == 0) goto L4c
        L41:
            java.lang.String r0 = "enter_method"
            java.lang.Object r0 = r11.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L4c
            r3 = r0
        L4c:
            r4.<init>(r2, r1, r3)
            r5.LIZ(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1848070y5C.startRecordMVTemplate(android.app.Activity, java.lang.String, java.lang.String, java.lang.Integer, java.util.Map):void");
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final Dialog showMultiImageSelectionDialog(Activity activity, CharSequence title, CharSequence btnStr, String enterFrom, Aweme aweme, List<Integer> list, Function1<? super List<ImageUrlStruct>, Unit> onSaveListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(btnStr, "btnStr");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(onSaveListener, "onSaveListener");
        IShareUtilService iShareUtilServiceLJJJLIIL = ShareUtilImpl.LJJJLIIL();
        if (iShareUtilServiceLJJJLIIL != null) {
            return iShareUtilServiceLJJJLIIL.showMultiImageSelectionDialog(activity, title, btnStr, enterFrom, aweme, list, onSaveListener);
        }
        return null;
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void shareEmojiResource(Activity activity, long j, String displayName, String showIconUrl, String enterFrom, String authorId, String scene, String chatType, String desc) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(showIconUrl, "showIconUrl");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(desc, "desc");
        ShareProxyService.shareService().shareEmojiResource(activity, j, displayName, showIconUrl, enterFrom, authorId, scene, chatType, desc);
    }

    @Override // com.im.platform.aweme.ug.IShareAbility
    public final void shareGroup(Activity activity, String str, String str2, InterfaceC1093910eSo interfaceC1093910eSo, boolean z, String str3, String str4, boolean z2, String str5, Object obj) {
        MobParams mobParams;
        ShareGroupParams shareGroupParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ShareService shareService = ShareProxyService.shareService();
        if (interfaceC1093910eSo instanceof MobParams) {
            mobParams = (MobParams) interfaceC1093910eSo;
        } else {
            mobParams = null;
        }
        if (obj instanceof ShareGroupParams) {
            shareGroupParams = (ShareGroupParams) obj;
        } else {
            shareGroupParams = null;
        }
        shareService.shareGroup(activity, str, str2, mobParams, z, str3, str4, z2, str5, shareGroupParams);
    }
}
