package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelImpl;
import com.ss.android.ugc.aweme.share.AllSceneShareChannelService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ImageCommentStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0eDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084720eDz extends AbstractC1089880eMJ {
    public final Integer LJII = Integer.valueOf(R.drawable.im_share_function_green_bg);
    public final Integer LJIIIIZZ = Integer.valueOf(R.color.__res_0x7f0610d8);

    @Override // X.AbstractC1089880eMJ
    public final String LJIIIIZZ() {
        return "share_to_daily";
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LIZLLL() {
        return this.LJII;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.im_function_share_to_daily);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.SHARE_TO_STORY.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.im_function_share_to_daily);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String strShareToDailyText;
        String strLJIJJ = FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LJIJJ();
        if (strLJIJJ.length() == 0) {
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService == null || (strShareToDailyText = iExternalService.abTestService().shareToDailyText()) == null) {
                return BrandService.INSTANCE.getString("分享到{social_brand}");
            }
            return strShareToDailyText;
        }
        return strLJIJJ;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZJ() {
        String str;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        Boolean boolValueOf = null;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
            return true;
        }
        C1093580eSH.LIZIZ.getCommonService().LJI();
        C1084410eDU c1084410eDU = C1084410eDU.LIZ;
        Aweme awemeLIZ = this.LIZ.LIZ();
        Integer numValueOf = Integer.valueOf(this.LIZ.LIZJ());
        C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
        if (c1089860eMH2 != null) {
            boolValueOf = Boolean.valueOf(c1089860eMH2.LJIIJJI);
        }
        return c1084410eDU.LIZ(awemeLIZ, numValueOf, boolValueOf).LIZ;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        String str;
        Bundle extras;
        String string;
        ImageCommentStruct imageComemntStruct = this.LIZ.LIZ().getImageComemntStruct();
        if (imageComemntStruct != null) {
            str = imageComemntStruct.commentId;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            DmtToast.makeNeutralToast(this.LIZ.LIZIZ, R.string.__res_0x7f111686).show();
            return true;
        }
        SharePackage sharePackage = this.LIZ.LIZ;
        String str2 = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString("enter_from", "")) != null) {
            str2 = string;
        }
        ALog.i("ShareToStoryFunction", "doForward2StoryWithLoginCheck call");
        if (AccountProxyService.userService().isLogin()) {
            LJIILJJIL();
            return true;
        }
        ALog.i("ShareToStoryFunction", "doForward2StoryWithLoginCheck unLogin");
        AccountProxyService.showLogin(this.LIZ.LIZIZ, str2, "click_forward_to_story", null, new AccountProxyService.OnLoginCallback() { // from class: X.0eDy
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                C1093580eSH.LIZIZ.getCommonService().LJI();
                boolean zLIZIZ = C1084410eDU.LIZ.LIZIZ(this.a.LIZ.LIZ(), Integer.valueOf(this.a.LIZ.LIZJ()));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doForward2StoryWithLoginCheck afterLogin shouldShow = ");
                sb.append(zLIZIZ);
                ALog.i("ShareToStoryFunction", StringBuilderCache.release(sb));
                if (zLIZIZ) {
                    this.a.LJIILJJIL();
                    return;
                }
                Context context = this.a.LIZ.LIZIZ;
                if (!(context instanceof Activity) || context == null) {
                    return;
                }
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Activity activity = (Activity) context;
                String string2 = context.getString(R.string.__res_0x7f111c61);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                duxToastV2.LJFF(activity, new DuxToastContent.DuxToastTextContent(string2), null, new DuxToastCenterLocation(0, 0), 3000, true, false, false);
            }
        });
        return true;
    }

    public final void LJIILJJIL() {
        String str;
        boolean z;
        Bundle extras;
        String string;
        SharePackage sharePackage = this.LIZ.LIZ;
        String str2 = "";
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && (string = extras.getString(ExtraKey.enterFrom.getValue(), "")) != null) {
            str2 = string;
        }
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage2 = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (sharePackage2 != null && context != null) {
            C1089860eMH c1089860eMH = c1088100eJR.LIZLLL;
            if (c1089860eMH != null) {
                str = c1089860eMH.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
                AbstractC1089880eMJ.LJIIL(ShareProxyService.shareService().getMicroShareToStoryChannel(), sharePackage2, context);
                return;
            }
            AllSceneShareChannelService allSceneShareChannelServiceLJIILLIIL = AllSceneShareChannelImpl.LJIILLIIL();
            C1088100eJR c1088100eJR2 = this.LIZ;
            C1089860eMH c1089860eMH2 = c1088100eJR2.LIZLLL;
            if (c1089860eMH2 != null && c1089860eMH2.LJIIJJI) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC1094210eTI interfaceC1094210eTILJIIL = allSceneShareChannelServiceLJIILLIIL.LJIIL(z, str2, sharePackage2, c1088100eJR2.LIZ(), this.LIZ.LIZJ());
            if (interfaceC1094210eTILJIIL == null) {
                C559630LqQ.LJFF("ShareToStoryFunction channel is null", false, false, false, 14);
                return;
            } else {
                AbstractC1089880eMJ.LJIIL(interfaceC1094210eTILJIIL, sharePackage2, context);
                return;
            }
        }
        C559630LqQ.LJFF("ShareToStoryFunction sharePackage or context is null", false, false, false, 14);
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        String str;
        String string;
        String str2;
        Bundle extras;
        C1089860eMH c1089860eMH = this.LIZ.LIZLLL;
        Boolean boolValueOf = null;
        if (c1089860eMH != null) {
            str = c1089860eMH.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
            return true;
        }
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        c1093580eSH.getCommonService().LJI();
        C1084410eDU c1084410eDU = C1084410eDU.LIZ;
        boolean zLIZIZ = c1084410eDU.LIZIZ(this.LIZ.LIZ(), Integer.valueOf(this.LIZ.LIZJ()));
        if (zLIZIZ) {
            SharePackage sharePackage = this.LIZ.LIZ;
            String str3 = "";
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                string = extras.getString("enter_from", "");
            } else {
                string = null;
            }
            c1093580eSH.getCommonService().LJI();
            Aweme awemeLIZ = this.LIZ.LIZ();
            Integer numValueOf = Integer.valueOf(this.LIZ.LIZJ());
            C1089860eMH c1089860eMH2 = this.LIZ.LIZLLL;
            if (c1089860eMH2 != null) {
                boolValueOf = Boolean.valueOf(c1089860eMH2.LJIIJJI);
            }
            boolean z = c1084410eDU.LIZ(awemeLIZ, numValueOf, boolValueOf).LIZ;
            String str4 = ProfileManager.VERSION;
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String aid = this.LIZ.LIZ().getAid();
            if (aid != null) {
                str3 = aid;
            }
            eventMapBuilderNewBuilder.appendParam("from_group_id", str3);
            eventMapBuilderNewBuilder.appendParam("from_aweme_type", this.LIZ.LIZ().getAwemeType());
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_share_button");
            eventMapBuilderNewBuilder.appendParam("enter_from", string);
            eventMapBuilderNewBuilder.appendParam("share_type", UGCMonitor.TYPE_VIDEO);
            eventMapBuilderNewBuilder.appendParam("is_enable", str2);
            if (!Intrinsics.areEqual(this.LIZ.LIZ().getAuthorUid(), AccountProxyService.userService().getCurUserId())) {
                str4 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_own_video", str4);
            eventMapBuilderNewBuilder.appendParam("share_to_story_type", c1093580eSH.LJFF().LJIIIIZZ(this.LIZ.LIZ()));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("show_share_to_diary", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.ShareToStoryFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.ShareToStoryFunction", "mobShowForwardEntrance", "()V", "0");
        }
        return zLIZIZ;
    }
}
