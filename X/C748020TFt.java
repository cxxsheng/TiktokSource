package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.privacy.publish.RemoveShortCutPublishDownloadTypeAssignment;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.setting.EnterInfiniBlockUtil;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.utils.CreativePaymentEntranceShowUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.extention.ChargeContentModelExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0TFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748020TFt implements InterfaceC747200TCp {
    public static final C748020TFt LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C19511611Ff LIZJ;
    public static final C19511611Ff LIZLLL;
    public static final C19511611Ff LJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C748020TFt.class, "nonPublicAwemeShowDownloadGuide", "getNonPublicAwemeShowDownloadGuide()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C748020TFt.class, "nonPublicAwemeShowDuetGuide", "getNonPublicAwemeShowDuetGuide()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C748020TFt.class, "nonPublicAwemeShowShareGuide", "getNonPublicAwemeShowShareGuide()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new C748020TFt();
        LIZJ = new C19511611Ff(10, "NON_PUBLIC_AWEME_CAN_DOWNLOAD_GUIDE", null, true);
        LIZLLL = new C19511611Ff(10, "NON_PUBLIC_AWEME_CAN_DUET_GUIDE", null, true);
        LJ = new C19511611Ff(10, "NON_PUBLIC_AWEME_CAN_SHARE_GUIDE", null, true);
    }

    public static boolean LJIJ(BaseShortVideoContext baseShortVideoContext) {
        if (!AccountProxyService.userService().getCurUser().isSecret() && LJIIZILJ(baseShortVideoContext)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC747200TCp
    public final void LIZLLL(BaseShortVideoContext baseShortVideoContext) throws NumberFormatException {
        if (baseShortVideoContext == null) {
            return;
        }
        baseShortVideoContext.getEditPermissionModel().setDuetType(null);
        baseShortVideoContext.getEditPermissionModel().setShareToDailyType(null);
        baseShortVideoContext.getEditPermissionModel().setDownloadType(null);
    }

    public static boolean LJIILLIIL(Aweme aweme) {
        if (!AccountProxyService.userService().getCurUser().isSecret()) {
            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
            if (!privacyPermissionService.LIZ(aweme) && !privacyPermissionService.LJII(aweme) && !privacyPermissionService.LJJIJIL(aweme) && !privacyPermissionService.LJIIJJI(aweme) && !privacyPermissionService.LJJIJIIJIL(aweme) && !privacyPermissionService.LJIJI(aweme)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static boolean LJIIZILJ(BaseShortVideoContext model) {
        Intrinsics.checkNotNullParameter(model, "model");
        boolean z = !C0TDB.LJIIIIZZ(model);
        boolean z2 = !C0TDB.LJIIJ(model, new Integer[]{146});
        if (AccountProxyService.userService().getCurUser().isSecret() || (z && z2)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LJ(BaseShortVideoContext baseShortVideoContext) {
        boolean z = false;
        if (baseShortVideoContext == null) {
            return false;
        }
        if (AccountProxyService.userService().getCurUser().isGovMediaVip() || ((LJIIZILJ(baseShortVideoContext) && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) || ChargeContentModelExtKt.isPaidToWatchEnabled(baseShortVideoContext.getPublishModel().getChargeInfo()))) {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LJIIJJI(BaseShortVideoContext baseShortVideoContext) {
        if (baseShortVideoContext == null) {
            return false;
        }
        if (AccountProxyService.userService().getCurUser().isSecret()) {
            SharePrefCache.inst().setVideoSyncOpenSync().LIZLLL(Boolean.FALSE, false);
        }
        if (LJIIZILJ(baseShortVideoContext) && !baseShortVideoContext.isXGUpdatedUserPublishVideo()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LJIILJJIL(BaseShortVideoContext baseShortVideoContext) {
        boolean z = false;
        if (baseShortVideoContext == null) {
            return false;
        }
        Boolean bool = AccountProxyService.userService().getCurUser().allowShare;
        if ((bool != null && !bool.booleanValue()) || ((LJIIZILJ(baseShortVideoContext) && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) || ChargeContentModelExtKt.isPaidToWatchEnabled(baseShortVideoContext.getPublishModel().getChargeInfo()))) {
            z = true;
        }
        return !z;
    }

    @Override // X.InterfaceC747200TCp
    public final boolean LIZJ(BaseShortVideoContext baseShortVideoContext) {
        boolean z = false;
        if (baseShortVideoContext == null) {
            return false;
        }
        if (((Boolean) RemoveShortCutPublishDownloadTypeAssignment.LIZ.getValue()).booleanValue()) {
            if ((LJIIZILJ(baseShortVideoContext) && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) || ChargeContentModelExtKt.isPaidToWatchEnabled(baseShortVideoContext.getPublishModel().getChargeInfo())) {
                z = true;
            }
            return !z;
        }
        if (baseShortVideoContext.getPublishModel().isFromShortCutPublish() || ((LJIIZILJ(baseShortVideoContext) && !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) || ChargeContentModelExtKt.isPaidToWatchEnabled(baseShortVideoContext.getPublishModel().getChargeInfo()))) {
            z = true;
        }
        return !z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC747200TCp
    public final boolean LIZIZ(BaseShortVideoContext baseShortVideoContext) {
        boolean z;
        String contentType;
        EditReportModel editReportModel;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        boolean zLJIIIIZZ = ((C0VMG) AccountProxyService.bindService()).LJIIIIZZ();
        boolean zIsSecret = AccountProxyService.userService().getCurUser().isSecret();
        boolean zLJJLIIIJ = PrivacyPermissionService.LIZIZ.LJJLIIIJ();
        boolean z2 = false;
        if (baseShortVideoContext != null && baseShortVideoContext.isDynamicRecorder()) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        if (baseShortVideoContext != null && (editReportModel = baseShortVideoContext.getEditReportModel()) != null) {
            contentType = editReportModel.getContentType();
        } else {
            contentType = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(contentType, EnterInfiniBlockUtil.LIVE_HIGHLIGHT);
        VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isBindTT=");
        sb.append(zLJIIIIZZ);
        sb.append(", isSecret=");
        sb.append(zIsSecret);
        sb.append(", isSyncSettingDisabled=");
        sb.append(zLJJLIIIJ);
        sb.append(", isNotDynamicRecorder=");
        sb.append(z3);
        videoSyncModel.videoSyncStatusLog("PublishAdvanceSettingManager isSyncOpen onDefault", StringBuilderCache.release(sb));
        if (zLJIIIIZZ && !zIsSecret && !zLJJLIIIJ && z3 && !zAreEqual) {
            z2 = true;
        }
        callResult.value = Boolean.valueOf(z2);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.InterfaceC747200TCp
    public final void LJIIJ(float f, CommonItemView videoSyncItem) {
        Intrinsics.checkNotNullParameter(videoSyncItem, "videoSyncItem");
        if (!(videoSyncItem instanceof CommonItemView)) {
            return;
        }
        videoSyncItem.setAlpha(f);
    }

    @Override // X.InterfaceC747200TCp
    public final void LIZ(BaseShortVideoContext videoPublishEditModel, CommonItemView videoSyncItem) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(videoSyncItem, "videoSyncItem");
        if (LIZIZ(videoPublishEditModel)) {
            if (!LJIIJJI(videoPublishEditModel)) {
                VideoSyncModel.INSTANCE.videoSyncStatusLog("ShareModel_isSyncOpen", "2>>> isSyncOpen:false");
                videoPublishEditModel.getShareModel().setSyncOpen(false);
                LJIIJ(0.5f, videoSyncItem);
                return;
            }
            LJIIJ(1.0f, videoSyncItem);
        }
    }

    @Override // X.InterfaceC747200TCp
    public final void LJI(BaseShortVideoContext videoPublishEditModel, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        String str2 = "3";
        if (!LIZJ(videoPublishEditModel)) {
            videoPublishEditModel.getEditPermissionModel().setDownloadType("3");
            return;
        }
        C748030TFu publishKevaProxy = ((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy();
        if (!z) {
            str = "3";
        } else {
            str = "0";
        }
        publishKevaProxy.LJIIIIZZ(str);
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        if (z) {
            str2 = "0";
        }
        editPermissionModel.setDownloadType(str2);
    }

    @Override // X.InterfaceC747200TCp
    public final String LJIIIZ(Context context, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (baseShortVideoContext == null) {
            String string = context.getString(R.string.__res_0x7f116c09);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!LJIILJJIL(baseShortVideoContext)) {
            String string2 = context.getString(R.string.__res_0x7f116c7b);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        if (Intrinsics.areEqual(baseShortVideoContext.getEditPermissionModel().getShareToDailyType(), "0")) {
            String string3 = context.getString(R.string.__res_0x7f116c09);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (Intrinsics.areEqual(baseShortVideoContext.getEditPermissionModel().getShareToDailyType(), "3")) {
            String string4 = context.getString(R.string.__res_0x7f116c08);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        String string5 = context.getString(R.string.__res_0x7f116c7b);
        Intrinsics.checkNotNull(string5);
        return string5;
    }

    @Override // X.InterfaceC747200TCp
    public final String LJIILIIL(Context context, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (baseShortVideoContext == null) {
            String string = context.getString(R.string.__res_0x7f116c09);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!LJ(baseShortVideoContext)) {
            String string2 = context.getString(R.string.__res_0x7f116c7b);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.LJJII(baseShortVideoContext.getEditPermissionModel().getDuetType())) {
            String string3 = context.getString(R.string.__res_0x7f116c09);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (privacyPermissionService.LJJJJJL(baseShortVideoContext.getEditPermissionModel().getDuetType())) {
            String string4 = context.getString(R.string.__res_0x7f116c08);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        String string5 = context.getString(R.string.__res_0x7f116c7b);
        Intrinsics.checkNotNull(string5);
        return string5;
    }

    @Override // X.InterfaceC747200TCp
    public final void LJIIIIZZ(BaseShortVideoContext videoPublishEditModel, String str) {
        boolean zOptBoolean;
        boolean z;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        if (LIZIZ(videoPublishEditModel) && !videoPublishEditModel.getShareModel().isSyncOpen()) {
            boolean zLJIIJJI = LIZ.LJIIJJI(videoPublishEditModel);
            Boolean cache = SharePrefCache.inst().setVideoSyncOpenSync().getCache();
            if (str != null) {
                try {
                    zOptBoolean = new JSONObject(str).optBoolean("is_sync_xigua", false);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.pub50", "gsytyfkv", "org/json/JSONException", ProfileManager.VERSION);
                }
            } else {
                zOptBoolean = false;
            }
            VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
            videoSyncModel.videoSyncStatusLog("ShareModel_isSyncOpen", "1>>> isEnableSync:" + zLJIIJJI + " syncCache:" + cache + " isVideoCutSync:" + zOptBoolean);
            EditShareModel shareModel = videoPublishEditModel.getShareModel();
            if (zLJIIJJI && (cache.booleanValue() || zOptBoolean)) {
                z = true;
            } else {
                z = false;
            }
            shareModel.setSyncOpen(z);
            videoSyncModel.videoSyncStatusLog("OpenSync", "5>>>" + videoPublishEditModel.getShareModel().isSyncOpen());
            videoSyncModel.setIsOpenSync(videoPublishEditModel.getShareModel().isSyncOpen());
            SharePrefCache.inst().setVideoSyncOpenSync().LIZLLL(Boolean.valueOf(videoPublishEditModel.getShareModel().isSyncOpen()), false);
        }
    }

    @Override // X.InterfaceC747200TCp
    public final void LJII(BaseShortVideoContext baseShortVideoContext, FragmentActivity context, View advanceSettingItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(advanceSettingItem, "advanceSettingItem");
        if (!(advanceSettingItem instanceof CommonItemView)) {
            return;
        }
        CommonItemView commonItemView = (CommonItemView) advanceSettingItem;
        commonItemView.setLeftIcon(R.drawable.__res_0x7f085194);
        if (!((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LIZIZ() && C0G0D.LIZLLL(CreativePaymentEntranceShowUtils.getEntrance())) {
            commonItemView.LJIILJJIL(R.drawable.__res_0x7f08345e, context.getString(R.string.__res_0x7f116c12));
        } else {
            commonItemView.LJIILJJIL(R.drawable.__res_0x7f08345e, "");
        }
    }

    @Override // X.InterfaceC747200TCp
    public final void LJIIL(BaseShortVideoContext videoPublishEditModel, CommonItemView advanceSettingItem, CommonItemView videoSyncItem) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        Intrinsics.checkNotNullParameter(videoSyncItem, "videoSyncItem");
        if (!(videoSyncItem instanceof CommonItemView)) {
            return;
        }
        if (!LJ(videoPublishEditModel)) {
            videoPublishEditModel.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
        }
        if (LJIJ(videoPublishEditModel)) {
            videoPublishEditModel.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
        }
        if (!LJIILJJIL(videoPublishEditModel)) {
            videoPublishEditModel.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
        }
        if (LJIJ(videoPublishEditModel)) {
            videoPublishEditModel.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
        }
        if (!LIZJ(videoPublishEditModel)) {
            videoPublishEditModel.getEditPermissionModel().setDownloadType("3");
        }
        if (LJIJ(videoPublishEditModel)) {
            videoPublishEditModel.getEditPermissionModel().setDownloadType("3");
        }
        LIZ(videoPublishEditModel, videoSyncItem);
        if (advanceSettingItem instanceof CommonItemView) {
            boolean zLJIIJ = C0TDB.LJIIJ(videoPublishEditModel, new Integer[]{2});
            if (C0TDB.LJFF(videoPublishEditModel, null) || zLJIIJ) {
                Intrinsics.checkNotNullParameter(advanceSettingItem, "advanceSettingItem");
                if (Intrinsics.areEqual(advanceSettingItem.getTextRight(), advanceSettingItem.getContext().getString(R.string.__res_0x7f116c76))) {
                    advanceSettingItem.LJFF();
                    advanceSettingItem.LJIILJJIL(R.drawable.__res_0x7f08345e, "");
                }
            }
        }
    }

    public final void LJIILL(BaseShortVideoContext videoPublishEditModel, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        if (videoPublishEditModel.getEditPermissionModel().getShareToDailyType() == null) {
            if (!LJIILJJIL(videoPublishEditModel)) {
                videoPublishEditModel.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
                return;
            }
            if (LJIIZILJ(videoPublishEditModel)) {
                if (PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
                    if (AccountProxyService.userService().getCurUser().isSecret()) {
                        videoPublishEditModel.getEditPermissionModel().setShareToDailyType(((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LIZ());
                        return;
                    } else {
                        videoPublishEditModel.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
                        return;
                    }
                }
                videoPublishEditModel.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
                return;
            }
            videoPublishEditModel.getEditPermissionModel().setShareToDailyType(((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LJIIIZ());
            return;
        }
        if (z || !PrivacyPermissionService.LIZIZ.isVisibleAndPermissionDecoupled()) {
            return;
        }
        if (AccountProxyService.userService().getCurUser().isSecret()) {
            videoPublishEditModel.getEditPermissionModel().setShareToDailyType(((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LIZ());
        } else {
            if (!LJIIZILJ(videoPublishEditModel)) {
                return;
            }
            if (videoPublishEditModel.fromDraft() && !z2) {
                return;
            }
            videoPublishEditModel.getEditPermissionModel().setShareToDailyType(ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC747200TCp
    public final void LJFF(BaseShortVideoContext videoPublishEditModel, boolean z, boolean z2, String str) {
        boolean z3;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "videoPublishEditModel");
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (privacyPermissionService.isVisibleAndPermissionDecoupled() && (AccountProxyService.userService().getCurUser().isSecret() || AccountProxyService.userService().getCurUser().isGovMediaVip())) {
            z3 = true;
            LJIILL(videoPublishEditModel, z, z2);
        } else {
            z3 = false;
        }
        if (videoPublishEditModel.getEditPermissionModel().getDuetType() == null) {
            if (!LJ(videoPublishEditModel)) {
                videoPublishEditModel.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
            } else if (LJIIZILJ(videoPublishEditModel)) {
                if (privacyPermissionService.isVisibleAndPermissionDecoupled() && AccountProxyService.userService().getCurUser().isSecret()) {
                    videoPublishEditModel.getEditPermissionModel().setDuetType(((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LJFF());
                } else {
                    videoPublishEditModel.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
                }
            } else {
                videoPublishEditModel.getEditPermissionModel().setDuetType("0");
            }
        } else if (!z && privacyPermissionService.isVisibleAndPermissionDecoupled()) {
            if (AccountProxyService.userService().getCurUser().isSecret()) {
                videoPublishEditModel.getEditPermissionModel().setDuetType(((IExternalService) AsyncService.Companion.from(IExternalService.class).ensureReady()).publishPrivacyPermissionService().getPublishKevaProxy().LJFF());
            } else if (LJIIZILJ(videoPublishEditModel) && (!videoPublishEditModel.fromDraft() || z2)) {
                videoPublishEditModel.getEditPermissionModel().setDuetType(ProfileManager.VERSION);
            }
        }
        if (videoPublishEditModel.getEditPermissionModel().getDownloadType() == null) {
            if (!LIZJ(videoPublishEditModel) || LJIIZILJ(videoPublishEditModel)) {
                videoPublishEditModel.getEditPermissionModel().setDownloadType("3");
            } else {
                videoPublishEditModel.getEditPermissionModel().setDownloadType("0");
            }
        } else if (!z && privacyPermissionService.isVisibleAndPermissionDecoupled()) {
            if (AccountProxyService.userService().getCurUser().isSecret()) {
                videoPublishEditModel.getEditPermissionModel().setDownloadType("3");
            } else if (LJIIZILJ(videoPublishEditModel) && (!videoPublishEditModel.fromDraft() || z2)) {
                videoPublishEditModel.getEditPermissionModel().setDownloadType("3");
            }
        }
        if (!z3) {
            LJIILL(videoPublishEditModel, z, z2);
        }
    }
}
