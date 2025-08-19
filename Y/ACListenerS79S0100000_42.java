package Y;

import X.AbstractC20683915py;
import X.C0D0D;
import X.C0DMN;
import X.C0FEA;
import X.C0FQE;
import X.C0O6J;
import X.C0XDU;
import X.C0XNL;
import X.C1002310c54;
import X.C1027220cjF;
import X.C1034740cvN;
import X.C1098060eZV;
import X.C1289670jYY;
import X.C1315180kDh;
import X.C1373505Ja;
import X.C1462205hB;
import X.C1489110okE;
import X.C1489610ol2;
import X.C1499200p0V;
import X.C15C1;
import X.C15C3;
import X.C15H0;
import X.C15IZ;
import X.C15KJ;
import X.C15KM;
import X.C15KU;
import X.C15LY;
import X.C15OM;
import X.C15ON;
import X.C15PD;
import X.C15PS;
import X.C15PV;
import X.C15RP;
import X.C15S3;
import X.C15UM;
import X.C15ZF;
import X.C15ZH;
import X.C160F;
import X.C160J;
import X.C160M;
import X.C161L;
import X.C168Y;
import X.C16HM;
import X.C16L8;
import X.C16Z1;
import X.C16Z7;
import X.C16ZH;
import X.C1745020vOz;
import X.C1831510xeU;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.C1866710yZG;
import X.C18B4;
import X.C1990407kB;
import X.C1BTG;
import X.C20535815Hd;
import X.C20535915He;
import X.C20538515Ie;
import X.C20538615If;
import X.C20538715Ig;
import X.C20539015Ij;
import X.C20559515Qg;
import X.C20560015Ql;
import X.C20560115Qm;
import X.C20560215Qn;
import X.C20562315Ri;
import X.C20563815Rx;
import X.C20605615dL;
import X.C20617715fI;
import X.C20618315fO;
import X.C20620015ff;
import X.C20633615hr;
import X.C20634715i2;
import X.C20640715j0;
import X.C20640815j1;
import X.C20641115j4;
import X.C20643915jW;
import X.C20689415qr;
import X.C20712915ue;
import X.C20742515zQ;
import X.C207494161h;
import X.C207643167a;
import X.C207688168t;
import X.C20796316Ji;
import X.C20796416Jj;
import X.C20803716Me;
import X.C20804016Mh;
import X.C20833016Xl;
import X.C21223317um;
import X.C2249631Cuc;
import X.C273960Ahj;
import X.C562770LvU;
import X.C571090MLg;
import X.C621002Np;
import X.InterfaceC1017920cUF;
import X.InterfaceC20559415Qf;
import X.InterfaceC20587015aL;
import X.InterfaceC20693515rW;
import X.InterfaceC20797816Jx;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.content.ContextCompat;
import androidx.core.view.KeyEventDispatcher;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.live.profit.scoreboard.ScoreboardBannerController;
import com.bytedance.android.livesdk.livecommerce.dialog.ECEnterRoomCouponGrowDialog;
import com.bytedance.android.livesdk.livecommerce.dialog.ECExitRoomCouponGrowDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.CommentViewModel;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.comment.view.AnchorV3CommentActivity;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentFragment;
import com.bytedance.android.shopping.anchorv3.comment.view.CommentSkuGuideDialog;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentSkuPanelView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentTitleBarView;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentRefreshFrom;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentViewModelV2;
import com.bytedance.android.shopping.anchorv3.commentv2.oldtitle.CommentTitleBarViewV2;
import com.bytedance.android.shopping.anchorv3.commentv2.title.CommentTitleUI;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity;
import com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.CommentBtmId;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EntranceType;
import com.bytedance.android.shopping.commentv3.action.handler.tracker.EventName;
import com.bytedance.android.shopping.commentv3.data.MultiPicMode;
import com.bytedance.android.shopping.commentv3.uitree.p012float.FloatWindowUI;
import com.bytedance.android.shopping.infeed.InFeedProductFragment;
import com.bytedance.android.shopping.infeed.data.InFeedQueryParam;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH;
import com.bytedance.android.shopping.infeed.viewmodel.InFeedProductViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.aha.util.Coordinate;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.pdp.view.MenuGoodsHeaderView;
import com.bytedance.locallife.pdp.view.OldGoodsHeaderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedane.aweme.map.api.data.RoutePlan;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.gson.GsonBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodListViewModel;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodsCollectFragment;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.commercialize.coupon.views.CouponDetailActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.DeleteDialog;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MPFBottom2TabReplaceComponent;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.api.LiveAdvancedNoticeApi;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.AnnouncementSettingStatus;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeAutoAlertSettingResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.ImAdvancedNoticeSettingModel;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.view.LiveAdvanceNoticeDialogEditPan;
import com.ss.android.ugc.aweme.im.sdk.chat.location.LocationSendActivity;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import com.ss.android.ugc.aweme.im.sdk.module.creatorfeedback.basicpanel.CreatorFeedbackPanelViewHolder;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentHeaderView;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogNoSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.utils.CreatorFeedbackRequestHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.AbsMissionCardStyle;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.MissionCardBody;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityCheckboxConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSSEyeOneButtonDialog;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.ImSecuritySkyEyeDialog;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.CheckBoxDialogPanel;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs.panel.VerticalButtonDialogPanel;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.floater.panel.StandardFloaterPanel;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.CreatorAudioAuthResponse;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.legou.biz.api.FontModeSyncServiceDefaultImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.hostbusiness.LiveDouPlusDialog;
import com.ss.android.ugc.aweme.location.permission.DialogFragment;
import com.ss.android.ugc.aweme.nunki.NunkiDegradeV5ExpKt;
import com.ss.android.ugc.aweme.openplatform.auth.AuthParams;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.model.CustomUserModel;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.poi.PoiOpenPageServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.adapter.viewholder.PoiMapOptHeaderViewHolder;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.player.PoiPlayer;
import com.ss.android.ugc.aweme.poi.player.PoiVideoPlayer;
import com.ss.android.ugc.aweme.poi.player.entity.PoiPlayActionType;
import com.ss.android.ugc.aweme.poi.player.photo.SlidesPhotosView;
import com.ss.android.ugc.aweme.poi.player.video.PoiVideoView;
import com.ss.android.ugc.aweme.poi.search.PoiSearchDialog;
import com.ss.android.ugc.aweme.poi.service.IPoiOpenPageService;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.poi.ugc.DitoUgcRateListActivity;
import com.ss.android.ugc.aweme.poi.ugc.UgcListPopupHelper;
import com.ss.android.ugc.aweme.poi.ugc.model.BrandSimplifyInfo;
import com.ss.android.ugc.aweme.poi.ugc.model.PoiSimplifyInfo;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSelectiveBarParams;
import com.ss.android.ugc.aweme.poi.ui.coupon.GotCouponDialog;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$DistanceType;
import com.ss.android.ugc.aweme.poi.viewmodel.PoiMapParams;
import com.ss.android.ugc.aweme.port.in.IPublishService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sandbox.activity.DevelopModeActivity;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo;
import com.ss.android.ugc.aweme.services.publish.IExtensionEditModelDelegate;
import com.ss.android.ugc.aweme.setting.ui.csr.ColorCorrectionSettingActivity;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectManager;
import com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectType;
import com.ss.android.ugc.aweme.share.dialog.BaseQRCodeShareDialog;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadExtensionsKt;
import com.ss.android.ugc.aweme.share.improve.ui.download.ShareDownloadProgressLayout;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.ui.GamePromotePublishExtension;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.tc21.picture.SharePictureDialog;
import com.ss.android.ugc.awemepushapi.IPushPermissionGuideData;
import com.ss.android.ugc.awemepushapi.IPushPermissionRequestCallback;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.awemepushlib.interaction.PushService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.large_font_mode_api.service.ElderModeDelayed;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.cache.FontUserSetting;
import com.ss.ugc.aweme.large_font_mode_impl.dialog.SwitchFontModeDialog;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontHotSwitchExp;
import com.ss.ugc.aweme.large_font_mode_impl.view.opt.LargeFontSettingsFragmentOpt;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes38.dex */
public class ACListenerS79S0100000_42 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    public static final void onClick$23(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((DeleteDialog) aCListenerS79S0100000_42.l0).lambda$onCreate$0(view);
    }

    public static final void onClick$24(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((DeleteDialog) aCListenerS79S0100000_42.l0).lambda$onCreate$1(view);
    }

    public static final void onClick$28(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((DeleteDialog) aCListenerS79S0100000_42.l0).lambda$onCreate$2(view);
    }

    public static final void onClick$42(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((LiveDouPlusDialog) aCListenerS79S0100000_42.l0).lambda$onCreate$0(view);
    }

    public static final void onClick$55(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((GotCouponDialog) aCListenerS79S0100000_42.l0).lambda$initViews$0(view);
    }

    public static final void onClick$64(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((BaseQRCodeShareDialog) aCListenerS79S0100000_42.l0).lambda$initBaseUI$3(view);
    }

    public static final void onClick$65(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((BaseQRCodeShareDialog) aCListenerS79S0100000_42.l0).lambda$initBaseUI$6(view);
    }

    public static final void onClick$66(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((BaseQRCodeShareDialog) aCListenerS79S0100000_42.l0).lambda$initBaseUI$7(view);
    }

    public static final void onClick$67(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((BaseQRCodeShareDialog) aCListenerS79S0100000_42.l0).lambda$bindBaseView$1(view);
    }

    public static final void onClick$86(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((PoiSearchDialog) aCListenerS79S0100000_42.l0).lambda$initEvent$1(view);
    }

    public static final void onClick$87(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((PoiSearchDialog) aCListenerS79S0100000_42.l0).lambda$initEvent$2(view);
    }

    public static final void onClick$96(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((ECEnterRoomCouponGrowDialog) aCListenerS79S0100000_42.l0).lambda$initView$0(view);
    }

    public static final void onClick$97(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((ECEnterRoomCouponGrowDialog) aCListenerS79S0100000_42.l0).lambda$initView$1(view);
    }

    public static final void onClick$98(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((ECExitRoomCouponGrowDialog) aCListenerS79S0100000_42.l0).lambda$initView$0(view);
    }

    public static final void onClick$99(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((ECExitRoomCouponGrowDialog) aCListenerS79S0100000_42.l0).lambda$initView$1(view);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Throwable {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
            case 3:
                onClick$3(this, view);
                break;
            case 4:
                onClick$4(this, view);
                break;
            case 5:
                onClick$5(this, view);
                break;
            case 6:
                onClick$6(this, view);
                break;
            case 7:
                onClick$7(this, view);
                break;
            case 8:
                onClick$8(this, view);
                break;
            case 9:
                onClick$9(this, view);
                break;
            case 10:
                onClick$10(this, view);
                break;
            case 11:
                onClick$11(this, view);
                break;
            case 12:
                onClick$12(this, view);
                break;
            case 13:
                onClick$13(this, view);
                break;
            case 14:
                onClick$14(this, view);
                break;
            case 15:
                onClick$15(this, view);
                break;
            case 16:
                onClick$16(this, view);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onClick$17(this, view);
                break;
            case 18:
                onClick$18(this, view);
                break;
            case 19:
                onClick$19(this, view);
                break;
            case 20:
                onClick$20(this, view);
                break;
            case 21:
                onClick$21(this, view);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onClick$22(this, view);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onClick$23(this, view);
                break;
            case 24:
                onClick$24(this, view);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onClick$25(this, view);
                break;
            case 26:
                onClick$26(this, view);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onClick$27(this, view);
                break;
            case 28:
                onClick$28(this, view);
                break;
            case 29:
                onClick$29(this, view);
                break;
            case 30:
                onClick$30(this, view);
                break;
            case 31:
                onClick$31(this, view);
                break;
            case 32:
                onClick$32(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onClick$33(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onClick$34(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onClick$35(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onClick$36(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onClick$37(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onClick$38(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onClick$39(this, view);
                break;
            case 40:
                onClick$40(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onClick$41(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onClick$42(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onClick$43(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onClick$44(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onClick$45(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onClick$46(this, view);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onClick$47(this, view);
                break;
            case 48:
                onClick$48(this, view);
                break;
            case 49:
                onClick$49(this, view);
                break;
            case 50:
                onClick$50(this, view);
                break;
            case 51:
                onClick$51(this, view);
                break;
            case 52:
                onClick$52(this, view);
                break;
            case 53:
                onClick$53(this, view);
                break;
            case 54:
                onClick$54(this, view);
                break;
            case 55:
                onClick$55(this, view);
                break;
            case 56:
                onClick$56(this, view);
                break;
            case 57:
                onClick$57(this, view);
                break;
            case 58:
                onClick$58(this, view);
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                onClick$59(this, view);
                break;
            case 60:
                onClick$60(this, view);
                break;
            case 61:
                onClick$61(this, view);
                break;
            case BaseNotice.CREATOR /* 62 */:
                onClick$62(this, view);
                break;
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                onClick$63(this, view);
                break;
            case 64:
                onClick$64(this, view);
                break;
            case 65:
                onClick$65(this, view);
                break;
            case 66:
                onClick$66(this, view);
                break;
            case 67:
                onClick$67(this, view);
                break;
            case 68:
                onClick$68(this, view);
                break;
            case 69:
                onClick$69(this, view);
                break;
            case 70:
                onClick$70(this, view);
                break;
            case 71:
                onClick$71(this, view);
                break;
            case 72:
                onClick$72(this, view);
                break;
            case 73:
                onClick$73(this, view);
                break;
            case 74:
                onClick$74(this, view);
                break;
            case 75:
                onClick$75(this, view);
                break;
            case 76:
                onClick$76(this, view);
                break;
            case 77:
                onClick$77(this, view);
                break;
            case 78:
                onClick$78(this, view);
                break;
            case 79:
                onClick$79(this, view);
                break;
            case 80:
                onClick$80(this, view);
                break;
            case 81:
                onClick$81(this, view);
                break;
            case 82:
                onClick$82(this, view);
                break;
            case 83:
                onClick$83(this, view);
                break;
            case 84:
                onClick$84(this, view);
                break;
            case 85:
                onClick$85(this, view);
                break;
            case 86:
                onClick$86(this, view);
                break;
            case 87:
                onClick$87(this, view);
                break;
            case 88:
                onClick$88(this, view);
                break;
            case 89:
                onClick$89(this, view);
                break;
            case 90:
                onClick$90(this, view);
                break;
            case 91:
                onClick$91(this, view);
                break;
            case 92:
                onClick$92(this, view);
                break;
            case 93:
                onClick$93(this, view);
                break;
            case 94:
                onClick$94(this, view);
                break;
            case 95:
                onClick$95(this, view);
                break;
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                onClick$96(this, view);
                break;
            case 97:
                onClick$97(this, view);
                break;
            case 98:
                onClick$98(this, view);
                break;
            case 99:
                onClick$99(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((CouponDetailActivity) aCListenerS79S0100000_42.l0).a4();
    }

    public static final void onClick$56(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((BottomSheetDialog) aCListenerS79S0100000_42.l0).cancel();
    }

    public static final void onClick$57(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((DevelopModeActivity) aCListenerS79S0100000_42.l0).finish();
    }

    public ACListenerS79S0100000_42(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$88(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        InterfaceC20797816Jx interfaceC20797816Jx = ((C20796316Ji) aCListenerS79S0100000_42.l0).p;
        if (interfaceC20797816Jx != null) {
            interfaceC20797816Jx.LJIIIZ();
        }
    }

    public static final void onClick$89(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C20796316Ji c20796316Ji = (C20796316Ji) aCListenerS79S0100000_42.l0;
        c20796316Ji.LJIIJJI(c20796316Ji.n, true);
    }

    public static final void onClick$90(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        InterfaceC20797816Jx interfaceC20797816Jx = ((C20796316Ji) aCListenerS79S0100000_42.l0).p;
        if (interfaceC20797816Jx != null) {
            interfaceC20797816Jx.LJIIIZ();
        }
    }

    public static final void onClick$92(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C20796416Jj c20796416Jj = (C20796416Jj) aCListenerS79S0100000_42.l0;
        c20796416Jj.LJ(c20796416Jj.k, true);
    }

    public static final void onClick$93(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        InterfaceC20797816Jx interfaceC20797816Jx = ((C20796416Jj) aCListenerS79S0100000_42.l0).n;
        if (interfaceC20797816Jx != null) {
            interfaceC20797816Jx.LJIIIZ();
        }
    }

    public static final void onClick$94(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        InterfaceC20797816Jx interfaceC20797816Jx = ((C20796416Jj) aCListenerS79S0100000_42.l0).n;
        if (interfaceC20797816Jx != null) {
            interfaceC20797816Jx.LJIIIZ();
        }
    }

    public static final void onClick$95(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C16HM c16hm = (C16HM) aCListenerS79S0100000_42.l0;
        c16hm.b.getClass();
        c16hm.b.getClass();
    }

    public static final void onClick$1(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$0(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$10(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$9(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$11(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$10(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$12(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$11(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$13(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$12(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$14(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$13(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$15(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$14(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$16(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$15(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$17(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$16(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$18(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$17(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$19(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$18(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$2(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$1(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$20(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$19(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$21(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$20(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$22(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$21(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$25(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$22(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$26(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$23(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$27(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$24(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$29(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$25(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$3(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$2(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$30(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$26(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$31(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$27(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$32(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$28(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$33(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$29(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$34(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$30(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$35(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$31(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$36(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$32(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$37(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$33(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$38(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$34(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$39(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$35(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$4(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$3(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$40(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$36(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$41(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$37(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$45(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$38(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$46(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$39(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$47(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$40(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$48(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$41(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$49(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$42(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$5(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$4(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$50(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$43(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$51(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$44(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$52(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$45(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$53(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$46(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$54(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$47(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$58(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C20633615hr c20633615hr = (C20633615hr) aCListenerS79S0100000_42.l0;
        c20633615hr.getClass();
        if (view.getId() == R.id.back_btn && c20633615hr.getActivity() != null) {
            c20633615hr.getActivity().onBackPressed();
        }
    }

    public static final void onClick$6(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$5(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$60(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C20634715i2 c20634715i2 = (C20634715i2) aCListenerS79S0100000_42.l0;
        c20634715i2.P1 = true;
        Integer num = (Integer) ((HashMap) c20634715i2.C1).get("receive_push_range");
        if (num != null && num.intValue() != 2) {
            c20634715i2.EV(2, "receive_push_range");
        }
    }

    public static final void onClick$61(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C20634715i2 c20634715i2 = (C20634715i2) aCListenerS79S0100000_42.l0;
        c20634715i2.P1 = true;
        Integer num = (Integer) ((HashMap) c20634715i2.C1).get("receive_push_range");
        if (num != null && num.intValue() != 3) {
            c20634715i2.EV(3, "receive_push_range");
        }
    }

    public static final void onClick$62(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C20634715i2 c20634715i2 = (C20634715i2) aCListenerS79S0100000_42.l0;
        c20634715i2.P1 = true;
        Integer num = (Integer) ((HashMap) c20634715i2.C1).get("receive_push_range");
        if (num != null && num.intValue() != 0) {
            c20634715i2.EV(0, "receive_push_range");
        }
    }

    public static final void onClick$63(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$48(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$68(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$49(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$69(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$50(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$7(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$6(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$70(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$51(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$71(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$52(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$72(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$53(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$73(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$54(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$74(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$55(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$75(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$56(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$76(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$57(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$77(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$58(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$78(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$59(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$79(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$60(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$8(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$7(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$80(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$61(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$81(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$62(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$82(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$63(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$83(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$64(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$64(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$84(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$65(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$65(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$85(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$66(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$66(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$9(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS79S0100000_42, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS79S0100000_42.class.getName());
            LIZ$8(aCListenerS79S0100000_42, view);
        }
    }

    public static final void onClick$43(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        Activity activity = (Activity) aCListenerS79S0100000_42.l0;
        new C18B4().openLiveBrowser((String) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_anchor_agreement_url", "https://webcast.amemv.com/falcon/webcast_douyin/page/anchor_agreement/index.html?type=fullscreen&title=&hide_more=0&hide_nav_bar=0&hide_status_bar=0&__live_platform__=webcast"), new Bundle(), activity);
    }

    public static final void onClick$44(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        Context context = (Context) aCListenerS79S0100000_42.l0;
        new C18B4().openLiveBrowser((String) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_anchor_agreement_url", "https://webcast.amemv.com/falcon/webcast_douyin/page/anchor_agreement/index.html?type=fullscreen&title=&hide_more=0&hide_nav_bar=0&hide_status_bar=0&__live_platform__=webcast"), new Bundle(), context);
    }

    public static final void onClick$59(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        C20633615hr c20633615hr = (C20633615hr) aCListenerS79S0100000_42.l0;
        c20633615hr.l.setText(R.string.__res_0x7f117d34);
        IPushPermissionGuideData iPushPermissionGuideData = (IPushPermissionGuideData) ((HashMap) c20633615hr.L).get(PermissionScene.SCENE_PUSH_SETTINGS_BANNER);
        if (iPushPermissionGuideData != null) {
            PushService.createIPushApibyMonsterPlugin(false).tryOpenNotificationPermission(iPushPermissionGuideData, "bottom_banner", "default", (HashMap<String, Object>) null, (IPushPermissionRequestCallback) null);
        }
    }

    public static final void onClick$91(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ((C161L) aCListenerS79S0100000_42.l0).g.setVisibility(8);
        Keva repo = Keva.getRepo("poi_repo");
        if (repo != null) {
            repo.storeLong("keva_key_poi_search_banner", new Date().getTime());
        }
    }

    public static void LIZ$1(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        C15C3 c15c3;
        View.OnClickListener onClickListener;
        C15C1 c15c1 = ((C20535815Hd) aCListenerS79S0100000_42.l0).LIZLLL;
        if (c15c1 != null && (c15c3 = c15c1.LIZJ) != null && (onClickListener = c15c3.LIZIZ) != null) {
            onClickListener.onClick(view);
        }
        C20803716Me.LIZ("feedback", ((C20535815Hd) aCListenerS79S0100000_42.l0).LIZJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ant.v.LiveBlockedAntiAddictionView$onViewCreated$1", "com_bytedance_android_livesdk_antiaddiction_view_LiveBlockedAntiAddictionView$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        C15C3 c15c3;
        View.OnClickListener onClickListener;
        C15C1 c15c1 = ((C20535915He) aCListenerS79S0100000_42.l0).LIZLLL;
        if (c15c1 != null && (c15c3 = c15c1.LIZJ) != null && (onClickListener = c15c3.LIZIZ) != null) {
            onClickListener.onClick(view);
        }
        C20803716Me.LIZ("manager_alert", ((C20535915He) aCListenerS79S0100000_42.l0).LIZJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ant.v.LiveReminderAntiAddictionView$onViewCreated$1", "com_bytedance_android_livesdk_antiaddiction_view_LiveReminderAntiAddictionView$onViewCreated$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        GoodListViewModel goodListViewModelJV = ((GoodsCollectFragment) aCListenerS79S0100000_42.l0).JV();
        goodListViewModelJV.getClass();
        goodListViewModelJV.setState(AFLambdaS401S0000000_42.get$arr$(20));
        goodListViewModelJV.h.refresh();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.GoodsCollectFragment$initView$5", "com_ss_android_ugc_aweme_commerce_sdk_collection_GoodsCollectFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        GoodListViewModel goodListViewModelJV = ((GoodsCollectFragment) aCListenerS79S0100000_42.l0).JV();
        goodListViewModelJV.getClass();
        goodListViewModelJV.setState(AFLambdaS401S0000000_42.get$arr$(20));
        goodListViewModelJV.h.refresh();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.col1.GoodsCollectFragment$initView$errorStatus$1", "com_ss_android_ugc_aweme_commerce_sdk_collection_GoodsCollectFragment$initView$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        aCListenerS79S0100000_42.getClass();
        C21223317um.LIZLLL("ScoreboardBannerController", "user clicked banner");
        ((ScoreboardBannerController) aCListenerS79S0100000_42.l0).b.LJIILIIL().onNext(Unit.INSTANCE);
        ScoreboardBannerController scoreboardBannerController = (ScoreboardBannerController) aCListenerS79S0100000_42.l0;
        scoreboardBannerController.d.showPlugin(scoreboardBannerController.a.isAnchor());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.sco3.ScoreboardBannerController$createView$1", "com_bytedance_android_live_profit_scoreboard_ScoreboardBannerController$createView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.app.Activity, androidx.fragment.app.FragmentActivity] */
    public static void LIZ$10(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        AnchorV4Fragment parentFragment;
        CommentParams commentParams;
        FragmentManager childFragmentManager;
        CommentSkuGuideDialog commentSkuGuideDialog;
        CommentTitleBarViewV2 commentTitleBarViewV2 = ((C15PD) aCListenerS79S0100000_42.l0).j;
        if (commentTitleBarViewV2 != null && (commentSkuGuideDialog = commentTitleBarViewV2.f) != null) {
            commentSkuGuideDialog.cancel();
        }
        C15PD c15pd = (C15PD) aCListenerS79S0100000_42.l0;
        ?? LJJL = c15pd.LJJL();
        Fragment fragmentLJJLI = c15pd.LJJLI();
        String simpleName = null;
        if (fragmentLJJLI != null) {
            parentFragment = fragmentLJJLI.getParentFragment();
        } else {
            parentFragment = 0;
        }
        CommentViewModelV2 commentViewModelV2 = c15pd.f;
        if (commentViewModelV2 != null && (commentParams = commentViewModelV2.u) != null && commentParams.isFromProductDetail()) {
            if (LJJL instanceof AnchorV4Activity) {
                AnchorV4Activity anchorV4Activity = (AnchorV4Activity) LJJL;
                anchorV4Activity.W3();
                anchorV4Activity.w = false;
            } else if (LJJL instanceof C0D0D) {
                ((C0D0D) LJJL).closeComment();
            } else if (LJJL instanceof AnchorV3CommentActivity) {
                ((AnchorV3CommentActivity) LJJL).finish();
            } else if (parentFragment instanceof C0D0D) {
                ((C0D0D) parentFragment).closeComment();
            } else {
                if (parentFragment instanceof AnchorV4Fragment) {
                    AnchorV4Fragment anchorV4Fragment = parentFragment;
                    anchorV4Fragment.setCommentShowing(false);
                    anchorV4Fragment.showOrHideNavTab(true);
                }
                if (parentFragment != 0) {
                    childFragmentManager = parentFragment.getChildFragmentManager();
                } else {
                    childFragmentManager = null;
                }
                C20563815Rx.LIZ(childFragmentManager);
            }
        } else if (LJJL != 0) {
            LJJL.finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.oldtitle.CommentOldTitleUI$initViews$1", "com_bytedance_android_shopping_anchorv3_commentv2_oldtitle_CommentOldTitleUI$initViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.app.Activity, androidx.fragment.app.FragmentActivity] */
    public static void LIZ$11(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        AnchorV4Fragment parentFragment;
        CommentParams commentParams;
        FragmentManager childFragmentManager;
        C15PV c15pv = (C15PV) ((CommentTitleUI) aCListenerS79S0100000_42.l0).o.getValue();
        if (c15pv != null) {
            c15pv.LJJJIL();
        }
        CommentTitleUI commentTitleUI = (CommentTitleUI) aCListenerS79S0100000_42.l0;
        ?? LJJL = commentTitleUI.LJJL();
        Fragment fragmentLJJLI = commentTitleUI.LJJLI();
        String simpleName = null;
        if (fragmentLJJLI != null) {
            parentFragment = fragmentLJJLI.getParentFragment();
        } else {
            parentFragment = 0;
        }
        CommentViewModelV2 commentViewModelV2 = commentTitleUI.f;
        if (commentViewModelV2 != null && (commentParams = commentViewModelV2.u) != null && commentParams.isFromProductDetail()) {
            if (LJJL instanceof AnchorV4Activity) {
                AnchorV4Activity anchorV4Activity = (AnchorV4Activity) LJJL;
                anchorV4Activity.W3();
                anchorV4Activity.w = false;
            } else if (LJJL instanceof C0D0D) {
                ((C0D0D) LJJL).closeComment();
            } else if (LJJL instanceof AnchorV3CommentActivity) {
                ((AnchorV3CommentActivity) LJJL).finish();
            } else if (parentFragment instanceof C0D0D) {
                ((C0D0D) parentFragment).closeComment();
            } else {
                if (parentFragment instanceof AnchorV4Fragment) {
                    AnchorV4Fragment anchorV4Fragment = parentFragment;
                    anchorV4Fragment.setCommentShowing(false);
                    anchorV4Fragment.showOrHideNavTab(true);
                }
                if (parentFragment != 0) {
                    childFragmentManager = parentFragment.getChildFragmentManager();
                } else {
                    childFragmentManager = null;
                }
                C20563815Rx.LIZ(childFragmentManager);
            }
        } else if (LJJL != 0) {
            LJJL.finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.tit1.CommentTitleUI$onCreate$1", "com_bytedance_android_shopping_anchorv3_commentv2_title_CommentTitleUI$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String productId;
        C20562315Ri c20562315Ri;
        CommentParams commentParams;
        InterfaceC20559415Qf interfaceC20559415Qf = (InterfaceC20559415Qf) ((FloatWindowUI) aCListenerS79S0100000_42.l0).l.getValue();
        if (interfaceC20559415Qf != null) {
            interfaceC20559415Qf.LJFF();
        }
        FloatWindowUI floatWindowUI = (FloatWindowUI) aCListenerS79S0100000_42.l0;
        Context context = floatWindowUI.d;
        String simpleName = null;
        if (context != null) {
            C15UM c15um = C15UM.LIZ;
            C15RP c15rp = floatWindowUI.e;
            if (c15rp != null && (commentParams = c15rp.LIZ) != null) {
                productId = commentParams.getProductId();
            } else {
                productId = null;
            }
            c15um.getClass();
            C15UM.LJIIJ(context, productId, false);
            C20559515Qg c20559515Qg = floatWindowUI.g;
            if (c20559515Qg != null) {
                c20562315Ri = c20559515Qg.LIZLLL;
            } else {
                c20562315Ri = null;
            }
            C15S3.LIZ(c20562315Ri, EventName.CLICK.getEvent(), EntranceType.LIST_IMAGE_SCROLL_TOP.getType(), new LinkedHashMap(), CommentBtmId.FLOAT_TO_TOP.getId(), floatWindowUI.i, 48);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.uitree.float.FloatWindowUI$initListener$2", "com_bytedance_android_shopping_commentv3_uitree_float_FloatWindowUI$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.app.Activity] */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static void LIZ$14(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ?? activity;
        CommentParams commentParams;
        AnchorV4Fragment parentFragment;
        FragmentManager childFragmentManager;
        Fragment fragmentFindFragmentByTag;
        Fragment fragment;
        Fragment fragment2;
        com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleUI commentTitleUI = (com.bytedance.android.shopping.commentv3.uitree.title.CommentTitleUI) aCListenerS79S0100000_42.l0;
        C20559515Qg c20559515Qg = commentTitleUI.g;
        String simpleName = null;
        if (c20559515Qg != null && (fragment2 = c20559515Qg.LIZIZ) != null) {
            activity = fragment2.getActivity();
        } else {
            activity = 0;
        }
        C15RP c15rp = commentTitleUI.e;
        if (c15rp != null && (commentParams = c15rp.LIZ) != null && commentParams.isFromProductDetail()) {
            C20559515Qg c20559515Qg2 = commentTitleUI.g;
            if (c20559515Qg2 != null && (fragment = c20559515Qg2.LIZIZ) != null) {
                parentFragment = fragment.getParentFragment();
            } else {
                parentFragment = 0;
            }
            if (activity instanceof AnchorV4Activity) {
                AnchorV4Activity anchorV4Activity = (AnchorV4Activity) activity;
                anchorV4Activity.W3();
                anchorV4Activity.w = false;
            } else if (activity instanceof C0D0D) {
                ((C0D0D) activity).closeComment();
            } else if (activity instanceof AnchorV3CommentActivity) {
                ((AnchorV3CommentActivity) activity).finish();
            } else if (parentFragment instanceof C0D0D) {
                ((C0D0D) parentFragment).closeComment();
            } else {
                if (parentFragment instanceof AnchorV4Fragment) {
                    AnchorV4Fragment anchorV4Fragment = parentFragment;
                    anchorV4Fragment.setCommentShowing(false);
                    anchorV4Fragment.showOrHideNavTab(true);
                }
                if (parentFragment != 0 && (childFragmentManager = parentFragment.getChildFragmentManager()) != null && (fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag("PRODUCT_COMMENT")) != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    EventBusWrapper.post(new C0O6J(false));
                }
            }
        } else if (activity != 0) {
            activity.finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.uitree.tit1.CommentTitleUI$onCreate$1", "com_bytedance_android_shopping_commentv3_uitree_title_CommentTitleUI$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String outflowEcomType;
        C20617715fI c20617715fI = ((InFeedProductFragment) aCListenerS79S0100000_42.l0).xV().d;
        String simpleName = null;
        if (c20617715fI != null) {
            InFeedQueryParam inFeedQueryParam = ((InFeedProductFragment) aCListenerS79S0100000_42.l0).e;
            Pair<String, ? extends Object>[] pairArr = new Pair[2];
            if (inFeedQueryParam == null || (outflowEcomType = inFeedQueryParam.getOutflowEcomType()) == null) {
                outflowEcomType = "";
            }
            pairArr[0] = TuplesKt.to("outflow_ecom_type", outflowEcomType);
            pairArr[1] = TuplesKt.to("close_method", "click");
            c20617715fI.doEventAction("close_inflow_page", pairArr);
        }
        FragmentActivity activity = ((InFeedProductFragment) aCListenerS79S0100000_42.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.InFeedProductFragment$initView$2$1", "com_bytedance_android_shopping_infeed_InFeedProductFragment$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20620015ff c20620015ffLIZ;
        String strLIZ;
        InFeedQueryParam inFeedQueryParam;
        InFeedProductViewModel inFeedProductViewModelK2 = ((InFeedProductVH) aCListenerS79S0100000_42.l0).k2();
        InFeedProductVH inFeedProductVH = (InFeedProductVH) aCListenerS79S0100000_42.l0;
        inFeedProductViewModelK2.Zk1(inFeedProductVH.g, "头图", inFeedProductVH.p, inFeedProductVH.b, inFeedProductVH.o);
        InFeedProductV2 inFeedProductV2 = ((InFeedProductVH) aCListenerS79S0100000_42.l0).g;
        if (inFeedProductV2 != null && (packData = inFeedProductV2.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20620015ffLIZ = c20618315fO.LIZ()) != null && (strLIZ = c20620015ffLIZ.LIZ()) != null && (inFeedQueryParam = ((InFeedProductVH) aCListenerS79S0100000_42.l0).k2().b) != null) {
            inFeedQueryParam.appendInnerAction(strLIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.ui.vh.InFeedProductVH$bannerImageClickListener$1", "com_bytedance_android_shopping_infeed_ui_vh_InFeedProductVH$bannerImageClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        ((OldGoodsHeaderView) aCListenerS79S0100000_42.l0).E.X2().g.setValue(new C15OM("click", ((OldGoodsHeaderView) aCListenerS79S0100000_42.l0).E.i7(), -1));
        ((OldGoodsHeaderView) aCListenerS79S0100000_42.l0).getDataCenter().LJFF().setValue(Boolean.TRUE);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.OldGoodsHeaderView$handleBack$1", "com_bytedance_locallife_pdp_view_OldGoodsHeaderView$handleBack$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        ((MenuGoodsHeaderView) aCListenerS79S0100000_42.l0).F.X2().g.setValue(new C15OM("click", ((MenuGoodsHeaderView) aCListenerS79S0100000_42.l0).F.i7(), -1));
        ((MenuGoodsHeaderView) aCListenerS79S0100000_42.l0).getDataCenter().LJFF().setValue(Boolean.TRUE);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.MenuGoodsHeaderView$handleBack$1", "com_bytedance_locallife_pdp_view_MenuGoodsHeaderView$handleBack$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String str;
        String str2;
        String str3;
        String simpleName;
        C20640815j1 params;
        C20640815j1 params2;
        C20640815j1 params3;
        aCListenerS79S0100000_42.getClass();
        C1BTG.LIZIZ.LIZLLL("TabEdit", "[Bottom2TabReplace] onPanelCloseListener");
        C1462205hB c1462205hB = ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).g;
        if (c1462205hB == null || (params3 = c1462205hB.getParams()) == null || (str = params3.LIZ) == null) {
            str = "";
        }
        C1462205hB c1462205hB2 = ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).g;
        if (c1462205hB2 == null || (params2 = c1462205hB2.getParams()) == null || (str2 = params2.LIZIZ) == null) {
            str2 = "";
        }
        C1462205hB c1462205hB3 = ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).g;
        if (c1462205hB3 == null || (params = c1462205hB3.getParams()) == null || (str3 = params.LIZJ) == null) {
            str3 = "";
        }
        C20640715j0.LIZ("close_button", "", str, str2, str3);
        ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).LLFZ("close_button", true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.MPFBottom2TabReplaceComponent$onPanelCloseListener$1", "com_ss_android_ugc_aweme_homepage_edit_editpanel_MPFBottom2TabReplaceComponent$onPanelCloseListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String str;
        String str2;
        String str3;
        String simpleName;
        C20640815j1 params;
        C20640815j1 params2;
        C20640815j1 params3;
        C1462205hB c1462205hB = ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).g;
        if (c1462205hB == null || (params3 = c1462205hB.getParams()) == null || (str = params3.LIZ) == null) {
            str = "";
        }
        C1462205hB c1462205hB2 = ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).g;
        if (c1462205hB2 == null || (params2 = c1462205hB2.getParams()) == null || (str2 = params2.LIZIZ) == null) {
            str2 = "";
        }
        C1462205hB c1462205hB3 = ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).g;
        if (c1462205hB3 == null || (params = c1462205hB3.getParams()) == null || (str3 = params.LIZJ) == null) {
            str3 = "";
        }
        C20640715j0.LIZ("mask_layer", "", str, str2, str3);
        ((MPFBottom2TabReplaceComponent) aCListenerS79S0100000_42.l0).LLFZ("mask_layer", true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.edi.edi9.MPFBottom2TabReplaceComponent$showBottom2TabReplacePanel$3$1", "com_ss_android_ugc_aweme_homepage_edit_editpanel_MPFBottom2TabReplaceComponent$showBottom2TabReplacePanel$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        LocationSendActivity locationSendActivity = (LocationSendActivity) aCListenerS79S0100000_42.l0;
        double d = locationSendActivity.s;
        if (d != 0.0d || locationSendActivity.f10652t != 0.0d) {
            locationSendActivity.r = true;
            if (locationSendActivity.q) {
                IMapStrategy iMapStrategy = locationSendActivity.d;
                if (iMapStrategy != null) {
                    iMapStrategy.moveCameraWithGcj02(d, locationSendActivity.f10652t, true);
                }
            } else {
                double[] dArrGcj02ToWGS84 = Coordinate.INSTANCE.gcj02ToWGS84(locationSendActivity.f10652t, d);
                IMapStrategy iMapStrategy2 = ((LocationSendActivity) aCListenerS79S0100000_42.l0).d;
                if (iMapStrategy2 != null) {
                    iMapStrategy2.moveCamera(dArrGcj02ToWGS84[1], dArrGcj02ToWGS84[0], true);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.loc2.LocationSendActivity$initViews$3", "com_ss_android_ugc_aweme_im_sdk_chat_location_LocationSendActivity$initViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName = null;
        try {
            if (!((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LIZJ().isSelected()) {
                if (PlatformAbility.LIZIZ.getYoung().LIZIZ()) {
                    Context context = ((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LIZ;
                    DuxToast.showToast(context, context.getString(R.string.__res_0x7f113e1a), (Drawable) null);
                } else {
                    CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = (CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0;
                    String str = creatorFeedbackPanelViewHolder.LJJIIJZLJL;
                    if (str != null) {
                        creatorFeedbackPanelViewHolder.LJIIJJI().LIZJ(str);
                    }
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(aCListenerS79S0100000_42.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            }
            if (((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LJIIJJI().LIZ()) {
                ((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LJIIJJI().LIZIZ();
            }
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.bas98.CreatorFeedbackPanelViewHolder$initListener$3", "com_ss_android_ugc_aweme_im_sdk_module_creatorfeedback_basicpanel_CreatorFeedbackPanelViewHolder$initListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        ((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LIZJ().setSelected(!((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LIZJ().isSelected());
    }

    public static void LIZ$3(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        C15C3 c15c3;
        View.OnClickListener onClickListener;
        C15C1 c15c1 = ((C20535915He) aCListenerS79S0100000_42.l0).LIZLLL;
        if (c15c1 != null && (c15c3 = c15c1.LIZLLL) != null && (onClickListener = c15c3.LIZIZ) != null) {
            onClickListener.onClick(view);
        }
        C20804016Mh c20804016MhLIZ = C273960Ahj.LIZ();
        if (c20804016MhLIZ != null) {
            c20804016MhLIZ.al1(((C20535915He) aCListenerS79S0100000_42.l0).LIZIZ);
        }
        C20803716Me.LIZ("later", ((C20535915He) aCListenerS79S0100000_42.l0).LIZJ);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ant.v.LiveReminderAntiAddictionView$onViewCreated$2", "com_bytedance_android_livesdk_antiaddiction_view_LiveReminderAntiAddictionView$onViewCreated$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.18oc] */
    public static void LIZ$30(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        Editable text;
        Disposable disposableLIZ;
        CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder = (CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0;
        creatorFeedbackPanelViewHolder.LJJIJIL = false;
        int i = creatorFeedbackPanelViewHolder.LJJIFFI;
        String simpleName = null;
        if (i == 7) {
            C1034740cvN.LIZ(creatorFeedbackPanelViewHolder.LJJIIZ, creatorFeedbackPanelViewHolder.LJJIIZI, "voice");
            final CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder2 = (CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0;
            final String str = creatorFeedbackPanelViewHolder2.LJJIIJZLJL;
            if (str != null && (disposableLIZ = CreatorFeedbackRequestHelper.LIZ(new InterfaceC20587015aL<CreatorAudioAuthResponse>() { // from class: X.18oc
                @Override // X.InterfaceC20587015aL
                public final void onFailure() {
                    creatorFeedbackPanelViewHolder2.LJIILL();
                }

                @Override // X.InterfaceC20587015aL
                public final void onSuccess(CreatorAudioAuthResponse creatorAudioAuthResponse) {
                    CreatorAudioAuthResponse creatorAudioAuthResponse2 = creatorAudioAuthResponse;
                    if (creatorAudioAuthResponse2 == null) {
                        creatorFeedbackPanelViewHolder2.LJIILL();
                        return;
                    }
                    final CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder3 = creatorFeedbackPanelViewHolder2;
                    String token = creatorAudioAuthResponse2.getToken();
                    String strLJJLIIIJLJLI = creatorAudioAuthResponse2.LJJLIIIJLJLI();
                    String strLJJLIIIJLLLLLLLZ = creatorAudioAuthResponse2.LJJLIIIJLLLLLLLZ();
                    String localPath = str;
                    creatorFeedbackPanelViewHolder3.getClass();
                    Intrinsics.checkNotNullParameter(localPath, "localPath");
                    if (token != null && strLJJLIIIJLJLI != null && strLJJLIIIJLLLLLLLZ != null && token.length() != 0 && strLJJLIIIJLJLI.length() != 0 && strLJJLIIIJLLLLLLLZ.length() != 0 && localPath.length() != 0) {
                        try {
                            final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                            bDVideoUploader.setPathName(localPath);
                            bDVideoUploader.setProcessActionType(0);
                            bDVideoUploader.setTopAccessKey(strLJJLIIIJLJLI);
                            bDVideoUploader.setTopSecretKey(strLJJLIIIJLLLLLLLZ);
                            bDVideoUploader.setTopSessionToken(token);
                            bDVideoUploader.setSpaceName("aweme_maintain_fans");
                            bDVideoUploader.setUploadDomain("vod.bytedanceapi.com");
                            bDVideoUploader.setSliceReTryCount(2);
                            bDVideoUploader.setFileRetryCount(1);
                            bDVideoUploader.setRWTimeout(40);
                            bDVideoUploader.setSliceSize(524288);
                            bDVideoUploader.setSocketNum(2);
                            bDVideoUploader.setMaxFailTime(70);
                            bDVideoUploader.setAliveMaxFailTime(6);
                            bDVideoUploader.setTranTimeOutUnit(10);
                            bDVideoUploader.setTcpOpenTimeOutMilliSec(5000);
                            bDVideoUploader.setEnableHttps(62);
                            bDVideoUploader.setNetworkType(403, 0);
                            bDVideoUploader.setNetworkType(404, 1);
                            bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.15aO
                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final String getStringFromExtern(int i2) {
                                    return "";
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onLog(int i2, int i3, String str2) {
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onUploadVideoStage(int i2, long j) {
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final int videoUploadCheckNetState(int i2, int i3) {
                                    return -1;
                                }

                                @Override // com.ss.bduploader.BDVideoUploaderListener
                                public final void onNotify(int i2, long j, BDVideoInfo bDVideoInfo) {
                                    if (i2 != 0) {
                                        if (i2 == 2) {
                                            bDVideoUploader.close();
                                            return;
                                        }
                                        return;
                                    }
                                    bDVideoUploader.close();
                                    if (bDVideoInfo == null) {
                                        return;
                                    }
                                    final CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder4 = creatorFeedbackPanelViewHolder3;
                                    String mVideoId = bDVideoInfo.mVideoId;
                                    Intrinsics.checkNotNullExpressionValue(mVideoId, "mVideoId");
                                    creatorFeedbackPanelViewHolder4.getClass();
                                    if (mVideoId.length() == 0) {
                                        creatorFeedbackPanelViewHolder4.LJIILL();
                                        return;
                                    }
                                    Disposable disposableLIZJ = CreatorFeedbackRequestHelper.LIZJ(2, null, mVideoId, new InterfaceC20587015aL<BaseResponse>() { // from class: X.15aK
                                        @Override // X.InterfaceC20587015aL
                                        public final void onFailure() {
                                            creatorFeedbackPanelViewHolder4.LJIILL();
                                        }

                                        @Override // X.InterfaceC20587015aL
                                        public final void onSuccess(BaseResponse baseResponse) {
                                            creatorFeedbackPanelViewHolder4.LJIILLIIL();
                                        }
                                    });
                                    if (disposableLIZJ == null) {
                                        return;
                                    }
                                    creatorFeedbackPanelViewHolder4.LJJIL.add(disposableLIZJ);
                                }
                            });
                            try {
                                bDVideoUploader.start();
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.bas98.cre52", "upau", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                                IMLog.e("creator_feedback_upload", e);
                                return;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.mod.cre3.bas98.cre62", "gbdauupl", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e2, false, false, 12);
                        }
                    }
                    creatorFeedbackPanelViewHolder3.LJIILL();
                }
            })) != null) {
                ((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LJJIL.add(disposableLIZ);
            }
        } else if (i == 6 && (text = creatorFeedbackPanelViewHolder.LJFF().getText()) != null && text.length() > 0) {
            CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder3 = (CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0;
            C1034740cvN.LIZ(creatorFeedbackPanelViewHolder3.LJJIIZ, creatorFeedbackPanelViewHolder3.LJJIIZI, "text");
            String strValueOf = String.valueOf(((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LJFF().getText());
            final CreatorFeedbackPanelViewHolder creatorFeedbackPanelViewHolder4 = (CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0;
            Disposable disposableLIZJ = CreatorFeedbackRequestHelper.LIZJ(1, strValueOf, null, new InterfaceC20587015aL<BaseResponse>() { // from class: X.15aJ
                @Override // X.InterfaceC20587015aL
                public final void onFailure() {
                    creatorFeedbackPanelViewHolder4.LJIILL();
                }

                @Override // X.InterfaceC20587015aL
                public final void onSuccess(BaseResponse baseResponse) {
                    creatorFeedbackPanelViewHolder4.LJIILLIIL();
                }
            });
            if (disposableLIZJ != null) {
                ((CreatorFeedbackPanelViewHolder) aCListenerS79S0100000_42.l0).LJJIL.add(disposableLIZJ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.cre3.bas98.CreatorFeedbackPanelViewHolder$initListener$8", "com_ss_android_ugc_aweme_im_sdk_module_creatorfeedback_basicpanel_CreatorFeedbackPanelViewHolder$initListener$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String selectionType;
        PushGuideSelection pushGuideSelection;
        String string;
        PushGuideDialogFragmentV2 pushGuideDialogFragmentV2 = (PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0;
        String simpleName = null;
        if (pushGuideDialogFragmentV2.isConfirmType) {
            Bundle arguments = pushGuideDialogFragmentV2.getArguments();
            if (arguments != null && (string = arguments.getString("key_permission_scene")) != null) {
                PushGuideManager.LIZ.getClass();
                PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(string);
                if (pushGuideLJIIJ != null) {
                    pushGuideLJIIJ.LJ();
                }
            }
            PushGuideDialogFragmentV2 pushGuideDialogFragmentV22 = (PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0;
            pushGuideDialogFragmentV22.clickOpen = true;
            PushGuideDialogFragmentHeaderView pushGuideDialogFragmentHeaderView = pushGuideDialogFragmentV22.headerView;
            if (pushGuideDialogFragmentHeaderView != null) {
                int selectMark = pushGuideDialogFragmentHeaderView.getSelectMark();
                if (selectMark != -1) {
                    PushGuideManager.LJII(PushGuideManager.LIZ, ((PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0).getPushGuideActions(selectMark));
                    if (Intrinsics.areEqual(((PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0).permissionScene, "back_to_message_tab_from_chat")) {
                        ((PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0).logConfirmEvent(selectMark);
                    }
                    C15H0 c15h0 = ((PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0).jumpToOtherPage;
                    if (c15h0 != null) {
                        Intrinsics.checkNotNull(view);
                        List<PushGuideSelection> selections = ((PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0).pushGuideMessage.getSelections();
                        if (selections != null && (pushGuideSelection = selections.get(selectMark)) != null) {
                            selectionType = pushGuideSelection.getSelectionType();
                        } else {
                            selectionType = null;
                        }
                        c15h0.LIZ(view, selectionType);
                    }
                }
                final PushGuideDialogFragmentV2 pushGuideDialogFragmentV23 = (PushGuideDialogFragmentV2) aCListenerS79S0100000_42.l0;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15Gy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        pushGuideDialogFragmentV23.dismissAllowingStateLoss();
                    }
                });
            }
        } else {
            pushGuideDialogFragmentV2.cancelDialog("reject");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.PushGuideDialogFragmentV2$initView$1$3", "com_ss_android_ugc_aweme_im_sdk_notification_bean_guide_PushGuideDialogFragmentV2$initView$1$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        Map<String, Integer> actionMap;
        PushGuideSelection pushGuideSelection;
        String selectionType;
        PushGuideSelection pushGuideSelection2;
        C15H0 c15h0 = ((PushGuideDialogNoSelectFragment) aCListenerS79S0100000_42.l0).jumpToOtherPage;
        String simpleName = null;
        if (c15h0 != null) {
            Intrinsics.checkNotNull(view);
            List<PushGuideSelection> selections = ((PushGuideDialogNoSelectFragment) aCListenerS79S0100000_42.l0).getPushGuideMessage().getSelections();
            if (selections != null && (pushGuideSelection2 = selections.get(0)) != null) {
                selectionType = pushGuideSelection2.getSelectionType();
            } else {
                selectionType = null;
            }
            c15h0.LIZ(view, selectionType);
        }
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        List<PushGuideSelection> selections2 = ((PushGuideDialogNoSelectFragment) aCListenerS79S0100000_42.l0).getPushGuideMessage().getSelections();
        if (selections2 != null && (pushGuideSelection = selections2.get(0)) != null) {
            actionMap = pushGuideSelection.getActionMap();
        } else {
            actionMap = null;
        }
        PushGuideManager.LJII(pushGuideManager, actionMap);
        final PushGuideDialogNoSelectFragment pushGuideDialogNoSelectFragment = (PushGuideDialogNoSelectFragment) aCListenerS79S0100000_42.l0;
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.15Gz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                pushGuideDialogNoSelectFragment.dismissAllowingStateLoss();
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.PushGuideDialogNoSelectFragment$initView$1$2", "com_ss_android_ugc_aweme_im_sdk_notification_bean_guide_PushGuideDialogNoSelectFragment$initView$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        String simpleName;
        String str;
        String str2;
        aCListenerS79S0100000_42.getClass();
        if (!PlatformAbility.LIZIZ.getInnerPush().LJII()) {
            FragmentActivity activity = ((ImSecuritySkyEyeDialog) aCListenerS79S0100000_42.l0).getActivity();
            if (activity != null) {
                ImSecuritySkyEyeDialog imSecuritySkyEyeDialog = (ImSecuritySkyEyeDialog) aCListenerS79S0100000_42.l0;
                str = "close_x";
                imSecuritySkyEyeDialog.addActionsPath(activity, 0, new C1098060eZV(Integer.valueOf(imSecuritySkyEyeDialog.getCurId()), Integer.valueOf(imSecuritySkyEyeDialog.getLevel()), "close_x", null));
                imSecuritySkyEyeDialog.goNextDialog(activity, imSecuritySkyEyeDialog.getCurId(), 0);
            } else {
                str = "";
            }
            JSONObject jSONObject = new JSONObject();
            ImSecuritySkyEyeDialog imSecuritySkyEyeDialog2 = (ImSecuritySkyEyeDialog) aCListenerS79S0100000_42.l0;
            jSONObject.put("toast_id", imSecuritySkyEyeDialog2.getToastId());
            jSONObject.put("window_type", imSecuritySkyEyeDialog2.getMobWindowType());
            if (imSecuritySkyEyeDialog2.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            jSONObject.put("chat_type", str2);
            jSONObject.put("conversation_id", imSecuritySkyEyeDialog2.getConversationId());
            jSONObject.put("action_type", "click_button");
            jSONObject.put("report_value", str);
            jSONObject.put("skyeye_extra", imSecuritySkyEyeDialog2.getExtra());
            C1866710yZG.LJI("im_warning_window", jSONObject);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.ImSecuritySkyEyeDialog$initCloseView$1", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_ImSecuritySkyEyeDialog$initCloseView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        String str;
        CheckBoxDialogPanel checkBoxDialogPanel = (CheckBoxDialogPanel) aCListenerS79S0100000_42.l0;
        Intrinsics.checkNotNull(view);
        checkBoxDialogPanel.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C1373505Ja.LIZIZ(view, 1200) && !PlatformAbility.LIZIZ.getInnerPush().LJII()) {
            checkBoxDialogPanel.LIZ.LLJILLL(0, new C1098060eZV(Integer.valueOf(checkBoxDialogPanel.LIZ()), Integer.valueOf(checkBoxDialogPanel.LIZJ), "close_x", null));
            checkBoxDialogPanel.LIZ.LLJILJILJ(0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("toast_id", checkBoxDialogPanel.LIZ());
            jSONObject.put("window_type", checkBoxDialogPanel.LJ());
            if (checkBoxDialogPanel.LJ) {
                str = "group";
            } else {
                str = "private";
            }
            jSONObject.put("chat_type", str);
            jSONObject.put("conversation_id", checkBoxDialogPanel.LIZLLL);
            jSONObject.put("action_type", "click_button");
            jSONObject.put("report_value", "close_x");
            jSONObject.put("skyeye_extra", checkBoxDialogPanel.LIZLLL());
            C1866710yZG.LJI("im_warning_window", jSONObject);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS79S0100000_42.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.pa.CheckBoxDialogPanel$onBindData$3", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_panel_CheckBoxDialogPanel$onBindData$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        String str;
        VerticalButtonDialogPanel verticalButtonDialogPanel = (VerticalButtonDialogPanel) aCListenerS79S0100000_42.l0;
        Intrinsics.checkNotNull(view);
        verticalButtonDialogPanel.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            verticalButtonDialogPanel.LIZ.LLJILJILJ(0);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("toast_id", verticalButtonDialogPanel.LIZ());
            jSONObject.put("window_type", verticalButtonDialogPanel.LJ());
            if (verticalButtonDialogPanel.LJ) {
                str = "group";
            } else {
                str = "private";
            }
            jSONObject.put("chat_type", str);
            jSONObject.put("conversation_id", verticalButtonDialogPanel.LIZLLL);
            jSONObject.put("action_type", "click_button");
            jSONObject.put("report_value", "cancel");
            jSONObject.put("skyeye_extra", verticalButtonDialogPanel.LIZLLL());
            C1866710yZG.LJI("im_warning_window", jSONObject);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS79S0100000_42.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.pa.VerticalButtonDialogPanel$onBindData$2", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_panel_VerticalButtonDialogPanel$onBindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        String str;
        StandardFloaterPanel standardFloaterPanel = (StandardFloaterPanel) aCListenerS79S0100000_42.l0;
        Intrinsics.checkNotNull(view);
        standardFloaterPanel.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            C15KM c15km = standardFloaterPanel.LIZIZ;
            if (c15km == null) {
                standardFloaterPanel.LIZ();
            } else {
                String strLJIIJJI = GsonUtil.LJIIJJI(CollectionsKt__CollectionsJVMKt.listOf(new C15KJ(Integer.valueOf(standardFloaterPanel.LIZIZ()), "floater_close", null)));
                String str2 = "";
                if (strLJIIJJI == null) {
                    strLJIIJJI = "";
                }
                C15KU.LIZIZ(c15km.LIZJ, c15km.LIZ, c15km.LIZIZ, c15km.LIZLLL, strLJIIJJI);
                JSONObject jSONObject = new JSONObject();
                C15KM c15km2 = standardFloaterPanel.LIZIZ;
                if (c15km2 != null && (str = c15km2.LIZIZ) != null) {
                    str2 = str;
                }
                jSONObject.put("toast_code", str2);
                jSONObject.put("config_id", standardFloaterPanel.LIZIZ());
                jSONObject.put("ui_type", standardFloaterPanel.LIZJ());
                jSONObject.put("action_type", "click_button");
                jSONObject.put("report_value", "floater_close");
                jSONObject.put("skyeye_extra", c15km.LIZLLL);
                C1866710yZG.LJI("im_warning_global_floater", jSONObject);
                standardFloaterPanel.LIZ();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS79S0100000_42.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.glo.flo38.pa.StandardFloaterPanel$onBindData$2", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_global_floater_panel_StandardFloaterPanel$onBindData$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [kotlin.jvm.functions.Function0, kotlin.jvm.internal.Lambda] */
    public static void LIZ$38(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        DialogFragment dialogFragment = (DialogFragment) aCListenerS79S0100000_42.l0;
        dialogFragment.hasClickedBlank = false;
        dialogFragment.dismissAllowingStateLoss();
        ?? r0 = ((DialogFragment) aCListenerS79S0100000_42.l0).getInnerConfig().LJFF;
        if (r0 != 0) {
            r0.invoke();
        }
        C15LY.LIZJ(((DialogFragment) aCListenerS79S0100000_42.l0).getClickEventName(), ((DialogFragment) aCListenerS79S0100000_42.l0).getInnerConfig(), DialogFragment.CloseWay.CLICK_OPEN.reportName, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.DialogFragment$initListeners$1", "com_ss_android_ugc_aweme_location_permission_DialogFragment$initListeners$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        DialogFragment dialogFragment = (DialogFragment) aCListenerS79S0100000_42.l0;
        dialogFragment.hasClickedBlank = false;
        dialogFragment.dismissAllowingStateLoss();
        DialogFragment dialogFragment2 = (DialogFragment) aCListenerS79S0100000_42.l0;
        DialogFragment.CloseWay closeWay = DialogFragment.CloseWay.CLICK_LATER;
        dialogFragment2.onClose(closeWay);
        C15LY.LIZJ(((DialogFragment) aCListenerS79S0100000_42.l0).getClickEventName(), ((DialogFragment) aCListenerS79S0100000_42.l0).getInnerConfig(), closeWay.reportName, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.DialogFragment$initListeners$2", "com_ss_android_ugc_aweme_location_permission_DialogFragment$initListeners$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        aCListenerS79S0100000_42.getClass();
        C15ZF c15zf = new C15ZF();
        c15zf.LIZLLL("anchor_id", ((C15ZH) aCListenerS79S0100000_42.l0).b.mAnchorId);
        c15zf.LIZLLL("room_id", ((C15ZH) aCListenerS79S0100000_42.l0).b.mRoomId);
        c15zf.LIZLLL("bubble_type", "coupon_detail");
        c15zf.LIZLLL("page_name", "before_live");
        c15zf.LIZLLL("carrier_type", "button");
        c15zf.LJII();
        ((C15ZH) aCListenerS79S0100000_42.l0).b.mCouponDescImageView.performClick();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.bro.ui.LiveRoomCouponListFragment$17$2", "com_bytedance_android_livesdk_livecommerce_broadcast_ui_LiveRoomCouponListFragment$17$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        DialogFragment dialogFragment = (DialogFragment) aCListenerS79S0100000_42.l0;
        dialogFragment.hasClickedBlank = false;
        dialogFragment.dismissAllowingStateLoss();
        DialogFragment dialogFragment2 = (DialogFragment) aCListenerS79S0100000_42.l0;
        DialogFragment.CloseWay closeWay = DialogFragment.CloseWay.CLICK_CLOSE;
        dialogFragment2.onClose(closeWay);
        C15LY.LIZJ(((DialogFragment) aCListenerS79S0100000_42.l0).getClickEventName(), ((DialogFragment) aCListenerS79S0100000_42.l0).getInnerConfig(), closeWay.reportName, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.loc2.per.DialogFragment$initListeners$3", "com_ss_android_ugc_aweme_location_permission_DialogFragment$initListeners$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$43(Y.ACListenerS79S0100000_42 r5, android.view.View r6) {
        /*
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension r0 = (com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension) r0
            boolean r0 = r0.LJIIJJI()
            r4 = 0
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension r0 = (com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension) r0
            com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r0 = r0.e
            java.lang.String r1 = "extensionDataRepo"
            if (r0 != 0) goto L19
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r4
        L19:
            com.ss.android.ugc.aweme.utils.AnchorUpdater r0 = r0.getUpdateAnchor()
            com.ss.android.ugc.aweme.services.publish.AnchorTransData r0 = r0.getValue()
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r5.l0
            com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension r0 = (com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension) r0
            com.ss.android.ugc.aweme.services.publish.ExtensionDataRepo r0 = r0.e
            if (r0 != 0) goto L2f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r4
        L2f:
            boolean r0 = X.C20833016Xl.LIZ(r0)
            if (r0 != 0) goto L3f
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension r1 = (com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension) r1
            java.lang.String r0 = "click_add_poi"
            r1.LJIJ(r0, r4)
            goto L48
        L3f:
            java.lang.Object r1 = r5.l0
            com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension r1 = (com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension) r1
            com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$ClickSource r0 = com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension.ClickSource.NORMAL
            r1.LJIJI(r0)
        L48:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L94
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto La0
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L94
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L94
            if (r0 == 0) goto La0
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L94
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L94
            r2.<init>()     // Catch: java.lang.Exception -> L94
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L94
            r2.append(r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L94
            r2.append(r0)     // Catch: java.lang.Exception -> L94
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L94
            if (r6 == 0) goto L81
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L94
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L94
        L81:
            r2.append(r4)     // Catch: java.lang.Exception -> L94
            r2.append(r1)     // Catch: java.lang.Exception -> L94
            r2.append(r3)     // Catch: java.lang.Exception -> L94
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L94
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L94
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L94
            return
        L94:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$onCreate$2"
            java.lang.String r2 = "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        La0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS79S0100000_42.LIZ$43(Y.ACListenerS79S0100000_42, android.view.View):void");
    }

    public static void LIZ$45(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        PoiVideoView poiVideoView;
        String simpleName;
        SlidesPhotosView slidesPhotosView;
        PoiPlayer poiPlayer = (PoiPlayer) aCListenerS79S0100000_42.l0;
        if (!poiPlayer.g ? !((poiVideoView = poiPlayer.n) == null || !poiVideoView.LJ().isPlaying()) : !((slidesPhotosView = poiPlayer.s) == null || !slidesPhotosView.f11741t.g)) {
            ((PoiPlayer) aCListenerS79S0100000_42.l0).LJIIJJI();
            ((PoiPlayer) aCListenerS79S0100000_42.l0).getMControllerImg().setImageDrawable(((PoiPlayer) aCListenerS79S0100000_42.l0).i);
            ((PoiPlayer) aCListenerS79S0100000_42.l0).getMControllerImg().setVisibility(0);
        } else {
            ((PoiPlayer) aCListenerS79S0100000_42.l0).LJIIL(PoiPlayActionType.MANUAL_PLAY);
            ((PoiPlayer) aCListenerS79S0100000_42.l0).getMControllerImg().setImageDrawable(((PoiPlayer) aCListenerS79S0100000_42.l0).j);
            ImageView mControllerImg = ((PoiPlayer) aCListenerS79S0100000_42.l0).getMControllerImg();
            final PoiPlayer poiPlayer2 = (PoiPlayer) aCListenerS79S0100000_42.l0;
            TimonTransmit.android_view_View_postDelayed(mControllerImg, new Runnable() { // from class: X.15Ww
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    poiPlayer2.getMControllerImg().setVisibility(8);
                }
            }, poiPlayer2.k);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.PoiPlayer$bindVideoView$2", "com_ss_android_ugc_aweme_poi_player_PoiPlayer$bindVideoView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        PoiVideoView poiVideoView = ((PoiVideoPlayer) aCListenerS79S0100000_42.l0).e;
        if (poiVideoView != null && poiVideoView.LJ().isPlaying()) {
            PoiVideoView poiVideoView2 = ((PoiVideoPlayer) aCListenerS79S0100000_42.l0).e;
            if (poiVideoView2 != null) {
                poiVideoView2.LJ().pause();
            }
            ((PoiVideoPlayer) aCListenerS79S0100000_42.l0).getControllerImg().setImageDrawable(((PoiVideoPlayer) aCListenerS79S0100000_42.l0).b);
            ((PoiVideoPlayer) aCListenerS79S0100000_42.l0).getControllerImg().setVisibility(0);
        } else {
            ((PoiVideoPlayer) aCListenerS79S0100000_42.l0).LJIIIZ(PoiPlayActionType.MANUAL_PLAY);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.PoiVideoPlayer$bindVideoView$2", "com_ss_android_ugc_aweme_poi_player_PoiVideoPlayer$bindVideoView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$49(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        aCListenerS79S0100000_42.getClass();
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(((AbstractC20683915py) aCListenerS79S0100000_42.l0).LIZLLL.getExtras().getString("ecom_share_track_params"), ((AbstractC20683915py) aCListenerS79S0100000_42.l0).LIZLLL.getItemType(), ((AbstractC20683915py) aCListenerS79S0100000_42.l0).LJI.key(), "token", ((AbstractC20683915py) aCListenerS79S0100000_42.l0).LJ, null);
        AbstractC20683915py abstractC20683915py = (AbstractC20683915py) aCListenerS79S0100000_42.l0;
        abstractC20683915py.LJIILJJIL("copy_code");
        if (abstractC20683915py.LJIILIIL()) {
            abstractC20683915py.LIZJ().dismiss();
        }
        AbstractC20683915py abstractC20683915py2 = (AbstractC20683915py) aCListenerS79S0100000_42.l0;
        boolean z = abstractC20683915py2.LJII;
        Aweme aweme = abstractC20683915py2.LIZJ;
        String str = abstractC20683915py2.LJ;
        String string = abstractC20683915py2.LIZLLL.getExtras().getString("panel_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ShareDownloadExtensionsKt.LIZJ(z, true, aweme, str, string, ((AbstractC20683915py) aCListenerS79S0100000_42.l0).LJI.key(), "copy_code", false, false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.AbsSaveWithTokenDialog$getCommandShareLayout$1", "com_ss_android_ugc_aweme_share_improve_ui_AbsSaveWithTokenDialog$getCommandShareLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        String strString;
        ((CommentFragment) aCListenerS79S0100000_42.l0).xV(true);
        Context context = ((CommentFragment) aCListenerS79S0100000_42.l0).getContext();
        if (context != null && (strString = PluginResourcesKt.string(context, R.string.__res_0x7f111739)) != null) {
            CommentTitleBarView commentTitleBarView = ((CommentFragment) aCListenerS79S0100000_42.l0).s;
            if (commentTitleBarView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
                commentTitleBarView = null;
            }
            commentTitleBarView.setCommentTitle(strString);
        }
        CommentTitleBarView commentTitleBarView2 = ((CommentFragment) aCListenerS79S0100000_42.l0).s;
        if (commentTitleBarView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
            commentTitleBarView2 = null;
        }
        CommentSkuPanelView commentSkuPanelView = commentTitleBarView2.d;
        if (commentSkuPanelView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentSkuPanel");
            commentSkuPanelView = null;
        }
        CommentViewModel commentViewModel = commentTitleBarView2.l;
        if (commentViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            commentViewModel = null;
        }
        commentSkuPanelView.LIZ(commentViewModel.i);
        ((LinkedHashMap) ((CommentFragment) aCListenerS79S0100000_42.l0).u.i).clear();
        ((CommentFragment) aCListenerS79S0100000_42.l0).K.invoke();
        CommentViewModel commentViewModel2 = ((CommentFragment) aCListenerS79S0100000_42.l0).u;
        StatTagItem statTagItem = new StatTagItem(1L, -1L, "", "", -2L, true, "", 0L);
        commentViewModel2.getClass();
        commentViewModel2.z.LJI(statTagItem, true);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.v.CommentFragment$initViews$2", "com_bytedance_android_shopping_anchorv3_comment_view_CommentFragment$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        SharePictureDialog sharePictureDialog = (SharePictureDialog) aCListenerS79S0100000_42.l0;
        String simpleName = null;
        if (sharePictureDialog.mImagesLoadSuccess) {
            C20712915ue.LIZ(ProfileManager.VERSION, "share_button", sharePictureDialog.mJsonMob);
            SharePictureDialog sharePictureDialog2 = (SharePictureDialog) aCListenerS79S0100000_42.l0;
            C0XDU c0xdu = sharePictureDialog2.mQrShareHolder;
            if (c0xdu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mQrShareHolder");
                c0xdu = null;
            }
            sharePictureDialog2.saveBitmapAndJumpToApp(c0xdu.LIZ());
        } else {
            C20712915ue.LIZ("0", "share_button", sharePictureDialog.mJsonMob);
            ((SharePictureDialog) aCListenerS79S0100000_42.l0).mShareFailMsg = "download_fail";
            ShareManager shareManagerInst = ShareManager.inst();
            String str = ((SharePictureDialog) aCListenerS79S0100000_42.l0).mSharePlatform;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSharePlatform");
                str = null;
            }
            ShareHelper.goShareChannelMainPage(shareManagerInst.getShareItem(str), ((SharePictureDialog) aCListenerS79S0100000_42.l0).getContext());
            InterfaceC20693515rW interfaceC20693515rW = ((SharePictureDialog) aCListenerS79S0100000_42.l0).shareListener;
            if (interfaceC20693515rW != null) {
                interfaceC20693515rW.onSuccess();
            }
            super/*android.app.Dialog*/.dismiss();
        }
        CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog, click share button");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tc.pic8.SharePictureDialog$initView$1", "com_ss_android_ugc_aweme_tc21_picture_SharePictureDialog$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        ((com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS79S0100000_42.l0).w.X2().g.setValue(new C15ON("click", ((com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS79S0100000_42.l0).w.i7(), -1));
        ((com.ss.android.ugc.aweme.trade.goods.view.MenuGoodsHeaderView) aCListenerS79S0100000_42.l0).getDataCenter().LJFF().setValue(Boolean.TRUE);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.MenuGoodsHeaderView$handleBack$1", "com_ss_android_ugc_aweme_trade_goods_view_MenuGoodsHeaderView$handleBack$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        ((com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS79S0100000_42.l0).w.X2().g.setValue(new C15ON("click", ((com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS79S0100000_42.l0).w.i7(), -1));
        ((com.ss.android.ugc.aweme.trade.goods.view.OldGoodsHeaderView) aCListenerS79S0100000_42.l0).getDataCenter().LJFF().setValue(Boolean.TRUE);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.OldGoodsHeaderView$handleBack$1", "com_ss_android_ugc_aweme_trade_goods_view_OldGoodsHeaderView$handleBack$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        ILargeFontModeService iLargeFontModeService;
        DmtSettingSwitch dmtSettingSwitch = ((SwitchFontModeDialog) aCListenerS79S0100000_42.l0).f80switch;
        String simpleName = null;
        if (dmtSettingSwitch != null) {
            boolean zIsChecked = dmtSettingSwitch.isChecked();
            SwitchFontModeDialog switchFontModeDialog = (SwitchFontModeDialog) aCListenerS79S0100000_42.l0;
            if (!NoDoubleClickUtils.isDoubleClick(view) && ((iLargeFontModeService = switchFontModeDialog.largeFontModeService) == null || (!zIsChecked) != iLargeFontModeService.isLargeFontMode())) {
                int i = C20643915jW.LIZ;
                int modeLevel = switchFontModeDialog.curFontMode.getModeLevel();
                boolean z = !zIsChecked;
                Context context = switchFontModeDialog.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C20643915jW.LIZJ(modeLevel, switchFontModeDialog.getFontMode(z, context).getModeLevel(), "large_font_mode_status_button_click", "layer", null);
                NunkiDegradeV5ExpKt.LIZ().storeBoolean("font_scale_change_flag", true);
                DmtSettingSwitch dmtSettingSwitch2 = switchFontModeDialog.f80switch;
                if (dmtSettingSwitch2 != null) {
                    dmtSettingSwitch2.setCheckedWithoutAnimator(z);
                }
                Context context2 = switchFontModeDialog.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                switchFontModeDialog.showConfirmDialog(context2, z);
                ALog.i("LargeFontModeDialog", "click switch button");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.di.SwitchFontModeDialog$initView$2", "com_ss_ugc_aweme_large_font_mode_impl_dialog_SwitchFontModeDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String jumpSchema;
        aCListenerS79S0100000_42.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((C20538515Ie) aCListenerS79S0100000_42.l0).d.setVisibility(8);
            C20538515Ie c20538515Ie = (C20538515Ie) aCListenerS79S0100000_42.l0;
            C15IZ c15iz = c20538515Ie.a;
            MissionCardBody missionCardBody = c20538515Ie.j;
            AbsMissionCardStyle absMissionCardStyle = c20538515Ie.i;
            if (absMissionCardStyle != null) {
                jumpSchema = absMissionCardStyle.getJumpSchema();
            } else {
                jumpSchema = null;
            }
            c15iz.LIZ(missionCardBody, jumpSchema);
            ((C20538515Ie) aCListenerS79S0100000_42.l0).j2("button");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.de.mission.vie6.WorkBenchMissionStyle1ViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_mission_viewHolder_WorkBenchMissionStyle1ViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$59(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String jumpSchema;
        aCListenerS79S0100000_42.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((C20538715Ig) aCListenerS79S0100000_42.l0).d.setVisibility(8);
            C20538715Ig c20538715Ig = (C20538715Ig) aCListenerS79S0100000_42.l0;
            C15IZ c15iz = c20538715Ig.a;
            MissionCardBody missionCardBody = c20538715Ig.j;
            AbsMissionCardStyle absMissionCardStyle = c20538715Ig.i;
            if (absMissionCardStyle != null) {
                jumpSchema = absMissionCardStyle.getJumpSchema();
            } else {
                jumpSchema = null;
            }
            c15iz.LIZ(missionCardBody, jumpSchema);
            ((C20538715Ig) aCListenerS79S0100000_42.l0).j2("button");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.de.mission.vie6.WorkBenchMissionStyle2ViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_mission_viewHolder_WorkBenchMissionStyle2ViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String jumpSchema;
        aCListenerS79S0100000_42.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((C20538615If) aCListenerS79S0100000_42.l0).d.setVisibility(8);
            C20538615If c20538615If = (C20538615If) aCListenerS79S0100000_42.l0;
            C15IZ c15iz = c20538615If.a;
            MissionCardBody missionCardBody = c20538615If.j;
            AbsMissionCardStyle absMissionCardStyle = c20538615If.i;
            if (absMissionCardStyle != null) {
                jumpSchema = absMissionCardStyle.getJumpSchema();
            } else {
                jumpSchema = null;
            }
            c15iz.LIZ(missionCardBody, jumpSchema);
            ((C20538615If) aCListenerS79S0100000_42.l0).j2("button");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.de.mission.vie6.WorkBenchMissionStyle3ViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_mission_viewHolder_WorkBenchMissionStyle3ViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String jumpSchema;
        aCListenerS79S0100000_42.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((C20539015Ij) aCListenerS79S0100000_42.l0).d.setVisibility(8);
            C20539015Ij c20539015Ij = (C20539015Ij) aCListenerS79S0100000_42.l0;
            C15IZ c15iz = c20539015Ij.a;
            MissionCardBody missionCardBody = c20539015Ij.j;
            AbsMissionCardStyle absMissionCardStyle = c20539015Ij.i;
            if (absMissionCardStyle != null) {
                jumpSchema = absMissionCardStyle.getJumpSchema();
            } else {
                jumpSchema = null;
            }
            c15iz.LIZ(missionCardBody, jumpSchema);
            ((C20539015Ij) aCListenerS79S0100000_42.l0).j2("task_card");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.de.mission.vie6.WorkBenchMissionViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_workbench_detail_mission_viewHolder_WorkBenchMissionViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$65(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        WebcastAnnouncementInfo webcastAnnouncementInfoLJJLL;
        aCListenerS79S0100000_42.getClass();
        C1866710yZG.onEventV3("livesdk_imsubmitannounce_click");
        final LiveAdvanceNoticeDialogEditPan liveAdvanceNoticeDialogEditPan = (LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0;
        Conversation conversation = liveAdvanceNoticeDialogEditPan.f;
        ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel = liveAdvanceNoticeDialogEditPan.g;
        String simpleName = null;
        if (conversation != null && imAdvancedNoticeSettingModel != null && (webcastAnnouncementInfoLJJLL = imAdvancedNoticeSettingModel.LJJLL()) != null && webcastAnnouncementInfoLJJLL.getAnnouncementId() != null && webcastAnnouncementInfoLJJLL.getScheduleTime() != null) {
            Long announcementId = webcastAnnouncementInfoLJJLL.getAnnouncementId();
            webcastAnnouncementInfoLJJLL.getScheduleTime();
            webcastAnnouncementInfoLJJLL.getContent();
            if (announcementId != null) {
                announcementId.longValue();
                LiveAdvancedNoticeApi.LIZ.getClass();
                LiveAdvancedNoticeApi value = LiveAdvancedNoticeApi.Companion.LIZJ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                LiveAdvancedNoticeApi liveAdvancedNoticeApi = value;
                long jLongValue = announcementId.longValue();
                String strLIZ = C0FQE.LIZ();
                long conversationShortId = conversation.getConversationShortId();
                String str = liveAdvanceNoticeDialogEditPan.h;
                if (str == null) {
                    str = "";
                }
                C1831510xeU.LIZJ(liveAdvancedNoticeApi.sendLiveAppointment(jLongValue, strLIZ, true, conversationShortId, str), new ApiObserver<BaseResponse>() { // from class: X.0Uge
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        DmtToast.makeNeutralToast(liveAdvanceNoticeDialogEditPan.getContext(), C0FEA.LIZ(R.string.__res_0x7f114529)).show();
                        super.onError(e);
                        IMLog.e(liveAdvanceNoticeDialogEditPan.d, e);
                    }
                }, null);
                ((TextView) liveAdvanceNoticeDialogEditPan.D1(R.id.xru)).setEnabled(false);
                ((TextView) liveAdvanceNoticeDialogEditPan.D1(R.id.xru)).setText(C0FEA.LIZ(R.string.__res_0x7f11494a));
                Function0<Unit> function0 = liveAdvanceNoticeDialogEditPan.c;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.l.v.LiveAdvanceNoticeDialogEditPan$initBtnClick$1", "com_ss_android_ugc_aweme_im_sdk_chat_input_live_view_LiveAdvanceNoticeDialogEditPan$initBtnClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String str;
        aCListenerS79S0100000_42.getClass();
        C15UM c15um = C15UM.LIZ;
        if (((CommentFragment) aCListenerS79S0100000_42.l0).u.LJIIL()) {
            str = "pic";
        } else {
            str = "list";
        }
        Context context = ((CommentFragment) aCListenerS79S0100000_42.l0).getContext();
        c15um.getClass();
        C15UM.LJIILJJIL(context, str);
        CommentFragment commentFragment = (CommentFragment) aCListenerS79S0100000_42.l0;
        commentFragment.u.u = !r1.u;
        RecyclerView recyclerView = commentFragment.e;
        String simpleName = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentRecyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        ((CommentFragment) aCListenerS79S0100000_42.l0).u.LJJIJ(CommentRefreshFrom.OTHER);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.v.CommentFragment$initViews$5", "com_bytedance_android_shopping_anchorv3_comment_view_CommentFragment$initViews$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        String str;
        CommentViewModelV2 commentViewModelV2 = ((com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI) aCListenerS79S0100000_42.l0).f;
        if (commentViewModelV2 != null) {
            C15UM c15um = C15UM.LIZ;
            if (commentViewModelV2.LJIIL()) {
                str = "pic";
            } else {
                str = "list";
            }
            Context context = ((com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI) aCListenerS79S0100000_42.l0).e;
            c15um.getClass();
            C15UM.LJIILJJIL(context, str);
            boolean z = !commentViewModelV2.f7013m;
            commentViewModelV2.f7013m = z;
            com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI floatWindowUI = (com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI) aCListenerS79S0100000_42.l0;
            if (z) {
                ImageView imageView = floatWindowUI.k;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0818e1);
                }
            } else {
                ImageView imageView2 = floatWindowUI.k;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f0818e3);
                }
            }
            commentViewModelV2.LJJIJ(CommentRefreshFrom.CLICK_MODE_SWITCH);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.fl.FloatWindowUI$initListener$1", "com_bytedance_android_shopping_anchorv3_commentv2_floatwindow_FloatWindowUI$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String productId;
        C15PS c15ps = (C15PS) ((com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI) aCListenerS79S0100000_42.l0).f7012m.getValue();
        if (c15ps != null) {
            c15ps.LJFF();
        }
        com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI floatWindowUI = (com.bytedance.android.shopping.anchorv3.commentv2.floatwindow.FloatWindowUI) aCListenerS79S0100000_42.l0;
        Context context = floatWindowUI.e;
        String simpleName = null;
        if (context != null) {
            C15UM c15um = C15UM.LIZ;
            CommentViewModelV2 commentViewModelV2 = floatWindowUI.f;
            if (commentViewModelV2 != null) {
                productId = commentViewModelV2.getProductId();
            } else {
                productId = null;
            }
            c15um.getClass();
            C15UM.LJIIJ(context, productId, false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com17.fl.FloatWindowUI$initListener$2", "com_bytedance_android_shopping_anchorv3_commentv2_floatwindow_FloatWindowUI$initListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String str;
        C20562315Ri c20562315Ri;
        C15RP c15rp = ((FloatWindowUI) aCListenerS79S0100000_42.l0).e;
        String simpleName = null;
        if (c15rp != null) {
            C15UM c15um = C15UM.LIZ;
            String str2 = "pic";
            if (c15rp.LIZJ()) {
                str = "pic";
            } else {
                str = "list";
            }
            Context context = ((FloatWindowUI) aCListenerS79S0100000_42.l0).d;
            c15um.getClass();
            C15UM.LJIILJJIL(context, str);
            C20559515Qg c20559515Qg = ((FloatWindowUI) aCListenerS79S0100000_42.l0).g;
            if (c20559515Qg != null) {
                c20562315Ri = c20559515Qg.LIZLLL;
            } else {
                c20562315Ri = null;
            }
            String event = EventName.CLICK.getEvent();
            String type = EntranceType.LIST_PIC_MODE_SWITCH.getType();
            Pair[] pairArr = new Pair[1];
            C15RP c15rp2 = ((FloatWindowUI) aCListenerS79S0100000_42.l0).e;
            if (c15rp2 == null || !c15rp2.LIZJ()) {
                str2 = "list";
            }
            pairArr[0] = TuplesKt.to("comment_switch_type", str2);
            C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(pairArr), CommentBtmId.FLOAT_MULTI_SWITCH.getId(), view, 48);
            Map<String, Object> map = c15rp.LIZJ.LIZLLL.LIZ;
            MultiPicMode multiPicMode = MultiPicMode.LIST;
            int iLIZIZ = C621002Np.LIZIZ(map, "multi_pic_mode", multiPicMode.getMode());
            MultiPicMode multiPicMode2 = MultiPicMode.PIC;
            if (iLIZIZ == multiPicMode2.getMode()) {
                c15rp.LIZJ.LIZIZ(multiPicMode);
            } else {
                c15rp.LIZJ.LIZIZ(multiPicMode2);
            }
            FloatWindowUI floatWindowUI = (FloatWindowUI) aCListenerS79S0100000_42.l0;
            if (c15rp.LIZJ()) {
                ImageView imageView = floatWindowUI.j;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0818e1);
                }
            } else {
                ImageView imageView2 = floatWindowUI.j;
                if (imageView2 != null) {
                    imageView2.setImageResource(R.drawable.__res_0x7f0818e3);
                }
            }
            c15rp.LJFF.LJ(null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.uitree.float.FloatWindowUI$initListener$1", "com_bytedance_android_shopping_commentv3_uitree_float_FloatWindowUI$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$15(Y.ACListenerS79S0100000_42 r11, android.view.View r12) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS79S0100000_42.LIZ$15(Y.ACListenerS79S0100000_42, android.view.View):void");
    }

    public static void LIZ$24(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        PoiStruct poiStruct;
        PoiBundle poiBundle;
        Aweme aweme;
        PoiStruct poiStruct2;
        IPoiService iPoiServiceLLJJJJLIIL;
        String eventType;
        String awemeId;
        String mTradeOuterGroupType;
        String fTask;
        String fToken;
        String mTradeOuterGroupType2;
        String awemeId2;
        String fTaskSceneName;
        String scene;
        String imChatType;
        String imGroupOwnerIdType;
        String imGroupType;
        FeedParam feedParamLJJ;
        String imPrivateType;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        FeedParam feedParamLJJ4;
        FeedParam feedParamLJJ5;
        FeedParam feedParamLJJ6;
        PoiFeedParam poiFeedParam;
        FeedParam feedParamLJJ7;
        PoiFeedParam poiFeedParam2;
        FeedParam feedParamLJJ8;
        PoiFeedParam poiFeedParam3;
        FeedParam feedParamLJJ9;
        PoiFeedParam poiFeedParam4;
        FeedParam feedParamLJJ10;
        PoiFeedParam poiFeedParam5;
        FeedParam feedParamLJJ11;
        PoiFeedParam poiFeedParam6;
        FeedParam feedParamLJJ12;
        PoiFeedParam poiFeedParam7;
        Aweme aweme2;
        VideoItemParams videoItemParams = ((C16L8) aCListenerS79S0100000_42.l0).videoItemParams;
        String simpleName = null;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
            poiStruct = aweme2.getPoiStruct();
        } else {
            poiStruct = null;
        }
        C16L8 c16l8 = (C16L8) aCListenerS79S0100000_42.l0;
        VideoItemParams videoItemParams2 = c16l8.videoItemParams;
        if (videoItemParams2 == null || (aweme = videoItemParams2.getAweme()) == null || (poiStruct2 = aweme.getPoiStruct()) == null || (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) == null) {
            poiBundle = new PoiBundle();
        } else {
            VideoItemParams videoItemParams3 = c16l8.videoItemParams;
            String str = "";
            if (videoItemParams3 == null || (eventType = videoItemParams3.getEventType()) == null) {
                eventType = "";
            }
            C207643167a c207643167aLLJJI = iPoiServiceLLJJJJLIIL.LLJJI(aweme, poiStruct2, eventType, null, false);
            if (c207643167aLLJJI == null) {
                poiBundle = new PoiBundle();
            } else {
                c207643167aLLJJI.LJJJJIZL = "click_feed_button";
                c207643167aLLJJI.LJIILIIL = eventType;
                c207643167aLLJJI.LJJLIIIJ = eventType;
                VideoItemParams videoItemParams4 = c16l8.videoItemParams;
                if (videoItemParams4 != null && (feedParamLJJ12 = videoItemParams4.LJJ()) != null && (poiFeedParam7 = feedParamLJJ12.getPoiFeedParam()) != null) {
                    awemeId = poiFeedParam7.getAwemeId();
                } else {
                    awemeId = null;
                }
                c207643167aLLJJI.LJJLIIJ = awemeId;
                VideoItemParams videoItemParams5 = c16l8.videoItemParams;
                if (videoItemParams5 == null || (feedParamLJJ11 = videoItemParams5.LJJ()) == null || (poiFeedParam6 = feedParamLJJ11.getPoiFeedParam()) == null || (mTradeOuterGroupType = poiFeedParam6.getMTradeOuterGroupType()) == null) {
                    mTradeOuterGroupType = "";
                }
                c207643167aLLJJI.LJJLIL = mTradeOuterGroupType;
                c207643167aLLJJI.LJLJLLL = C1489110okE.LIZ(aweme);
                VideoItemParams videoItemParams6 = c16l8.videoItemParams;
                if (videoItemParams6 == null || (feedParamLJJ10 = videoItemParams6.LJJ()) == null || (poiFeedParam5 = feedParamLJJ10.getPoiFeedParam()) == null || (fTask = poiFeedParam5.getFTask()) == null) {
                    fTask = "";
                }
                c207643167aLLJJI.LJJZZIII = fTask;
                VideoItemParams videoItemParams7 = c16l8.videoItemParams;
                if (videoItemParams7 == null || (feedParamLJJ9 = videoItemParams7.LJJ()) == null || (poiFeedParam4 = feedParamLJJ9.getPoiFeedParam()) == null || (fToken = poiFeedParam4.getFToken()) == null) {
                    fToken = "";
                }
                c207643167aLLJJI.LJL = fToken;
                VideoItemParams videoItemParams8 = c16l8.videoItemParams;
                if (videoItemParams8 == null || (feedParamLJJ8 = videoItemParams8.LJJ()) == null || (poiFeedParam3 = feedParamLJJ8.getPoiFeedParam()) == null || (mTradeOuterGroupType2 = poiFeedParam3.getMTradeOuterGroupType()) == null) {
                    mTradeOuterGroupType2 = "";
                }
                c207643167aLLJJI.LJJLIL = mTradeOuterGroupType2;
                VideoItemParams videoItemParams9 = c16l8.videoItemParams;
                if (videoItemParams9 == null || (feedParamLJJ7 = videoItemParams9.LJJ()) == null || (poiFeedParam2 = feedParamLJJ7.getPoiFeedParam()) == null || (awemeId2 = poiFeedParam2.getAwemeId()) == null) {
                    awemeId2 = "";
                }
                c207643167aLLJJI.LJJLIIJ = awemeId2;
                VideoItemParams videoItemParams10 = c16l8.videoItemParams;
                if (videoItemParams10 == null || (feedParamLJJ6 = videoItemParams10.LJJ()) == null || (poiFeedParam = feedParamLJJ6.getPoiFeedParam()) == null || (fTaskSceneName = poiFeedParam.getFTaskSceneName()) == null) {
                    fTaskSceneName = "";
                }
                c207643167aLLJJI.LJLI = fTaskSceneName;
                VideoItemParams videoItemParams11 = c16l8.videoItemParams;
                if (videoItemParams11 == null || (feedParamLJJ5 = videoItemParams11.LJJ()) == null || (scene = feedParamLJJ5.getScene()) == null) {
                    scene = "";
                }
                c207643167aLLJJI.LJLILLLLZI = scene;
                VideoItemParams videoItemParams12 = c16l8.videoItemParams;
                if (videoItemParams12 == null || (feedParamLJJ4 = videoItemParams12.LJJ()) == null || (imChatType = feedParamLJJ4.getImChatType()) == null) {
                    imChatType = "";
                }
                c207643167aLLJJI.LJJIJL = imChatType;
                VideoItemParams videoItemParams13 = c16l8.videoItemParams;
                if (videoItemParams13 == null || (feedParamLJJ3 = videoItemParams13.LJJ()) == null || (imGroupOwnerIdType = feedParamLJJ3.getImGroupOwnerIdType()) == null) {
                    imGroupOwnerIdType = "";
                }
                c207643167aLLJJI.LJJIJLIJ = imGroupOwnerIdType;
                VideoItemParams videoItemParams14 = c16l8.videoItemParams;
                if (videoItemParams14 == null || (feedParamLJJ2 = videoItemParams14.LJJ()) == null || (imGroupType = feedParamLJJ2.getImGroupType()) == null) {
                    imGroupType = "";
                }
                c207643167aLLJJI.LJJIZ = imGroupType;
                VideoItemParams videoItemParams15 = c16l8.videoItemParams;
                if (videoItemParams15 != null && (feedParamLJJ = videoItemParams15.LJJ()) != null && (imPrivateType = feedParamLJJ.getImPrivateType()) != null) {
                    str = imPrivateType;
                }
                c207643167aLLJJI.LJJIL = str;
                poiBundle = c207643167aLLJJI.LJI();
                Intrinsics.checkNotNullExpressionValue(poiBundle, "setup(...)");
            }
        }
        IPoiOpenPageService iPoiOpenPageServiceLJIIJJI = PoiOpenPageServiceImpl.LJIIJJI();
        if (iPoiOpenPageServiceLJIIJJI != null) {
            iPoiOpenPageServiceLJIIJJI.LJII(((C16L8) aCListenerS79S0100000_42.l0).getQContext().activity(), poiStruct, poiBundle, ((C16L8) aCListenerS79S0100000_42.l0).videoItemParams);
        }
        ALog.d("RecommendFeedCollectActionPresenter", "tryOpenPoiPage");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.p.RecommendFeedCollectActionPresenter$CollectionButton$mOpenDetailListener$1", "com_ss_android_ugc_aweme_feed_quick_presenter_poi_RecommendFeedCollectActionPresenter$CollectionButton$mOpenDetailListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String str;
        long jLongValue;
        long msgId;
        String conversationId;
        Long longOrNull;
        aCListenerS79S0100000_42.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1000L)) {
            Intrinsics.checkNotNull(view);
            C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
            if (c1838840xqJ.LIZJ().LJIIJ(((C2249631Cuc) aCListenerS79S0100000_42.l0).Z4)) {
                Conversation conversation = ((C2249631Cuc) aCListenerS79S0100000_42.l0).Z4;
                Intrinsics.checkNotNull(conversation);
                if (!conversation.isMember()) {
                    C1745020vOz.LJII(((C2249631Cuc) aCListenerS79S0100000_42.l0).itemView.getContext(), R.string.__res_0x7f11488a, 0, 12);
                } else if (c1838840xqJ.LIZJ().LJII(((C2249631Cuc) aCListenerS79S0100000_42.l0).Z4)) {
                    C1745020vOz.LJII(((C2249631Cuc) aCListenerS79S0100000_42.l0).itemView.getContext(), R.string.__res_0x7f1140b0, 0, 12);
                } else {
                    Conversation conversation2 = ((C2249631Cuc) aCListenerS79S0100000_42.l0).Z4;
                    Intrinsics.checkNotNull(conversation2);
                    if (conversation2.isDissolved()) {
                        C1745020vOz.LJII(((C2249631Cuc) aCListenerS79S0100000_42.l0).itemView.getContext(), R.string.__res_0x7f114133, 0, 12);
                    }
                }
            } else {
                final C2249631Cuc c2249631Cuc = (C2249631Cuc) aCListenerS79S0100000_42.l0;
                DmtTextView dmtTextView = c2249631Cuc.T4;
                if (dmtTextView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("subscribeBtnTv");
                    dmtTextView = null;
                }
                final boolean zIsSelected = dmtTextView.isSelected();
                c2249631Cuc.q4("livesdk_live_announce_card_click");
                C1854550yFe.LJLIL(1, c2249631Cuc.Z2().getConversationId(), String.valueOf(c2249631Cuc.Z2().getSender()));
                Message message = c2249631Cuc.a5;
                Pair[] pairArr = new Pair[1];
                if (zIsSelected) {
                    str = "appointment";
                } else {
                    str = "cancel_appointment";
                }
                pairArr[0] = TuplesKt.to("click_type", str);
                C571090MLg.LJI(message, "enterprise_click_company_message", MapsKt__MapsKt.hashMapOf(pairArr), null, 8);
                LiveAdvancedNoticeApi.LIZ.getClass();
                LiveAdvancedNoticeApi liveAdvancedNoticeApiLIZ = LiveAdvancedNoticeApi.Companion.LIZ();
                Message message2 = c2249631Cuc.a5;
                long conversationShortId = 0;
                if (message2 != null && (conversationId = message2.getConversationId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(conversationId)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                Message message3 = c2249631Cuc.a5;
                if (message3 != null) {
                    msgId = message3.getMsgId();
                } else {
                    msgId = 0;
                }
                Message message4 = c2249631Cuc.a5;
                if (message4 != null) {
                    conversationShortId = message4.getConversationShortId();
                }
                C1831510xeU.LIZJ(liveAdvancedNoticeApiLIZ.subscribeLive(jLongValue, zIsSelected ? 1 : 0, msgId, conversationShortId, c2249631Cuc.e5), new ApiObserver<BaseResponse>() { // from class: X.16br
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(BaseResponse baseResponse) {
                        String string;
                        BaseResponse baseResponse2 = baseResponse;
                        if (baseResponse2 != null && baseResponse2.status_code == 0) {
                            boolean z = zIsSelected;
                            C2249631Cuc c2249631Cuc2 = c2249631Cuc;
                            if (z) {
                                C1745020vOz.LJII(c2249631Cuc2.itemView.getContext(), R.string.__res_0x7f1143ed, 0, 12);
                                c2249631Cuc2.t4();
                                c2249631Cuc2.q4("livesdk_live_announce_card_click_success");
                            } else {
                                c2249631Cuc2.s4();
                            }
                            GroupConfigsManager groupConfigsManager = GroupConfigsManager.LIZ;
                            GroupConfigsManager.LJLIL(c2249631Cuc2.Z4);
                            IMLog.i(c2249631Cuc2.M4, "requestSubscribeLiving success");
                            return;
                        }
                        C2249631Cuc c2249631Cuc3 = c2249631Cuc;
                        if (baseResponse2 == null || (string = baseResponse2.status_msg) == null) {
                            string = c2249631Cuc3.itemView.getContext().getString(R.string.__res_0x7f114529);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        }
                        C1745020vOz.LJIIIIZZ(c2249631Cuc3.itemView.getContext(), string, 0, 12);
                        String str2 = c2249631Cuc3.M4;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestSubscribeLiving fail:");
                        sb.append(string);
                        IMLog.i(str2, StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onError(e);
                        String string = c2249631Cuc.itemView.getContext().getString(R.string.__res_0x7f114529);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        C1745020vOz.LJIIIIZZ(c2249631Cuc.itemView.getContext(), string, 0, 12);
                        String str2 = c2249631Cuc.M4;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("requestSubscribeLiving onError:");
                        sb.append(string);
                        IMLog.i(str2, StringBuilderCache.release(sb));
                    }
                }, null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.gr.LiveAdvancedAnnounceViewHolder$setOnClickListener$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_group_LiveAdvancedAnnounceViewHolder$setOnClickListener$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) throws JSONException {
        String str;
        String str2;
        Object tag;
        ImSecurityCheckboxConfig imSecurityCheckboxConfig;
        aCListenerS79S0100000_42.getClass();
        String simpleName = null;
        if (!PlatformAbility.LIZIZ.getInnerPush().LJII()) {
            FragmentActivity activity = ((ImSSEyeOneButtonDialog) aCListenerS79S0100000_42.l0).getActivity();
            String str3 = "";
            if (activity != null) {
                ImSSEyeOneButtonDialog imSSEyeOneButtonDialog = (ImSSEyeOneButtonDialog) aCListenerS79S0100000_42.l0;
                AppCompatCheckBox lastCheckedBox = imSSEyeOneButtonDialog.getLastCheckedBox();
                if (lastCheckedBox != null) {
                    tag = lastCheckedBox.getTag();
                } else {
                    tag = null;
                }
                if ((tag instanceof ImSecurityCheckboxConfig) && (imSecurityCheckboxConfig = (ImSecurityCheckboxConfig) tag) != null) {
                    String strLIZJ = imSecurityCheckboxConfig.LIZJ();
                    if (strLIZJ != null) {
                        str3 = strLIZJ;
                    }
                    String strLIZIZ = imSecurityCheckboxConfig.LIZIZ();
                    if (strLIZIZ != null) {
                        str3 = strLIZIZ;
                    }
                }
                imSSEyeOneButtonDialog.addActionsPath(activity, imSSEyeOneButtonDialog.getCurSelectedNextDialogId(), new C1098060eZV(Integer.valueOf(imSSEyeOneButtonDialog.getCurId()), Integer.valueOf(imSSEyeOneButtonDialog.getLevel()), str3, null));
                imSSEyeOneButtonDialog.goNextDialog(activity, imSSEyeOneButtonDialog.getCurId(), imSSEyeOneButtonDialog.getCurSelectedNextDialogId());
            }
            if (((ImSSEyeOneButtonDialog) aCListenerS79S0100000_42.l0).getCurSelectedNextDialogId() == 0) {
                str = "confirm";
            } else {
                str = "continue";
            }
            JSONObject jSONObject = new JSONObject();
            ImSSEyeOneButtonDialog imSSEyeOneButtonDialog2 = (ImSSEyeOneButtonDialog) aCListenerS79S0100000_42.l0;
            jSONObject.put("toast_id", imSSEyeOneButtonDialog2.getToastId());
            jSONObject.put("window_type", imSSEyeOneButtonDialog2.getMobWindowType());
            if (imSSEyeOneButtonDialog2.isGroupChat()) {
                str2 = "group";
            } else {
                str2 = "private";
            }
            jSONObject.put("chat_type", str2);
            jSONObject.put("conversation_id", imSSEyeOneButtonDialog2.getConversationId());
            jSONObject.put("action_type", str);
            jSONObject.put("report_value", str3);
            jSONObject.put("skyeye_extra", imSSEyeOneButtonDialog2.getExtra());
            C1866710yZG.LJI("im_warning_window", jSONObject);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.ImSSEyeOneButtonDialog$initOneButtonType$2", "com_ss_android_ugc_aweme_im_security_detectors_skyeye_dialogs_ImSSEyeOneButtonDialog$initOneButtonType$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$41(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str;
        AuthParams authParamsCl1;
        AuthorizationRequest authorizationRequestLJIIJ;
        CustomUserModel customUserModel;
        CustomUserModel.IsOwnState isOwnState;
        String str2;
        AuthParams authParamsCl12;
        AuthorizationRequest authorizationRequestLJIIJ2;
        CustomUserModel customUserModel2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        aCListenerS79S0100000_42.getClass();
        String simpleName = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._32x_res_0x7f0ac2ea)) != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 4) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((AwemeAuthFragment) aCListenerS79S0100000_42.l0).getDouyinUserLayout(), R.id._32x_res_0x7f0ac2ea);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(4);
            }
            int childCount = ((AwemeAuthFragment) aCListenerS79S0100000_42.l0).getAuthCustomUsersLayout().getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(((AwemeAuthFragment) aCListenerS79S0100000_42.l0).getAuthCustomUsersLayout(), i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, R.id._32x_res_0x7f0ac2ea)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(4);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._32x_res_0x7f0ac2ea);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
            Object tag = view.getTag();
            if (!(tag instanceof String) || (str = (String) tag) == null) {
                str = "";
            }
            AuthLevelViewModel authLevelViewModel = ((AwemeAuthFragment) aCListenerS79S0100000_42.l0).authLevelViewModel;
            if (authLevelViewModel != null && (authParamsCl12 = authLevelViewModel.cl1()) != null && (authorizationRequestLJIIJ2 = authParamsCl12.LJIIJ()) != null && (customUserModel2 = (CustomUserModel) authorizationRequestLJIIJ2.LIZJ.getValue()) != null) {
                customUserModel2.LIZ = str;
            }
            AuthLevelViewModel authLevelViewModel2 = ((AwemeAuthFragment) aCListenerS79S0100000_42.l0).authLevelViewModel;
            if (authLevelViewModel2 != null && (authParamsCl1 = authLevelViewModel2.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl1.LJIIJ()) != null && (customUserModel = (CustomUserModel) authorizationRequestLJIIJ.LIZJ.getValue()) != null) {
                if (Intrinsics.areEqual(view, ((AwemeAuthFragment) aCListenerS79S0100000_42.l0).getDouyinUserLayout())) {
                    AuthLevelViewModel authLevelViewModel3 = ((AwemeAuthFragment) aCListenerS79S0100000_42.l0).authLevelViewModel;
                    if (authLevelViewModel3 != null) {
                        authLevelViewModel3.H = "douyin_account_profile";
                    }
                    isOwnState = CustomUserModel.IsOwnState.YES;
                } else {
                    AuthLevelViewModel authLevelViewModel4 = ((AwemeAuthFragment) aCListenerS79S0100000_42.l0).authLevelViewModel;
                    if (authLevelViewModel4 != null) {
                        if (StringsKt__StringsJVMKt.startsWith$default(str, "default", false, 2, null)) {
                            str2 = "system_profile";
                        } else {
                            str2 = "edit_profile";
                        }
                        authLevelViewModel4.H = str2;
                    }
                    isOwnState = CustomUserModel.IsOwnState.NO;
                }
                customUserModel.LIZIZ = isOwnState;
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AwemeAuthFragment$bindUsers$4$1", "com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment$bindUsers$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        double dDoubleValue;
        String poiName;
        String str;
        String str2;
        String previousPage;
        String value;
        Double dValueOf;
        PoiMapConstants$DistanceType poiMapConstants$DistanceType;
        PoiBundle poiBundle;
        String str3;
        PoiMapParams poiMapParams;
        PoiBundle poiBundle2;
        PoiBundle poiBundle3;
        PoiStruct poiStruct;
        Double d;
        PoiStruct poiStruct2;
        Double d2;
        Context context = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).a.getContext();
        PoiDetail poiDetail = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).c;
        double dDoubleValue2 = 0.0d;
        if (poiDetail != null && (poiStruct2 = poiDetail.poiStruct) != null && (d2 = poiStruct2.poiLatitude) != null) {
            dDoubleValue = d2.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        PoiDetail poiDetail2 = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).c;
        if (poiDetail2 != null && (poiStruct = poiDetail2.poiStruct) != null && (d = poiStruct.poiLongitude) != null) {
            dDoubleValue2 = d.doubleValue();
        }
        PoiMapOptHeaderViewHolder poiMapOptHeaderViewHolder = (PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0;
        RoutePlan routePlan = poiMapOptHeaderViewHolder.f;
        PoiDetail poiDetail3 = poiMapOptHeaderViewHolder.c;
        String simpleName = null;
        if (poiDetail3 != null) {
            poiName = poiDetail3.getPoiName();
        } else {
            poiName = null;
        }
        C207494161h.LIZJ(context, dDoubleValue, dDoubleValue2, routePlan, poiName);
        PoiDetail poiDetail4 = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).c;
        if (poiDetail4 != null) {
            boolean zLIZIZ = C160M.LIZIZ(poiDetail4.poiStruct);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "poi_map");
            String poiId = poiDetail4.getPoiId();
            String str4 = "";
            if (poiId == null) {
                poiId = "";
            }
            eventMapBuilderNewBuilder.appendParam("poi_id", poiId);
            eventMapBuilderNewBuilder.appendParam("poi_backend_type", poiDetail4.getBackendType());
            eventMapBuilderNewBuilder.appendParam("poi_device_samecity", zLIZIZ ? 1 : 0);
            C160F c160f = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).d;
            if (c160f != null && (poiBundle3 = c160f.g) != null) {
                str = poiBundle3.authorId;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            C160F c160f2 = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).d;
            if (c160f2 != null && (poiBundle2 = c160f2.g) != null) {
                str2 = poiBundle2.awemeid;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", str2);
            C160F c160f3 = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).d;
            if (c160f3 != null && (poiMapParams = c160f3.c) != null) {
                previousPage = poiMapParams.getPreviousPage();
            } else {
                previousPage = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_page", previousPage);
            C160F c160f4 = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).d;
            if (c160f4 != null && (poiBundle = c160f4.g) != null && (str3 = poiBundle.sessionId) != null) {
                str4 = str3;
            }
            eventMapBuilderNewBuilder.appendParam("poi_enter_id", str4);
            C160F c160f5 = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).d;
            if (c160f5 != null && (poiMapConstants$DistanceType = c160f5.f4221m) != null) {
                value = poiMapConstants$DistanceType.getValue();
            } else {
                value = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_device_distance_type", value);
            C160F c160f6 = ((PoiMapOptHeaderViewHolder) aCListenerS79S0100000_42.l0).d;
            if (c160f6 != null) {
                dValueOf = Double.valueOf(c160f6.l);
            } else {
                dValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("poi_device_distance_m", C160J.LIZJ(dValueOf));
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("open_navigator", mapBuilder);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ada.vie.PoiMapOptHeaderViewHolder$initClickListener$5", "com_ss_android_ugc_aweme_poi_adapter_viewholder_PoiMapOptHeaderViewHolder$initClickListener$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$44(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        Context componentContext;
        ExtensionDataRepo extensionDataRepo = ((PoiPublishExtension) aCListenerS79S0100000_42.l0).e;
        String simpleName = null;
        if (extensionDataRepo == null) {
            Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
            extensionDataRepo = null;
        }
        if (!C20833016Xl.LIZ(extensionDataRepo)) {
            view.sendAccessibilityEvent(1);
            view.setContentDescription(view.getContext().getString(R.string.__res_0x7f1168a0));
            ((PoiPublishExtension) aCListenerS79S0100000_42.l0).LJFF();
            LinearLayout linearLayout = ((PoiPublishExtension) aCListenerS79S0100000_42.l0).q;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPoiContainer");
                linearLayout = null;
            }
            linearLayout.setVisibility(0);
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(new C1990407kB());
            PoiPublishExtension poiPublishExtension = (PoiPublishExtension) aCListenerS79S0100000_42.l0;
            poiPublishExtension.z = false;
            poiPublishExtension.n.LIZ();
            if (((PoiPublishExtension) aCListenerS79S0100000_42.l0).LJIIJJI()) {
                ExtensionDataRepo extensionDataRepo2 = ((PoiPublishExtension) aCListenerS79S0100000_42.l0).e;
                if (extensionDataRepo2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("extensionDataRepo");
                    extensionDataRepo2 = null;
                }
                extensionDataRepo2.isPoiGoodsAdd().setValue(Boolean.FALSE);
                ((PoiPublishExtension) aCListenerS79S0100000_42.l0).I = null;
            }
            PoiVideoSetting.LIZ.getClass();
            if (!Intrinsics.areEqual(PoiVideoSetting.LIZJ(), Boolean.TRUE)) {
                BcmParams bcmParams = new BcmParams();
                try {
                    bcmParams.put("life_alliance_task_id", "");
                    bcmParams.put("life_alliance_task_order_id", "");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$refreshAnchorInfo$1", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$refreshAnchorInfo$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                BcmSDK bcmSDK = BcmSDK.LIZIZ;
                AVPublishExtensionComponent aVPublishExtensionComponent = ((PoiPublishExtension) aCListenerS79S0100000_42.l0).u;
                if (aVPublishExtensionComponent != null) {
                    componentContext = aVPublishExtensionComponent.getComponentContext();
                } else {
                    componentContext = null;
                }
                PageFinder pageFinderVia = PageFinder.via(componentContext);
                bcmSDK.getClass();
                BcmSDK.LIZIZ(pageFinderVia, bcmParams, false);
            }
            C1489610ol2.LIZ("business", "");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.p.pu.PoiPublishExtension$refreshAnchorInfo$1", "com_ss_android_ugc_aweme_poi_anchor_poi_publish_PoiPublishExtension$refreshAnchorInfo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        int i;
        ColorEffectType toModeType;
        boolean mIsOpened = ((ColorCorrectionSettingActivity) aCListenerS79S0100000_42.l0).Y3().getMIsOpened();
        DmtDialog.Builder builder = new DmtDialog.Builder((ColorCorrectionSettingActivity) aCListenerS79S0100000_42.l0);
        if (mIsOpened) {
            i = R.string.__res_0x7f117bde;
        } else {
            i = R.string.__res_0x7f117be0;
        }
        builder.setTitle(i);
        builder.setMessage(R.string.__res_0x7f117bd9);
        builder.setPositiveButton(R.string.__res_0x7f111e60, new ACListenerS52S0110000_42((ColorCorrectionSettingActivity) aCListenerS79S0100000_42.l0, mIsOpened, 0));
        String simpleName = null;
        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
        builder.setCancelable(false);
        builder.create().showDmtDialog();
        ((ColorCorrectionSettingActivity) aCListenerS79S0100000_42.l0).a4().getClass();
        ColorEffectType curModeType = ColorEffectManager.LIZ();
        if (mIsOpened) {
            toModeType = ColorEffectType.EFFECT_ORIGIN_COLOR;
        } else {
            toModeType = ((ColorCorrectionSettingActivity) aCListenerS79S0100000_42.l0).p;
        }
        Intrinsics.checkNotNullParameter(curModeType, "curModeType");
        Intrinsics.checkNotNullParameter(toModeType, "toModeType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("color_blind_mode_status_completed", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "color_blind_mode_settings_page"), TuplesKt.to("status", C20641115j4.LIZ(curModeType)), TuplesKt.to("to_status", C20641115j4.LIZ(toModeType))), "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "com.ss.android.ugc.aweme.setting.utils.csr.ColorEffectMobTracker", "onClickOpenColorCorrectMode", "(Lcom/ss/android/ugc/aweme/setting/utils/csr/ColorEffectType;Lcom/ss/android/ugc/aweme/setting/utils/csr/ColorEffectType;)V", ProfileManager.VERSION);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.cs.ColorCorrectionSettingActivity$initActionBtn$1", "com_ss_android_ugc_aweme_setting_ui_csr_ColorCorrectionSettingActivity$initActionBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$50(Y.ACListenerS79S0100000_42 r12, android.view.View r13) {
        /*
            Method dump skipped, instructions count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS79S0100000_42.LIZ$50(Y.ACListenerS79S0100000_42, android.view.View):void");
    }

    public static void LIZ$51(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        aCListenerS79S0100000_42.getClass();
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(((C20689415qr) aCListenerS79S0100000_42.l0).LJIILJJIL.getExtras().getString("ecom_share_track_params"), ((C20689415qr) aCListenerS79S0100000_42.l0).LJIILJJIL.getItemType(), ((C20689415qr) aCListenerS79S0100000_42.l0).LJIIZILJ.key(), "token", ((C20689415qr) aCListenerS79S0100000_42.l0).LJIILL, null);
        C20689415qr c20689415qr = (C20689415qr) aCListenerS79S0100000_42.l0;
        c20689415qr.LJIILJJIL("copy_code");
        if (c20689415qr.LJIILIIL()) {
            c20689415qr.LIZJ().dismiss();
        }
        String simpleName = null;
        if (!((C20689415qr) aCListenerS79S0100000_42.l0).LJIILIIL()) {
            C20689415qr c20689415qr2 = (C20689415qr) aCListenerS79S0100000_42.l0;
            if (c20689415qr2.LJIJJLI) {
                c20689415qr2.LJII(false);
                ShareDownloadProgressLayout shareDownloadProgressLayout = ((C20689415qr) aCListenerS79S0100000_42.l0).LJIJI;
                if (shareDownloadProgressLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressLayout");
                    shareDownloadProgressLayout = null;
                }
                shareDownloadProgressLayout.LIZIZ();
                shareDownloadProgressLayout.e.setText(R.string.__res_0x7f118073);
                ((C20689415qr) aCListenerS79S0100000_42.l0).LJIJJLI = false;
            }
        }
        C20689415qr c20689415qr3 = (C20689415qr) aCListenerS79S0100000_42.l0;
        boolean z = c20689415qr3.LJII;
        boolean z2 = c20689415qr3.LJIJ;
        Aweme aweme = c20689415qr3.LJIILIIL;
        String str = c20689415qr3.LJIILL;
        String string = c20689415qr3.LJIILJJIL.getExtras().getString("panel_type", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String strKey = ((C20689415qr) aCListenerS79S0100000_42.l0).LJIIZILJ.key();
        C20689415qr c20689415qr4 = (C20689415qr) aCListenerS79S0100000_42.l0;
        ShareDownloadExtensionsKt.LIZJ(z, z2, aweme, str, string, strKey, "copy_code", c20689415qr4.LJIJJLI, c20689415qr4.LJIL);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.ui.AutoSaveWithTokenDialog$addOperationView$2", "com_ss_android_ugc_aweme_share_improve_ui_AutoSaveWithTokenDialog$addOperationView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        Bundle extras;
        Intent intent;
        final LargeFontSettingsFragmentOpt largeFontSettingsFragmentOpt = (LargeFontSettingsFragmentOpt) aCListenerS79S0100000_42.l0;
        String simpleName = null;
        if (largeFontSettingsFragmentOpt.g == largeFontSettingsFragmentOpt.f) {
            FragmentActivity activity = largeFontSettingsFragmentOpt.getActivity();
            if (activity != null) {
                activity.finish();
            }
        } else {
            if (LargeFontHotSwitchExp.LIZ()) {
                View view2 = largeFontSettingsFragmentOpt.o;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                View view3 = largeFontSettingsFragmentOpt.p;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            }
            int i = C20643915jW.LIZ;
            C20643915jW.LIZJ(largeFontSettingsFragmentOpt.f.getModeLevel(), largeFontSettingsFragmentOpt.g.getModeLevel(), "large_font_mode_status_completed", "large_font_mode_settings_page", "v2");
            C20643915jW.LIZJ(largeFontSettingsFragmentOpt.f.getModeLevel(), largeFontSettingsFragmentOpt.g.getModeLevel(), "large_font_mode_launch_confirmed", "large_font_mode_settings_page", "v2");
            C562770LvU c562770LvU = ElderModeDelayed.Companion;
            Keva keva = FontUserSetting.LIZ;
            int i2 = FontUserSetting.LJ;
            c562770LvU.getClass();
            if (C562770LvU.LIZ(i2)) {
                FontUserSetting.LJ = 0;
                FontUserSetting.LIZ.storeInt("elder_mode_delay", 0);
            }
            ILargeFontModeService iLargeFontModeService = largeFontSettingsFragmentOpt.c;
            if (iLargeFontModeService != null) {
                iLargeFontModeService.updateUserSettingFontConfig(largeFontSettingsFragmentOpt.g);
            }
            ILargeFontModeService iLargeFontModeService2 = largeFontSettingsFragmentOpt.c;
            if (iLargeFontModeService2 != null) {
                iLargeFontModeService2.setFontMode(largeFontSettingsFragmentOpt.g);
            }
            NunkiDegradeV5ExpKt.LIZ().storeBoolean("font_scale_change_flag", true);
            FontModeSyncServiceDefaultImpl.LJFF().LIZ(FontUserSetting.LJIIIIZZ);
            ILargeFontModeService iLargeFontModeService3 = largeFontSettingsFragmentOpt.c;
            FragmentActivity activity2 = largeFontSettingsFragmentOpt.getActivity();
            FragmentActivity activity3 = largeFontSettingsFragmentOpt.getActivity();
            if (activity3 != null && (intent = activity3.getIntent()) != null) {
                extras = intent.getExtras();
            } else {
                extras = null;
            }
            if (!iLargeFontModeService3.hotSwitchFontMode(activity2, extras)) {
                ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.15Fl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LargeFontSettingsFragmentOpt largeFontSettingsFragmentOpt2 = largeFontSettingsFragmentOpt;
                        largeFontSettingsFragmentOpt2.c.restartApp(largeFontSettingsFragmentOpt2.getActivity());
                    }
                });
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.lar.v.op.LargeFontSettingsFragmentOpt$onViewCreated$3", "com_ss_ugc_aweme_large_font_mode_impl_view_opt_LargeFontSettingsFragmentOpt$onViewCreated$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        FragmentManager childFragmentManager;
        CommentFragment commentFragment = (CommentFragment) aCListenerS79S0100000_42.l0;
        CommentTitleBarView commentTitleBarView = commentFragment.s;
        String simpleName = null;
        if (commentTitleBarView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("commentTitleBarView");
            commentTitleBarView = null;
        }
        CommentSkuGuideDialog commentSkuGuideDialog = commentTitleBarView.g;
        if (commentSkuGuideDialog != null) {
            commentSkuGuideDialog.cancel();
        }
        ((ArrayList) commentFragment.u.f).clear();
        commentFragment.u.q = false;
        commentFragment.wV(false, true);
        CommentParams commentParams = commentFragment.w;
        if (commentParams != null && commentParams.isFromProductDetail()) {
            if (commentFragment.getActivity() instanceof AnchorV4Activity) {
                FragmentActivity activity = commentFragment.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.containers.AnchorV4Activity");
                AnchorV4Activity anchorV4Activity = (AnchorV4Activity) activity;
                anchorV4Activity.W3();
                anchorV4Activity.w = false;
            } else if (commentFragment.getActivity() instanceof C0D0D) {
                KeyEventDispatcher.Component activity2 = commentFragment.getActivity();
                Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.containers.IProductDetailContainerAbility");
                ((C0D0D) activity2).closeComment();
            } else if (commentFragment.getActivity() instanceof AnchorV3CommentActivity) {
                FragmentActivity activity3 = commentFragment.getActivity();
                if (activity3 != null) {
                    activity3.finish();
                }
            } else if (commentFragment.getParentFragment() instanceof C0D0D) {
                ActivityResultCaller parentFragment = commentFragment.getParentFragment();
                Intrinsics.checkNotNull(parentFragment, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.containers.IProductDetailContainerAbility");
                ((C0D0D) parentFragment).closeComment();
            } else {
                if (commentFragment.getParentFragment() instanceof AnchorV4Fragment) {
                    Fragment parentFragment2 = commentFragment.getParentFragment();
                    Intrinsics.checkNotNull(parentFragment2, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.containers.AnchorV4Fragment");
                    AnchorV4Fragment anchorV4Fragment = (AnchorV4Fragment) parentFragment2;
                    anchorV4Fragment.setCommentShowing(false);
                    anchorV4Fragment.showOrHideNavTab(true);
                }
                Fragment parentFragment3 = commentFragment.getParentFragment();
                if (parentFragment3 != null) {
                    childFragmentManager = parentFragment3.getChildFragmentManager();
                } else {
                    childFragmentManager = null;
                }
                C20563815Rx.LIZ(childFragmentManager);
            }
        } else {
            FragmentActivity activity4 = commentFragment.getActivity();
            if (activity4 != null) {
                activity4.finish();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.v.CommentFragment$initViews$3", "com_bytedance_android_shopping_anchorv3_comment_view_CommentFragment$initViews$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$62(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String productId;
        C20560215Qn c20560215Qn = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        String simpleName = null;
        if (c20560215Qn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn = null;
        }
        c20560215Qn.d.postValue(new LinkedHashMap());
        C20560215Qn c20560215Qn2 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn2 = null;
        }
        c20560215Qn2.f.postValue(Boolean.TRUE);
        C15UM c15um = C15UM.LIZ;
        C20560215Qn c20560215Qn3 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn3 = null;
        }
        CommentParams commentParams = c20560215Qn3.i;
        Context context = ((C20560115Qm) aCListenerS79S0100000_42.l0).getQContext().context();
        C20560215Qn c20560215Qn4 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn4 = null;
        }
        String strLIZ = C20560015Ql.LIZ(c20560215Qn4.d.getValue());
        c15um.getClass();
        C15UM.LJFF(commentParams, "reset", strLIZ, context);
        C20560215Qn c20560215Qn5 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn5 = null;
        }
        C20562315Ri c20562315Ri = c20560215Qn5.h;
        String event = EventName.CLICK.getEvent();
        String type = EntranceType.SKU_RESET.getType();
        Pair[] pairArr = new Pair[3];
        C0DMN.LIZ.getClass();
        pairArr[0] = TuplesKt.to("comment_module", C0DMN.LIZIZ);
        C20560215Qn c20560215Qn6 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn6 = null;
        }
        CommentParams commentParams2 = c20560215Qn6.i;
        if (commentParams2 != null) {
            productId = commentParams2.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        C20560215Qn c20560215Qn7 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn7 = null;
        }
        pairArr[2] = TuplesKt.to("comfirm_status", C20560015Ql.LIZ(c20560215Qn7.d.getValue()));
        C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(pairArr), CommentBtmId.SKU_PANEL_RESET.getId(), view, 48);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.sk.pre.CommentSkuButtomBarPresenter$initViews$1", "com_bytedance_android_shopping_anchorv3_comment_sku_presenter_CommentSkuButtomBarPresenter$initViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String productId;
        Map<String, String> value;
        String string;
        Collection<String> collectionValues;
        aCListenerS79S0100000_42.getClass();
        C15UM c15um = C15UM.LIZ;
        C20560215Qn c20560215Qn = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        String simpleName = null;
        if (c20560215Qn == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn = null;
        }
        CommentParams commentParams = c20560215Qn.i;
        Context context = ((C20560115Qm) aCListenerS79S0100000_42.l0).getQContext().context();
        C20560215Qn c20560215Qn2 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn2 = null;
        }
        String strLIZ = C20560015Ql.LIZ(c20560215Qn2.d.getValue());
        c15um.getClass();
        C15UM.LJFF(commentParams, "confirm", strLIZ, context);
        C20560215Qn c20560215Qn3 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn3 = null;
        }
        C20562315Ri c20562315Ri = c20560215Qn3.h;
        String event = EventName.CLICK.getEvent();
        String type = EntranceType.SKU_CONFIRM.getType();
        Pair[] pairArr = new Pair[3];
        C0DMN.LIZ.getClass();
        pairArr[0] = TuplesKt.to("comment_module", C0DMN.LIZIZ);
        C20560215Qn c20560215Qn4 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn4 = null;
        }
        CommentParams commentParams2 = c20560215Qn4.i;
        if (commentParams2 != null) {
            productId = commentParams2.getProductId();
        } else {
            productId = null;
        }
        pairArr[1] = TuplesKt.to("product_id", productId);
        C20560215Qn c20560215Qn5 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn5 = null;
        }
        pairArr[2] = TuplesKt.to("comfirm_status", C20560015Ql.LIZ(c20560215Qn5.d.getValue()));
        C15S3.LIZ(c20562315Ri, event, type, MapsKt__MapsKt.mutableMapOf(pairArr), CommentBtmId.SKU_PANEL_CONFIRM.getId(), view, 48);
        C20560215Qn c20560215Qn6 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn6 = null;
        }
        Function1<? super String, Unit> function1 = c20560215Qn6.g;
        if (function1 != null) {
            C20560215Qn c20560215Qn7 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
            if (c20560215Qn7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                c20560215Qn7 = null;
            }
            Map<String, String> value2 = c20560215Qn7.d.getValue();
            if (value2 == null || (collectionValues = value2.values()) == null || (string = CollectionsKt___CollectionsKt.joinToString$default(collectionValues, " ", null, null, 0, null, null, 62, null)) == null) {
                string = ResourceHelper.Companion.getString(((C20560115Qm) aCListenerS79S0100000_42.l0).getQContext().context(), R.string.__res_0x7f11276e, new Object[0]);
            }
            function1.invoke(string);
        }
        C20560215Qn c20560215Qn8 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn8 = null;
        }
        QLiveData<Map<String, String>> qLiveData = c20560215Qn8.d;
        if (qLiveData != null && (value = qLiveData.getValue()) != null) {
            C20560215Qn c20560215Qn9 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
            if (c20560215Qn9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                Function1<? super Map<String, String>, Unit> function12 = c20560215Qn9.j;
                if (function12 != null) {
                    function12.invoke(value);
                }
            }
        }
        C20560215Qn c20560215Qn10 = ((C20560115Qm) aCListenerS79S0100000_42.l0).a;
        if (c20560215Qn10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c20560215Qn10 = null;
        }
        Function0<Unit> function0 = c20560215Qn10.k;
        if (function0 != null) {
            function0.invoke();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.sk.pre.CommentSkuButtomBarPresenter$initViews$2", "com_bytedance_android_shopping_anchorv3_comment_sku_presenter_CommentSkuButtomBarPresenter$initViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0126 A[PHI: r1
      0x0126: PHI (r1v4 int) = (r1v3 int), (r1v16 int) binds: [B:40:0x0122, B:29:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$64(Y.ACListenerS79S0100000_42 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS79S0100000_42.LIZ$64(Y.ACListenerS79S0100000_42, android.view.View):void");
    }

    public static void LIZ$66(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        AnnouncementSettingStatus announcementSettingStatusLJJLIIIJLJLI;
        Long announcementId;
        WebcastAnnouncementInfo webcastAnnouncementInfoLJJLL;
        long jLongValue;
        ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel;
        WebcastAnnouncementInfo webcastAnnouncementInfoLJJLL2;
        Long announcementId2;
        Object tag = ((LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0).D1(R.id.a_p_res_0x7f0a0cd1).getTag();
        ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel2 = ((LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0).g;
        String simpleName = null;
        if (imAdvancedNoticeSettingModel2 != null) {
            announcementSettingStatusLJJLIIIJLJLI = imAdvancedNoticeSettingModel2.LJJLIIIJLJLI();
        } else {
            announcementSettingStatusLJJLIIIJLJLI = null;
        }
        if (announcementSettingStatusLJJLIIIJLJLI == AnnouncementSettingStatus.Verify) {
            if (Intrinsics.areEqual(tag, "open")) {
                DmtToast.makeNeutralToast(((LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0).getContext(), R.string.__res_0x7f1143bf).show();
            } else {
                DmtToast.makeNeutralToast(((LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0).getContext(), R.string.__res_0x7f1143c0).show();
            }
        } else if (Intrinsics.areEqual(tag, "open")) {
            ((LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0).D1(R.id.a_r_res_0x7f0a0cd3).setClickable(false);
            final LiveAdvanceNoticeDialogEditPan liveAdvanceNoticeDialogEditPan = (LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0;
            Long l = liveAdvanceNoticeDialogEditPan.e;
            if (l != null) {
                l.longValue();
                int i = !liveAdvanceNoticeDialogEditPan.D1(R.id.a_p_res_0x7f0a0cd1).isSelected() ? 1 : 0;
                LiveAdvancedNoticeApi.LIZ.getClass();
                if (LiveAdvancedNoticeApi.Companion.LIZIZ() && (imAdvancedNoticeSettingModel = liveAdvanceNoticeDialogEditPan.g) != null && (webcastAnnouncementInfoLJJLL2 = imAdvancedNoticeSettingModel.LJJLL()) != null && (announcementId2 = webcastAnnouncementInfoLJJLL2.getAnnouncementId()) != null) {
                    jLongValue = announcementId2.longValue();
                } else {
                    jLongValue = 0;
                }
                LiveAdvancedNoticeApi liveAdvancedNoticeApiLIZ = LiveAdvancedNoticeApi.Companion.LIZ();
                Long l2 = liveAdvanceNoticeDialogEditPan.e;
                Intrinsics.checkNotNull(l2);
                C1831510xeU.LIZJ(liveAdvancedNoticeApiLIZ.updateLiveAdvancedNoticeRemindSetting(l2.longValue(), i, jLongValue), new ApiObserver<ImAdvancedNoticeAutoAlertSettingResponse>() { // from class: X.15Mi
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        liveAdvanceNoticeDialogEditPan.D1(R.id.a_r_res_0x7f0a0cd3).setClickable(true);
                        DmtToast.makeNeutralToast(liveAdvanceNoticeDialogEditPan.getContext(), C0FEA.LIZ(R.string.__res_0x7f114529)).show();
                        super.onError(e);
                        IMLog.e(liveAdvanceNoticeDialogEditPan.d, e);
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(ImAdvancedNoticeAutoAlertSettingResponse imAdvancedNoticeAutoAlertSettingResponse) {
                        String str;
                        ImAdvancedNoticeAutoAlertSettingResponse imAdvancedNoticeAutoAlertSettingResponse2 = imAdvancedNoticeAutoAlertSettingResponse;
                        liveAdvanceNoticeDialogEditPan.D1(R.id.a_r_res_0x7f0a0cd3).setClickable(true);
                        if (imAdvancedNoticeAutoAlertSettingResponse2 != null && imAdvancedNoticeAutoAlertSettingResponse2.status_code == 0) {
                            Integer numLJJLIIIJLJLI = imAdvancedNoticeAutoAlertSettingResponse2.LJJLIIIJLJLI();
                            if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == 1) {
                                liveAdvanceNoticeDialogEditPan.E1();
                                DmtToast.makeNeutralToast(liveAdvanceNoticeDialogEditPan.getContext(), R.string.__res_0x7f1143e7).show();
                                return;
                            } else {
                                ((ImageView) liveAdvanceNoticeDialogEditPan.D1(R.id.a_p_res_0x7f0a0cd1)).setSelected(!liveAdvanceNoticeDialogEditPan.D1(R.id.a_p_res_0x7f0a0cd1).isSelected());
                                return;
                            }
                        }
                        Context context = liveAdvanceNoticeDialogEditPan.getContext();
                        if (imAdvancedNoticeAutoAlertSettingResponse2 != null) {
                            str = imAdvancedNoticeAutoAlertSettingResponse2.status_msg;
                        } else {
                            str = null;
                        }
                        DmtToast.makeNeutralToast(context, str).show();
                    }
                }, null);
            }
        } else {
            Function1<Long, Unit> goSettingCallback = ((LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0).getGoSettingCallback();
            if (goSettingCallback != null) {
                ImAdvancedNoticeSettingModel imAdvancedNoticeSettingModel3 = ((LiveAdvanceNoticeDialogEditPan) aCListenerS79S0100000_42.l0).g;
                if (imAdvancedNoticeSettingModel3 != null && (webcastAnnouncementInfoLJJLL = imAdvancedNoticeSettingModel3.LJJLL()) != null) {
                    announcementId = webcastAnnouncementInfoLJJLL.getAnnouncementId();
                } else {
                    announcementId = null;
                }
                goSettingCallback.invoke(announcementId);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.inp.l.v.LiveAdvanceNoticeDialogEditPan$initBtnClick$2", "com_ss_android_ugc_aweme_im_sdk_chat_input_live_view_LiveAdvanceNoticeDialogEditPan$initBtnClick$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$22(Y.ACListenerS79S0100000_42 r26, android.view.View r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS79S0100000_42.LIZ$22(Y.ACListenerS79S0100000_42, android.view.View):void");
    }

    public static void LIZ$23(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        Object parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean zPerformClick;
        String logExtra;
        String aid;
        AnchorInfo anchorInfo;
        PoiStruct poiStruct;
        PoiBundle poiBundle;
        Aweme aweme;
        PoiStruct poiStruct2;
        IPoiService iPoiServiceLLJJJJLIIL;
        String eventType;
        String awemeId;
        String mTradeOuterGroupType;
        String fTask;
        String fToken;
        String mTradeOuterGroupType2;
        String awemeId2;
        String fTaskSceneName;
        String scene;
        String imChatType;
        String imGroupOwnerIdType;
        String imGroupType;
        String imPrivateType;
        FeedParam feedParamLJJ;
        FeedParam feedParamLJJ2;
        FeedParam feedParamLJJ3;
        FeedParam feedParamLJJ4;
        FeedParam feedParamLJJ5;
        FeedParam feedParamLJJ6;
        PoiFeedParam poiFeedParam;
        FeedParam feedParamLJJ7;
        PoiFeedParam poiFeedParam2;
        FeedParam feedParamLJJ8;
        PoiFeedParam poiFeedParam3;
        FeedParam feedParamLJJ9;
        PoiFeedParam poiFeedParam4;
        FeedParam feedParamLJJ10;
        PoiFeedParam poiFeedParam5;
        FeedParam feedParamLJJ11;
        PoiFeedParam poiFeedParam6;
        FeedParam feedParamLJJ12;
        PoiFeedParam poiFeedParam7;
        Aweme aweme2;
        View view2;
        ViewParent parent2;
        ViewParent parent3;
        View view3 = ((C20742515zQ) aCListenerS79S0100000_42.l0).b;
        String simpleName = null;
        if (view3 != null && (parent2 = view3.getParent()) != null && (parent3 = parent2.getParent()) != null) {
            parent = parent3.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.t5__res_0x7f0a8427);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.t6__res_0x7f0a8450, Boolean.TRUE);
            zPerformClick = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.performClick();
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setTag(R.id.t6__res_0x7f0a8450, Boolean.FALSE);
        } else {
            zPerformClick = false;
        }
        String str = "";
        if (!zPerformClick) {
            IPoiOpenPageService iPoiOpenPageServiceLJIIJJI = PoiOpenPageServiceImpl.LJIIJJI();
            VideoItemParams videoItemParams = ((C20742515zQ) aCListenerS79S0100000_42.l0).videoItemParams;
            if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null) {
                poiStruct = aweme2.getPoiStruct();
            } else {
                poiStruct = null;
            }
            C20742515zQ c20742515zQ = (C20742515zQ) aCListenerS79S0100000_42.l0;
            VideoItemParams videoItemParams2 = c20742515zQ.videoItemParams;
            if (videoItemParams2 == null || (aweme = videoItemParams2.getAweme()) == null || (poiStruct2 = aweme.getPoiStruct()) == null || (iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL()) == null) {
                poiBundle = new PoiBundle();
            } else {
                VideoItemParams videoItemParams3 = c20742515zQ.videoItemParams;
                if (videoItemParams3 == null || (eventType = videoItemParams3.getEventType()) == null) {
                    eventType = "";
                }
                C207643167a c207643167aLLJJI = iPoiServiceLLJJJJLIIL.LLJJI(aweme, poiStruct2, eventType, null, false);
                if (c207643167aLLJJI == null) {
                    poiBundle = new PoiBundle();
                } else {
                    c207643167aLLJJI.LJJJJIZL = "click_bottom_button";
                    c207643167aLLJJI.LJIILIIL = eventType;
                    c207643167aLLJJI.LJJLIIIJ = eventType;
                    VideoItemParams videoItemParams4 = c20742515zQ.videoItemParams;
                    if (videoItemParams4 != null && (feedParamLJJ12 = videoItemParams4.LJJ()) != null && (poiFeedParam7 = feedParamLJJ12.getPoiFeedParam()) != null) {
                        awemeId = poiFeedParam7.getAwemeId();
                    } else {
                        awemeId = null;
                    }
                    c207643167aLLJJI.LJJLIIJ = awemeId;
                    VideoItemParams videoItemParams5 = c20742515zQ.videoItemParams;
                    if (videoItemParams5 == null || (feedParamLJJ11 = videoItemParams5.LJJ()) == null || (poiFeedParam6 = feedParamLJJ11.getPoiFeedParam()) == null || (mTradeOuterGroupType = poiFeedParam6.getMTradeOuterGroupType()) == null) {
                        mTradeOuterGroupType = "";
                    }
                    c207643167aLLJJI.LJJLIL = mTradeOuterGroupType;
                    c207643167aLLJJI.LJLJLLL = C1489110okE.LIZ(aweme);
                    VideoItemParams videoItemParams6 = c20742515zQ.videoItemParams;
                    if (videoItemParams6 == null || (feedParamLJJ10 = videoItemParams6.LJJ()) == null || (poiFeedParam5 = feedParamLJJ10.getPoiFeedParam()) == null || (fTask = poiFeedParam5.getFTask()) == null) {
                        fTask = "";
                    }
                    c207643167aLLJJI.LJJZZIII = fTask;
                    VideoItemParams videoItemParams7 = c20742515zQ.videoItemParams;
                    if (videoItemParams7 == null || (feedParamLJJ9 = videoItemParams7.LJJ()) == null || (poiFeedParam4 = feedParamLJJ9.getPoiFeedParam()) == null || (fToken = poiFeedParam4.getFToken()) == null) {
                        fToken = "";
                    }
                    c207643167aLLJJI.LJL = fToken;
                    VideoItemParams videoItemParams8 = c20742515zQ.videoItemParams;
                    if (videoItemParams8 == null || (feedParamLJJ8 = videoItemParams8.LJJ()) == null || (poiFeedParam3 = feedParamLJJ8.getPoiFeedParam()) == null || (mTradeOuterGroupType2 = poiFeedParam3.getMTradeOuterGroupType()) == null) {
                        mTradeOuterGroupType2 = "";
                    }
                    c207643167aLLJJI.LJJLIL = mTradeOuterGroupType2;
                    VideoItemParams videoItemParams9 = c20742515zQ.videoItemParams;
                    if (videoItemParams9 == null || (feedParamLJJ7 = videoItemParams9.LJJ()) == null || (poiFeedParam2 = feedParamLJJ7.getPoiFeedParam()) == null || (awemeId2 = poiFeedParam2.getAwemeId()) == null) {
                        awemeId2 = "";
                    }
                    c207643167aLLJJI.LJJLIIJ = awemeId2;
                    VideoItemParams videoItemParams10 = c20742515zQ.videoItemParams;
                    if (videoItemParams10 == null || (feedParamLJJ6 = videoItemParams10.LJJ()) == null || (poiFeedParam = feedParamLJJ6.getPoiFeedParam()) == null || (fTaskSceneName = poiFeedParam.getFTaskSceneName()) == null) {
                        fTaskSceneName = "";
                    }
                    c207643167aLLJJI.LJLI = fTaskSceneName;
                    VideoItemParams videoItemParams11 = c20742515zQ.videoItemParams;
                    if (videoItemParams11 == null || (feedParamLJJ5 = videoItemParams11.LJJ()) == null || (scene = feedParamLJJ5.getScene()) == null) {
                        scene = "";
                    }
                    c207643167aLLJJI.LJLILLLLZI = scene;
                    VideoItemParams videoItemParams12 = c20742515zQ.videoItemParams;
                    if (videoItemParams12 == null || (feedParamLJJ4 = videoItemParams12.LJJ()) == null || (imChatType = feedParamLJJ4.getImChatType()) == null) {
                        imChatType = "";
                    }
                    c207643167aLLJJI.LJJIJL = imChatType;
                    VideoItemParams videoItemParams13 = c20742515zQ.videoItemParams;
                    if (videoItemParams13 == null || (feedParamLJJ3 = videoItemParams13.LJJ()) == null || (imGroupOwnerIdType = feedParamLJJ3.getImGroupOwnerIdType()) == null) {
                        imGroupOwnerIdType = "";
                    }
                    c207643167aLLJJI.LJJIJLIJ = imGroupOwnerIdType;
                    VideoItemParams videoItemParams14 = c20742515zQ.videoItemParams;
                    if (videoItemParams14 == null || (feedParamLJJ2 = videoItemParams14.LJJ()) == null || (imGroupType = feedParamLJJ2.getImGroupType()) == null) {
                        imGroupType = "";
                    }
                    c207643167aLLJJI.LJJIZ = imGroupType;
                    VideoItemParams videoItemParams15 = c20742515zQ.videoItemParams;
                    if (videoItemParams15 == null || (feedParamLJJ = videoItemParams15.LJJ()) == null || (imPrivateType = feedParamLJJ.getImPrivateType()) == null) {
                        imPrivateType = "";
                    }
                    c207643167aLLJJI.LJJIL = imPrivateType;
                    poiBundle = c207643167aLLJJI.LJI();
                    Intrinsics.checkNotNullExpressionValue(poiBundle, "setup(...)");
                }
            }
            if (iPoiOpenPageServiceLJIIJJI != null) {
                iPoiOpenPageServiceLJIIJJI.LJII(((C20742515zQ) aCListenerS79S0100000_42.l0).getQContext().activity(), poiStruct, poiBundle, ((C20742515zQ) aCListenerS79S0100000_42.l0).videoItemParams);
            }
        }
        Aweme aweme3 = ((C20742515zQ) aCListenerS79S0100000_42.l0).videoItemParams.getAweme();
        if (aweme3 == null || (anchorInfo = aweme3.getAnchorInfo()) == null || (logExtra = anchorInfo.getLogExtra()) == null) {
            logExtra = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        try {
            Object objFromJson = new GsonBuilder().create().fromJson(logExtra, HashMap.class);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            for (Map.Entry entry : ((Map) objFromJson).entrySet()) {
                if ((entry.getKey() instanceof String) && entry.getValue() != null) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                    eventMapBuilderNewBuilder.appendParam((String) key, entry.getValue());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.q.pre.p.FeedPoiBottomButtonPresenter$initView$1", "com_ss_android_ugc_aweme_feed_quick_presenter_poi_FeedPoiBottomButtonPresenter$initView$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", ((C20742515zQ) aCListenerS79S0100000_42.l0).videoItemParams.getEventType());
        Aweme aweme4 = ((C20742515zQ) aCListenerS79S0100000_42.l0).videoItemParams.getAweme();
        if (aweme4 != null && (aid = aweme4.getAid()) != null) {
            str = aid;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_bottom_anchor_click", mapBuilder);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.p.FeedPoiBottomButtonPresenter$initView$1", "com_ss_android_ugc_aweme_feed_quick_presenter_poi_FeedPoiBottomButtonPresenter$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        View viewFindViewById;
        PopupWindow popupWindow;
        View viewFindViewById2;
        DmtTextView dmtTextView;
        DmtStatusView dmtStatusView;
        RecyclerView recyclerView;
        String defaultId;
        String string;
        Integer type;
        Drawable drawable;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        String navBarTitle;
        DmtTextView dmtTextView2;
        DitoUgcRateListActivity ditoUgcRateListActivity = (DitoUgcRateListActivity) aCListenerS79S0100000_42.l0;
        final UgcListPopupHelper ugcListPopupHelper = ditoUgcRateListActivity.g;
        String simpleName = null;
        if (ugcListPopupHelper != null) {
            final String str = ditoUgcRateListActivity.h;
            PopupWindow popupWindow2 = ugcListPopupHelper.LJ;
            boolean z = false;
            if (popupWindow2 == null || !popupWindow2.isShowing()) {
                if (ugcListPopupHelper.LJ == null) {
                    DitoUgcRateListActivity ditoUgcRateListActivity2 = ugcListPopupHelper.LIZ;
                    if (ditoUgcRateListActivity2 != null) {
                        viewFindViewById2 = ditoUgcRateListActivity2.findViewById(R.id._3qu_res_0x7f0ac104);
                    } else {
                        viewFindViewById2 = null;
                    }
                    ugcListPopupHelper.LJFF = viewFindViewById2;
                    ugcListPopupHelper.LJ = new PopupWindow(ugcListPopupHelper.LIZ);
                    View viewInflate = LayoutInflater.from(ugcListPopupHelper.LIZ).inflate(R.layout.__res_0x7f0d29bf, (ViewGroup) null);
                    ugcListPopupHelper.LJI = viewInflate;
                    if (viewInflate != null) {
                        dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3hp_res_0x7f0abf8d);
                    } else {
                        dmtTextView = null;
                    }
                    ugcListPopupHelper.LJII = dmtTextView;
                    UgcSelectiveBarParams ugcSelectiveBarParams = ugcListPopupHelper.LIZJ;
                    if (ugcSelectiveBarParams != null && (navBarTitle = ugcSelectiveBarParams.getNavBarTitle()) != null && (dmtTextView2 = ugcListPopupHelper.LJII) != null) {
                        dmtTextView2.setText(navBarTitle);
                    }
                    View view2 = ugcListPopupHelper.LJI;
                    if (view2 != null) {
                        dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uje);
                    } else {
                        dmtStatusView = null;
                    }
                    ugcListPopupHelper.LJIIJ = dmtStatusView;
                    View view3 = ugcListPopupHelper.LJI;
                    if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ub1)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(ugcListPopupHelper, 3407));
                    }
                    View view4 = ugcListPopupHelper.LJI;
                    if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.apg)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(ugcListPopupHelper, 3408));
                    }
                    View view5 = ugcListPopupHelper.LJI;
                    if (view5 != null) {
                        recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id.cj);
                    } else {
                        recyclerView = null;
                    }
                    ugcListPopupHelper.LJIIIIZZ = recyclerView;
                    if (recyclerView != null) {
                        recyclerView.setLayoutManager(new LinearLayoutManager(ugcListPopupHelper.LIZ));
                    }
                    PopupWindow popupWindow3 = ugcListPopupHelper.LJ;
                    if (popupWindow3 != null) {
                        popupWindow3.setContentView(ugcListPopupHelper.LJI);
                    }
                    PopupWindow popupWindow4 = ugcListPopupHelper.LJ;
                    if (popupWindow4 != null) {
                        popupWindow4.setWidth(-1);
                    }
                    PopupWindow popupWindow5 = ugcListPopupHelper.LJ;
                    if (popupWindow5 != null) {
                        popupWindow5.setHeight(-1);
                    }
                    PopupWindow popupWindow6 = ugcListPopupHelper.LJ;
                    if (popupWindow6 != null) {
                        DitoUgcRateListActivity ditoUgcRateListActivity3 = ugcListPopupHelper.LIZ;
                        if (ditoUgcRateListActivity3 != null) {
                            drawable = ContextCompat.getDrawable(ditoUgcRateListActivity3, R.color.transparent);
                        } else {
                            drawable = null;
                        }
                        popupWindow6.setBackgroundDrawable(drawable);
                    }
                    PopupWindow popupWindow7 = ugcListPopupHelper.LJ;
                    if (popupWindow7 != null) {
                        popupWindow7.setFocusable(true);
                    }
                    PopupWindow popupWindow8 = ugcListPopupHelper.LJ;
                    if (popupWindow8 != null) {
                        popupWindow8.setOutsideTouchable(true);
                    }
                    DitoUgcRateListActivity ditoUgcRateListActivity4 = ugcListPopupHelper.LIZ;
                    Intrinsics.checkNotNull(ditoUgcRateListActivity4);
                    DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(ditoUgcRateListActivity4);
                    builder.LIZLLL(R.drawable.__res_0x7f0840bf);
                    builder.title(R.string.__res_0x7f11b48d);
                    builder.desc(R.string.__res_0x7f11b489);
                    ButtonStyle buttonStyle = ButtonStyle.BORDER;
                    builder.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS29S1100000_2(ugcListPopupHelper, str, 39));
                    DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
                    DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(ugcListPopupHelper.LIZ);
                    builder2.title(R.string.__res_0x7f116952);
                    builder2.desc(R.string.__res_0x7f1169b3);
                    builder2.button(buttonStyle, R.string.__res_0x7f11b495, new ACListenerS29S1100000_2(ugcListPopupHelper, str, 38));
                    DmtDefaultStatus dmtDefaultStatusBuild2 = builder2.build();
                    DmtStatusView dmtStatusView2 = ugcListPopupHelper.LJIIJ;
                    if (dmtStatusView2 != null) {
                        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(ugcListPopupHelper.LIZ);
                        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
                        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild2);
                        dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
                    }
                    DmtStatusView dmtStatusView3 = ugcListPopupHelper.LJIIJ;
                    if (dmtStatusView3 != null) {
                        dmtStatusView3.setForceLightTheme(Boolean.TRUE);
                    }
                    RecyclerView recyclerView2 = ugcListPopupHelper.LJIIIIZZ;
                    if (recyclerView2 != null) {
                        recyclerView2.setAdapter(ugcListPopupHelper.LJIIIZ);
                    }
                    UgcSelectiveBarParams ugcSelectiveBarParams2 = ugcListPopupHelper.LIZJ;
                    if (ugcSelectiveBarParams2 == null || (defaultId = ugcSelectiveBarParams2.getDefaultId()) == null || defaultId.length() <= 0) {
                        defaultId = null;
                    }
                    UgcSelectiveBarParams ugcSelectiveBarParams3 = ugcListPopupHelper.LIZJ;
                    if (ugcSelectiveBarParams3 == null || (string = ugcSelectiveBarParams3.getDefaultName()) == null || string.length() <= 0) {
                        string = null;
                    }
                    UgcSelectiveBarParams ugcSelectiveBarParams4 = ugcListPopupHelper.LIZJ;
                    if (ugcSelectiveBarParams4 != null && (type = ugcSelectiveBarParams4.getType()) != null && type.intValue() == 1) {
                        C20605615dL c20605615dL = ugcListPopupHelper.LJIIIZ;
                        if (c20605615dL != null) {
                            BrandSimplifyInfo brandSimplifyInfo = new BrandSimplifyInfo();
                            brandSimplifyInfo.setBrandId(defaultId);
                            if (string == null) {
                                DitoUgcRateListActivity ditoUgcRateListActivity5 = ugcListPopupHelper.LIZ;
                                if (ditoUgcRateListActivity5 != null) {
                                    string = ditoUgcRateListActivity5.getString(R.string.__res_0x7f116af4);
                                } else {
                                    string = null;
                                }
                            }
                            brandSimplifyInfo.setBrandName(string);
                            if (str == null) {
                                z = true;
                            }
                            brandSimplifyInfo.setSelected(z);
                            c20605615dL.addData(CollectionsKt__CollectionsJVMKt.listOf(brandSimplifyInfo));
                        }
                    } else {
                        C20605615dL c20605615dL2 = ugcListPopupHelper.LJIIIZ;
                        if (c20605615dL2 != null) {
                            PoiSimplifyInfo poiSimplifyInfo = new PoiSimplifyInfo();
                            poiSimplifyInfo.setPoiId(defaultId);
                            if (string == null) {
                                DitoUgcRateListActivity ditoUgcRateListActivity6 = ugcListPopupHelper.LIZ;
                                if (ditoUgcRateListActivity6 != null) {
                                    string = ditoUgcRateListActivity6.getString(R.string.__res_0x7f116af5);
                                } else {
                                    string = null;
                                }
                            }
                            poiSimplifyInfo.setPoiName(string);
                            if (str == null) {
                                z = true;
                            }
                            poiSimplifyInfo.setSelected(z);
                            c20605615dL2.addData(CollectionsKt__CollectionsJVMKt.listOf(poiSimplifyInfo));
                        }
                    }
                    C1315180kDh.LIZIZ(ugcListPopupHelper.LJIIIIZZ, new InterfaceC1017920cUF() { // from class: X.15jx
                        @Override // X.InterfaceC1017920cUF
                        public final void handleHasMore(boolean z2) {
                        }

                        @Override // X.InterfaceC1017920cUF
                        public final boolean hasMore() {
                            return ugcListPopupHelper.LJIILIIL;
                        }

                        @Override // X.InterfaceC1017920cUF
                        public final void preload() {
                            C20605615dL c20605615dL3 = ugcListPopupHelper.LJIIIZ;
                            if (c20605615dL3 != null) {
                                c20605615dL3.showLoadMoreLoading();
                            }
                            ugcListPopupHelper.LIZJ(4, str);
                        }
                    }, 5, true);
                    ugcListPopupHelper.LIZJ(1, str);
                }
                DitoUgcRateListActivity ditoUgcRateListActivity7 = ugcListPopupHelper.LIZ;
                if (ditoUgcRateListActivity7 != null && (viewFindViewById = ditoUgcRateListActivity7.findViewById(R.id.status_bar)) != null && (popupWindow = ugcListPopupHelper.LJ) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(popupWindow, viewFindViewById);
                }
            }
        }
        ((DitoUgcRateListActivity) aCListenerS79S0100000_42.l0).Y3("click_all_poi_list", null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.u.DitoUgcRateListActivity$initSelector$1", "com_ss_android_ugc_aweme_poi_ugc_DitoUgcRateListActivity$initSelector$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS79S0100000_42 aCListenerS79S0100000_42, View view) {
        String simpleName;
        boolean z;
        String shootEnterFrom;
        boolean z2;
        BaseShortVideoContext editModel;
        EditReportModel editReportModel;
        Integer numValueOf;
        Object obj;
        String str;
        aCListenerS79S0100000_42.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Anchor anchor = ((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).e;
            if (anchor != null && anchor.getType() == AnchorBusinessType.GAME_PROMOTE_ANCHOR.getTYPE()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C16Z7 c16z7 = ((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).a;
                if (c16z7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z7 = null;
                }
                Context context = c16z7.getContext();
                C16Z7 c16z72 = ((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).a;
                if (c16z72 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z72 = null;
                }
                DuxToast.showToast(context, c16z72.getContext().getString(R.string.__res_0x7f116392), (Drawable) null);
            } else {
                C16Z7 c16z73 = ((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).a;
                if (c16z73 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("delegate");
                    c16z73 = null;
                }
                if (c16z73.q) {
                    AnchorPublishStruct anchorPublishStruct = ((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).c;
                    if (anchorPublishStruct != null) {
                        int type = anchorPublishStruct.getType();
                        GamePromotePublishExtension gamePromotePublishExtension = (GamePromotePublishExtension) aCListenerS79S0100000_42.l0;
                        AnchorPublishStruct anchorPublishStruct2 = gamePromotePublishExtension.c;
                        String str2 = "0";
                        if (anchorPublishStruct2 != null) {
                            Pair[] pairArr = new Pair[9];
                            pairArr[0] = TuplesKt.to("enter_from", "video_post_page");
                            AnchorPublishStruct anchorPublishStruct3 = gamePromotePublishExtension.c;
                            if (anchorPublishStruct3 != null) {
                                numValueOf = Integer.valueOf(anchorPublishStruct3.getType());
                            } else {
                                numValueOf = null;
                            }
                            pairArr[1] = TuplesKt.to("business_type", String.valueOf(numValueOf));
                            String shootWay = gamePromotePublishExtension.getExtensionMisc().getMobParam().getShootWay();
                            if (shootWay == null) {
                                shootWay = "";
                            }
                            pairArr[2] = TuplesKt.to("shoot_way", shootWay);
                            String creationId = gamePromotePublishExtension.getExtensionMisc().getMobParam().getCreationId();
                            if (creationId == null) {
                                creationId = "";
                            }
                            pairArr[3] = TuplesKt.to("creation_id", creationId);
                            pairArr[4] = TuplesKt.to("entrance_type", "unique");
                            pairArr[5] = TuplesKt.to("add_type", "other");
                            pairArr[6] = TuplesKt.to("group_id", gamePromotePublishExtension.f);
                            if (gamePromotePublishExtension.d != AVPublishContentType.EditAweme) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            pairArr[7] = TuplesKt.to("is_reedit", obj);
                            IPublishService.IPublishDataContainer publishDataContainer = gamePromotePublishExtension.getExtensionMisc().getPublishDataContainer();
                            if (publishDataContainer != null && publishDataContainer.getItemType() == 2) {
                                str = "graphics";
                            } else {
                                str = UGCMonitor.TYPE_VIDEO;
                            }
                            pairArr[8] = TuplesKt.to("media_type", str);
                            C207688168t c207688168t = new C207688168t(new C168Y("add_label", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr)));
                            c207688168t.LJFF(C1499200p0V.LIZ(anchorPublishStruct2, "video_post_page"));
                            c207688168t.LIZJ();
                        }
                        AbsAVPublishAnchorMobCommonExtension.mobClick$default(gamePromotePublishExtension, Integer.valueOf(type), false, null, 6, null);
                        Pair[] pairArr2 = new Pair[7];
                        pairArr2[0] = TuplesKt.to("enter_from", "video_post_page");
                        String shootWay2 = gamePromotePublishExtension.getExtensionMisc().getMobParam().getShootWay();
                        if (shootWay2 == null) {
                            shootWay2 = "";
                        }
                        pairArr2[1] = TuplesKt.to("shoot_way", shootWay2);
                        String creationId2 = gamePromotePublishExtension.getExtensionMisc().getMobParam().getCreationId();
                        if (creationId2 == null) {
                            creationId2 = "";
                        }
                        pairArr2[2] = TuplesKt.to("creation_id", creationId2);
                        pairArr2[3] = TuplesKt.to("from_group_id", C1289670jYY.LIZIZ());
                        IExtensionEditModelDelegate modelDelegate = gamePromotePublishExtension.getExtensionMisc().getModelDelegate();
                        if (modelDelegate == null || (editModel = modelDelegate.getEditModel()) == null || (editReportModel = editModel.getEditReportModel()) == null || (shootEnterFrom = editReportModel.getShootEnterFrom()) == null) {
                            shootEnterFrom = "";
                        }
                        pairArr2[4] = TuplesKt.to("shoot_enter_from", shootEnterFrom);
                        pairArr2[5] = TuplesKt.to("content_id", gamePromotePublishExtension.f);
                        AVPublishContentType aVPublishContentType = gamePromotePublishExtension.d;
                        AVPublishContentType aVPublishContentType2 = AVPublishContentType.EditAweme;
                        if (aVPublishContentType == aVPublishContentType2) {
                            str2 = ProfileManager.VERSION;
                        }
                        pairArr2[6] = TuplesKt.to("is_reedit", str2);
                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr2);
                        Map mapLJFF = C16Z1.LJFF(gamePromotePublishExtension.getExtensionMisc());
                        if (mapLJFF != null) {
                            mapMutableMapOf.putAll(mapLJFF);
                        }
                        String creationId3 = gamePromotePublishExtension.getExtensionMisc().getMobParam().getCreationId();
                        if (gamePromotePublishExtension.d == aVPublishContentType2) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        C16Z1.LJIIIZ("label_click", creationId3, mapMutableMapOf, z2, true);
                        C16Z7 c16z74 = gamePromotePublishExtension.a;
                        if (c16z74 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("delegate");
                            c16z74 = null;
                        }
                        C16ZH.LIZ(c16z74.getContext(), type, MapsKt__MapsKt.toMap(mapMutableMapOf));
                    }
                } else {
                    C16Z7 c16z75 = ((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).a;
                    if (c16z75 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("delegate");
                        c16z75 = null;
                    }
                    Context context2 = c16z75.getContext();
                    Boolean value = ((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).getExtensionMisc().getExtensionDataRepo().getWithStarAtlasAnchor().getValue();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(value, bool) && !Intrinsics.areEqual(((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).getExtensionMisc().getExtensionDataRepo().getWithStarAtlasOrderGoods().getValue(), bool) && !Intrinsics.areEqual(((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).getExtensionMisc().getExtensionDataRepo().getWithStarAtlasOrderLink().getValue(), bool) && !Intrinsics.areEqual(((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).getExtensionMisc().getExtensionDataRepo().getWithStarAtlasOrderPoi().getValue(), bool)) {
                        if (Intrinsics.areEqual(((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).getExtensionMisc().getExtensionDataRepo().getEnterpriseMarketingToolState().getValue(), bool) && Intrinsics.areEqual(((GamePromotePublishExtension) aCListenerS79S0100000_42.l0).getExtensionMisc().getExtensionDataRepo().getEnterpriseMarketingToolSelected().getValue(), bool)) {
                            simpleName = null;
                            DuxToast.showToast(context2, context2.getString(R.string.__res_0x7f110fbb, context2.getString(R.string.__res_0x7f112164)), (Drawable) null);
                        } else {
                            simpleName = null;
                            DuxToast.showToast(context2, context2.getString(R.string.__res_0x7f111fd7, context2.getString(R.string.__res_0x7f112164)), (Drawable) null);
                        }
                    } else {
                        simpleName = null;
                        DuxToast.showToast(context2, R.string.__res_0x7f1185b0, (Drawable) null);
                    }
                }
            }
            simpleName = null;
        } else {
            simpleName = null;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS79S0100000_42.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.GamePromotePublishExtension$initClick$1", "com_ss_android_ugc_aweme_shortvideo_ui_GamePromotePublishExtension$initClick$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
