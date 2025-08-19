package Y;

import X.AbstractC1859050yMu;
import X.AbstractC525330KcC;
import X.C099G;
import X.C0K8O;
import X.C0L07;
import X.C0VSS;
import X.C0XNL;
import X.C1080240e6l;
import X.C10W6;
import X.C1307790k1m;
import X.C1314160kC3;
import X.C1346420l25;
import X.C1347120l3D;
import X.C1373505Ja;
import X.C1732800v5H;
import X.C1781630wM2;
import X.C1782030wMg;
import X.C1857250yK0;
import X.C1860070yOY;
import X.C19471010zp;
import X.C1AUM;
import X.C2193331Am0;
import X.C2193481AmF;
import X.C413690G3w;
import X.C525290Kc8;
import X.C525300Kc9;
import X.C525310KcA;
import X.C525320KcB;
import X.C525340KcD;
import X.C525350KcE;
import X.C536210Ktk;
import X.C539470Kz0;
import X.C539480Kz1;
import X.C540410L1g;
import X.C541620L5x;
import X.C541850L6u;
import X.C816770VuC;
import X.InterfaceC1721870une;
import X.InterfaceC540200L0l;
import X.InterfaceC540420L1h;
import X.InterfaceC763980TrF;
import X.RunnableC540250L0q;
import Y.ACListenerS25S0200000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bd.im.model.IReaderViewProxy;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aha.util.Json;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.minigame.merge.miniapphost.entity.MediaEntity;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.autoretry.AutoRetryController;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.emoji.aiemoji.AIEmojiViewModel;
import com.ss.android.ugc.aweme.emoji.aiemoji.generate.AIEmojiComposeActivity;
import com.ss.android.ugc.aweme.emoji.xemoji.model.AiEmoji;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechRepository;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileCannotOpenFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FileDownloadFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewActivity;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.FilePreviewFragment;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileDownloader;
import com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchCellModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchModel;
import com.ss.android.ugc.aweme.im.sdk.workbench.WorkBenchViewHolder;
import com.ss.android.ugc.aweme.im.service.model.AIEmojiRouteParam;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.interaction.clonex.compose.CloneXAvatarComposeActivity;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lvtheater.banner.AbsLVTLiveBannerViewHolder;
import com.ss.android.ugc.aweme.panel.BaseCollectAndRecordFeedPanel;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.poi.api.PoiUploadImageApi;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiUploadImageResponse;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiImgUploadPreviewList;
import com.ss.android.ugc.aweme.poi.ui.upload.PoiUploadImagePreviewActivity;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.lynx.BaseLynxTabFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ICreativeUIKitService;
import com.ss.android.ugc.aweme.services.external.IInfoService;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.reedit.ChapterReeditDownloadScene;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentInfoSettingActivity;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishFailBannerView;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverPreviewActivity;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper;
import com.ss.android.ugc.aweme.utils.ZoomAnimationUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.ALambdaS156S1200000_28;
import kotlin.jvm.internal.ALambdaS40S0100100_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS52S0210000_28;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ACListenerS25S0200000_12 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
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
        }
    }

    public static final void onClick$25(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        InterfaceC540420L1h interfaceC540420L1h = (InterfaceC540420L1h) aCListenerS25S0200000_12.l0;
        ((C540410L1g) interfaceC540420L1h).LIZ.X3((UrlModel) aCListenerS25S0200000_12.l1);
    }

    public static final void onClick$0(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$0(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$1(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$1(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$10(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$10(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$10(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$11(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$11(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$11(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$12(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$12(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$12(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$13(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$13(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$13(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$14(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$14(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$14(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$15(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$15(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$15(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$16(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$16(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$16(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$17(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$17(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$17(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$18(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$18(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$18(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$19(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$19(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$19(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$2(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$2(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$20(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$20(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$20(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$21(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$21(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$21(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$22(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$22(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$22(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$23(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$23(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$23(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$24(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$24(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$24(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$26(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$25(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$25(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$27(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$26(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$26(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$28(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$27(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$27(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$29(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$28(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$28(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$3(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$3(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$3(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$30(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$29(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$29(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$31(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$30(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$30(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$32(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$31(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$31(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$33(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$32(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$32(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$34(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$33(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$33(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$35(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$34(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$34(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$36(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$35(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$35(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$37(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$36(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$36(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$38(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$37(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$37(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$4(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$4(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$4(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$5(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$5(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$5(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$6(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$6(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$6(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$7(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$7(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$7(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$8(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$8(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$8(aCListenerS25S0200000_12, view);
        }
    }

    public static final void onClick$9(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$9(aCListenerS25S0200000_12, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS25S0200000_12.class.getName());
            LIZ$9(aCListenerS25S0200000_12, view);
        }
    }

    public static void LIZ$0(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        Object tag = ((View) aCListenerS25S0200000_12.l0).getTag();
        Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.album.ui.fragment.folder.AlbumModel");
        C099G c099g = (C099G) tag;
        InterfaceC540200L0l interfaceC540200L0l = ((C541620L5x) aCListenerS25S0200000_12.l1).c;
        if (interfaceC540200L0l != null) {
            Lazy lazy = AlbumExtensionKt.LIZ;
            interfaceC540200L0l.LIZ(c099g, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ui.fra.fol29.v2.MvImageAlbumAdapterV2$onCreateViewHolder$1", "com_ss_android_ugc_aweme_album_ui_fragment_folder_v2_MvImageAlbumAdapterV2$onCreateViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$26(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            ChapterReeditDownloadScene chapterReeditDownloadScene = (ChapterReeditDownloadScene) aCListenerS25S0200000_12.l1;
            ((InterfaceC763980TrF) chapterReeditDownloadScene.c.getValue(chapterReeditDownloadScene, ChapterReeditDownloadScene.j[0])).onCancel();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.reedit.ChapterReeditDownloadScene$initView$lambda$2$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_reedit_ChapterReeditDownloadScene$initView$lambda$2$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$27(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            ChapterReeditDownloadScene chapterReeditDownloadScene = (ChapterReeditDownloadScene) aCListenerS25S0200000_12.l1;
            ((InterfaceC763980TrF) chapterReeditDownloadScene.c.getValue(chapterReeditDownloadScene, ChapterReeditDownloadScene.j[0])).onCancel();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.cha3.reedit.ChapterReeditDownloadScene$initView$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_edit_chapter_reedit_ChapterReeditDownloadScene$initView$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$29(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        ((PublishFailBannerView) aCListenerS25S0200000_12.l0).LIZ();
        AutoRetryController.LJIIIIZZ(((AwemeDraft) aCListenerS25S0200000_12.l1).LJJIII());
        ((PublishFailBannerView) aCListenerS25S0200000_12.l0).LIZIZ((AwemeDraft) aCListenerS25S0200000_12.l1);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.PublishFailBannerView$bindDraft$4", "com_ss_android_ugc_aweme_shortvideo_ui_PublishFailBannerView$bindDraft$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$34(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        FragmentActivity fragmentActivity;
        SingleSessionInfo singleSessionInfo = ((C541850L6u) aCListenerS25S0200000_12.l0).a;
        String simpleName = null;
        if (singleSessionInfo != null) {
            Activity activity = ViewUtils.getActivity(view);
            if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null) {
                PlatformAbility.LIZIZ.getAvTools().LJJJJJ(fragmentActivity, singleSessionInfo, (C413690G3w) aCListenerS25S0200000_12.l1);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.happybirthday.car.bir.BirthdayWishMovieHolder$bind$1", "com_ss_android_ugc_aweme_im_business_chat_feature_happybirthday_card_birthdaywishes_BirthdayWishMovieHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(final ACListenerS25S0200000_12 aCListenerS25S0200000_12, final View view) {
        String simpleName;
        aCListenerS25S0200000_12.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            AsyncService asyncServiceFrom = AsyncService.from(IExternalService.class);
            asyncServiceFrom.withDialog(((C1347120l3D) aCListenerS25S0200000_12.l1).i2());
            final View view2 = (View) aCListenerS25S0200000_12.l0;
            asyncServiceFrom.execute(new Function1() { // from class: X.0l3E
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) throws JSONException {
                    final ACListenerS25S0200000_12 aCListenerS25S0200000_122 = this.a;
                    View view3 = view2;
                    final View view4 = view;
                    aCListenerS25S0200000_122.getClass();
                    if (AvOutsideServiceImpl.LIZ().abTestService().needLoginBeforeRecord()) {
                        String string = view3.getContext().getString(R.string.__res_0x7f1181fe);
                        Context context = ((C1347120l3D) aCListenerS25S0200000_122.l1).getContext();
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("login_title", string);
                        AccountProxyService.showLogin(context, "challenge", "click_challenge_shoot", c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0l3I
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultCancelled(Bundle bundle) {
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() throws JSONException {
                                ((C1347120l3D) aCListenerS25S0200000_122.l1).u2(view4);
                            }
                        });
                        return obj;
                    }
                    ((C1347120l3D) aCListenerS25S0200000_122.l1).u2(view4);
                    return obj;
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.SearchChallengeViewHolder$2", "com_ss_android_ugc_aweme_discover_adapter_SearchChallengeViewHolder$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$10(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            MutableStateFlow<FileDownloader.Downloader> mutableStateFlowUV = ((FileDownloadFragment) aCListenerS25S0200000_12.l1).uV();
            FileDownloader fileDownloader = FileDownloader.LIZ;
            Message message = (Message) ((FileDownloadFragment) aCListenerS25S0200000_12.l1).d.getValue();
            fileDownloader.getClass();
            mutableStateFlowUV.setValue(FileDownloader.LJ(message, true));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.filepreviewpage.FileDownloadFragment$setFailedStatus$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FileDownloadFragment$setFailedStatus$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$11(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        FilePreviewActivity filePreviewActivity;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            FragmentActivity activity = ((FileDownloadFragment) aCListenerS25S0200000_12.l1).getActivity();
            if ((activity instanceof FilePreviewActivity) && (filePreviewActivity = (FilePreviewActivity) activity) != null) {
                filePreviewActivity.Z3("click_download", false);
            }
            ((FileDownloadFragment) aCListenerS25S0200000_12.l1).uV().getValue().LIZJ();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.filepreviewpage.FileDownloadFragment$setInitStatus$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FileDownloadFragment$setInitStatus$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$12(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            FileDownloader.Downloader value = ((FileDownloadFragment) aCListenerS25S0200000_12.l1).uV().getValue();
            value.getClass();
            PlatformAbility.LIZIZ.getDownload().resume(value.LJII);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.filepreviewpage.FileDownloadFragment$setPausedStatus$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FileDownloadFragment$setPausedStatus$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$14(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        Editable text;
        FilePreviewFragment filePreviewFragment;
        IReaderViewProxy iReaderViewProxy;
        EditText editText;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            C536210Ktk c536210Ktk = ((FilePreviewFragment) aCListenerS25S0200000_12.l1).e;
            if (c536210Ktk != null && (editText = c536210Ktk.LJI) != null) {
                text = editText.getText();
            } else {
                text = null;
            }
            String strValueOf = String.valueOf(text);
            if (strValueOf.length() > 0 && (iReaderViewProxy = (filePreviewFragment = (FilePreviewFragment) aCListenerS25S0200000_12.l1).f) != null) {
                iReaderViewProxy.openBook((String) filePreviewFragment.d.getValue(), strValueOf, ((FileContent) ((FilePreviewFragment) aCListenerS25S0200000_12.l1).c.getValue()).getFormat());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.filepreviewpage.FilePreviewFragment$setupListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FilePreviewFragment$setupListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$15(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        aCListenerS25S0200000_12.getClass();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("share_panel_create_group_entry", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("event_type", "click"), TuplesKt.to("show_type", "multiple_head_click")), "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget", "com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget$inflateSendLayout$3$1", "com_ss_android_ugc_aweme_im_sdk_share_panel_SharePanelWidget$inflateSendLayout$3$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
        SharePanelWidget sharePanelWidget = (SharePanelWidget) aCListenerS25S0200000_12.l0;
        View view2 = (View) aCListenerS25S0200000_12.l1;
        Intrinsics.checkNotNull(view2);
        sharePanelWidget.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k_d_res_0x7f0a4cba).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.k_j_res_0x7f0a4cc0).setVisibility(8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ewa);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        IMProxy.get().getShareService().LJLLI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, true, Boolean.FALSE, null);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.pa.SharePanelWidget$inflateSendLayout$3$1", "com_ss_android_ugc_aweme_im_sdk_share_panel_SharePanelWidget$inflateSendLayout$3$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$16(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        Integer cardType;
        aCListenerS25S0200000_12.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            SessionPageEventUtils.LJIILJJIL("task_workbench_click", new ALambdaS843S0100000_12((WorkBenchViewHolder) aCListenerS25S0200000_12.l0, 169), ((WorkBenchViewHolder) aCListenerS25S0200000_12.l0).g);
            WorkBenchCellModel workBenchCellModel = ((WorkBenchViewHolder) aCListenerS25S0200000_12.l0).g;
            if (workBenchCellModel != null) {
                workBenchCellModel.setUnRead(Boolean.FALSE);
            }
            WorkBenchModel workBenchModel = ((WorkBenchViewHolder) aCListenerS25S0200000_12.l0).f;
            if (workBenchModel != null) {
                Context context = ((View) aCListenerS25S0200000_12.l1).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                WorkBenchCellModel workBenchCellModel2 = ((WorkBenchViewHolder) aCListenerS25S0200000_12.l0).g;
                if (workBenchCellModel2 != null) {
                    cardType = workBenchCellModel2.getCardType();
                } else {
                    cardType = null;
                }
                C1860070yOY.LIZ(workBenchModel, context, cardType);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.wor2.WorkBenchViewHolder$special$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_sdk_workbench_WorkBenchViewHolder$special$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$17(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        aCListenerS25S0200000_12.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clicked csb box history. sessionId=");
            sb.append(((SessionInteract) aCListenerS25S0200000_12.l0).LJIIJ().getId());
            sb.append(", name=");
            sb.append(((SessionInteract) aCListenerS25S0200000_12.l0).LJIIJ().getTitle());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ((C1857250yK0) aCListenerS25S0200000_12.l1).k2();
            Function5<View, View, Integer, Integer, Map<String, String>, Unit> function5LIZ = ((SessionInteract) aCListenerS25S0200000_12.l0).LJIIJ().LIZ();
            if (function5LIZ != null) {
                View itemView = ((C1857250yK0) aCListenerS25S0200000_12.l1).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                View itemView2 = ((C1857250yK0) aCListenerS25S0200000_12.l1).itemView;
                Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                function5LIZ.invoke(itemView, itemView2, Integer.valueOf(((C1857250yK0) aCListenerS25S0200000_12.l1).getAdapterPosition()), 1, MapsKt__MapsKt.emptyMap());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("click=");
            sb2.append((SessionInteract) aCListenerS25S0200000_12.l0);
            sb2.append(".uiState.click");
            IMLog.i(StringBuilderCache.release(sb2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS25S0200000_12.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.CSBBoxHistoryViewHolder$bindInteract$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_history_ui_CSBBoxHistoryViewHolder$bindInteract$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$18(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        aCListenerS25S0200000_12.getClass();
        String simpleName = null;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            IMModuleTag iMModuleTag = IMModuleTag.CSBBox;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clicked csb box history. sessionId=");
            sb.append(((AbstractC1859050yMu) aCListenerS25S0200000_12.l0).LJIIZILJ());
            sb.append(", name=");
            sb.append(((AbstractC1859050yMu) aCListenerS25S0200000_12.l0).LJIIIZ());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            ((C1857250yK0) aCListenerS25S0200000_12.l1).k2();
            C0K8O c0k8o = ((AbstractC1859050yMu) aCListenerS25S0200000_12.l0).p;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("action=");
            sb2.append(c0k8o);
            IMLog.i(StringBuilderCache.release(sb2));
            if (c0k8o != null) {
                c0k8o.LIZ(view.getContext(), (AbstractC1859050yMu) aCListenerS25S0200000_12.l0, 1, ((C1857250yK0) aCListenerS25S0200000_12.l1).getAdapterPosition(), null);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(aCListenerS25S0200000_12.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.hi.ui.CSBBoxHistoryViewHolder$bindSession$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_search_history_ui_CSBBoxHistoryViewHolder$bindSession$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$19(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String stringExtra;
        String str;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            Intent intent = ((CloneXAvatarComposeActivity) aCListenerS25S0200000_12.l1).getIntent();
            if (intent != null) {
                stringExtra = intent.getStringExtra("close_page_after_done");
            } else {
                stringExtra = null;
            }
            boolean zAreEqual = Intrinsics.areEqual(stringExtra, ProfileManager.VERSION);
            C1AUM c1aum = C1AUM.LIZIZ;
            CloneXAvatarComposeActivity cloneXAvatarComposeActivity = (CloneXAvatarComposeActivity) aCListenerS25S0200000_12.l1;
            User userLIZJ = C10W6.LIZJ();
            Intrinsics.checkNotNullExpressionValue(userLIZJ, "getCurUser(...)");
            String str2 = ((CloneXAvatarComposeActivity) aCListenerS25S0200000_12.l1).n;
            if (str2 != null && str2.length() != 0) {
                str = ((CloneXAvatarComposeActivity) aCListenerS25S0200000_12.l1).n;
                if (str == null) {
                    str = "";
                }
            } else {
                str = "message";
            }
            c1aum.LIZ(cloneXAvatarComposeActivity, str, "friends_avatar_aggregate_guide", null, userLIZJ, zAreEqual);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int1.clo4.com28.CloneXAvatarComposeActivity$initView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_interaction_clonex_compose_CloneXAvatarComposeActivity$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            AIEmojiComposeActivity aIEmojiComposeActivity = (AIEmojiComposeActivity) aCListenerS25S0200000_12.l1;
            aIEmojiComposeActivity.getClass();
            ArrayList arrayList = new ArrayList();
            List<AiEmoji> listBl1 = aIEmojiComposeActivity.X3().bl1();
            if (!listBl1.isEmpty()) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listBl1) {
                    if (((AiEmoji) obj).LJ) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    AiEmoji aiEmoji = (AiEmoji) it.next();
                    String str = AiEmoji.LJIIL;
                    arrayList3.add(aiEmoji.LIZIZ(null));
                }
                Iterator it2 = arrayList3.iterator();
                while (it2.hasNext()) {
                    arrayList.add(it2.next());
                }
                if (!arrayList.isEmpty()) {
                    AIEmojiViewModel aIEmojiViewModelX3 = aIEmojiComposeActivity.X3();
                    AIEmojiRouteParam aIEmojiRouteParam = aIEmojiComposeActivity.f9690m;
                    PublishNoLandingStack publishNoLandingStack = aIEmojiComposeActivity.n;
                    ALambdaS896S0100000_12 aLambdaS896S0100000_12 = new ALambdaS896S0100000_12(aIEmojiComposeActivity, 266);
                    aIEmojiViewModelX3.getClass();
                    AIEmojiViewModel.ll1(aIEmojiComposeActivity, aIEmojiRouteParam, arrayList, publishNoLandingStack, aLambdaS896S0100000_12);
                } else {
                    aIEmojiComposeActivity.showToast(aIEmojiComposeActivity.getString(R.string.__res_0x7f11046c));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.aie.gen24.AIEmojiComposeActivity$initView$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_emoji_aiemoji_generate_AIEmojiComposeActivity$initView$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$20(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            ((AbsLVTLiveBannerViewHolder) aCListenerS25S0200000_12.l1).j.Zt0();
            AbsLVTLiveBannerViewHolder absLVTLiveBannerViewHolder = (AbsLVTLiveBannerViewHolder) aCListenerS25S0200000_12.l1;
            absLVTLiveBannerViewHolder.k2(((Boolean) absLVTLiveBannerViewHolder.j.isMuted().getValue()).booleanValue());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.ban.AbsLVTLiveBannerViewHolder$onBind$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_lvtheater_banner_AbsLVTLiveBannerViewHolder$onBind$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$21(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String id;
        AnchorInfo anchorInfo;
        String extra;
        C1080240e6l c1080240e6l = (C1080240e6l) aCListenerS25S0200000_12.l0;
        AnchorInfo anchorInfo2 = ((Aweme) aCListenerS25S0200000_12.l1).getAnchorInfo();
        String simpleName = null;
        if (anchorInfo2 != null) {
            id = anchorInfo2.getId();
        } else {
            id = null;
        }
        c1080240e6l.getClass();
        if (!TextUtils.isEmpty(id) && c1080240e6l.LIZ != null) {
            Aweme aweme = c1080240e6l.LIZIZ;
            if (aweme != null) {
                c1080240e6l.LIZ(aweme, "anchor_entrance_click");
            }
            Ref.IntRef intRef = new Ref.IntRef();
            Aweme aweme2 = c1080240e6l.LIZIZ;
            if (aweme2 != null && (anchorInfo = aweme2.getAnchorInfo()) != null && (extra = anchorInfo.getExtra()) != null) {
                try {
                    intRef.element = new JSONObject(extra).optInt("mv_type");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mov1.ut.mov10", "ocl", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            ALambdaS156S1200000_28 aLambdaS156S1200000_28 = new ALambdaS156S1200000_28(c1080240e6l, id, intRef, 7);
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            Context context = c1080240e6l.LJ;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContext");
                context = null;
            }
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(c1080240e6l, (C1080240e6l) aLambdaS156S1200000_28, (Function0<Unit>) 186));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mov1.ut.MovieTagHelper$tryShowMvTag$1$1", "com_ss_android_ugc_aweme_movie_utils_MovieTagHelper$tryShowMvTag$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$22(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        int i;
        IInfoService iInfoServiceInfoService;
        ICreativeUIKitService iCreativeUIKitServiceUiKitService;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            if (!NetworkUtils.isNetworkAvailable(((BaseCollectAndRecordFeedPanel) aCListenerS25S0200000_12.l1).getContext())) {
                if (((BaseCollectAndRecordFeedPanel) aCListenerS25S0200000_12.l1).m4 == 0) {
                    i = R.string.__res_0x7f118d50;
                } else {
                    i = R.string.__res_0x7f118d5d;
                }
                ServiceManager serviceManager = ServiceManager.get();
                Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(serviceManager, Reflection.getOrCreateKotlinClass(IExternalService.class));
                if (iExternalService != null && (iInfoServiceInfoService = iExternalService.infoService()) != null && (iCreativeUIKitServiceUiKitService = iInfoServiceInfoService.uiKitService()) != null) {
                    Context context = ((BaseCollectAndRecordFeedPanel) aCListenerS25S0200000_12.l1).getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    String string = ((BaseCollectAndRecordFeedPanel) aCListenerS25S0200000_12.l1).getContext().getString(i);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    iCreativeUIKitServiceUiKitService.showToast(context, string);
                }
            } else if (!AccountProxyService.userService().isLogin()) {
                Activity activity = ((BaseCollectAndRecordFeedPanel) aCListenerS25S0200000_12.l1).getActivity();
                final BaseCollectAndRecordFeedPanel baseCollectAndRecordFeedPanel = (BaseCollectAndRecordFeedPanel) aCListenerS25S0200000_12.l1;
                AccountProxyService.showLogin(activity, "single_song", "click_favorite_music", null, new AccountProxyService.OnLoginCallback() { // from class: X.0LLF
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        BaseCollectAndRecordFeedPanel baseCollectAndRecordFeedPanel2 = baseCollectAndRecordFeedPanel;
                        if (baseCollectAndRecordFeedPanel2.m4 == 0) {
                            baseCollectAndRecordFeedPanel2.A();
                        } else {
                            baseCollectAndRecordFeedPanel2.K();
                        }
                    }
                });
            } else {
                BaseCollectAndRecordFeedPanel baseCollectAndRecordFeedPanel2 = (BaseCollectAndRecordFeedPanel) aCListenerS25S0200000_12.l1;
                if (baseCollectAndRecordFeedPanel2.m4 == 0) {
                    baseCollectAndRecordFeedPanel2.A();
                } else {
                    baseCollectAndRecordFeedPanel2.K();
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.BaseCollectAndRecordFeedPanel$onCreateBottom$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_panel_BaseCollectAndRecordFeedPanel$onCreateBottom$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$23(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String string;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            PropDetailFeedPanel propDetailFeedPanel = (PropDetailFeedPanel) aCListenerS25S0200000_12.l1;
            Bundle bundle = propDetailFeedPanel.T2;
            if (bundle != null) {
                string = bundle.getString("prop_as_template_style");
            } else {
                string = null;
            }
            boolean zAreEqual = Intrinsics.areEqual("2", string);
            Aweme currentAweme = propDetailFeedPanel.getCurrentAweme();
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            Context context = propDetailFeedPanel.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            asyncServiceAsyncSpi.withDialog(context);
            asyncServiceAsyncSpi.execute(new ALambdaS52S0210000_28(propDetailFeedPanel, currentAweme, zAreEqual, 2));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pa.pro10.PropDetailFeedPanel$onCreateBottom$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_panel_prop_PropDetailFeedPanel$onCreateBottom$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$25(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            BaseLynxTabFragment baseLynxTabFragment = (BaseLynxTabFragment) aCListenerS25S0200000_12.l1;
            AhaUtil.Companion.getClass();
            baseLynxTabFragment.PV("profile_lynx_tab_btn_click", Json.INSTANCE.map2Json(MapsKt__MapsKt.mapOf(TuplesKt.to("reactId", ((BaseLynxTabFragment) aCListenerS25S0200000_12.l1).getSessionId()), TuplesKt.to("extra_info", ((BaseLynxTabFragment) aCListenerS25S0200000_12.l1).H))));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ly.BaseLynxTabFragment$initLynxTabButtonListener$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_profile_tab_lynx_BaseLynxTabFragment$initLynxTabButtonListener$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$28(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        String[] strArr;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0) && ((PaymentInfoSettingActivity) aCListenerS25S0200000_12.l1).w4()) {
            PaymentInfoSettingActivity paymentInfoSettingActivity = (PaymentInfoSettingActivity) aCListenerS25S0200000_12.l1;
            paymentInfoSettingActivity.getClass();
            if (!CreativePermissionManager.LJFF(52, paymentInfoSettingActivity) && !CreativePermissionManager.LJIIJJI(52, paymentInfoSettingActivity) && !CreativePermissionManager.LJIILL(52, paymentInfoSettingActivity)) {
                if (TargetSdkAdaptKt.needAdaptToTarget33()) {
                    if (Build.VERSION.SDK_INT >= 34) {
                        strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
                    } else {
                        strArr = new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO"};
                    }
                } else {
                    strArr = new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"};
                }
                CreativePermissionManager.LJJII(paymentInfoSettingActivity, strArr, 2, new ALambdaS896S0100000_12(paymentInfoSettingActivity, 819), AFLambdaS356S0000000_4.get$arr$(571), new ALambdaS886S0100000_2(paymentInfoSettingActivity, 363));
            } else {
                paymentInfoSettingActivity.t4();
            }
            ((PaymentInfoSettingActivity) aCListenerS25S0200000_12.l1).r4("cover");
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pay.PaymentInfoSettingActivity$bindVideoCover$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_shortvideo_payment_PaymentInfoSettingActivity$bindVideoCover$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$3(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            AIEmojiComposeActivity aIEmojiComposeActivity = (AIEmojiComposeActivity) aCListenerS25S0200000_12.l1;
            aIEmojiComposeActivity.getClass();
            TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity, new RunnableC540250L0q(aIEmojiComposeActivity));
            AIEmojiViewModel aIEmojiViewModelX3 = aIEmojiComposeActivity.X3();
            aIEmojiViewModelX3.getClass();
            IMLog.i("cancelAddEmoji");
            aIEmojiViewModelX3.f9689t = true;
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.aie.gen24.AIEmojiComposeActivity$initView$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_emoji_aiemoji_generate_AIEmojiComposeActivity$initView$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$30(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        FragmentActivity fragmentActivity;
        TeenUserSelf value;
        aCListenerS25S0200000_12.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (fragmentActivity = (FragmentActivity) aCListenerS25S0200000_12.l0) != null) {
            if (!com.ss.android.common.util.NetworkUtils.isNetworkAvailable(fragmentActivity)) {
                DmtToast.makeNeutralToast(fragmentActivity, UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
            } else {
                TeenProfileMineViewModel teenProfileMineViewModel = ((TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l1).c;
                if (teenProfileMineViewModel != null && (value = teenProfileMineViewModel.e.getValue()) != null) {
                    FragmentActivity fragmentActivity2 = (FragmentActivity) aCListenerS25S0200000_12.l0;
                    C0VSS c0vss = new C0VSS();
                    c0vss.LIZ.putStringArray("uri", C1307790k1m.LIZLLL(value));
                    c0vss.LIZ.putParcelable("extra_zoom_info", ZoomAnimationUtils.LIZ(view));
                    c0vss.LIZ.putSerializable("share_info", C1314160kC3.LIZLLL(value));
                    Bundle bundle = c0vss.LIZ;
                    Intrinsics.checkNotNullExpressionValue(bundle, "builder(...)");
                    C0L07.LIZ(fragmentActivity2, bundle);
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_head");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("click_profile_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper", "com.ss.android.ugc.aweme.teen.profile.mine.viewhelper.TeenProfileMineHeadViewHelper$initAvatar$1$1", "com_ss_android_ugc_aweme_teen_profile_mine_viewhelper_TeenProfileMineHeadViewHelper$initAvatar$1$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.min73.vie58.TeenProfileMineHeadViewHelper$initAvatar$1$1", "com_ss_android_ugc_aweme_teen_profile_mine_viewhelper_TeenProfileMineHeadViewHelper$initAvatar$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$31(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        TeenProfileMineViewModel teenProfileMineViewModel;
        MutableLiveData<TeenUserSelf> mutableLiveData;
        TeenUserSelf value;
        UrlModel urlModelLIZIZ;
        aCListenerS25S0200000_12.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view) && (teenProfileMineViewModel = ((TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l0).c) != null && (mutableLiveData = teenProfileMineViewModel.e) != null && (value = mutableLiveData.getValue()) != null && ((urlModelLIZIZ = C1307790k1m.LIZIZ(value)) != null || (urlModelLIZIZ = C1346420l25.LIZ()) != null)) {
            Context context = ((View) aCListenerS25S0200000_12.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intent intent = new Intent(context, (Class<?>) TeenProfileCoverPreviewActivity.class);
            intent.putExtra("header_cover_url", (Serializable) urlModelLIZIZ);
            intent.putExtra("is_self", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.min73.vie58.TeenProfileMineHeadViewHelper$initHeadTopBg$1$1", "com_ss_android_ugc_aweme_teen_profile_mine_viewhelper_TeenProfileMineHeadViewHelper$initHeadTopBg$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$32(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String uid;
        TeenUserSelf value;
        MutableLiveData<TeenUserSelf> mutableLiveData;
        MutableLiveData<TeenUserSelf> mutableLiveData2;
        TeenUserSelf value2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((LinearLayout) aCListenerS25S0200000_12.l0) && !TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            Keva repo = Keva.getRepo("has_hint_tag_clicked");
            TeenProfileMineViewModel teenProfileMineViewModel = ((TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l1).c;
            if (teenProfileMineViewModel != null && (mutableLiveData2 = teenProfileMineViewModel.e) != null && (value2 = mutableLiveData2.getValue()) != null) {
                uid = value2.getUid();
            } else {
                uid = null;
            }
            repo.storeBoolean(uid, true);
            TeenProfileMineHeadViewHelper teenProfileMineHeadViewHelper = (TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l1;
            TeenProfileMineViewModel teenProfileMineViewModel2 = teenProfileMineHeadViewHelper.c;
            if (teenProfileMineViewModel2 != null && (mutableLiveData = teenProfileMineViewModel2.e) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            teenProfileMineHeadViewHelper.LJ(value);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(((TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l1).b, "//teen_mode_only/new_profile_edit_teen");
            smartRouteBuildRoute.withParam("need_show_age_dialog", true);
            smartRouteBuildRoute.open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.min73.vie58.TeenProfileMineHeadViewHelper$initTagLayoutManager$1", "com_ss_android_ugc_aweme_teen_profile_mine_viewhelper_TeenProfileMineHeadViewHelper$initTagLayoutManager$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$33(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String uid;
        TeenUserSelf value;
        MutableLiveData<TeenUserSelf> mutableLiveData;
        MutableLiveData<TeenUserSelf> mutableLiveData2;
        TeenUserSelf value2;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((LinearLayout) aCListenerS25S0200000_12.l0) && !TeenModeServiceProxy.INSTANCE.isTerminalTeen()) {
            Keva repo = Keva.getRepo("has_hint_tag_clicked");
            TeenProfileMineViewModel teenProfileMineViewModel = ((TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l1).c;
            if (teenProfileMineViewModel != null && (mutableLiveData2 = teenProfileMineViewModel.e) != null && (value2 = mutableLiveData2.getValue()) != null) {
                uid = value2.getUid();
            } else {
                uid = null;
            }
            repo.storeBoolean(uid, true);
            TeenProfileMineHeadViewHelper teenProfileMineHeadViewHelper = (TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l1;
            TeenProfileMineViewModel teenProfileMineViewModel2 = teenProfileMineHeadViewHelper.c;
            if (teenProfileMineViewModel2 != null && (mutableLiveData = teenProfileMineViewModel2.e) != null) {
                value = mutableLiveData.getValue();
            } else {
                value = null;
            }
            teenProfileMineHeadViewHelper.LJ(value);
            SmartRouter.buildRoute(((TeenProfileMineHeadViewHelper) aCListenerS25S0200000_12.l1).b, "//teen_mode_only/new_profile_edit_teen").open();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.min73.vie58.TeenProfileMineHeadViewHelper$initTagLayoutManager$2", "com_ss_android_ugc_aweme_teen_profile_mine_viewhelper_TeenProfileMineHeadViewHelper$initTagLayoutManager$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$35(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        aCListenerS25S0200000_12.getClass();
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            Intrinsics.checkNotNull(view);
            C1732800v5H c1732800v5H = (C1732800v5H) aCListenerS25S0200000_12.l0;
            Context context = ((View) aCListenerS25S0200000_12.l1).getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (c1732800v5H.d != null) {
                InterfaceC1721870une camera = PlatformAbility.LIZIZ.getCamera();
                SessionInfo sessionInfo = c1732800v5H.d;
                Intrinsics.checkNotNull(sessionInfo);
                camera.LJIIL(context, sessionInfo, c1732800v5H.e, c1732800v5H.f);
            } else {
                IMLog.i("ShareAwemeShootHolder", "param = null");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.sha167.v.ShareAwemeBottomShootViewStub$init$$inlined$setNoDoubleClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_sharevideo_view_ShareAwemeBottomShootViewStub$init$$inlined$setNoDoubleClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$36(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        aCListenerS25S0200000_12.getClass();
        try {
            C1782030wMg c1782030wMg = (C1782030wMg) aCListenerS25S0200000_12.l1;
            FragmentActivity activity = c1782030wMg.getActivity();
            String str = ((MediaEntity) aCListenerS25S0200000_12.l0).a;
            Intent intent = new Intent();
            intent.addFlags(268435456);
            intent.setAction("android.intent.action.VIEW");
            intent.setDataAndType(C1781630wM2.LIZ(activity, intent, new File(str)), "video/*");
            c1782030wMg.startActivity(intent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.cho3.v.PreviewFragment$1", "com_minigame_merge_miniapp_chooser_view_PreviewFragment$1__onClick$___twin___", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.mi.me.m.cho3.v.PreviewFragment$1", "com_minigame_merge_miniapp_chooser_view_PreviewFragment$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$37(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        aCListenerS25S0200000_12.getClass();
        String simpleName = null;
        if (!AccountProxyService.userService().isLogin()) {
            Context context = view.getContext();
            if (context != null) {
                final C2193481AmF c2193481AmF = (C2193481AmF) aCListenerS25S0200000_12.l0;
                final C2193331Am0 c2193331Am0 = (C2193331Am0) aCListenerS25S0200000_12.l1;
                AccountProxyService.showLogin(context, "mini_luna", "favourite_song", null, new AccountProxyService.OnLoginCallback() { // from class: X.0L3l
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        c2193481AmF.LIZ(c2193331Am0);
                    }
                });
            }
        } else {
            ((C2193481AmF) aCListenerS25S0200000_12.l0).LIZ((C2193331Am0) aCListenerS25S0200000_12.l1);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min7.vie3.inf129.fav3.CollectLottieViewController$updateCollectView$1", "com_ss_android_ugc_aweme_minilunaplayer_views_infos_favorite_CollectLottieViewController$updateCollectView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$4(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            final AIEmojiComposeActivity aIEmojiComposeActivity = (AIEmojiComposeActivity) aCListenerS25S0200000_12.l1;
            List<AiEmoji> listBl1 = aIEmojiComposeActivity.X3().bl1();
            if (!listBl1.isEmpty()) {
                if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                    IMLog.i("ch.kb !isNetworkAvailable");
                    aIEmojiComposeActivity.showToast(aIEmojiComposeActivity.getString(R.string.__res_0x7f110466));
                } else {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listBl1) {
                        if (((AiEmoji) obj).LJ) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        TimonTransmit.android_app_Activity_runOnUiThread(aIEmojiComposeActivity, new Runnable() { // from class: X.0L0p
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                View view2 = aIEmojiComposeActivity.i;
                                if (view2 != null) {
                                    UtilityKotlinExtentionsKt.setVisibilityVisible(view2);
                                }
                                AIEmojiComposeActivity aIEmojiComposeActivity2 = aIEmojiComposeActivity;
                                DmtStatusView dmtStatusView = aIEmojiComposeActivity2.h;
                                if (dmtStatusView != null) {
                                    dmtStatusView.reset();
                                    dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(aIEmojiComposeActivity2));
                                    dmtStatusView.showLoading();
                                }
                            }
                        });
                        aIEmojiComposeActivity.X3().Yk1(arrayList, new ALambdaS40S0100100_12(aIEmojiComposeActivity, System.currentTimeMillis(), 3));
                    } else {
                        aIEmojiComposeActivity.showToast(aIEmojiComposeActivity.getString(R.string.__res_0x7f11045d));
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.aie.gen24.AIEmojiComposeActivity$initView$$inlined$setDebounceClickListener$3", "com_ss_android_ugc_aweme_emoji_aiemoji_generate_AIEmojiComposeActivity$initView$$inlined$setDebounceClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$5(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String authorUid;
        ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).U().storeLong(((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).T("close_time"), ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).U().getLong(((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).T("close_time"), 0L) + 1);
        String[] stringArray = ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).U().getStringArray(((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).T("dislike_users"), new String[0]);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        ArrayList arrayList = new ArrayList(ArraysKt___ArraysJvmKt.asList(stringArray));
        Aweme aweme = ((VideoItemParams) aCListenerS25S0200000_12.l1).getAweme();
        String simpleName = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        arrayList.add(authorUid);
        ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).U().storeStringArray(((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).T("dislike_users"), (String[]) arrayList.toArray(new String[0]));
        ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l0).V("close");
        FeedLittleBellPresenter feedLittleBellPresenter = (FeedLittleBellPresenter) aCListenerS25S0200000_12.l0;
        feedLittleBellPresenter.getClass();
        C816770VuC.LIZJ(feedLittleBellPresenter, 8);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.FeedLittleBellPresenter$initListener$1", "com_ss_android_ugc_aweme_feed_quick_uimodule_FeedLittleBellPresenter$initListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$6(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        Aweme aweme;
        User author;
        FragmentManager fragmentManager = ((VideoItemParams) aCListenerS25S0200000_12.l0).fragment.getFragmentManager();
        if (fragmentManager != null && (aweme = ((VideoItemParams) aCListenerS25S0200000_12.l0).getAweme()) != null && (author = aweme.getAuthor()) != null) {
            C19471010zp c19471010zp = C19471010zp.LIZIZ;
            String eventType = ((VideoItemParams) aCListenerS25S0200000_12.l0).getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            c19471010zp.LJIIJJI(fragmentManager, author, eventType, "auto_notification", 1);
            ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l1).V("to_open");
            ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l1).U().storeLong(((FeedLittleBellPresenter) aCListenerS25S0200000_12.l1).T("click_times"), ((FeedLittleBellPresenter) aCListenerS25S0200000_12.l1).U().getLong(((FeedLittleBellPresenter) aCListenerS25S0200000_12.l1).T("click_times"), 0L) + 1);
            FeedLittleBellPresenter feedLittleBellPresenter = (FeedLittleBellPresenter) aCListenerS25S0200000_12.l1;
            feedLittleBellPresenter.getClass();
            C816770VuC.LIZJ(feedLittleBellPresenter, 8);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.uim.FeedLittleBellPresenter$initListener$clickToSetting$1", "com_ss_android_ugc_aweme_feed_quick_uimodule_FeedLittleBellPresenter$initListener$clickToSetting$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$7(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            ((C539480Kz1) aCListenerS25S0200000_12.l1).uV(false);
            C539480Kz1 c539480Kz1 = (C539480Kz1) aCListenerS25S0200000_12.l1;
            c539480Kz1.vV(true);
            VisualSpeechRepository.LIZIZ = null;
            Deferred<? extends Object> deferred = VisualSpeechRepository.LIZJ;
            if (deferred != null) {
                Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
            }
            VisualSpeechRepository.LIZ(c539480Kz1.c, new C539470Kz0(c539480Kz1, true));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.vis3.ui.VisualSpeechTextFragment$toggleErrorView$lambda$5$lambda$4$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_visual_speech_ui_VisualSpeechTextFragment$toggleErrorView$lambda$5$lambda$4$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$8(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        FilePreviewActivity filePreviewActivity;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            FragmentActivity activity = ((FileCannotOpenFragment) aCListenerS25S0200000_12.l1).getActivity();
            if ((activity instanceof FilePreviewActivity) && (filePreviewActivity = (FilePreviewActivity) activity) != null) {
                filePreviewActivity.Z3("click_open_others", false);
            }
            FragmentActivity activity2 = ((FileCannotOpenFragment) aCListenerS25S0200000_12.l1).getActivity();
            if (activity2 != null) {
                FileManageUtil fileManageUtil = FileManageUtil.LIZ;
                String str = (String) ((FileCannotOpenFragment) aCListenerS25S0200000_12.l1).d.getValue();
                FileContent fileContent = (FileContent) ((FileCannotOpenFragment) aCListenerS25S0200000_12.l1).c.getValue();
                fileManageUtil.getClass();
                FileManageUtil.LJII(activity2, str, fileContent);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.filepreviewpage.FileCannotOpenFragment$onViewCreated$lambda$3$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FileCannotOpenFragment$onViewCreated$lambda$3$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$9(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        String simpleName;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            FileDownloader.Downloader value = ((FileDownloadFragment) aCListenerS25S0200000_12.l1).uV().getValue();
            value.getClass();
            PlatformAbility.LIZIZ.getDownload().pause(value.LJII);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.filepreviewpage.FileDownloadFragment$setDoingStatus$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FileDownloadFragment$setDoingStatus$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$13(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        Pair pair;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            MutableStateFlow<AbstractC525330KcC> mutableStateFlow = ((FilePreviewActivity) aCListenerS25S0200000_12.l1).d;
            if (mutableStateFlow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
                mutableStateFlow = null;
            }
            FileContent fileContentLIZ = mutableStateFlow.getValue().LIZ();
            if (fileContentLIZ != null) {
                ((FilePreviewActivity) aCListenerS25S0200000_12.l1).Z3("more", false);
                DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                if (((FilePreviewActivity) aCListenerS25S0200000_12.l1).a4()) {
                    duxActionSheetBuilder.addAction(((FilePreviewActivity) aCListenerS25S0200000_12.l1).getString(R.string.__res_0x7f113fd1), null, new ALambdaS588S0200000_12((FilePreviewActivity) aCListenerS25S0200000_12.l1, fileContentLIZ, 8));
                }
                if (((FilePreviewActivity) aCListenerS25S0200000_12.l1).X3()) {
                    duxActionSheetBuilder.addAction(((FilePreviewActivity) aCListenerS25S0200000_12.l1).getString(R.string.__res_0x7f114884), null, new ALambdaS588S0200000_12(fileContentLIZ, (FilePreviewActivity) aCListenerS25S0200000_12.l1, 9));
                }
                MutableStateFlow<AbstractC525330KcC> mutableStateFlow2 = ((FilePreviewActivity) aCListenerS25S0200000_12.l1).d;
                if (mutableStateFlow2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fileStatus");
                    mutableStateFlow2 = null;
                }
                AbstractC525330KcC value = mutableStateFlow2.getValue();
                if (!(value instanceof C525300Kc9) && !(value instanceof C525290Kc8) && !(value instanceof C525310KcA) && !(value instanceof C525320KcB)) {
                    if (value instanceof C525340KcD) {
                        C525340KcD c525340KcD = (C525340KcD) value;
                        pair = new Pair(c525340KcD.LIZIZ, c525340KcD.LIZ);
                    } else if (value instanceof C525350KcE) {
                        C525350KcE c525350KcE = (C525350KcE) value;
                        pair = new Pair(c525350KcE.LIZIZ, c525350KcE.LIZ);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (((FilePreviewActivity) aCListenerS25S0200000_12.l1).a4()) {
                        duxActionSheetBuilder.addAction(((FilePreviewActivity) aCListenerS25S0200000_12.l1).getString(R.string.__res_0x7f113fc8), null, new ALambdaS588S0200000_12((FilePreviewActivity) aCListenerS25S0200000_12.l1, (FilePreviewActivity) pair, (Pair<String, FileContent>) 10));
                        duxActionSheetBuilder.addAction(((FilePreviewActivity) aCListenerS25S0200000_12.l1).getString(R.string.__res_0x7f113fce), null, new ALambdaS588S0200000_12((FilePreviewActivity) aCListenerS25S0200000_12.l1, (FilePreviewActivity) pair, (Pair<String, FileContent>) 11));
                    }
                }
                if (((FilePreviewActivity) aCListenerS25S0200000_12.l1).Y3()) {
                    duxActionSheetBuilder.addAction(((FilePreviewActivity) aCListenerS25S0200000_12.l1).getString(R.string.__res_0x7f11489e), null, new ALambdaS950S0100000_13((FilePreviewActivity) aCListenerS25S0200000_12.l1, 59));
                }
                duxActionSheetBuilder.autoSwitchDayNight(true);
                final DuxActionSheet duxActionSheetBuild = duxActionSheetBuilder.build();
                if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                    duxActionSheetBuild.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.05M9
                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_START) {
                                onStart();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_START)
                        public final void onStart() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            GradientDrawable gradientDrawable;
                            Drawable background;
                            View view2 = duxActionSheetBuild.getView();
                            Drawable drawableMutate = null;
                            if (view2 != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.uv);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground()) != null) {
                                    drawableMutate = background.mutate();
                                }
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                                gradientDrawable.setColor(-14277082);
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(gradientDrawable);
                            }
                        }
                    });
                }
                duxActionSheetBuild.show(((FilePreviewActivity) aCListenerS25S0200000_12.l1).getSupportFragmentManager(), (String) null);
                ((FilePreviewActivity) aCListenerS25S0200000_12.l1).g = new WeakReference<>(duxActionSheetBuild);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.filepreviewpage.FilePreviewActivity$setupClicker$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_im_business_filepreviewpage_FilePreviewActivity$setupClicker$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$24(ACListenerS25S0200000_12 aCListenerS25S0200000_12, View view) {
        final List<String> arrayList;
        Object objCreateFailure;
        String scheme;
        String simpleName = null;
        if (!NoDoubleClickUtils.isDoubleClick((View) aCListenerS25S0200000_12.l0)) {
            final PoiUploadImagePreviewActivity poiUploadImagePreviewActivity = (PoiUploadImagePreviewActivity) aCListenerS25S0200000_12.l1;
            PoiImgUploadPreviewList poiImgUploadPreviewList = (PoiImgUploadPreviewList) poiUploadImagePreviewActivity._$_findCachedViewById(R.id.t3g);
            if (poiImgUploadPreviewList == null || (arrayList = poiImgUploadPreviewList.getFinalPhotos()) == null) {
                arrayList = new ArrayList<>();
            }
            if (CollectionUtils.isEmpty(arrayList)) {
                DmtToast.makeNeutralToast(poiUploadImagePreviewActivity, R.string.__res_0x7f116867, 1).show();
            } else if (!NetworkUtils.isNetworkAvailable(poiUploadImagePreviewActivity)) {
                DmtToast.makeNegativeToast(poiUploadImagePreviewActivity, R.string.network_unavailable).show();
            } else {
                ((DmtStatusView) poiUploadImagePreviewActivity._$_findCachedViewById(R.id.uje)).showLoading();
                poiUploadImagePreviewActivity.f = new AtomicInteger(0);
                poiUploadImagePreviewActivity.g = new AtomicInteger(0);
                poiUploadImagePreviewActivity.e = new SparseArray<>();
                poiUploadImagePreviewActivity.d = new ArrayList();
                int size = arrayList.size();
                for (final int i = 0; i < size; i++) {
                    WeakHandler.IHandler iHandler = new WeakHandler.IHandler() { // from class: X.0LM8
                        /* JADX WARN: Type inference failed for: r0v34, types: [X.15yh, X.1CmQ, java.lang.Object] */
                        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                        public final void handleMsg(android.os.Message message) {
                            String str;
                            String str2;
                            String str3;
                            PoiUploadImagePreviewActivity poiUploadImagePreviewActivity2 = poiUploadImagePreviewActivity;
                            SparseArray<AvatarUri> sparseArray = poiUploadImagePreviewActivity2.e;
                            if (sparseArray != null && poiUploadImagePreviewActivity2.g != null && poiUploadImagePreviewActivity2.f != null) {
                                Object obj = message.obj;
                                if (obj instanceof ApiServerException) {
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                                    DmtToast.makeNegativeToast(poiUploadImagePreviewActivity2, ((ApiServerException) obj).getErrorMsg()).show();
                                    SparseArray<AvatarUri> sparseArray2 = poiUploadImagePreviewActivity.e;
                                    if (sparseArray2 != null) {
                                        sparseArray2.put(i, new AvatarUri());
                                    }
                                    AtomicInteger atomicInteger = poiUploadImagePreviewActivity.g;
                                    if (atomicInteger != null) {
                                        atomicInteger.incrementAndGet();
                                    }
                                } else if (obj instanceof AvatarUri) {
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.AvatarUri");
                                    AvatarUri avatarUri = (AvatarUri) obj;
                                    if (C619602Nb.LIZIZ(avatarUri.getUrlList())) {
                                        SparseArray<AvatarUri> sparseArray3 = poiUploadImagePreviewActivity.e;
                                        Intrinsics.checkNotNull(sparseArray3);
                                        sparseArray3.put(i, avatarUri);
                                        AtomicInteger atomicInteger2 = poiUploadImagePreviewActivity.f;
                                        Intrinsics.checkNotNull(atomicInteger2);
                                        atomicInteger2.incrementAndGet();
                                    } else {
                                        SparseArray<AvatarUri> sparseArray4 = poiUploadImagePreviewActivity.e;
                                        Intrinsics.checkNotNull(sparseArray4);
                                        sparseArray4.put(i, new AvatarUri());
                                        AtomicInteger atomicInteger3 = poiUploadImagePreviewActivity.g;
                                        Intrinsics.checkNotNull(atomicInteger3);
                                        atomicInteger3.incrementAndGet();
                                    }
                                } else {
                                    Intrinsics.checkNotNull(sparseArray);
                                    sparseArray.put(i, new AvatarUri());
                                    AtomicInteger atomicInteger4 = poiUploadImagePreviewActivity.g;
                                    Intrinsics.checkNotNull(atomicInteger4);
                                    atomicInteger4.incrementAndGet();
                                }
                                AtomicInteger atomicInteger5 = poiUploadImagePreviewActivity.g;
                                Intrinsics.checkNotNull(atomicInteger5);
                                int i2 = atomicInteger5.get();
                                AtomicInteger atomicInteger6 = poiUploadImagePreviewActivity.f;
                                Intrinsics.checkNotNull(atomicInteger6);
                                if (i2 + atomicInteger6.get() == arrayList.size()) {
                                    AtomicInteger atomicInteger7 = poiUploadImagePreviewActivity.f;
                                    Intrinsics.checkNotNull(atomicInteger7);
                                    if (atomicInteger7.get() == arrayList.size()) {
                                        PoiUploadImagePreviewActivity poiUploadImagePreviewActivity3 = poiUploadImagePreviewActivity;
                                        if (poiUploadImagePreviewActivity3.e != null) {
                                            poiUploadImagePreviewActivity3.h = new ArrayList<>();
                                            SparseArray<AvatarUri> sparseArray5 = poiUploadImagePreviewActivity3.e;
                                            Intrinsics.checkNotNull(sparseArray5);
                                            int size2 = sparseArray5.size();
                                            int i3 = 0;
                                            while (true) {
                                                str = "";
                                                if (i3 >= size2) {
                                                    break;
                                                }
                                                SparseArray<AvatarUri> sparseArray6 = poiUploadImagePreviewActivity3.e;
                                                Intrinsics.checkNotNull(sparseArray6);
                                                AvatarUri avatarUriValueAt = sparseArray6.valueAt(i3);
                                                if (!TextUtils.isEmpty(avatarUriValueAt.getUri())) {
                                                    ArrayList<String> arrayList2 = poiUploadImagePreviewActivity3.h;
                                                    Intrinsics.checkNotNull(arrayList2);
                                                    String uri = avatarUriValueAt.getUri();
                                                    if (uri != null) {
                                                        str = uri;
                                                    }
                                                    arrayList2.add(str);
                                                }
                                                i3++;
                                            }
                                            ?? r0 = new C2244551CmQ<C411680FyN, InterfaceC20737915yg>() { // from class: X.15yh
                                                @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                                                public final void onSuccess() {
                                                    T t2;
                                                    K k = this.mView;
                                                    if (k != 0 && (t2 = this.mModel) != 0) {
                                                        Object data = t2.getData();
                                                        Intrinsics.checkNotNullExpressionValue(data, "getData(...)");
                                                        ((InterfaceC20737915yg) k).W91((PoiUploadImageResponse) data);
                                                    }
                                                }

                                                @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
                                                public final void onFailed(Exception exc) {
                                                    K k = this.mView;
                                                    if (k != 0 && this.mModel != 0) {
                                                        ((InterfaceC20737915yg) k).LJJJJJ();
                                                    }
                                                }
                                            };
                                            poiUploadImagePreviewActivity3.i = r0;
                                            Intrinsics.checkNotNull(r0);
                                            r0.LJJ(poiUploadImagePreviewActivity3);
                                            C20738015yh c20738015yh = poiUploadImagePreviewActivity3.i;
                                            Intrinsics.checkNotNull(c20738015yh);
                                            c20738015yh.bindModel(new C0G80<PoiUploadImageResponse>() { // from class: X.0FyN
                                                @Override // X.C0G80
                                                public final boolean checkParams(Object... params) {
                                                    Intrinsics.checkNotNullParameter(params, "params");
                                                    if (params.length == 5) {
                                                        return true;
                                                    }
                                                    return false;
                                                }

                                                @Override // X.C0G80
                                                public final boolean sendRequest(Object... params) {
                                                    Intrinsics.checkNotNullParameter(params, "params");
                                                    PoiUploadImageApi.InterfaceC0341PoiUploadImageApi interfaceC0341PoiUploadImageApi = PoiUploadImageApi.LIZ;
                                                    Object obj2 = params[0];
                                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                                    String poiId = (String) obj2;
                                                    Object obj3 = params[1];
                                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                                                    String uriList = (String) obj3;
                                                    Object obj4 = params[2];
                                                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                                    int iIntValue = ((Integer) obj4).intValue();
                                                    Object obj5 = params[3];
                                                    Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                                                    String enterFrom = (String) obj5;
                                                    Object obj6 = params[4];
                                                    Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.String");
                                                    String enterMethod = (String) obj6;
                                                    Intrinsics.checkNotNullParameter(poiId, "poiId");
                                                    Intrinsics.checkNotNullParameter(uriList, "uriList");
                                                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                                    Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                                                    PoiUploadImageApi.LIZ.uploadPoiImgRequest(poiId, uriList, "", enterFrom, enterMethod, iIntValue).continueWith(new C888750Yn0(this.mHandler, 0), Task.UI_THREAD_EXECUTOR);
                                                    return true;
                                                }
                                            });
                                            boolean z = poiUploadImagePreviewActivity3.b;
                                            ArrayList<String> arrayList3 = poiUploadImagePreviewActivity3.h;
                                            Intrinsics.checkNotNull(arrayList3);
                                            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                                            C20738015yh c20738015yh2 = poiUploadImagePreviewActivity3.i;
                                            Intrinsics.checkNotNull(c20738015yh2);
                                            Object[] objArr = new Object[5];
                                            PoiBundle poiBundle = poiUploadImagePreviewActivity3.c;
                                            if (poiBundle == null || (str2 = poiBundle.poiId) == null) {
                                                str2 = "";
                                            }
                                            objArr[0] = str2;
                                            objArr[1] = strJoinToString$default;
                                            objArr[2] = Integer.valueOf(z ? 1 : 0);
                                            PoiBundle poiBundle2 = poiUploadImagePreviewActivity3.c;
                                            if (poiBundle2 == null || (str3 = poiBundle2.fromAlbum) == null) {
                                                str3 = "";
                                            }
                                            objArr[3] = str3;
                                            String str4 = poiUploadImagePreviewActivity3.j;
                                            if (str4 != null) {
                                                str = str4;
                                            }
                                            objArr[4] = str;
                                            c20738015yh2.sendRequest(objArr);
                                            return;
                                        }
                                        return;
                                    }
                                    poiUploadImagePreviewActivity.Y3();
                                }
                            }
                        }
                    };
                    List<WeakHandler.IHandler> list = poiUploadImagePreviewActivity.d;
                    Intrinsics.checkNotNull(list);
                    ((ArrayList) list).add(iHandler);
                }
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    String str = arrayList.get(i2);
                    if (StringUtils.isEmpty(str)) {
                        SparseArray<AvatarUri> sparseArray = poiUploadImagePreviewActivity.e;
                        Intrinsics.checkNotNull(sparseArray);
                        sparseArray.put(i2, new AvatarUri());
                        AtomicInteger atomicInteger = poiUploadImagePreviewActivity.g;
                        Intrinsics.checkNotNull(atomicInteger);
                        atomicInteger.incrementAndGet();
                    } else if (!TextUtils.isEmpty(str)) {
                        try {
                            Uri uri = Uri.parse(str);
                            if (uri == null || (scheme = uri.getScheme()) == null) {
                                scheme = "";
                            }
                            if (Intrinsics.areEqual(scheme, MiPushMessage.KEY_CONTENT)) {
                                String strConvertUriToPath = BdFileUtils.convertUriToPath(poiUploadImagePreviewActivity, uri);
                                Intrinsics.checkNotNullExpressionValue(strConvertUriToPath, "convertUriToPath(...)");
                                objCreateFailure = new File(strConvertUriToPath);
                            } else if (Intrinsics.areEqual(scheme, "file")) {
                                objCreateFailure = new File(new URI(str));
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ui.up.poi203", "upmulima", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                            objCreateFailure = null;
                        }
                        File file = (File) objCreateFailure;
                        if (file != null && file.exists()) {
                            Single.just(file).map(new AFunctionS445S0100000_12((Function1) new ALambdaS116S0101000_12(poiUploadImagePreviewActivity, i2, 17), 29)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS116S0101000_12(poiUploadImagePreviewActivity, i2, 18), 81), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(596), 81));
                        } else {
                            SparseArray<AvatarUri> sparseArray2 = poiUploadImagePreviewActivity.e;
                            Intrinsics.checkNotNull(sparseArray2);
                            sparseArray2.put(i2, new AvatarUri());
                            AtomicInteger atomicInteger2 = poiUploadImagePreviewActivity.g;
                            Intrinsics.checkNotNull(atomicInteger2);
                            atomicInteger2.incrementAndGet();
                        }
                    }
                }
                poiUploadImagePreviewActivity.X3(arrayList.size(), "click_submit_button");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS25S0200000_12.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ui.up.PoiUploadImagePreviewActivity$initListener$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_poi_ui_upload_PoiUploadImagePreviewActivity$initListener$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS25S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACListenerS25S0200000_12(com.ss.android.ugc.aweme.feed.model.VideoItemParams r2, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 5 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS25S0200000_12.<init>(com.ss.android.ugc.aweme.feed.model.VideoItemParams, com.ss.android.ugc.aweme.feed.quick.uimodule.FeedLittleBellPresenter, int):void");
    }
}
