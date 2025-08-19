package Y;

import X.AbstractC1628680sNL;
import X.C05PQ;
import X.C08VJ;
import X.C0HDD;
import X.C0L1J;
import X.C0L3F;
import X.C0L5H;
import X.C0L5I;
import X.C0L5Z;
import X.C0LFF;
import X.C0LHO;
import X.C0LIN;
import X.C0LJ6;
import X.C0LJ9;
import X.C0LK6;
import X.C0PLD;
import X.C0RJ8;
import X.C0RJ9;
import X.C0VSS;
import X.C0WVV;
import X.C0XNL;
import X.C1065680djH;
import X.C10M9;
import X.C1281390jLC;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1314160kC3;
import X.C1337670kny;
import X.C1351240l9r;
import X.C1373505Ja;
import X.C1388880m8Z;
import X.C1496105me;
import X.C15IN;
import X.C1630850sQq;
import X.C1711400uWl;
import X.C1711860uXV;
import X.C1740710vI2;
import X.C1740940vIP;
import X.C192374107t;
import X.C19456510xU;
import X.C19717611yV;
import X.C197308121n;
import X.C1APY;
import X.C1DRD;
import X.C21629519e6;
import X.C2257608mB;
import X.C2260271DSc;
import X.C501180JeL;
import X.C524810KbM;
import X.C528780Khl;
import X.C528800Khn;
import X.C535780Kt3;
import X.C536640KuR;
import X.C536690KuW;
import X.C539650KzI;
import X.C539970Kzo;
import X.C540060Kzx;
import X.C541180L4f;
import X.C541200L4h;
import X.C543870LEo;
import X.C545160LJn;
import X.C706280RgN;
import X.C739390Ssg;
import X.C823730WCy;
import X.C828650WVw;
import X.C854720XYd;
import X.C858660XfZ;
import X.InterfaceC1123430fEQ;
import X.InterfaceC1740150vH8;
import X.InterfaceC2273531Ds4;
import X.InterfaceC428000Gjb;
import X.InterfaceC524410Kai;
import X.InterfaceC539370Kyq;
import X.InterfaceC540550L1u;
import X.InterfaceC541190L4g;
import X.InterfaceC541250L4m;
import X.InterfaceC541490L5k;
import Y.ACListenerS540S0100000_12;
import Y.ACallableS399S0100000_12;
import Y.AContinuationS663S0100000_12;
import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.app.ActivityCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditorImageAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.sif.container.upload.SifImageChooseUploadActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.android.rifle.xbridge.utils.upload.RifleImageChooseUploadActivity;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission_keeper.PermissionKeeperBusinessService;
import com.coremedia.iso.boxes.AuthorBox;
import com.im.infra.utils.NullableExtensionsKt;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ad.similaradvert.AdSimilarAdvertView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeAvatarModifyActivity;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.business.guestmode.activity.BasicFuncDetailActivity;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistTextEditActivity;
import com.ss.android.ugc.aweme.emoji.views.EmojiDetailDialog;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.enterprise.service.IEnterpriseService;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPSpecialFollowModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPSShareBeautyMeModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.panel.video_intercept.InterceptVideoPlayImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishScaleOptSetting;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.IMFriendWidgetGuideDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.push.guide.ImOpenPushTipDialog;
import com.ss.android.ugc.aweme.im.business.publish.MsgPublishMonitor;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment;
import com.ss.android.ugc.aweme.im.business.publish.preview.MsgPublishPreviewFragment$publish$1;
import com.ss.android.ugc.aweme.im.business.recovermsgpage.ChatRecoverMsgActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideDialogFragmentV3;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.service.ImAwemeDetailService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.api.EcTaskStatus;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.common.logic.EcAssetDownloadComponent;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.logic.EcAssetListViewModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.list.ui.EcAssetListScene;
import com.ss.android.ugc.aweme.memories.cloudalbum.utils.EcMob;
import com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler;
import com.ss.android.ugc.aweme.openplatform.network.AuthApi;
import com.ss.android.ugc.aweme.openplatform.network.ContactsApi;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.openplatform.ui.AuthCustomProfileActivity;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.poi.ui.map.PoiMapNewBottomLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.UserProfileTaskManager;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditAvatarHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditActivity;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
import com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView;
import com.ss.android.ugc.aweme.rewarded_ad.draw.ab.DrawAdTaskPanelSchema;
import com.ss.android.ugc.aweme.rewarded_ad.draw.v2.presenter.MainPendantPresenter;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.input.SearchAIInputEditBar;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.sug.SearchAiSug;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiViewModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService;
import com.ss.android.ugc.aweme.share.ui.SystemShareNewActivity;
import com.ss.android.ugc.aweme.shortvideo.cut.CutOptimizedCompressVideoHelper;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenProfileEditSignatureFragment;
import com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.dynamic.ui.DynamicPublishActivity;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.vcd.migration.MigrationSuccessActivity;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.CameraMusic;
import com.ss.ugc.aweme.creation.camera.Effect;
import defpackage.v2;
import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS943S0100000_6;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ACListenerS49S0100000_12 implements View.OnClickListener {
    public final int $t;
    public Object l0;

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
        }
    }

    public ACListenerS49S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$0(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$0(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$1(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        SifImageChooseUploadActivity this$0 = (SifImageChooseUploadActivity) aCListenerS49S0100000_12.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        InterfaceC540550L1u interfaceC540550L1u = SifImageChooseUploadActivity.l;
        if (interfaceC540550L1u != null) {
            interfaceC540550L1u.cancelMultiUpload();
        }
        this$0.finish();
    }

    public static final void onClick$10(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        Ref.ObjectRef loadImgTask = (Ref.ObjectRef) aCListenerS49S0100000_12.l0;
        Intrinsics.checkNotNullParameter(loadImgTask, "$loadImgTask");
        Function0 function0 = (Function0) loadImgTask.element;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void onClick$11(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$8(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$12(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$9(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$13(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$10(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$14(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$11(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$15(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$12(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$17(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$13(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$18(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$14(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$19(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$15(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$20(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$16(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$21(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$17(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$22(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$18(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$23(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$19(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$24(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$20(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$25(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$21(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$26(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$22(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$27(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$23(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$28(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$24(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$29(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$25(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$3(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$1(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$30(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$26(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$31(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$27(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$32(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$28(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$33(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$29(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$34(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$30(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$35(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$31(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$36(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$32(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$37(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$33(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$38(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$34(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$39(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$35(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$4(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$2(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$40(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$36(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$41(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$37(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$42(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$38(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$38(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$43(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$39(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$39(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$44(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$40(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$40(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$45(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$41(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$41(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$46(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$42(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$42(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$47(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$43(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$43(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$48(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$44(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$44(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$49(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$45(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$45(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$5(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$3(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$50(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$46(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$46(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$51(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$47(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$47(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$52(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$48(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$48(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$53(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$49(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$49(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$54(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$50(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$50(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$55(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$51(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$51(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$56(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$52(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$52(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$57(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$53(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$53(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$58(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$54(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$54(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$59(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$55(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$55(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$6(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$4(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$60(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$56(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$56(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$61(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$57(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$57(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$62(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$58(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$58(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$63(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$59(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$59(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$64(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$60(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$60(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$65(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$61(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$61(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$66(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$62(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$62(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$67(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$63(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$63(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$7(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$5(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$8(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$6(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$9(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS49S0100000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS49S0100000_12.class.getName());
            LIZ$7(aCListenerS49S0100000_12, view);
        }
    }

    public static final void onClick$2(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        SifImageChooseUploadActivity this$0 = (SifImageChooseUploadActivity) aCListenerS49S0100000_12.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List<String> list = this$0.f;
        if (list != null && list.isEmpty()) {
            return;
        }
        C0L5Z c0l5z = this$0.e;
        if (c0l5z != null) {
            if (c0l5z.i) {
                return;
            } else {
                c0l5z.i = true;
            }
        }
        View view2 = this$0.a;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        InterfaceC540550L1u interfaceC540550L1u = SifImageChooseUploadActivity.l;
        if (interfaceC540550L1u != null) {
            interfaceC540550L1u.LIZ(this$0.f);
        }
        View view3 = this$0.a;
        if (view3 != null) {
            view3.setVisibility(8);
        }
        this$0.finish();
    }

    public static void LIZ$1(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        C524810KbM c524810KbM = RifleImageChooseUploadActivity.k;
        if (c524810KbM != null) {
            c524810KbM.LIZJ.onFailed(0, "User cancelled");
        }
        ((RifleImageChooseUploadActivity) aCListenerS49S0100000_12.l0).finish();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.up.RifleImageChooseUploadActivity$onCreate$1", "com_bytedance_ies_android_rifle_xbridge_utils_upload_RifleImageChooseUploadActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        C0RJ9 c0rj9 = (C0RJ9) aCListenerS49S0100000_12.l0;
        CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = c0rj9.f;
        if (cutOptimizedCompressVideoHelper != null) {
            cutOptimizedCompressVideoHelper.LIZJ();
        }
        Job job = c0rj9.e;
        String simpleName = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.api.im.OldAdvanceEditorPageChosenResultFromAddSceneImpl$showDialog$1$1", "com_ss_android_ugc_aweme_album_api_impl_OldAdvanceEditorPageChosenResultFromAddSceneImpl$showDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        ((EmojiDetailDialog) aCListenerS49S0100000_12.l0).dismiss();
        EventBusWrapper.post(new C535780Kt3(17, "click_emoji_detail", false, null, null, null, 60));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.vie3.EmojiDetailDialog$handleCloneXEmoji$1", "com_ss_android_ugc_aweme_emoji_views_EmojiDetailDialog$handleCloneXEmoji$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((ImageChooseActivity) aCListenerS49S0100000_12.l0);
        ezPermissionRequestBuilderWith.permissions("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        final ImageChooseActivity imageChooseActivity = (ImageChooseActivity) aCListenerS49S0100000_12.l0;
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KWI
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                RelativeLayout relativeLayout;
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (EzPermission.isGranted(imageChooseActivity, "android.permission.READ_MEDIA_IMAGES") && (relativeLayout = imageChooseActivity.c) != null) {
                    relativeLayout.setVisibility(8);
                }
                imageChooseActivity.n.clear();
                ImageChooseActivity imageChooseActivity2 = imageChooseActivity;
                DmtLoadingDialog dmtLoadingDialog = imageChooseActivity2.a;
                if (dmtLoadingDialog != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
                }
                Task.callInBackground(new ACallableS399S0100000_12(imageChooseActivity2, 16)).continueWith(new AContinuationS663S0100000_12(imageChooseActivity2, 6), Task.UI_THREAD_EXECUTOR);
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.ImageChooseActivity$onCreate$1", "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        InterfaceC539370Kyq interfaceC539370Kyq = ImageChooseActivity.s;
        if (interfaceC539370Kyq != null) {
            interfaceC539370Kyq.cancelMultiUpload();
        }
        ((ImageChooseActivity) aCListenerS49S0100000_12.l0).finish();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.ImageChooseActivity$onCreate$3", "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with((ImageChooseUploadActivity) aCListenerS49S0100000_12.l0);
        ezPermissionRequestBuilderWith.permissions("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        final ImageChooseUploadActivity imageChooseUploadActivity = (ImageChooseUploadActivity) aCListenerS49S0100000_12.l0;
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KWJ
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> list2) {
                RelativeLayout relativeLayout;
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(list2, "<unused var>");
                if (EzPermission.isGranted(imageChooseUploadActivity, "android.permission.READ_MEDIA_IMAGES") && (relativeLayout = imageChooseUploadActivity.d) != null) {
                    relativeLayout.setVisibility(8);
                }
                imageChooseUploadActivity.o.clear();
                imageChooseUploadActivity.X3();
            }
        });
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.ImageChooseUploadActivity$onCreate$1", "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseUploadActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        InterfaceC539370Kyq interfaceC539370Kyq = ImageChooseUploadActivity.f9766t;
        if (interfaceC539370Kyq != null) {
            interfaceC539370Kyq.cancelMultiUpload();
        }
        ((ImageChooseUploadActivity) aCListenerS49S0100000_12.l0).finish();
        ((ImageChooseUploadActivity) aCListenerS49S0100000_12.l0).Y3("cancel_image_choose");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.up.ImageChooseUploadActivity$onCreate$3", "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseUploadActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1123430fEQ ug = platformAbility.getUg();
        platformAbility.getUg().LIZLLL();
        ug.LJIJJ("close");
        ((IMFriendWidgetGuideDialog) aCListenerS49S0100000_12.l0).dismiss();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.con47.di.openpush.IMFriendWidgetGuideDialog$initView$3", "com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_IMFriendWidgetGuideDialog$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$48(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        SearchAIInputEditBar searchAIInputEditBar;
        ((SearchAiSug) aCListenerS49S0100000_12.l0).LIZIZ();
        SearchAiViewModel searchAiViewModelLIZJ = ((SearchAiSug) aCListenerS49S0100000_12.l0).LIZJ();
        if (searchAiViewModelLIZJ != null && (searchAIInputEditBar = searchAiViewModelLIZJ.E) != null) {
            searchAIInputEditBar.LJIJ(false);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.cha.sug1.SearchAiSug$3", "com_ss_android_ugc_aweme_search_ai_specificbiz_bizmodule_chat_sug_SearchAiSug$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$58(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        C545160LJn c545160LJn = (C545160LJn) aCListenerS49S0100000_12.l0;
        c545160LJn.b.LIZLLL(c545160LJn);
        ((C545160LJn) aCListenerS49S0100000_12.l0).c.requestFocus();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.ed.SubtitleEditableAdapter$EditableViewHolder$bind$4", "com_ss_android_ugc_aweme_tools_infini_subtitle_ui_v2_editor_SubtitleEditableAdapter$EditableViewHolder$bind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$60(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ((DynamicPublishActivity) aCListenerS49S0100000_12.l0).finish();
        C706280RgN c706280RgN = ((DynamicPublishActivity) aCListenerS49S0100000_12.l0).l;
        Intrinsics.checkNotNullParameter(c706280RgN, "<this>");
        String simpleName = null;
        C1388880m8Z.LJIIIIZZ(c706280RgN, "publishEndPageCloseButtonClicked", null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.dy.ui.DynamicPublishActivity$onCreate$2", "com_ss_android_ugc_dynamic_ui_DynamicPublishActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$61(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        ((MigrationSuccessActivity) aCListenerS49S0100000_12.l0).finish();
        String simpleName = null;
        C0L3F.LIZ = null;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.vc.mig.MigrationSuccessActivity$setupViews$1", "com_ss_android_ugc_vcd_migration_MigrationSuccessActivity$setupViews$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$63(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        if (C21629519e6.LJJIZ((Aweme) aCListenerS49S0100000_12.l0)) {
            ((ImAwemeDetailService) IMProxy.get().getAwemeDetailService()).LIZ((Aweme) aCListenerS49S0100000_12.l0, "save_btn");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(StringBuilderCache.release(sb));
            }
        } catch (Exception unused) {
        }
    }

    public static void LIZ$9(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        C0RJ8 c0rj8 = (C0RJ8) aCListenerS49S0100000_12.l0;
        CutOptimizedCompressVideoHelper cutOptimizedCompressVideoHelper = c0rj8.f;
        if (cutOptimizedCompressVideoHelper != null) {
            cutOptimizedCompressVideoHelper.LIZJ();
        }
        Job job = c0rj8.e;
        String simpleName = null;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.api.im.CutOptimizedVideoChosenResultFromAddSceneImpl$showDialog$1$1", "com_ss_android_ugc_aweme_album_api_impl_CutOptimizedVideoChosenResultFromAddSceneImpl$showDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String[] strArr;
        final CommentEditorImageAdapter commentEditorImageAdapter = (CommentEditorImageAdapter) aCListenerS49S0100000_12.l0;
        final Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        commentEditorImageAdapter.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i == 33) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES"};
        } else if (i >= 34) {
            strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        } else {
            strArr = new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
        }
        if (C197308121n.LIZJ(context, (String[]) Arrays.copyOf(strArr, strArr.length))) {
            commentEditorImageAdapter.LLLLLIL(context);
        } else {
            Activity activityLIZ = C0PLD.LIZ(context);
            TokenCert tokenCert = C828650WVw.LIZ;
            C19717611yV c19717611yV = new C19717611yV(activityLIZ);
            c19717611yV.LIZJ = new C0WVV();
            c19717611yV.LIZ(new InterfaceC2273531Ds4() { // from class: X.0L3E
                @Override // X.InterfaceC2273531Ds4
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                }

                @Override // X.InterfaceC2273531Ds4
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    commentEditorImageAdapter.LLLLLIL(context);
                }
            }, C828650WVw.LIZ, (String[]) Arrays.copyOf(strArr, strArr.length));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + aCListenerS49S0100000_12.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.com4.edi.CommentEditorImageAdapter$onBindViewHolder$1", "com_bytedance_android_gamecp_business_comment_edit_CommentEditorImageAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        Challenge challenge = ((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0).e;
        String simpleName = null;
        if (challenge == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
            challenge = null;
        }
        challenge.getCid();
        Challenge challenge2 = ((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0).e;
        if (challenge2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
            challenge2 = null;
        }
        if (!TextUtils.isEmpty(challenge2.getChallengeProfileUrl())) {
            DmtToast.makeNegativeToast((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0, R.string.__res_0x7f11389a).show();
        } else {
            HashMap<String, Boolean> map = ChallengeAvatarModifyActivity.g;
            Challenge challenge3 = ((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0).e;
            if (challenge3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                challenge3 = null;
            }
            if (Intrinsics.areEqual(map.get(challenge3.getCid()), Boolean.TRUE)) {
                DmtToast.makeNegativeToast((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0, R.string.__res_0x7f11389b).show();
            } else {
                Challenge challenge4 = ((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0).e;
                if (challenge4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mChallenge");
                    challenge4 = null;
                }
                if (challenge4.allowUploadCover()) {
                    AvatarPresenter avatarPresenter = ((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0).d;
                    if (avatarPresenter == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAvatarPresenter");
                        avatarPresenter = null;
                    }
                    avatarPresenter.onClickUploadAvatarImage(5);
                } else {
                    DmtToast.makeNegativeToast((ChallengeAvatarModifyActivity) aCListenerS49S0100000_12.l0, R.string.__res_0x7f11389b).show();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cha2.ui.ChallengeAvatarModifyActivity$initView$2", "com_ss_android_ugc_aweme_challenge_ui_ChallengeAvatarModifyActivity$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        BasicFuncDetailActivity basicFuncDetailActivity = (BasicFuncDetailActivity) aCListenerS49S0100000_12.l0;
        Intrinsics.checkNotNull(view);
        String simpleName = null;
        C1281390jLC c1281390jLC = new C1281390jLC("video_detail", "click", null);
        basicFuncDetailActivity.getClass();
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.ss.android.ugc.aweme.search_lite_plugin"}, c1281390jLC);
        AsyncService asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
        asyncServiceFrom.withDialog(basicFuncDetailActivity);
        asyncServiceFrom.setSnapshot(c1281390jLC);
        asyncServiceFrom.execute(new ALambdaS896S0100000_12(basicFuncDetailActivity, 202));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.gue1.act.BasicFuncDetailActivity$setSearchBar$1", "com_ss_android_ugc_aweme_compliance_business_guestmode_activity_BasicFuncDetailActivity$setSearchBar$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        Editable text;
        AppCompatEditText appCompatEditText = (AppCompatEditText) ((MusicPlaylistTextEditActivity) aCListenerS49S0100000_12.l0)._$_findCachedViewById(R.id.hwi);
        String simpleName = null;
        if (appCompatEditText != null) {
            text = appCompatEditText.getText();
        } else {
            text = null;
        }
        if (TextUtils.equals(text, ((MusicPlaylistTextEditActivity) aCListenerS49S0100000_12.l0).k)) {
            ((MusicPlaylistTextEditActivity) aCListenerS49S0100000_12.l0).finish();
        } else {
            ((MusicPlaylistTextEditActivity) aCListenerS49S0100000_12.l0).c4();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.MusicPlaylistTextEditActivity$initView$2", "com_ss_android_ugc_aweme_dsp_playlist_edit_MusicPlaylistTextEditActivity$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        ((EmojiDetailDialog) aCListenerS49S0100000_12.l0).dismiss();
        InterfaceC1740150vH8 interaction = PlatformAbility.LIZIZ.getInteraction();
        Context context = ((EmojiDetailDialog) aCListenerS49S0100000_12.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        interaction.LIZ(context, "chat", "click_emoji_detail", "im_emoji", C1740940vIP.LIZIZ(), false);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.vie3.EmojiDetailDialog$handleCloneXEmoji$2", "com_ss_android_ugc_aweme_emoji_views_EmojiDetailDialog$handleCloneXEmoji$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$18(Y.ACListenerS49S0100000_12 r5, android.view.View r6) {
        /*
            java.lang.Object r4 = r5.l0
            com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity r4 = (com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity) r4
            java.util.List<java.lang.String> r0 = r4.h
            boolean r0 = X.C619602Nb.LIZ(r0)
            if (r0 != 0) goto L3f
            X.0BM7 r2 = r4.g
            r1 = 1
            r3 = 0
            if (r2 == 0) goto L18
            boolean r0 = r2.j
            if (r0 == r1) goto L3f
            r2.j = r1
        L18:
            com.ss.android.ugc.aweme.views.DmtLoadingDialog r0 = r4.a
            if (r0 == 0) goto L1f
            r0.dismiss()
        L1f:
            android.content.Intent r2 = new android.content.Intent
            r2.<init>()
            java.util.List<java.lang.String> r1 = r4.h
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r1 = r1.toArray(r0)
            java.lang.String[] r1 = (java.lang.String[]) r1
            java.lang.String r0 = "images"
            r2.putExtra(r0, r1)
            r0 = 41312(0xa160, float:5.789E-41)
            r4.setResult(r0, r2)
            r4.finish()
        L3f:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8e
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L9a
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8e
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8e
            if (r0 == 0) goto L9a
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L8e
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8e
            r2.<init>()     // Catch: java.lang.Exception -> L8e
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8e
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L8e
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L8e
            if (r6 == 0) goto L71
            goto L73
        L71:
            r0 = 0
            goto L7b
        L73:
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L8e
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L8e
        L7b:
            r2.append(r0)     // Catch: java.lang.Exception -> L8e
            r2.append(r1)     // Catch: java.lang.Exception -> L8e
            r2.append(r3)     // Catch: java.lang.Exception -> L8e
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L8e
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L8e
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L8e
            return
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.fe.met.up.ImageChooseActivity$onCreate$4"
            java.lang.String r2 = "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L9a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0100000_12.LIZ$18(Y.ACListenerS49S0100000_12, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$2(Y.ACListenerS49S0100000_12 r4, android.view.View r5) {
        /*
            java.lang.Object r3 = r4.l0
            com.bytedance.ies.android.rifle.xbridge.utils.upload.RifleImageChooseUploadActivity r3 = (com.bytedance.ies.android.rifle.xbridge.utils.upload.RifleImageChooseUploadActivity) r3
            java.util.List<java.lang.String> r0 = r3.f
            r2 = 1
            if (r0 == 0) goto Lf
            boolean r0 = r0.isEmpty()
            if (r0 == r2) goto L34
        Lf:
            X.0L5e r1 = r3.e
            if (r1 == 0) goto L19
            boolean r0 = r1.f
            if (r0 == r2) goto L34
            r1.f = r2
        L19:
            android.view.View r1 = r3.a
            if (r1 == 0) goto L21
            r0 = 0
            r1.setVisibility(r0)
        L21:
            X.0KbM r1 = com.bytedance.ies.android.rifle.xbridge.utils.upload.RifleImageChooseUploadActivity.k
            if (r1 == 0) goto L2a
            java.util.List<java.lang.String> r0 = r3.f
            r1.LIZIZ(r0)
        L2a:
            android.view.View r0 = r3.a
            if (r0 == 0) goto L31
            r3.dismiss(r0)
        L31:
            r3.finish()
        L34:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L83
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L83
            if (r0 == 0) goto L8f
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L83
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L83
            if (r0 == 0) goto L8f
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L83
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L83
            r2.<init>()     // Catch: java.lang.Exception -> L83
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L83
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L83
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L83
            if (r5 == 0) goto L66
            goto L68
        L66:
            r0 = 0
            goto L70
        L68:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L83
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L83
        L70:
            r2.append(r0)     // Catch: java.lang.Exception -> L83
            r2.append(r1)     // Catch: java.lang.Exception -> L83
            r2.append(r3)     // Catch: java.lang.Exception -> L83
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L83
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L83
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L83
            return
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.a.rif.xb.ut.up.RifleImageChooseUploadActivity$onCreate$2"
            java.lang.String r2 = "com_bytedance_ies_android_rifle_xbridge_utils_upload_RifleImageChooseUploadActivity$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0100000_12.LIZ$2(Y.ACListenerS49S0100000_12, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$21(Y.ACListenerS49S0100000_12 r4, android.view.View r5) {
        /*
            java.lang.Object r3 = r4.l0
            com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity r3 = (com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity) r3
            java.util.List<java.lang.String> r0 = r3.h
            boolean r0 = X.C619602Nb.LIZ(r0)
            if (r0 != 0) goto L3e
            X.0BM7 r2 = r3.g
            r1 = 1
            if (r2 == 0) goto L17
            boolean r0 = r2.j
            if (r0 == r1) goto L3e
            r2.j = r1
        L17:
            com.ss.android.ugc.aweme.views.DmtLoadingDialog r0 = r3.a
            if (r0 == 0) goto L1e
            r0.dismiss()
        L1e:
            com.ss.android.ugc.aweme.views.DmtLoadingDialog r1 = new com.ss.android.ugc.aweme.views.DmtLoadingDialog
            r0 = 2131866992(0x7f11b570, float:1.9368014E38)
            java.lang.String r0 = r3.getString(r0)
            r1.<init>(r3, r0)
            r3.a = r1
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r1)
            Y.ACallableS399S0100000_12 r1 = new Y.ACallableS399S0100000_12
            r0 = 17
            r1.<init>(r3, r0)
            bolts.Task.callInBackground(r1)
            java.lang.String r0 = "upload_image_choose"
            r3.Y3(r0)
        L3e:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L8d
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8d
            if (r0 == 0) goto L99
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L8d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L8d
            r2.<init>()     // Catch: java.lang.Exception -> L8d
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8d
            r2.append(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = r4.toString()     // Catch: java.lang.Exception -> L8d
            r2.append(r0)     // Catch: java.lang.Exception -> L8d
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L8d
            if (r5 == 0) goto L70
            goto L72
        L70:
            r0 = 0
            goto L7a
        L72:
            java.lang.Class r0 = r5.getClass()     // Catch: java.lang.Exception -> L8d
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Exception -> L8d
        L7a:
            r2.append(r0)     // Catch: java.lang.Exception -> L8d
            r2.append(r1)     // Catch: java.lang.Exception -> L8d
            r2.append(r3)     // Catch: java.lang.Exception -> L8d
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L8d
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L8d
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L8d
            return
        L8d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.fe.met.up.ImageChooseUploadActivity$onCreate$4"
            java.lang.String r2 = "com_ss_android_ugc_aweme_fe_method_upload_ImageChooseUploadActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L99:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0100000_12.LIZ$21(Y.ACListenerS49S0100000_12, android.view.View):void");
    }

    public static void LIZ$22(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        User author;
        ((LPPSpecialFollowModule) aCListenerS49S0100000_12.l0).LJJII();
        C19456510xU c19456510xU = C19456510xU.LIZIZ;
        FragmentManager supportFragmentManager = ((LPPSpecialFollowModule) aCListenerS49S0100000_12.l0).LJIJ().LIZIZ().getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        Aweme aweme = ((LPPSpecialFollowModule) aCListenerS49S0100000_12.l0).getAweme();
        String simpleName = null;
        if (aweme != null) {
            author = aweme.getAuthor();
        } else {
            author = null;
        }
        c19456510xU.LIZIZ(supportFragmentManager, ((LPPSpecialFollowModule) aCListenerS49S0100000_12.l0).LJIL().b, author);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.ho.LPPSpecialFollowModule$onCreateViewNormal$view$1$2", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_business_homepage_LPPSpecialFollowModule$onCreateViewNormal$view$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        IAVPublishService iAVPublishServicePublishService;
        ISyncToBeautyMeService iSyncToBeautyMeServiceCreationSyncService;
        aCListenerS49S0100000_12.getClass();
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iAVPublishServicePublishService = orNull.publishService()) != null && (iSyncToBeautyMeServiceCreationSyncService = iAVPublishServicePublishService.creationSyncService()) != null && iSyncToBeautyMeServiceCreationSyncService.syncToBeautyMe(((LPSShareBeautyMeModule) aCListenerS49S0100000_12.l0).LJIJ().LIZIZ(), ((LPSShareBeautyMeModule) aCListenerS49S0100000_12.l0).getAweme(), new ISyncToBeautyMeService.MobParams("long_press", ((LPSShareBeautyMeModule) aCListenerS49S0100000_12.l0).LJIL().b)) != null) {
            ((LPSShareBeautyMeModule) aCListenerS49S0100000_12.l0).LJJII();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.lon1.mod1.bu.ho.LPSShareBeautyMeModule$onCreateViewNormal$2$1", "com_ss_android_ugc_aweme_feed_long_press_panel_modules_business_homepage_LPSShareBeautyMeModule$onCreateViewNormal$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        LifecycleOwner lifecycleOwner;
        ((ImOpenPushTipDialog) aCListenerS49S0100000_12.l0).isOpenOnClick = Boolean.valueOf(C0HDD.LIZJ(C1740710vI2.LIZJ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendNotifyMsg: isOpen = ");
        sb.append(((ImOpenPushTipDialog) aCListenerS49S0100000_12.l0).isOpenOnClick);
        IMLog.i(StringBuilderCache.release(sb));
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
            Context context = ((ImOpenPushTipDialog) aCListenerS49S0100000_12.l0).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Object context2 = ((ImOpenPushTipDialog) aCListenerS49S0100000_12.l0).getContext();
            if (context2 instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) context2;
            } else {
                lifecycleOwner = null;
            }
            PushGuideManager.LJIILL(null, context, lifecycleOwner);
        }
        ImOpenPushTipDialog.Companion.getClass();
        C15IN.LIZIZ("click", "unknown");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS49S0100000_12.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.pus.gu.ImOpenPushTipDialog$initView$2", "com_ss_android_ugc_aweme_im_business_chat_feature_push_guide_ImOpenPushTipDialog$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            ((MsgPublishPreviewFragment) aCListenerS49S0100000_12.l0).IV();
            C1711860uXV c1711860uXV = (C1711860uXV) ((MsgPublishPreviewFragment) aCListenerS49S0100000_12.l0).f10548m.getValue();
            c1711860uXV.LJI();
            c1711860uXV.LIZJ("status", "cancel");
            c1711860uXV.report();
            ((MsgPublishPreviewFragment) aCListenerS49S0100000_12.l0).PV().LIZ("cancel");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.pu.pre2.MsgPublishPreviewFragment$showProgressDialog$lambda$15$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_publish_preview_MsgPublishPreviewFragment$showProgressDialog$lambda$15$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        boolean zBooleanValue;
        String str;
        String simpleName = null;
        if (!Intrinsics.areEqual(((ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0).Y3().getValue(), Boolean.FALSE)) {
            ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0;
            if (!chatRecoverMsgActivity.q) {
                Boolean value = chatRecoverMsgActivity.Z3().getValue();
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ChatRecoverMsgActivity chatRecoverMsgActivity2 = (ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0;
                if (zBooleanValue) {
                    str = "click_delete_all";
                } else {
                    str = "click_delete";
                }
                chatRecoverMsgActivity2.getClass();
                ChatRecoverMsgActivity.d4(str);
                ChatRecoverMsgActivity chatRecoverMsgActivity3 = (ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0;
                chatRecoverMsgActivity3.getClass();
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                String strLIZJ = IMRecoverMsgDeleteSetting.LIZ().LIZJ();
                String str2 = "";
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                duxActionSheetBuilder.LIZ = null;
                duxActionSheetBuilder.LIZIZ = strLIZJ;
                String strLIZIZ = IMRecoverMsgDeleteSetting.LIZ().LIZIZ();
                if (strLIZIZ != null) {
                    str2 = strLIZIZ;
                }
                duxActionSheetBuilder.addHighlightAction(str2, new ALambdaS949S0100000_12(chatRecoverMsgActivity3, 20));
                duxActionSheetBuilder.build().show(chatRecoverMsgActivity3.getSupportFragmentManager(), (String) null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.recovermsgpage.ChatRecoverMsgActivity$initView$1", "com_ss_android_ugc_aweme_im_business_recovermsgpage_ChatRecoverMsgActivity$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        boolean zBooleanValue;
        String str;
        String simpleName = null;
        if (!Intrinsics.areEqual(((ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0).Y3().getValue(), Boolean.FALSE)) {
            ChatRecoverMsgActivity chatRecoverMsgActivity = (ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0;
            if (!chatRecoverMsgActivity.q) {
                Boolean value = chatRecoverMsgActivity.Z3().getValue();
                if (value != null) {
                    zBooleanValue = value.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ChatRecoverMsgActivity chatRecoverMsgActivity2 = (ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0;
                if (zBooleanValue) {
                    str = "click_restore_all";
                } else {
                    str = "click_restore";
                }
                chatRecoverMsgActivity2.getClass();
                ChatRecoverMsgActivity.d4(str);
                ChatRecoverMsgActivity chatRecoverMsgActivity3 = (ChatRecoverMsgActivity) aCListenerS49S0100000_12.l0;
                chatRecoverMsgActivity3.getClass();
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                String strLJI = IMRecoverMsgDeleteSetting.LIZ().LJI();
                String str2 = "";
                if (strLJI == null) {
                    strLJI = "";
                }
                duxActionSheetBuilder.LIZ = null;
                duxActionSheetBuilder.LIZIZ = strLJI;
                String strLJFF = IMRecoverMsgDeleteSetting.LIZ().LJFF();
                if (strLJFF != null) {
                    str2 = strLJFF;
                }
                duxActionSheetBuilder.LIZLLL.add(new C0L1J(str2, null, false, true, new ALambdaS949S0100000_12(chatRecoverMsgActivity3, 21)));
                duxActionSheetBuilder.build().show(chatRecoverMsgActivity3.getSupportFragmentManager(), (String) null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.recovermsgpage.ChatRecoverMsgActivity$initView$2", "com_ss_android_ugc_aweme_im_business_recovermsgpage_ChatRecoverMsgActivity$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$3(Y.ACListenerS49S0100000_12 r5, android.view.View r6) {
        /*
            java.lang.Object r2 = r5.l0
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r2 = (com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter) r2
            kotlinx.coroutines.Job r0 = r2.r
            r1 = 1
            r4 = 0
            if (r0 == 0) goto Ld
            kotlinx.coroutines.Job.DefaultImpls.cancel$default(r0, r4, r1, r4)
        Ld:
            r2.r = r4
            java.lang.Object r0 = r5.l0
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r0 = (com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter) r0
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$GuideType r0 = r0.s
            if (r0 == 0) goto L2e
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$GuideType r3 = r0.nextType()
            if (r3 == 0) goto L2e
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter$GuideType r0 = com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter.GuideType.DOUBLE_TAP
            if (r3 != r0) goto L36
            java.lang.Object r0 = r5.l0
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r0 = (com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter) r0
            r0.getClass()
            boolean r0 = com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter.v0()
            if (r0 != 0) goto L36
        L2e:
            java.lang.Object r0 = r5.l0
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r0 = (com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter) r0
            r0.B0(r1)
            goto L46
        L36:
            java.lang.Object r2 = r5.l0
            com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter r2 = (com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuidePresenter) r2
            android.view.View r1 = r2.getView()
            X.0WvE r0 = new X.0WvE
            r0.<init>(r2, r3)
            t.TimonTransmit.android_view_View_postOnAnimation(r1, r0)
        L46:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L92
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9e
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L92
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9e
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> L92
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L92
            r2.<init>()     // Catch: java.lang.Exception -> L92
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L92
            r2.append(r0)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = r5.toString()     // Catch: java.lang.Exception -> L92
            r2.append(r0)     // Catch: java.lang.Exception -> L92
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> L92
            if (r6 == 0) goto L7f
            java.lang.Class r0 = r6.getClass()     // Catch: java.lang.Exception -> L92
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> L92
        L7f:
            r2.append(r4)     // Catch: java.lang.Exception -> L92
            r2.append(r1)     // Catch: java.lang.Exception -> L92
            r2.append(r3)     // Catch: java.lang.Exception -> L92
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> L92
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> L92
            r0.LIZ(r1)     // Catch: java.lang.Exception -> L92
            return
        L92:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.u.aw.cla.cou6.vi.ges.gu.FullScreenPlayerUserGuidePresenter$onFullScreenChange$2"
            java.lang.String r2 = "com_bytedance_ies_ugc_aweme_classroom_course_video_gesture_guide_FullScreenPlayerUserGuidePresenter$onFullScreenChange$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L9e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0100000_12.LIZ$3(Y.ACListenerS49S0100000_12, android.view.View):void");
    }

    public static void LIZ$30(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        LifecycleOwner lifecycleOwner;
        aCListenerS49S0100000_12.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 500L)) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsKt.mapOf(TuplesKt.to("receive_push_range", 3), TuplesKt.to("social_friend_only_push", 1)));
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Object context2 = ((PushGuideDialogFragmentV3) aCListenerS49S0100000_12.l0).getContext();
            if (context2 instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) context2;
            } else {
                lifecycleOwner = null;
            }
            PushGuideManager.LJIILL(null, context, lifecycleOwner);
            PushGuideDialogFragmentV3.logPushGuideEvent$default((PushGuideDialogFragmentV3) aCListenerS49S0100000_12.l0, "click", null, 2, null);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.be.gu.PushGuideDialogFragmentV3$setOnClickEvent$2", "com_ss_android_ugc_aweme_im_sdk_notification_bean_guide_PushGuideDialogFragmentV3$setOnClickEvent$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        EcAssetDownloadComponent ecAssetDownloadComponent = (EcAssetDownloadComponent) aCListenerS49S0100000_12.l0;
        InterfaceC428000Gjb interfaceC428000Gjb = ecAssetDownloadComponent.o;
        if (interfaceC428000Gjb == null || !interfaceC428000Gjb.isShowing()) {
            Activity activity = ecAssetDownloadComponent.d;
            AFLambdaS309S0000000_12 continueDownload = AFLambdaS309S0000000_12.get$arr$(294);
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(ecAssetDownloadComponent, 182);
            Intrinsics.checkNotNullParameter(activity, "<this>");
            Intrinsics.checkNotNullParameter(continueDownload, "continueDownload");
            C1DRD c1drd = new C1DRD();
            c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f1114f7);
            c1drd.LIZIZ(activity.getString(R.string.__res_0x7f1114fd), new ACListenerS540S0100000_12(aLambdaS843S0100000_12, 17));
            c1drd.LIZ(activity.getString(R.string.__res_0x7f1114f8), new ACListenerS540S0100000_12(continueDownload, 18));
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(activity, 1006, c1drd);
            interfaceC428000GjbLIZ.show();
            ecAssetDownloadComponent.o = interfaceC428000GjbLIZ;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.com.log1.EcAssetDownloadComponent$showDownloadDialog$1$1", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_common_logic_EcAssetDownloadComponent$showDownloadDialog$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aCListenerS49S0100000_12.l0;
        ecAssetListScene.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAssetListScene [processUploadClicks]: current status = ");
        sb.append(ecAssetListScene.LLJLLIL().currentStatus());
        sb.append("  canPause = ");
        sb.append(ecAssetListScene.T);
        sb.append("  canRetry = ");
        sb.append(ecAssetListScene.U);
        C501180JeL.LIZ(StringBuilderCache.release(sb));
        if (ecAssetListScene.T && ecAssetListScene.LLJLLIL().currentStatus() == EcTaskStatus.RUNNING) {
            ecAssetListScene.LLJLLIL().pause();
            C501180JeL.LIZ("EcAssetListScene [processUploadClicks]: ecAssetUploadApi.pause()");
            ecAssetListScene.T = false;
            EcMob.LJJIIZI(4);
        } else if (ecAssetListScene.U && (ecAssetListScene.LLJLLIL().currentStatus() == EcTaskStatus.PAUSED || ecAssetListScene.LLJLLIL().currentStatus() == EcTaskStatus.FAILED)) {
            ecAssetListScene.LLJLLIL().retry();
            C501180JeL.LIZ("EcAssetListScene [processUploadClicks]: ecAssetUploadApi.retry()");
            ecAssetListScene.U = false;
        } else {
            C501180JeL.LIZ("EcAssetListScene [processUploadClicks]: return ");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS49S0100000_12.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$9", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aCListenerS49S0100000_12.l0;
        List<C528800Khn> listLLLLLILLIL = ecAssetListScene.LLJJJ().LLLLLILLIL();
        Collection collection = ecAssetListScene.LLJJJ().f3277m;
        if (collection != null && !collection.isEmpty() && listLLLLLILLIL != null && !listLLLLLILLIL.isEmpty()) {
            if (!ecAssetListScene.LLLLIL()) {
                CreativeStyleToastFactory.LIZJ(ecAssetListScene.getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1114df));
            } else {
                ecAssetListScene.LLJLIL().Qt(new ALambdaS537S0200000_12((List) listLLLLLILLIL, (List<C528800Khn>) ecAssetListScene, (EcAssetListScene) 56));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$3", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aCListenerS49S0100000_12.l0;
        List<C528800Khn> listLLLLLILLIL = ecAssetListScene.LLJJJ().LLLLLILLIL();
        Collection collection = ecAssetListScene.LLJJJ().f3277m;
        if (collection != null && !collection.isEmpty() && listLLLLLILLIL != null && !listLLLLLILLIL.isEmpty()) {
            int i = ecAssetListScene.P0;
            if (i < ecAssetListScene.f11205m) {
                CreativeStyleToastFactory.LIZJ(ecAssetListScene.getActivity(), ecAssetListScene.getActivity().getResources().getString(R.string.__res_0x7f1114dc, Integer.valueOf(ecAssetListScene.f11205m)));
            } else if (i > ecAssetListScene.l) {
                CreativeStyleToastFactory.LIZJ(ecAssetListScene.getActivity(), ecAssetListScene.getActivity().getResources().getString(R.string.__res_0x7f1114dd, Integer.valueOf(ecAssetListScene.l)));
            } else {
                EcMob.LJJIFFI(false);
                ((InterfaceC524410Kai) ecAssetListScene.k.getValue(ecAssetListScene, EcAssetListScene.u1[6])).tV0("inside_album", listLLLLLILLIL, new ALambdaS892S0100000_8(ecAssetListScene, 342));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$4", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aCListenerS49S0100000_12.l0;
        Collection collection = ecAssetListScene.LLJJJ().f3277m;
        int size = 0;
        if (collection != null && !collection.isEmpty()) {
            ecAssetListScene.f11202O = !ecAssetListScene.f11202O;
            Collection collection2 = ecAssetListScene.LLJJJ().f3277m;
            if (collection2 != null) {
                Iterator it = collection2.iterator();
                while (it.hasNext()) {
                    ((C528800Khn) it.next()).LIZJ = ecAssetListScene.f11202O;
                }
            }
            ecAssetListScene.LLJJJ().notifyDataSetChanged();
            if (ecAssetListScene.f11202O) {
                EcMob.LJIL("inside_album", true);
                ecAssetListScene.LLJLLL().setText(ecAssetListScene.getString(R.string.__res_0x7f11150e));
            } else {
                EcMob.LJIL("inside_album", false);
                ecAssetListScene.LLJLLL().setText(ecAssetListScene.getString(R.string.__res_0x7f11150f));
            }
            if (ecAssetListScene.f11202O) {
                EcAssetListViewModel ecAssetListViewModelLLLILZLLLI = ecAssetListScene.LLLILZLLLI();
                List<T> list = ecAssetListScene.LLJJJ().f3277m;
                if (list != 0) {
                    size = list.size();
                }
                ecAssetListViewModelLLLILZLLLI.dl1(size);
            } else {
                ecAssetListScene.LLLILZLLLI().dl1(0);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$8", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        String simpleName;
        AuthIMMessageHandler authIMMessageHandler = (AuthIMMessageHandler) aCListenerS49S0100000_12.l0;
        authIMMessageHandler.getClass();
        final ALambdaS943S0100000_6 aLambdaS943S0100000_6 = new ALambdaS943S0100000_6(authIMMessageHandler, 20);
        ContactsApi.LIZ.getClass();
        ContactsApi contactsApiLIZ = C0LIN.LIZ();
        String str = (String) authIMMessageHandler.LIZJ.getValue();
        String str2 = authIMMessageHandler.LIZLLL;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = authIMMessageHandler.LIZ.LJ;
        String str4 = (String) authIMMessageHandler.LJIIJ.getValue();
        String str5 = authIMMessageHandler.LJ;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = authIMMessageHandler.LJFF;
        if (str6 == null) {
            str6 = "";
        }
        String str7 = authIMMessageHandler.LJI;
        if (str7 == null) {
            str7 = "";
        }
        contactsApiLIZ.imAuthSettle(str, str2, "commit", str3, str4, str5, str6, str7).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C0LK6>() { // from class: X.0LK3
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C535900KtF.LIZLLL("AuthIMMessageHandler", e);
                Function2<Integer, String, Unit> function2 = aLambdaS943S0100000_6;
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                function2.invoke(20001, message);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C0LK6 c0lk6) {
                C0LK6 t2 = c0lk6;
                Intrinsics.checkNotNullParameter(t2, "t");
                Function2<Integer, String, Unit> function2 = aLambdaS943S0100000_6;
                Integer numValueOf = Integer.valueOf(t2.LIZ);
                String str8 = t2.LIZIZ;
                if (str8 == null) {
                    str8 = "";
                }
                function2.invoke(numValueOf, str8);
            }
        });
        AuthIMMessageHandler authIMMessageHandler2 = (AuthIMMessageHandler) aCListenerS49S0100000_12.l0;
        authIMMessageHandler2.getClass();
        authIMMessageHandler2.LIZIZ("aweme_im_auth_push_click", new ALambdaS57S1000000_6(AuthorBox.TYPE, 15));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.i.AuthIMMessageHandler$initView$4", "com_ss_android_ugc_aweme_openplatform_im_AuthIMMessageHandler$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$38(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        String simpleName;
        if (((AuthCustomProfileActivity) aCListenerS49S0100000_12.l0).g && !NoDoubleClickUtils.isDoubleClick(view)) {
            ((AuthCustomProfileActivity) aCListenerS49S0100000_12.l0).Z3("save");
            ((AuthCustomProfileActivity) aCListenerS49S0100000_12.l0).a4(false);
            ((AuthCustomProfileActivity) aCListenerS49S0100000_12.l0).X3(true);
            ((AuthCustomProfileActivity) aCListenerS49S0100000_12.l0).Y3(false);
            AuthApi.LIZ.getClass();
            AuthApi authApiLIZ = C0LJ9.LIZ();
            AuthCustomProfileActivity authCustomProfileActivity = (AuthCustomProfileActivity) aCListenerS49S0100000_12.l0;
            Single<C0LJ6> singleObserveOn = authApiLIZ.saveIdentity(authCustomProfileActivity.h, authCustomProfileActivity.j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final AuthCustomProfileActivity authCustomProfileActivity2 = (AuthCustomProfileActivity) aCListenerS49S0100000_12.l0;
            singleObserveOn.subscribe(new SingleObserver<C0LJ6>() { // from class: X.0LJ4
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    String str = authCustomProfileActivity2.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("save create authUser fail ");
                    sb.append(e);
                    C535900KtF.LIZJ(str, StringBuilderCache.release(sb), null);
                    authCustomProfileActivity2.X3(false);
                    if (!authCustomProfileActivity2.isFinishing()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show((Dialog) authCustomProfileActivity2.s.getValue());
                        authCustomProfileActivity2.Y3(true);
                        authCustomProfileActivity2.a4(true);
                    }
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C0LJ6 c0lj6) {
                    String strLIZJ;
                    C0LJ6 t2 = c0lj6;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    authCustomProfileActivity2.X3(false);
                    AuthCustomProfileActivity authCustomProfileActivity3 = authCustomProfileActivity2;
                    Number numberLIZIZ = t2.LIZIZ();
                    if (numberLIZIZ != null && numberLIZIZ.intValue() == 0) {
                        C0LJ7 c0lj7LIZ = t2.LIZ();
                        if (c0lj7LIZ != null) {
                            strLIZJ = c0lj7LIZ.LIZJ();
                        } else {
                            strLIZJ = null;
                        }
                        authCustomProfileActivity3.k = strLIZJ;
                        Intent intent = new Intent();
                        intent.putExtra("identityId", authCustomProfileActivity3.k);
                        intent.putExtra("avatarUrl", authCustomProfileActivity3.i);
                        intent.putExtra("nickName", authCustomProfileActivity3.j);
                        authCustomProfileActivity3.setResult(-1, intent);
                        authCustomProfileActivity3.g = false;
                        authCustomProfileActivity3.finish();
                        return;
                    }
                    String str = authCustomProfileActivity3.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("saveIdentity failed errNo:");
                    sb.append(t2.LIZIZ());
                    sb.append(" errTips:");
                    sb.append(t2.LIZJ());
                    C535900KtF.LIZ(str, StringBuilderCache.release(sb));
                    if (authCustomProfileActivity3.isFinishing()) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show((Dialog) authCustomProfileActivity3.s.getValue());
                    authCustomProfileActivity3.Y3(true);
                    authCustomProfileActivity3.a4(true);
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AuthCustomProfileActivity$initView$2$1", "com_ss_android_ugc_aweme_openplatform_ui_AuthCustomProfileActivity$initView$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$39(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((AuthCustomProfileActivity) aCListenerS49S0100000_12.l0).Z3("profile");
            AuthCustomProfileActivity authCustomProfileActivity = (AuthCustomProfileActivity) aCListenerS49S0100000_12.l0;
            authCustomProfileActivity.getClass();
            C540060Kzx c540060Kzx = new C540060Kzx(authCustomProfileActivity);
            c540060Kzx.LIZ(new C08VJ("拍一张", new ALambdaS843S0100000_12(authCustomProfileActivity, 264)));
            c540060Kzx.LIZ(new C08VJ("从相册选择", new ALambdaS843S0100000_12(authCustomProfileActivity, 265)));
            ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12(authCustomProfileActivity, 266);
            c540060Kzx.LIZLLL = "";
            c540060Kzx.LJ = aLambdaS843S0100000_12;
            c540060Kzx.LJFF = new ALambdaS843S0100000_12(authCustomProfileActivity, 267);
            c540060Kzx.LIZIZ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AuthCustomProfileActivity$initView$3$1", "com_ss_android_ugc_aweme_openplatform_ui_AuthCustomProfileActivity$initView$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!C1373505Ja.LIZIZ(view, 300L)) {
            Intrinsics.checkNotNull(view);
            IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aCListenerS49S0100000_12.l0;
            if (!iMGuessFacialFragment.b1) {
                iMGuessFacialFragment.b1 = true;
                View view2 = iMGuessFacialFragment.H0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).VV(1);
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).RV();
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).dW();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$6", "com_bytedance_im_mangguo_answer_IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$40(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            ((AuthCustomProfileActivity) aCListenerS49S0100000_12.l0).Z3("random");
            AuthApi.LIZ.getClass();
            Single<C0LJ6> singleObserveOn = C0LJ9.LIZ().getRandomIdentity().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final AuthCustomProfileActivity authCustomProfileActivity = (AuthCustomProfileActivity) aCListenerS49S0100000_12.l0;
            singleObserveOn.subscribe(new SingleObserver<C0LJ6>() { // from class: X.0LJ5
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    String str = authCustomProfileActivity.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error: ");
                    sb.append(e);
                    C535900KtF.LIZ(str, StringBuilderCache.release(sb));
                    AuthCustomProfileActivity authCustomProfileActivity2 = authCustomProfileActivity;
                    DmtToast.makeNeutralToast(authCustomProfileActivity2, authCustomProfileActivity2.getString(R.string.__res_0x7f1164ef)).show();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(C0LJ6 c0lj6) {
                    C0LJ6 t2 = c0lj6;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    AuthCustomProfileActivity authCustomProfileActivity2 = authCustomProfileActivity;
                    Number numberLIZIZ = t2.LIZIZ();
                    if (numberLIZIZ != null && numberLIZIZ.intValue() == 0) {
                        C0LJ7 c0lj7LIZ = t2.LIZ();
                        if (c0lj7LIZ != null) {
                            authCustomProfileActivity2.i = c0lj7LIZ.LIZIZ();
                            authCustomProfileActivity2.h = c0lj7LIZ.LIZ();
                            String strLIZLLL = c0lj7LIZ.LIZLLL();
                            CircleImageView circleImageView = null;
                            if (strLIZLLL != null) {
                                authCustomProfileActivity2.j = strLIZLLL;
                                EditText editText = authCustomProfileActivity2.d;
                                if (editText == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
                                    editText = null;
                                }
                                editText.setText(strLIZLLL);
                                EditText editText2 = authCustomProfileActivity2.d;
                                if (editText2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("nickNameET");
                                    editText2 = null;
                                }
                                editText2.setSelection(strLIZLLL.length());
                            }
                            if (authCustomProfileActivity2.i != null && (!StringsKt__StringsKt.isBlank(r0))) {
                                CircleImageView circleImageView2 = authCustomProfileActivity2.e;
                                if (circleImageView2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("avatarCIV");
                                } else {
                                    circleImageView = circleImageView2;
                                }
                                circleImageView.setImageURI(authCustomProfileActivity2.i);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    String str = authCustomProfileActivity2.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("saveIdentity failed errNo:");
                    sb.append(t2.LIZIZ());
                    sb.append(" errTips:");
                    sb.append(t2.LIZJ());
                    C535900KtF.LJ(str, StringBuilderCache.release(sb));
                    DmtToast.makeNeutralToast(authCustomProfileActivity2, authCustomProfileActivity2.getString(R.string.__res_0x7f1164ef)).show();
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AuthCustomProfileActivity$initView$5$1", "com_ss_android_ugc_aweme_openplatform_ui_AuthCustomProfileActivity$initView$5$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$42(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        Context context = ((PoiMapNewBottomLayout) aCListenerS49S0100000_12.l0).getContext();
        String simpleName = null;
        if ((context instanceof Activity) && context != null) {
            PoiMapNewBottomLayout poiMapNewBottomLayout = (PoiMapNewBottomLayout) aCListenerS49S0100000_12.l0;
            SimpleLocationHelper.Companion companion = SimpleLocationHelper.Companion;
            if (!companion.isLocationServiceEnabled()) {
                Context context2 = poiMapNewBottomLayout.getContext();
                Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
                intent.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
            } else if (!companion.isLocationPermissionsGranted()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("package:");
                sb.append(poiMapNewBottomLayout.getContext().getPackageName());
                Uri uri = Uri.parse(StringBuilderCache.release(sb));
                Intent intentLIZIZ = PermissionKeeperBusinessService.LIZ().LIZIZ();
                if (intentLIZIZ == null) {
                    intentLIZIZ = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", uri);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(poiMapNewBottomLayout.getContext(), intentLIZIZ);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS49S0100000_12.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.map.PoiMapNewBottomLayout$initPermissionTip$2", "com_ss_android_ugc_aweme_poi_ui_map_PoiMapNewBottomLayout$initPermissionTip$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$45(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        final String strLIZ = ((C1065680djH) aCListenerS49S0100000_12.l0).LIZ(true);
        if (strLIZ != null) {
            final C1065680djH c1065680djH = (C1065680djH) aCListenerS49S0100000_12.l0;
            DmtStatusView dmtStatusView = c1065680djH.k;
            if (dmtStatusView != null) {
                dmtStatusView.showLoading();
            }
            new PthreadTimer("PanelManager$initView$1").schedule(new TransmitTimerTask() { // from class: X.0L3g
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        C1065680djH c1065680djH2 = c1065680djH;
                        String keyword = strLIZ;
                        c1065680djH2.getClass();
                        Intrinsics.checkNotNullParameter(keyword, "keyword");
                        InterfaceC1062900den interfaceC1062900den = c1065680djH2.f2886m;
                        if (interfaceC1062900den != null) {
                            interfaceC1062900den.LJFF(keyword, false, false);
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, 500L);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.rel1.PanelManager$initView$1", "com_ss_android_ugc_aweme_profile_relation_PanelManager$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$46(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        PreviewBoxView previewBoxView = ((ProfileCoverCropActivity) aCListenerS49S0100000_12.l0).d;
        if (previewBoxView != null) {
            previewBoxView.LIZ();
        }
        final PinchImageView pinchImageView = ((ProfileCoverCropActivity) aCListenerS49S0100000_12.l0).c;
        if (pinchImageView != null) {
            Matrix matrix = new Matrix();
            Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0L0f
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    pinchImageView.LJIIL();
                }
            };
            pinchImageView.n = 0;
            pinchImageView.LIZJ();
            C1APY c1apy = new C1APY(pinchImageView, pinchImageView.f11919m, matrix, 0);
            pinchImageView.s = c1apy;
            TimonTransmit.android_animation_Animator_addListener(c1apy, animatorListener);
            pinchImageView.s.start();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.ProfileCoverCropActivity$initView$3", "com_ss_android_ugc_aweme_profile_ui_ProfileCoverCropActivity$initView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$47(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        final MainPendantPresenter mainPendantPresenter = (MainPendantPresenter) aCListenerS49S0100000_12.l0;
        mainPendantPresenter.getClass();
        Uri uri = Uri.parse(DrawAdTaskPanelSchema.INSTANCE.getSchema());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri uriLIZIZ = LiveAdUtilsKt.LIZIZ(uri, "draw_total_amount", String.valueOf(mainPendantPresenter.s));
        BulletSdk bulletSdk = BulletSdk.INSTANCE;
        FragmentActivity fragmentActivityActivity = mainPendantPresenter.getQContext().activity();
        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
        routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.0fht
            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onClose(IBulletUIComponent component) {
                Aweme awemeInvoke;
                Intrinsics.checkNotNullParameter(component, "component");
                Function0<? extends Aweme> function0 = mainPendantPresenter.f11969t;
                if (function0 != null && (awemeInvoke = function0.invoke()) != null && awemeInvoke.isLive()) {
                    return;
                }
                InterceptVideoPlayImpl.LIZJ().LIZIZ(false, "ad_award_draw", "MainPendantPresenter", mainPendantPresenter.getQContext().activity(), false, true, null);
            }

            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
            public final void onOpen(IBulletUIComponent component) {
                Aweme awemeInvoke;
                Intrinsics.checkNotNullParameter(component, "component");
                Function0<? extends Aweme> function0 = mainPendantPresenter.f11969t;
                if (function0 != null && (awemeInvoke = function0.invoke()) != null && awemeInvoke.isLive()) {
                    return;
                }
                InterceptVideoPlayImpl.LIZJ().LIZIZ(true, "ad_award_draw", "MainPendantPresenter", mainPendantPresenter.getQContext().activity(), false, true, null);
            }
        });
        bulletSdk.open(fragmentActivityActivity, uriLIZIZ, routerOpenConfig, "default_bid");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.dra3.v2.pre.MainPendantPresenter$onBind$7", "com_ss_android_ugc_aweme_rewarded_ad_draw_v2_presenter_MainPendantPresenter$onBind$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [X.0LGy, io.reactivex.SingleObserver] */
    public static void LIZ$49(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Throwable {
        aCListenerS49S0100000_12.getClass();
        C0LHO.LJIIJ("publish");
        ((SystemShareNewActivity) aCListenerS49S0100000_12.l0).getClass();
        SystemShareNewActivity.a4("publish");
        SystemShareNewActivity systemShareNewActivity = (SystemShareNewActivity) aCListenerS49S0100000_12.l0;
        ShareDataWrapService shareDataWrapService = systemShareNewActivity.k;
        String simpleName = null;
        if (shareDataWrapService != null) {
            ShareContext shareContextLJII = systemShareNewActivity.getShareData().LJII();
            if (shareContextLJII != null) {
                new ShareCallbackMob(shareContextLJII, systemShareNewActivity.getShareData().LJIL).LIZLLL(null);
            }
            CompositeDisposable compositeDisposable = systemShareNewActivity.e;
            final SharePipeline sharePipeline = (SharePipeline) systemShareNewActivity.s.getValue();
            sharePipeline.getClass();
            final C0LFF c0lff = shareDataWrapService.LIZIZ;
            final FragmentActivity fragmentActivity = c0lff.LIZ;
            ?? r3 = new AbstractC1628680sNL<C0LFF>() { // from class: X.0LGy
                @Override // X.AbstractC1628680sNL
                public final void LIZ() {
                    C535900KtF.LJ("SharePipeline", " onStart");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    C535900KtF.LIZJ("SharePipeline", "share Fail in open stage", e);
                    sharePipeline.LJIIIZ(fragmentActivity, c0lff, e);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(Object t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    C535900KtF.LJ("SharePipeline", " dispose onSuccess");
                    SharePipeline sharePipeline2 = sharePipeline;
                    C0LFF c0lff2 = c0lff;
                    sharePipeline2.getClass();
                    C535900KtF.LJ("SharePipeline", "onOpenStageSuccess");
                    sharePipeline2.LJ.LJII(c0lff2);
                    sharePipeline2.LJIIJ(c0lff2, true, "success");
                }
            };
            sharePipeline.LIZLLL = r3;
            Flowable<C0LFF> flowableLJFF = sharePipeline.LJFF(shareDataWrapService);
            flowableLJFF.getClass();
            new C1630850sQq(flowableLJFF).doFinally(new AActionS576S0100000_12(shareDataWrapService, 5)).subscribeWith(r3);
            compositeDisposable.add((AbstractC1628680sNL) r3);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.ui.SystemShareNewActivity$systemShareUI$2", "com_ss_android_ugc_aweme_share_ui_SystemShareNewActivity$systemShareUI$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!C1373505Ja.LIZIZ(view, 300L)) {
            Intrinsics.checkNotNull(view);
            IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aCListenerS49S0100000_12.l0;
            if (!iMGuessFacialFragment.b1) {
                iMGuessFacialFragment.b1 = true;
                View view2 = iMGuessFacialFragment.L0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).VV(2);
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).RV();
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).dW();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$7", "com_bytedance_im_mangguo_answer_IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$7_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$50(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            if (TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
                FragmentActivity activity = ((C2257608mB) aCListenerS49S0100000_12.l0).getActivity();
                if (activity != null) {
                    ComplianceServiceProvider.teenModeService().openTerminalTeenManagerPage(activity);
                }
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("teen_special_version", "android_fallback");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fast_entrance_exit_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "com.ss.android.ugc.aweme.teen.host.utils.TeenHostMobHelper", "mobFastExitClick", "()V", "0");
                FragmentActivity activity2 = ((C2257608mB) aCListenerS49S0100000_12.l0).getActivity();
                if (activity2 != null) {
                    ComplianceServiceProvider.teenModeService().switchTeenModeWithQuickSwitch(activity2, new C858660XfZ(TokenEnum.PAGE_PROFILE_QUICK_CLOSE_TEEN_MODE).LIZJ(), false);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.fal.fra15.TeenProfileFallbackFragment$initEvent$1", "com_ss_android_ugc_aweme_teen_fallback_fragments_TeenProfileFallbackFragment$initEvent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$51(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        final TeenHeaderDetailActivity teenHeaderDetailActivity = (TeenHeaderDetailActivity) aCListenerS49S0100000_12.l0;
        teenHeaderDetailActivity.getClass();
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            Task.callInBackground(new ACallableS399S0100000_12(teenHeaderDetailActivity, 40)).continueWith(new AContinuationS663S0100000_12(teenHeaderDetailActivity, 29), Task.UI_THREAD_EXECUTOR);
        } else {
            TimonMedia.withWritePermission(teenHeaderDetailActivity, "bpea-bpea-teen_mine_download_avatar_request_storage", new TimonMediaCallback<Unit>() { // from class: X.0L0D
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                public final void LIZ(int i, Unit unit, String str) {
                    if (i == -1) {
                        ALog.i("TeenHeaderDetailActivity", "saveBitmap get permission success");
                        return;
                    }
                    if (!ActivityCompat.shouldShowRequestPermissionRationale(teenHeaderDetailActivity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                        TeenHeaderDetailActivity teenHeaderDetailActivity2 = teenHeaderDetailActivity;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(teenHeaderDetailActivity2, R.string.__res_0x7f118968, R.string.__res_0x7f110cca, null, R.string.__res_0x7f118987, new ACListenerS540S0100000_12(teenHeaderDetailActivity2, 38)));
                    }
                    ImageView imageView = teenHeaderDetailActivity.g;
                    if (imageView != null) {
                        imageView.clearAnimation();
                    }
                    teenHeaderDetailActivity.getClass();
                    ImageView imageView2 = teenHeaderDetailActivity.g;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                    View view2 = teenHeaderDetailActivity.h;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    ImageView imageView3 = teenHeaderDetailActivity.f;
                    if (imageView3 == null) {
                        return;
                    }
                    imageView3.setVisibility(0);
                }
            }, new ALambdaS843S0100000_12(teenHeaderDetailActivity, 332));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.it.TeenHeaderDetailActivity$onCreate$3", "com_ss_android_ugc_aweme_teen_profile_editprofile_item_TeenHeaderDetailActivity$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$53(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        FragmentManager supportFragmentManager;
        final C541200L4h c541200L4h = (C541200L4h) aCListenerS49S0100000_12.l0;
        c541200L4h.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && c541200L4h.isViewValid()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_name");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_profile_name", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "onNicknameClick", "(Landroid/view/View;)V", "0");
            TeenUserSelf teenUserCopy = C1305620jyH.LIZIZ.getTeenUserCopy();
            if (teenUserCopy != null) {
                C541180L4f c541180L4f = TeenProfileEditNicknameFragment.Companion;
                String nickname = teenUserCopy.getNickname();
                c541180L4f.getClass();
                TeenProfileEditNicknameFragment teenProfileEditNicknameFragment = new TeenProfileEditNicknameFragment();
                Bundle bundle = new Bundle();
                bundle.putString("old_nickname", nickname);
                bundle.putBoolean("finish_by_activity", false);
                teenProfileEditNicknameFragment.setArguments(bundle);
                c541200L4h.u = teenProfileEditNicknameFragment;
                teenProfileEditNicknameFragment.setUserVisibleHint(true);
                TeenProfileEditNicknameFragment teenProfileEditNicknameFragment2 = c541200L4h.u;
                Intrinsics.checkNotNull(teenProfileEditNicknameFragment2);
                teenProfileEditNicknameFragment2.setOnNicknameUpdateListener(new InterfaceC541190L4g() { // from class: X.0L4e
                    @Override // X.InterfaceC541190L4g
                    public final void LIZ(String str) {
                        String nickname2;
                        C541200L4h c541200L4h2 = c541200L4h;
                        c541200L4h2.getClass();
                        if (TextUtils.isEmpty(str) && TextUtils.equals("\n", str)) {
                            DmtToast.makeNeutralToast(c541200L4h2.getActivity(), c541200L4h2.getString(R.string.__res_0x7f1189b3)).show();
                            DmtStatusView dmtStatusView = c541200L4h2.f1643m;
                            if (dmtStatusView != null) {
                                dmtStatusView.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        TeenUserSelf teenUserCopy2 = C1305620jyH.LIZIZ.getTeenUserCopy();
                        if (teenUserCopy2 != null) {
                            nickname2 = teenUserCopy2.getNickname();
                        } else {
                            nickname2 = null;
                        }
                        if (Intrinsics.areEqual(str, nickname2)) {
                            return;
                        }
                        HashMap map = new HashMap();
                        map.put("nickname", str);
                        TeenUserPresenter teenUserPresenter = c541200L4h2.o;
                        if (teenUserPresenter != null) {
                            teenUserPresenter.LIZ(0, map);
                        }
                        DmtStatusView dmtStatusView2 = c541200L4h2.f1643m;
                        if (dmtStatusView2 == null) {
                            return;
                        }
                        dmtStatusView2.showLoading();
                    }
                });
                TeenProfileEditNicknameFragment teenProfileEditNicknameFragment3 = c541200L4h.u;
                if (teenProfileEditNicknameFragment3 != null) {
                    FragmentActivity activity = c541200L4h.getActivity();
                    if (activity != null) {
                        supportFragmentManager = activity.getSupportFragmentManager();
                    } else {
                        supportFragmentManager = null;
                    }
                    Intrinsics.checkNotNull(supportFragmentManager);
                    teenProfileEditNicknameFragment3.show(supportFragmentManager, "EditNicknameDialog");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.TeenagerProfileEditFragment$initView$1", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenagerProfileEditFragment$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$55(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        final C541200L4h c541200L4h = (C541200L4h) aCListenerS49S0100000_12.l0;
        c541200L4h.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && c541200L4h.isViewValid()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_bio");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_profile_bio", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "editSignature", "(Landroid/view/View;)V", "0");
            TeenUserSelf teenUserCopy = C1305620jyH.LIZIZ.getTeenUserCopy();
            if (teenUserCopy != null) {
                C1496105me c1496105me = TeenProfileEditSignatureFragment.Companion;
                String signature = teenUserCopy.getSignature();
                c1496105me.getClass();
                TeenProfileEditSignatureFragment teenProfileEditSignatureFragment = new TeenProfileEditSignatureFragment();
                Bundle bundle = new Bundle();
                bundle.putString("signature", signature);
                teenProfileEditSignatureFragment.setArguments(bundle);
                teenProfileEditSignatureFragment.setUserVisibleHint(true);
                teenProfileEditSignatureFragment.setOnSignatureUpdatedListener(new InterfaceC541250L4m() { // from class: X.0L4l
                    @Override // X.InterfaceC541250L4m
                    public final void LIZ(String newSignature) {
                        String signature2;
                        Intrinsics.checkNotNullParameter(newSignature, "newSignature");
                        C541200L4h c541200L4h2 = c541200L4h;
                        c541200L4h2.getClass();
                        TeenUserSelf teenUserCopy2 = C1305620jyH.LIZIZ.getTeenUserCopy();
                        if (teenUserCopy2 != null) {
                            signature2 = teenUserCopy2.getSignature();
                        } else {
                            signature2 = null;
                        }
                        if (!TextUtils.equals(newSignature, signature2)) {
                            while (StringsKt__StringsKt.contains$default((CharSequence) newSignature, (CharSequence) "\n\n", false, 2, (Object) null)) {
                                newSignature = new Regex("\n\n").replace(newSignature, "\n");
                            }
                            int length = newSignature.length() - 1;
                            if (length >= 0 && newSignature.charAt(length) == '\n') {
                                newSignature = newSignature.substring(0, length);
                                Intrinsics.checkNotNullExpressionValue(newSignature, "substring(...)");
                            }
                            HashMap map = new HashMap();
                            map.put("signature", newSignature);
                            TeenUserPresenter teenUserPresenter = c541200L4h2.o;
                            if (teenUserPresenter != null) {
                                teenUserPresenter.LIZ(2, map);
                            }
                            DmtStatusView dmtStatusView = c541200L4h2.f1643m;
                            if (dmtStatusView != null) {
                                dmtStatusView.showLoading();
                            }
                        }
                    }
                });
                FragmentActivity activity = c541200L4h.getActivity();
                Intrinsics.checkNotNull(activity);
                FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                teenProfileEditSignatureFragment.show(supportFragmentManager, "EditSignatureDialog");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.TeenagerProfileEditFragment$initView$4", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenagerProfileEditFragment$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$56(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        String simpleName;
        C1298460jmj.LIZ.onEvent("teen_edit_gender_click", ((C541200L4h) aCListenerS49S0100000_12.l0).getCommonParams());
        final C541200L4h c541200L4h = (C541200L4h) aCListenerS49S0100000_12.l0;
        if (c541200L4h.isViewValid()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "edit_profile_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_gender", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "editGender", "()V", "0");
            final String[] stringArray = c541200L4h.getResources().getStringArray(R.array.__res_0x7f030055);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            Context context = c541200L4h.getContext();
            if (context != null) {
                final AlertDialog alertDialogCreate = new AlertDialog.Builder(context).create();
                Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
                LinearLayout linearLayout = new LinearLayout(context);
                ListView listView = new ListView(context);
                listView.setDividerHeight(0);
                listView.setPadding(0, (int) UIUtils.dip2Px(context, 8.0f), 0, (int) UIUtils.dip2Px(context, 8.0f));
                listView.setAdapter((ListAdapter) new ArrayAdapter(context, R.layout.__res_0x7f0d36b3, stringArray));
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(listView, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.0L4d
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                        String[] strArr = stringArray;
                        if (i < strArr.length && i >= 0) {
                            C541200L4h c541200L4h2 = c541200L4h;
                            String str = strArr[i];
                            c541200L4h2.getClass();
                            if (!Intrinsics.areEqual(str, "") && !Intrinsics.areEqual(str, c541200L4h2.getString(R.string.__res_0x7f118992))) {
                                if (Intrinsics.areEqual(str, c541200L4h2.getString(R.string.__res_0x7f11899c))) {
                                    HashMap map = new HashMap();
                                    map.put("gender", ProfileManager.VERSION);
                                    TeenUserPresenter teenUserPresenter = c541200L4h2.o;
                                    if (teenUserPresenter != null) {
                                        teenUserPresenter.LIZ(1, map);
                                    }
                                    DmtStatusView dmtStatusView = c541200L4h2.f1643m;
                                    if (dmtStatusView != null) {
                                        dmtStatusView.showLoading();
                                    }
                                } else if (Intrinsics.areEqual(str, c541200L4h2.getString(R.string.__res_0x7f118990))) {
                                    HashMap map2 = new HashMap();
                                    map2.put("gender", "2");
                                    TeenUserPresenter teenUserPresenter2 = c541200L4h2.o;
                                    if (teenUserPresenter2 != null) {
                                        teenUserPresenter2.LIZ(1, map2);
                                    }
                                    DmtStatusView dmtStatusView2 = c541200L4h2.f1643m;
                                    if (dmtStatusView2 != null) {
                                        dmtStatusView2.showLoading();
                                    }
                                }
                            }
                        }
                        C1298460jmj.LIZ.onEvent("teen_edit_gender_submit", c541200L4h.getCommonParams());
                        alertDialogCreate.dismiss();
                    }
                }));
                linearLayout.addView(listView, -1, -2);
                alertDialogCreate.setView(linearLayout, 0, 0, 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
                C05PQ.LIZ(alertDialogCreate);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.TeenagerProfileEditFragment$initView$5", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenagerProfileEditFragment$initView$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$57(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        Bundle arguments = ((C541200L4h) aCListenerS49S0100000_12.l0).getArguments();
        Intrinsics.checkNotNull(arguments);
        if (arguments.getBoolean("if_need_finish_or_skip", false)) {
            ComplianceServiceProvider.settingsService().LIZJ("TeenagerProfileEditFragment click back button.");
            ComplianceServiceProvider.teenModeService().publicProcessTeenageModeOn(new C858660XfZ(TokenEnum.PAGE_TEENAGER_PROFILE_EDIT_CLICK_BACK_BUTTON).LIZJ());
        } else {
            C541200L4h c541200L4h = (C541200L4h) aCListenerS49S0100000_12.l0;
            if (c541200L4h.isViewValid()) {
                C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
                FragmentActivity activity = c541200L4h.getActivity();
                if (activity != null) {
                    activity.finish();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.TeenagerProfileEditFragment$initView$6$1", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenagerProfileEditFragment$initView$6$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!C1373505Ja.LIZIZ(view, 300L)) {
            Intrinsics.checkNotNull(view);
            IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aCListenerS49S0100000_12.l0;
            if (!iMGuessFacialFragment.b1) {
                iMGuessFacialFragment.b1 = true;
                View view2 = iMGuessFacialFragment.P0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).VV(3);
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).RV();
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).dW();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$8", "com_bytedance_im_mangguo_answer_IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$8_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        aCListenerS49S0100000_12.getClass();
        if (!C1373505Ja.LIZIZ(view, 300L)) {
            Intrinsics.checkNotNull(view);
            IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aCListenerS49S0100000_12.l0;
            if (!iMGuessFacialFragment.b1) {
                iMGuessFacialFragment.b1 = true;
                View view2 = iMGuessFacialFragment.V0;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).VV(4);
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).RV();
                ((IMGuessFacialFragment) aCListenerS49S0100000_12.l0).dW();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.i.man3.ans.IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$9", "com_bytedance_im_mangguo_answer_IMGuessFacialFragment$setClickListener$$inlined$setNoDoubleClickListener$9_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        final AdSimilarAdvertView adSimilarAdvertView = (AdSimilarAdvertView) aCListenerS49S0100000_12.l0;
        InterfaceC541490L5k interfaceC541490L5k = adSimilarAdvertView.i;
        if (interfaceC541490L5k != null) {
            interfaceC541490L5k.LIZIZ();
        }
        adSimilarAdvertView.animate().setDuration(250L).alpha(0.0f).withEndAction(new Runnable() { // from class: X.0L5j
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC541490L5k callback = adSimilarAdvertView.getCallback();
                if (callback != null) {
                    callback.LIZ();
                }
                adSimilarAdvertView.LJ();
            }
        }).start();
        ((AdSimilarAdvertView) aCListenerS49S0100000_12.l0).setCountDownLatch(new CountDownLatch(3));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sim61.AdSimilarAdvertView$1", "com_ss_android_ugc_aweme_ad_similaradvert_AdSimilarAdvertView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String str;
        Job job;
        int iLJJ;
        Integer numValueOf;
        ViewStub viewStub;
        aCListenerS49S0100000_12.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            MsgPublishPreviewFragment msgPublishPreviewFragment = (MsgPublishPreviewFragment) aCListenerS49S0100000_12.l0;
            MsgPublishMonitor msgPublishMonitorPV = msgPublishPreviewFragment.PV();
            msgPublishMonitorPV.getClass();
            Bundle bundle = new Bundle();
            msgPublishMonitorPV.LIZJ = bundle;
            SessionInfo sessionInfo = msgPublishMonitorPV.LIZ;
            if (sessionInfo == null) {
                str = "unknown";
            } else if (sessionInfo.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            bundle.putString("chat_type", str);
            msgPublishMonitorPV.LIZJ.putInt("msg_cnt", msgPublishMonitorPV.LIZIZ);
            msgPublishMonitorPV.LIZJ.putString("stage", "begin");
            Bundle bundle2 = msgPublishMonitorPV.LIZJ;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getMobEvent().LJIJJLI("im_msg_publish", bundle2);
            Job job2 = msgPublishPreviewFragment.w;
            if ((job2 == null || !job2.isActive()) && ((job = msgPublishPreviewFragment.x) == null || !job.isActive())) {
                if ((((Number) IMMsgPublishScaleOptSetting.LIZ.getValue()).intValue() & 1) == 1) {
                    iLJJ = 8192;
                    if (msgPublishPreviewFragment.OV() >= 8192 || msgPublishPreviewFragment.OV() <= 0 || msgPublishPreviewFragment.OV() >= 8192) {
                        iLJJ = 16384;
                    }
                } else {
                    iLJJ = platformAbility.getAvTools().LJJ();
                }
                RecyclerView recyclerView = msgPublishPreviewFragment.p;
                if (recyclerView != null) {
                    numValueOf = Integer.valueOf(recyclerView.getHeight());
                } else {
                    numValueOf = null;
                }
                if (NullableExtensionsKt.atLeastZeroInt(numValueOf) > iLJJ) {
                    msgPublishPreviewFragment.PV().LIZ("over_image_max_height");
                    msgPublishPreviewFragment.TV(IMMsgPublishConfigSetting.LIZJ().LJIIJJI());
                } else {
                    View viewInflate = msgPublishPreviewFragment.r;
                    if (viewInflate == null) {
                        View view2 = msgPublishPreviewFragment.getView();
                        if (view2 != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.u2__res_0x7f0a8a1d)) != null && (viewInflate = viewStub.inflate()) != null) {
                            msgPublishPreviewFragment.s = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.xwy);
                            msgPublishPreviewFragment.f10549t = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.progress_bar);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bex);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS49S0100000_12(msgPublishPreviewFragment, 31));
                        } else {
                            viewInflate = null;
                        }
                    }
                    msgPublishPreviewFragment.r = viewInflate;
                    msgPublishPreviewFragment.updateProgress(2);
                    View view3 = msgPublishPreviewFragment.r;
                    if (view3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view3);
                    }
                    Dialog dialog = msgPublishPreviewFragment.o;
                    if (dialog != null) {
                        dialog.setCancelable(false);
                    }
                    if (msgPublishPreviewFragment.u) {
                        new C1711400uWl(msgPublishPreviewFragment.e, "click", msgPublishPreviewFragment.getEnterFrom(), msgPublishPreviewFragment.NV()).report();
                    }
                    msgPublishPreviewFragment.x = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(msgPublishPreviewFragment), Dispatchers.getMain(), null, new MsgPublishPreviewFragment$publish$1(msgPublishPreviewFragment, null), 2, null);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.pu.pre2.MsgPublishPreviewFragment$initListener$lambda$11$$inlined$setNoDoubleClickListener$2", "com_ss_android_ugc_aweme_im_business_publish_preview_MsgPublishPreviewFragment$initListener$lambda$11$$inlined$setNoDoubleClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        String simpleName;
        EcAssetListScene ecAssetListScene = (EcAssetListScene) aCListenerS49S0100000_12.l0;
        List<C528800Khn> listLLLLLILLIL = ecAssetListScene.LLJJJ().LLLLLILLIL();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLLLLLILLIL, 10));
        Iterator<T> it = listLLLLLILLIL.iterator();
        while (it.hasNext()) {
            C528780Khl c528780Khl = ((C528800Khn) it.next()).LIZ;
            Intrinsics.checkNotNull(c528780Khl);
            arrayList.add(c528780Khl);
        }
        Collection collection = ecAssetListScene.LLJJJ().f3277m;
        if (collection != null && !collection.isEmpty() && !arrayList.isEmpty()) {
            if (ecAssetListScene.LLJLLIL().currentStatus() != EcTaskStatus.IDLE) {
                CreativeStyleToastFactory.LIZJ(ecAssetListScene.getActivity(), C739390Ssg.LIZJ(R.string.__res_0x7f1114de));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EcAssetListScene removeItems: ");
                sb.append(arrayList);
                C501180JeL.LIZ(StringBuilderCache.release(sb));
                FragmentActivity activity = ecAssetListScene.getActivity();
                int size = arrayList.size();
                ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(ecAssetListScene, (EcAssetListScene) arrayList, (List<C528780Khl>) 55);
                Intrinsics.checkNotNullParameter(activity, "<this>");
                String string = activity.getResources().getString(R.string.__res_0x7f111512);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(size)}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                C1DRD c1drd = new C1DRD();
                C2260271DSc c2260271DSc = c1drd.LIZ;
                c2260271DSc.LJIILL = false;
                c2260271DSc.LIZIZ = str;
                c1drd.LIZIZ(activity.getString(R.string.__res_0x7f111510), new ACListenerS540S0100000_12(aLambdaS537S0200000_12, 16));
                c1drd.LIZ.LJFF = 2;
                c1drd.LIZ(activity.getString(R.string.__res_0x7f1114db), new DialogInterface.OnClickListener() { // from class: X.0Kyl
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                CreativeStyleDialogFactory.LIZ(activity, 1001, c1drd).show();
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS49S0100000_12.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.clo2.alb.lis.ui.EcAssetListScene$initClick$5", "com_ss_android_ugc_aweme_memories_cloudalbum_albumdetail_list_ui_EcAssetListScene$initClick$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$41(Y.ACListenerS49S0100000_12 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0100000_12.LIZ$41(Y.ACListenerS49S0100000_12, android.view.View):void");
    }

    public static void LIZ$43(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String str;
        ProfileEditAvatarHelper profileEditAvatarHelper = (ProfileEditAvatarHelper) aCListenerS49S0100000_12.l0;
        profileEditAvatarHelper.getClass();
        String simpleName = null;
        if (view != null && !NoDoubleClickUtils.isDoubleClick(view) && profileEditAvatarHelper.a.isViewValid()) {
            User curUser = AccountProxyService.userService().getCurUser();
            if (!C10M9.LIZ(profileEditAvatarHelper.a.getContext(), curUser, true)) {
                IEnterpriseService iEnterpriseServiceLJJJJLL = EnterpriseServiceImpl.LJJJJLL();
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                if (!iEnterpriseServiceLJJJJLL.LJIILLIIL(context, curUser, 1, null)) {
                    User curUser2 = AccountProxyService.userService().getCurUser();
                    boolean zAvatarUpdateReminder = curUser2.avatarUpdateReminder();
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("enter_method", "click_head");
                    eventMapBuilder.appendParam("enter_from", "profile_edit");
                    if (zAvatarUpdateReminder) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    eventMapBuilder.appendParam("is_first_replace", str);
                    C0L5I.LIZ(profileEditAvatarHelper.g.d, eventMapBuilder);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditAvatarHelper", "com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditAvatarHelper", "editHeaderImage", "(Landroid/view/View;)V", "0");
                    C539650KzI c539650KzI = new C539650KzI(11, profileEditAvatarHelper.a.getActivity(), profileEditAvatarHelper.c, curUser2);
                    c539650KzI.LJI = true;
                    c539650KzI.LJII = profileEditAvatarHelper.a;
                    c539650KzI.LJ = "profile_edit";
                    c539650KzI.LJFF = "click_head";
                    profileEditAvatarHelper.e.enableGalleryActivityAnimation(true);
                    profileEditAvatarHelper.e.onClickAvatarImage(c539650KzI);
                    profileEditAvatarHelper.g.b.postValue(new C0L5H("edit_profile_avatar_click"));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.ProfileEditAvatarHelper$2", "com_ss_android_ugc_aweme_profile_edit_fragment_ProfileEditAvatarHelper$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r2v29, types: [T, kotlin.Unit] */
    public static void LIZ$44(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        String simpleName;
        User curUser;
        BasePandaFragment basePandaFragmentLJJJIL = ((C854720XYd) aCListenerS49S0100000_12.l0).LJJJIL();
        if (basePandaFragmentLJJJIL != null) {
            ((C854720XYd) aCListenerS49S0100000_12.l0).getClass();
            if (!NoDoubleClickUtils.isDoubleClick(view) && (curUser = AccountProxyService.userService().getCurUser()) != null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    Keva.getRepo("official_certification_edit_profile").storeBoolean(curUser.getUid(), false);
                    callResult.value = Unit.INSTANCE;
                }
                callScope.getCallResult();
                FragmentActivity activity = basePandaFragmentLJJJIL.getActivity();
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("enter_from", "personal_homepage");
                c0vss.LIZ.putString("enter_method", "click_button");
                c0vss.LIZ.putString("profile_edit_enter_method", "profile_edit_button");
                c0vss.LIZ.putString("show_edit_flow", ProfileManager.VERSION);
                c0vss.LIZ.putBoolean("need_right_to_left_enter_anim", true);
                ProfileEditActivity.X3(activity, c0vss.LIZ);
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_method", "click_button");
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                eventMapBuilderNewBuilder.appendParam("profile_infor_value", Float.valueOf(curUser.getProfileCompletion()));
                eventMapBuilderNewBuilder.appendParam("is_gold_coin_show", UserProfileTaskManager.LJIIL() ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaFunctionAreaMyNew", "com.ss.android.ugc.aweme.profile.panda.PandaFunctionAreaMyNew", "mobEditBtnClicked", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                if (C192374107t.LIZ(curUser, "EProfile")) {
                    EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder2.appendParam((HashMap<? extends String, ? extends String>) EnterpriseServiceImpl.LJJJJLL().LJJIJ(curUser));
                    eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_edit_enterprise_profile_btn_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaFunctionAreaMyNew", "com.ss.android.ugc.aweme.profile.panda.PandaFunctionAreaMyNew", "mobEditBtnClicked", "(Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.PandaFunctionAreaMyNew$initEditProfileBtn$1", "com_ss_android_ugc_aweme_profile_panda_PandaFunctionAreaMyNew$initEditProfileBtn$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$52(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        String simpleName;
        final C536640KuR c536640KuR;
        TeenHeaderDetailActivity teenHeaderDetailActivity = (TeenHeaderDetailActivity) aCListenerS49S0100000_12.l0;
        teenHeaderDetailActivity.getClass();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity", "com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity", "changeAvatar", "()V", "0");
        C536690KuW c536690KuW = teenHeaderDetailActivity.r;
        if (c536690KuW != null && (c536640KuR = c536690KuW.a) != null) {
            Intrinsics.checkNotNull(c536640KuR);
            String[] strArrLIZ = C539970Kzo.LIZ(c536640KuR.LJI, 0, 1, 4);
            final AlertDialog alertDialogCreate = new AlertDialog.Builder(c536640KuR.LIZ).create();
            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
            LinearLayout linearLayout = new LinearLayout(c536640KuR.LIZ);
            ListView listView = new ListView(c536640KuR.LIZ);
            listView.setDividerHeight(0);
            listView.setPadding(0, (int) UIUtils.dip2Px(c536640KuR.LIZ, 8.0f), 0, (int) UIUtils.dip2Px(c536640KuR.LIZ, 8.0f));
            listView.setAdapter((ListAdapter) new ArrayAdapter(c536640KuR.LIZ, R.layout.__res_0x7f0d36b3, strArrLIZ));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(listView, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.0KuT
                @Override // android.widget.AdapterView.OnItemClickListener
                public final void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                    if (TextUtils.isEmpty(c536640KuR.LJII)) {
                        DmtToast.makeNeutralToast(c536640KuR.LIZ, UiExtKt.LJIILJJIL(R.string.__res_0x7f1189d6)).show();
                        CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
                        alertDialogCreate.dismiss();
                        return;
                    }
                    if (i != 0) {
                        if (i != 1) {
                            alertDialogCreate.dismiss();
                            return;
                        }
                        C536640KuR c536640KuR2 = c536640KuR;
                        c536640KuR2.getClass();
                        TargetSdkAdaptKt.needAdaptToTarget33();
                        try {
                            c536640KuR2.LJ();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.uti.tee2", "stgalac", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                        alertDialogCreate.dismiss();
                        return;
                    }
                    c536640KuR.LIZJ();
                    alertDialogCreate.dismiss();
                }
            }));
            linearLayout.addView(listView, -1, -2);
            alertDialogCreate.setView(linearLayout, 0, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
            C05PQ.LIZ(alertDialogCreate);
            Window window = alertDialogCreate.getWindow();
            if (window != null) {
                window.setLayout((int) UIUtils.dip2Px(c536640KuR.LIZ, 285.0f), (int) UIUtils.dip2Px(c536640KuR.LIZ, 194.0f));
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS49S0100000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.it.TeenHeaderDetailActivity$onCreate$4", "com_ss_android_ugc_aweme_teen_profile_editprofile_item_TeenHeaderDetailActivity$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$54(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) throws Resources.NotFoundException {
        final String string;
        C541200L4h c541200L4h = (C541200L4h) aCListenerS49S0100000_12.l0;
        c541200L4h.getClass();
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick(view) && c541200L4h.isViewValid()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "editHeaderImage", "(Landroid/view/View;)V", "0");
            TeenUserSelf teenUserCopy = C1305620jyH.LIZIZ.getTeenUserCopy();
            if (teenUserCopy != null) {
                C536690KuW c536690KuW = c541200L4h.p;
                if (c536690KuW != null) {
                    final FragmentActivity activity = c541200L4h.getActivity();
                    final AnimatedImageView animatedImageView = c541200L4h.g;
                    final User user = C1314160kC3.LIZLLL(teenUserCopy);
                    Intrinsics.checkNotNullParameter(user, "user");
                    final C536640KuR c536640KuR = c536690KuW.a;
                    if (c536640KuR != null) {
                        Intrinsics.checkNotNull(c536640KuR);
                        if (TextUtils.isEmpty(c536690KuW.c)) {
                            string = null;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file://");
                            sb.append(c536690KuW.c);
                            string = Uri.parse(StringBuilderCache.release(sb)).toString();
                        }
                        if (activity != null && animatedImageView != null) {
                            String[] strArrLIZ = C539970Kzo.LIZ(c536640KuR.LJI, 0, 1, 3, 4);
                            final AlertDialog alertDialogCreate = new AlertDialog.Builder(c536640KuR.LIZ).create();
                            Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
                            LinearLayout linearLayout = new LinearLayout(c536640KuR.LIZ);
                            ListView listView = new ListView(c536640KuR.LIZ);
                            listView.setDividerHeight(0);
                            listView.setPadding(0, (int) UIUtils.dip2Px(c536640KuR.LIZ, 8.0f), 0, (int) UIUtils.dip2Px(c536640KuR.LIZ, 8.0f));
                            listView.setAdapter((ListAdapter) new ArrayAdapter(c536640KuR.LIZ, R.layout.__res_0x7f0d36b3, strArrLIZ));
                            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(listView, new C823730WCy(new AdapterView.OnItemClickListener() { // from class: X.0L06
                                @Override // android.widget.AdapterView.OnItemClickListener
                                public final void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                                    String[] strArrLIZLLL;
                                    TeenUserSelf teenUserSelfLIZIZ;
                                    if (TextUtils.isEmpty(c536640KuR.LJII)) {
                                        DmtToast.makeNeutralToast(c536640KuR.LIZ, UiExtKt.LJIILJJIL(R.string.__res_0x7f1189d6)).show();
                                        CrashlyticsWrapper.logException(new Exception("SD card 不可用"));
                                        alertDialogCreate.dismiss();
                                        return;
                                    }
                                    if (i != 0) {
                                        if (i != 1) {
                                            if (i != 2) {
                                                alertDialogCreate.dismiss();
                                                return;
                                            }
                                            Activity activity2 = activity;
                                            C0VSS c0vss = new C0VSS();
                                            View view3 = animatedImageView;
                                            Intrinsics.checkNotNull(view3);
                                            c0vss.LIZ.putParcelable("extra_zoom_info", ZoomAnimationUtils.LIZ(view3));
                                            c0vss.LIZ.putBoolean("enable_edit_img", false);
                                            if (TextUtils.isEmpty(string)) {
                                                User user2 = user;
                                                if (user2 != null) {
                                                    teenUserSelfLIZIZ = C1314160kC3.LIZIZ(user2);
                                                } else {
                                                    teenUserSelfLIZIZ = null;
                                                }
                                                strArrLIZLLL = C1307790k1m.LIZLLL(teenUserSelfLIZIZ);
                                            } else {
                                                strArrLIZLLL = new String[]{string};
                                            }
                                            c0vss.LIZ.putStringArray("uri", strArrLIZLLL);
                                            c0vss.LIZ.putBoolean("enable_download_img", true);
                                            c0vss.LIZ.putSerializable("share_info", user);
                                            Bundle bundle = c0vss.LIZ;
                                            Intrinsics.checkNotNullExpressionValue(bundle, "builder(...)");
                                            C0L07.LIZ(activity2, bundle);
                                            alertDialogCreate.dismiss();
                                            return;
                                        }
                                        C536640KuR c536640KuR2 = c536640KuR;
                                        c536640KuR2.getClass();
                                        TargetSdkAdaptKt.needAdaptToTarget33();
                                        try {
                                            c536640KuR2.LJ();
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.uti.tee2", "stgalac", "java/lang/Throwable", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                        }
                                        alertDialogCreate.dismiss();
                                        return;
                                    }
                                    c536640KuR.LIZJ();
                                    alertDialogCreate.dismiss();
                                }
                            }));
                            linearLayout.addView(listView, -1, -2);
                            alertDialogCreate.setView(linearLayout, 0, 0, 0, 0);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
                            C05PQ.LIZ(alertDialogCreate);
                            Window window = alertDialogCreate.getWindow();
                            if (window != null) {
                                window.setLayout((int) UIUtils.dip2Px(c536640KuR.LIZ, 262.0f), (int) UIUtils.dip2Px(c536640KuR.LIZ, 240.0f));
                            }
                        }
                    }
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_method", "click_head");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_photo", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "com.ss.android.ugc.aweme.teen.profile.editprofile.TeenagerProfileEditFragment", "editHeaderImage", "(Landroid/view/View;)V", "0");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(aCListenerS49S0100000_12.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.TeenagerProfileEditFragment$initView$2", "com_ss_android_ugc_aweme_teen_profile_editprofile_TeenagerProfileEditFragment$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$59(Y.ACListenerS49S0100000_12 r9, android.view.View r10) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0100000_12.LIZ$59(Y.ACListenerS49S0100000_12, android.view.View):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ$62(Y.ACListenerS49S0100000_12 r17, android.view.View r18) {
        /*
            Method dump skipped, instructions count: 341
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS49S0100000_12.LIZ$62(Y.ACListenerS49S0100000_12, android.view.View):void");
    }

    public static final void onClick$16(ACListenerS49S0100000_12 aCListenerS49S0100000_12, View view) {
        boolean z;
        C1351240l9r c1351240l9r = (C1351240l9r) aCListenerS49S0100000_12.l0;
        int i = C1351240l9r.S;
        c1351240l9r.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            String string = UUID.randomUUID().toString();
            boolean z2 = true;
            if ("single_song".equals(c1351240l9r.u.getEventType()) && C1337670kny.LIZIZ.LJ(c1351240l9r.u)) {
                z = true;
            } else {
                z = false;
            }
            if (!"prop_page".equals(c1351240l9r.u.getEventType()) || !ToolsDetailServiceImpl.LJJIJIIJI().LJJIIJZLJL(c1351240l9r.u)) {
                z2 = z;
            }
            CameraComposer cameraComposer = new CameraComposer();
            Aweme currentAweme = c1351240l9r.getCurrentAweme();
            BizData bizDataDsl = new BizDataDsl();
            HashMap map = new HashMap();
            if (currentAweme != null) {
                if (!TextUtils.isEmpty(currentAweme.getStickerIDs())) {
                    Effect effect = new Effect();
                    effect.setId(currentAweme.getStickerIDs());
                    effect.setAutoApply(Boolean.valueOf(z2));
                    cameraComposer.setEffect(effect);
                }
                if (currentAweme.getMusic() != null && !TextUtils.isEmpty(currentAweme.getMusic().getMid())) {
                    CameraMusic cameraMusic = new CameraMusic();
                    cameraMusic.setId(currentAweme.getMusic().getMid());
                    cameraMusic.setAutoApply(Boolean.valueOf(z2));
                    cameraComposer.setMusic(cameraMusic);
                }
                map.put("from_group_id", currentAweme.getAid());
            }
            bizDataDsl.setShootWay("video_detail");
            bizDataDsl.setEnterFrom(c1351240l9r.q.getEventType());
            bizDataDsl.setShootEnterFrom(c1351240l9r.q.getEventType());
            bizDataDsl.setPassThrough(map);
            VideoComposer videoComposer = new VideoComposer();
            videoComposer.setCreationId(string);
            videoComposer.mob(new AObjectS303S0100000_12(c1351240l9r, 4));
            if (ComplianceServiceProvider.businessService().isGuestMode()) {
                ComplianceServiceProvider.businessService().showExitGuestModeDialog(c1351240l9r.getActivity());
            } else {
                AVExternalServiceImpl.LIZ().composerService().startCamera(c1351240l9r.getActivity(), cameraComposer, videoComposer, null, bizDataDsl, null, null, null);
            }
        }
    }
}
