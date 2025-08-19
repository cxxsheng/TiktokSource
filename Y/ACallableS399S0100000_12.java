package Y;

import X.AbstractC1860600yPP;
import X.C088400Et;
import X.C0GHI;
import X.C0KP4;
import X.C0KP5;
import X.C0KP6;
import X.C0KV3;
import X.C0KV4;
import X.C0KV6;
import X.C0KV9;
import X.C0LBI;
import X.C0LM3;
import X.C0SDQ;
import X.C100L;
import X.C1328810kZg;
import X.C1723450uqC;
import X.C1730050v0q;
import X.C1736770vBg;
import X.C1745020vOz;
import X.C1745560vPr;
import X.C1750190vXK;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1860610yPQ;
import X.C1866710yZG;
import X.C1893040zFj;
import X.C19779412Kf;
import X.C1G59;
import X.C20433714qi;
import X.C375210Ege;
import X.C429360Gln;
import X.C500380Jd3;
import X.C504790JkA;
import X.C515440K3f;
import X.C521100KOz;
import X.C527350KfS;
import X.C535310KsI;
import X.C536530KuG;
import X.C537320KvX;
import X.C537390Kve;
import X.C537820KwL;
import X.C540770L2q;
import X.C542850LAq;
import X.C576640Mcl;
import X.C720260S6z;
import X.InterfaceC539370Kyq;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.text.format.DateUtils;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.DiffUtil;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import bytedance.util.DtfsUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.BitmapUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusiclistCoverCropActivity;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.interactive.SpecialResourceLoader;
import com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseActivity;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.feed.api.FeedActionApi;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.SelfFansSessionListActivity;
import com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.refresh.UserActiveRefreshTask;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.ImInnerPushManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.profile.ui.widget.PinchImageView;
import com.ss.android.ugc.aweme.publish.AbsTask;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.widget.UploadButton;
import com.ss.android.ugc.aweme.teen.profile.editprofile.crop.TeenProfileCoverCropActivity;
import com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.android.ugc.gamora.editor.text.toolbar.BgImageHelper;
import com.ss.android.ugc.gamora.editor.text.toolbar.PrefetchEnterType;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes5.dex */
public class ACallableS399S0100000_12 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return call$27(this);
            case 28:
                return call$28(this);
            case 29:
                return call$29(this);
            case 30:
                return call$30(this);
            case 31:
                return call$31(this);
            case 32:
                return call$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return call$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return call$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return call$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return call$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return call$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return call$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return call$39(this);
            case 40:
                return call$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return call$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return call$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return call$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return call$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return call$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return call$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return call$47(this);
            case 48:
                return call$48(this);
            case 49:
                return call$49(this);
            case 50:
                return call$50(this);
            case 51:
                return call$51(this);
            case 52:
                return call$52(this);
            case 53:
                return call$53(this);
            case 54:
                return call$54(this);
            default:
                return null;
        }
    }

    public static final Object call$13(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((UploadBusinessLicenseActivity) aCallableS399S0100000_12.l0).l4("album");
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((DmtLoadingDialog) aCallableS399S0100000_12.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static final Object call$18(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        String str = (String) ((Object[]) aCallableS399S0100000_12.l0)[0];
        FeedActionApi.LIZ(str);
        return str;
    }

    public static final Object call$22(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        SessionExpiredHelper.LIZ((List) aCallableS399S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ImInnerPushManager.INSTANCE.onUpdateMsg((List) aCallableS399S0100000_12.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        return ImInnerPushManager.INSTANCE.buildNotificationContent((C1745560vPr) aCallableS399S0100000_12.l0, false);
    }

    public static final Object call$34(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        return DiffUtil.calculateDiff((C100L) aCallableS399S0100000_12.l0);
    }

    public static final Object call$35(ACallableS399S0100000_12 aCallableS399S0100000_12) throws InterruptedException {
        ((CountDownLatch) aCallableS399S0100000_12.l0).await();
        return Unit.INSTANCE;
    }

    public static final Object call$36(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((C0LM3) aCallableS399S0100000_12.l0).LIZ.onChangeFailed();
        return null;
    }

    public static final Object call$41(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((IExternalService) aCallableS399S0100000_12.l0).legacyService().tryCopyDuetDefaultLayout();
        return null;
    }

    public static final Object call$42(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((IExternalService) aCallableS399S0100000_12.l0).legacyService().tryCopyDuetDefaultLayout();
        return null;
    }

    public static final Object call$45(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((C0LBI) aCallableS399S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$46(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((C0LBI) aCallableS399S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$47(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((C0LBI) aCallableS399S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$48(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((C0LBI) aCallableS399S0100000_12.l0).LIZ();
        return Unit.INSTANCE;
    }

    public static final Object call$49(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((Runnable) aCallableS399S0100000_12.l0).run();
        return null;
    }

    public static final Object call$5(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        return C515440K3f.LIZIZ(((MediaModel) aCallableS399S0100000_12.l0).getFileLocalUriPath());
    }

    public static final Object call$8(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        return C515440K3f.LIZIZ(((MyMediaModel) aCallableS399S0100000_12.l0).getFileLocalUriPath());
    }

    public static final Object call$9(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        C537390Kve c537390Kve = (C537390Kve) aCallableS399S0100000_12.l0;
        if (c537390Kve != null) {
            c537390Kve.LIZIZ();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$1(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Activity activity = (Activity) aCallableS399S0100000_12.l0;
        C1745020vOz.LJIIIIZZ(activity, activity.getString(R.string.__res_0x7f113f8c), 0, 8);
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        InterfaceC539370Kyq interfaceC539370Kyq = ImageChooseUploadActivity.f9766t;
        if (interfaceC539370Kyq != null) {
            ImageChooseUploadActivity imageChooseUploadActivity = (ImageChooseUploadActivity) aCallableS399S0100000_12.l0;
            interfaceC539370Kyq.multiUploadImages(imageChooseUploadActivity.h, new ALambdaS843S0100000_12(imageChooseUploadActivity, 89));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$4(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        return Integer.valueOf(VEUtils.isCanImport(((MediaModel) aCallableS399S0100000_12.l0).getFileLocalUriPath()));
    }

    public static final Object call$51(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((Message) aCallableS399S0100000_12.l0).addLocalExt("a:light_camera_interactive_role", "3");
        Message message = (Message) aCallableS399S0100000_12.l0;
        UpdateMessageParam.LJIIIIZZ.getClass();
        CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static final Object call$53(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        IMonitorReportService iMonitorReportService = (IMonitorReportService) ServiceCenter.Companion.instance().get(IMonitorReportService.class);
        if (iMonitorReportService != null) {
            iMonitorReportService.report((ReportInfo) aCallableS399S0100000_12.l0);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$6(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        return Integer.valueOf(VEUtils.isCanImport(((MediaModel) aCallableS399S0100000_12.l0).getFileLocalUriPath()));
    }

    public static final Object call$0(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        C1328810kZg c1328810kZg = (C1328810kZg) aCallableS399S0100000_12.l0;
        c1328810kZg.getClass();
        try {
            if (!TextUtils.isEmpty(c1328810kZg.LJIIZILJ) && C537820KwL.LIZIZ(new File(c1328810kZg.LJIIZILJ)) > 209715200) {
                C537820KwL.LIZ(c1328810kZg.LJIIZILJ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ban.com53", "cle1caifnee", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        try {
            ((InteractiveResourceLoader) aCallableS399S0100000_12.l0).LIZJ();
            ((InteractiveResourceLoader) aCallableS399S0100000_12.l0).LIZ();
            ((InteractiveResourceLoader) aCallableS399S0100000_12.l0).LJIIIIZZ = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.int5.InteractiveResourceLoader$handleResourceTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("handleResourceTask fail," + e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        try {
            ((SpecialResourceLoader) aCallableS399S0100000_12.l0).LIZIZ();
            ((SpecialResourceLoader) aCallableS399S0100000_12.l0).LIZ();
            ((SpecialResourceLoader) aCallableS399S0100000_12.l0).LJII = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.int5.SpecialResourceLoader$handleSpecialResourceTask$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.i("handleSpecialResourceTask fail," + e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((ImageChooseUploadActivity) aCallableS399S0100000_12.l0).q = true;
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS896S0100000_12((ImageChooseUploadActivity) aCallableS399S0100000_12.l0, 336)).onComplete(new ALambdaS896S0100000_12((ImageChooseUploadActivity) aCallableS399S0100000_12.l0, 337));
        return ((ImageChooseUploadActivity) aCallableS399S0100000_12.l0).o;
    }

    public static final Object call$16(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((ImageChooseActivity) aCallableS399S0100000_12.l0).p = true;
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS896S0100000_12((ImageChooseActivity) aCallableS399S0100000_12.l0, 333)).onComplete(new ALambdaS896S0100000_12((ImageChooseActivity) aCallableS399S0100000_12.l0, 334));
        return ((ImageChooseActivity) aCallableS399S0100000_12.l0).n;
    }

    public static final Object call$19(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Iterator it = ((ArrayList) aCallableS399S0100000_12.l0).iterator();
        while (it.hasNext()) {
            C504790JkA c504790JkA = (C504790JkA) it.next();
            Iterator<T> it2 = c504790JkA.LIZIZ.iterator();
            while (it2.hasNext()) {
                C1866710yZG.LJFF(c504790JkA.LIZ, (Map) it2.next());
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$23(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Collection collectionValues = ((Map) aCallableS399S0100000_12.l0).values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1860600yPP) it.next()).LIZ);
        }
        SessionExpiredHelper.LIZ(arrayList);
        return Unit.INSTANCE;
    }

    public static final Object call$27(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C0KV4.LIZIZ);
        sb.append(((C0KV6) aCallableS399S0100000_12.l0).LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        C0KV6 c0kv6 = (C0KV6) aCallableS399S0100000_12.l0;
        if (c0kv6.LJ) {
            C0KV9 c0kv9 = c0kv6.LIZ;
            c0kv9.LIZ = strRelease;
            C0KV3 c0kv3 = c0kv6.LIZLLL;
            if (c0kv3 != null) {
                c0kv3.LIZ(c0kv9, new ALambdaS896S0100000_12(c0kv6, 473));
            }
        } else {
            FileUtils.copyFile(strRelease, c0kv6.LJFF, c0kv6.LIZJ);
        }
        return Boolean.TRUE;
    }

    public static final Object call$43(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        List<String> list = (List) aCallableS399S0100000_12.l0;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            int[] iArrLJFF = C542850LAq.LJFF(str);
            if (iArrLJFF != null) {
                arrayList.add(PhotoContext.fromUpload(str, iArrLJFF[0], iArrLJFF[1], ""));
            }
        }
        return arrayList;
    }

    public static final Object call$44(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Lazy lazy = BgImageHelper.LIZ;
        PrefetchEnterType prefetchEnterType = (PrefetchEnterType) aCallableS399S0100000_12.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try prefetch enterType:");
        sb.append(prefetchEnterType);
        C535310KsI.LIZ(StringBuilderCache.release(sb));
        if (BgImageHelper.LIZJ.compareAndSet(false, true)) {
            BgImageHelper.LIZLLL(prefetchEnterType, null);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$52(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        String strLIZ = C19779412Kf.LIZ((Context) aCallableS399S0100000_12.l0);
        if (strLIZ != null) {
            try {
                if (strLIZ.length() != 0 && C537820KwL.LIZIZ(new File(strLIZ)) > 10485760) {
                    C537820KwL.LIZ(strLIZ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.eg.im.ut.ada4", "cle1caifnee", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Collection<Conversation> collectionValues = ((SelfFansSessionListActivity) aCallableS399S0100000_12.l0).f.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) collectionValues);
        ArrayList arrayList = new ArrayList();
        Iterator it = mutableList.iterator();
        while (it.hasNext()) {
            IMBaseSession iMBaseSessionLJJIJIIJIL = C1754270vdu.LJI().LJJIJIIJIL((Conversation) it.next(), "SelfFansSessionListActivity", false);
            if (iMBaseSessionLJJIJIIJIL != null) {
                arrayList.add(iMBaseSessionLJJIJIIJIL);
            }
        }
        Collections.sort(arrayList, ((SelfFansSessionListActivity) aCallableS399S0100000_12.l0).e);
        return arrayList;
    }

    public static final Object call$29(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ArrayList arrayList;
        Integer numValueOf;
        List<RecommendFriendsInfo> friends = ((RecommendUserResponse) aCallableS399S0100000_12.l0).getFriends();
        if (friends != null) {
            arrayList = new ArrayList();
            for (Object obj : friends) {
                if (((RecommendFriendsInfo) obj).LJIJI()) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        IMModuleTag iMModuleTag = IMModuleTag.BIRTHDAY;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveOnlineBirthdayInfo, birthdayList.size: ");
        if (arrayList != null) {
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMKevaConfig.Companion.getClass();
        IMKevaConfig iMKevaConfigLIZ = C1750190vXK.LIZ();
        int i = 1;
        if (arrayList == null || arrayList.isEmpty()) {
            i = -1;
        }
        iMKevaConfigLIZ.setTopOnlineHasBirthday(i);
        return Unit.INSTANCE;
    }

    public static final Object call$30(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        File file = new File(((C0SDQ) ((List) aCallableS399S0100000_12.l0).get(0)).LIZ);
        if (file.exists()) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(FilesKt__UtilsKt.getNameWithoutExtension(file));
                sb.append(System.currentTimeMillis());
                sb.append(".jpeg");
                C1893040zFj.LJFF(2, file.getAbsolutePath(), StringBuilderCache.release(sb), false, false, null);
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.out7.InternalPublishServiceImpl$saveImageToLocal$1$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                C1G59.LJIIIZ(C0GHI.LIZIZ, th);
                return null;
            }
        }
        return null;
    }

    public static final Object call$31(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        try {
            C540770L2q.LIZIZ.LJFF();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("draft_cnt", ((IAVDraftService) aCallableS399S0100000_12.l0).queryMyDraftListCountForMob());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("draft_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent$reportShowDraftMobEvent$1$1", "call", "()Ljava/lang/Object;", "0");
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab2.pos.com3.my.PostDraftComponent$reportShowDraftMobEvent$1$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th);
            return null;
        }
    }

    public static final Object call$33(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        ((AbsTask) aCallableS399S0100000_12.l0).j.set(true);
        ((AbsTask) aCallableS399S0100000_12.l0).i.obtainMessage(1).sendToTarget();
        C521100KOz c521100KOz = AbsTask.n;
        C0KP5 c0kp5 = C0KP4.LIZ;
        c521100KOz.getClass();
        Intrinsics.checkNotNullParameter(c0kp5, "<this>");
        Object c0kp6 = new C0KP6();
        try {
            c0kp6 = ((AbsTask) aCallableS399S0100000_12.l0).LIZLLL();
            ((AbsTask) aCallableS399S0100000_12.l0).getClass();
            AbsTask.LIZJ("onExecute returns " + c0kp6);
            return c0kp6;
        } finally {
        }
    }

    public static final Object call$37(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        List list = (List) aCallableS399S0100000_12.l0;
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < list.size(); i++) {
            MediaModel mediaModel = (MediaModel) list.get(i);
            if (mediaModel != null) {
                arrayList.add(mediaModel.getFileLocalUriPath());
            }
            if (arrayList.size() >= 2) {
                break;
            }
        }
        Keva.getRepo("repo_album_cover_cache").storeStringArray("key_album_cover_cache", (String[]) arrayList.toArray(new String[0]));
        UploadButton.q = false;
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        for (MediaModel mediaModel : (List) aCallableS399S0100000_12.l0) {
            Lazy lazy = AlbumExtensionKt.LIZ;
            Intrinsics.checkNotNullParameter(mediaModel, "<this>");
            if (C429360Gln.LIZLLL(mediaModel)) {
                if (mediaModel.getWidth() <= 0 || mediaModel.getHeight() <= 0) {
                    String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                    Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                    VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(fileLocalUriPath);
                    if (vEVideoFileInfoLIZIZ != null) {
                        AlbumExtensionKt.LJJ(mediaModel, vEVideoFileInfoLIZIZ);
                    }
                }
                if (RangesKt___RangesKt.coerceAtMost(mediaModel.getWidth(), mediaModel.getHeight()) > 1100) {
                    return mediaModel.getFileLocalUriPath();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS399S0100000_12 r17) {
        /*
            r0 = r17
            java.lang.Object r12 = r0.l0
            com.bytedance.android.sif.container.upload.SifImageChooseUploadActivity r12 = (com.bytedance.android.sif.container.upload.SifImageChooseUploadActivity) r12
            java.lang.String r0 = "this$0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 128(0x80, float:1.794E-43)
            r5.<init>(r0)
            java.lang.String r15 = "date_added DESC"
            r13 = 0
            r16 = -1
            r14 = r13
            r17 = r16
            java.util.List r7 = bytedance.io.BdMediaFileSystem.getImages(r12, r13, r14, r15, r16, r17)
            if (r7 == 0) goto Lc5
            int r6 = r7.size()
            r4 = 0
        L25:
            if (r4 >= r6) goto Lc5
            java.lang.Object r8 = r7.get(r4)
            bytedance.io.BdMediaItem r8 = (bytedance.io.BdMediaItem) r8
            if (r8 == 0) goto Lb7
            long r0 = r8.g
            r9 = 0
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 > 0) goto L3f
            android.net.Uri r0 = r8.getUri()
            long r0 = bytedance.io.BdMediaFileSystem.getLength(r12, r0)
        L3f:
            int r2 = (r0 > r9 ? 1 : (r0 == r9 ? 0 : -1))
            if (r2 <= 0) goto Lb7
            com.bytedance.android.sif.container.upload.MediaModel r3 = new com.bytedance.android.sif.container.upload.MediaModel
            long r0 = r8.a
            r3.<init>(r0)
            android.net.Uri r11 = r8.getUri()
            if (r11 == 0) goto L77
            java.lang.String r1 = "content"
            java.lang.String r0 = r11.getScheme()     // Catch: java.lang.Exception -> L5d
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L5d
            if (r0 == 0) goto L77
            goto L79
        L5d:
            r10 = move-exception
            java.lang.String r9 = "c.b.a.sif.con.up.MediaLoader"
            java.lang.String r2 = "ismeduripat"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r9, r2, r1, r0)
            java.lang.String r2 = r10.getMessage()
            if (r2 != 0) goto L71
            java.lang.String r2 = ""
        L71:
            r1 = 0
            java.lang.String r0 = "isMediaUriPath"
            com.bytedance.android.sif.utils.SifLogger.e(r0, r2, r1)
        L77:
            r0 = 0
            goto L7a
        L79:
            r0 = 1
        L7a:
            if (r0 == 0) goto Lbb
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory()
            java.lang.String r0 = r0.getPath()
            r1.append(r0)
            java.lang.String r0 = java.io.File.separator
            r1.append(r0)
            java.lang.String r0 = r8.getRelativePath()
            r1.append(r0)
            java.lang.String r0 = r8.b
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        La0:
            r3.b = r1
            long r0 = r8.getDateAdded()
            r3.c = r0
            int r0 = r8.h
            r3.i = r0
            int r0 = r8.i
            r3.j = r0
            long r0 = r8.c
            r3.k = r0
            r5.add(r3)
        Lb7:
            int r4 = r4 + 1
            goto L25
        Lbb:
            java.lang.String r1 = r11.toString()
            java.lang.String r0 = "fileLocalUri.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto La0
        Lc5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS399S0100000_12.call$2(Y.ACallableS399S0100000_12):java.lang.Object");
    }

    public static final Object call$20(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        List<RecommendFriendsInfo> friends = ((RecommendUserResponse) aCallableS399S0100000_12.l0).getFriends();
        if (friends != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : friends) {
                if (((RecommendFriendsInfo) obj).LJIJI()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((RecommendFriendsInfo) it.next()).LJIIL());
            }
            if (!arrayList2.isEmpty()) {
                C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                c1754050vdYLJ.LIZ.storeLong("key_top_last_birthday_show_time", TimeUtils.getCurrentTimestampZone(System.currentTimeMillis()));
                C1754050vdY.LJ().LJLLI("key_birthday_user", FormatExtensionKtKt.toJSONString(arrayList2));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveTodayBirthday ");
                sb.append(C1754050vdY.LJ().LJJJJLL());
                sb.append(' ');
                sb.append(C1754050vdY.LJ().LJJJJLI("key_birthday_user"));
                IMLog.LIZ(StringBuilderCache.release(sb));
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$24(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Collection<SessionInteract> collectionValues = ((UserActiveRefreshTask) aCallableS399S0100000_12.l0).c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof IMSessionInteract) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            IMSessionInteract iMSessionInteract = (IMSessionInteract) next;
            if (iMSessionInteract.LJJI() == iMSessionInteract.LJIIJ().LJIIJJI()) {
                C1860610yPQ.LIZ.getClass();
                if (C1860610yPQ.LJFF(iMSessionInteract)) {
                }
            }
            arrayList2.add(next);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnlineSayHelloHelper start refresh request with ");
        sb.append(arrayList2.size());
        sb.append(" items");
        NoticeSessionUtilsKt.LIZLLL("ripsSession/batchRefresh", StringBuilderCache.release(sb));
        ((UserActiveRefreshTask) aCallableS399S0100000_12.l0).a.batchRefresh(arrayList2, "userActiveViewModel");
        return Unit.INSTANCE;
    }

    public static final Object call$32(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Boolean first;
        CropActivity cropActivity = (CropActivity) aCallableS399S0100000_12.l0;
        cropActivity.t4("saveToFile start");
        C527350KfS c527350KfS = cropActivity.I;
        if (c527350KfS != null) {
            RelationLog.i("ProfileCrop_Log", "resetBeforeNewUpload");
            c527350KfS.b = "";
        }
        File fileLIZJ = C536530KuG.LIZJ();
        PinchImageView pinchImageView = cropActivity.c;
        String absolutePath = null;
        if (pinchImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
            pinchImageView = null;
        }
        Bitmap bitmap = cropActivity.q;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalBitmap");
            bitmap = null;
        }
        Pair<Bitmap, Integer> pairJ4 = cropActivity.j4(pinchImageView, bitmap);
        Bitmap first2 = pairJ4.getFirst();
        if (first2 == null) {
            return new Pair(null, pairJ4.getSecond());
        }
        cropActivity.r = first2;
        Intrinsics.checkNotNull(first2);
        String parent = fileLIZJ.getParent();
        String name = fileLIZJ.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        boolean zLIZ = C537320KvX.LIZ(parent, name, first2);
        cropActivity.l = fileLIZJ.getAbsolutePath();
        if (zLIZ) {
            first = cropActivity.Z3().getFirst();
        } else {
            first = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveToFile finish, status: ");
        sb.append(zLIZ);
        sb.append(",secureRet:");
        sb.append(first);
        sb.append(", file length = ");
        sb.append(fileLIZJ.length());
        sb.append(", dir path = ");
        sb.append(fileLIZJ.getAbsolutePath());
        cropActivity.t4(StringBuilderCache.release(sb));
        if (zLIZ && !Intrinsics.areEqual(first, Boolean.FALSE)) {
            absolutePath = fileLIZJ.getAbsolutePath();
        }
        return new Pair(absolutePath, Integer.valueOf(R.string.__res_0x7f112c1b));
    }

    public static final Object call$38(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        TeenProfileCoverCropActivity teenProfileCoverCropActivity = (TeenProfileCoverCropActivity) aCallableS399S0100000_12.l0;
        teenProfileCoverCropActivity.getClass();
        File file = new File(FileHelper.LJIIIZ("profileCover"), "profileCoverCrop.png");
        com.ss.android.ugc.aweme.teen.profile.editprofile.view.PinchImageView pinchImageView = teenProfileCoverCropActivity.c;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = teenProfileCoverCropActivity.j;
        Intrinsics.checkNotNull(pinchImageView);
        RectF rectFLJIIIIZZ = pinchImageView.LJIIIIZZ(null);
        Rect rect = teenProfileCoverCropActivity.k;
        if (rect != null) {
            Intrinsics.checkNotNull(rect);
            float fWidth = (rect.left - rectFLJIIIIZZ.left) / rectFLJIIIIZZ.width();
            Intrinsics.checkNotNull(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            int width = (int) (fWidth * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
            Intrinsics.checkNotNull(teenProfileCoverCropActivity.k);
            int iHeight = (int) (((r0.top - rectFLJIIIIZZ.top) / rectFLJIIIIZZ.height()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
            Intrinsics.checkNotNull(teenProfileCoverCropActivity.k);
            int iWidth = (int) ((r0.width() / rectFLJIIIIZZ.width()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth());
            Intrinsics.checkNotNull(teenProfileCoverCropActivity.k);
            int iHeight2 = (int) ((r0.height() / rectFLJIIIIZZ.height()) * bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight());
            if (width < 0) {
                width = 0;
            }
            if (iHeight < 0) {
                iHeight = 0;
            }
            if (iWidth > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth()) {
                iWidth = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
            }
            if (iHeight2 > bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()) {
                iHeight2 = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
            }
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, width, iHeight, iWidth, iHeight2);
        }
        if (!BitmapUtils.saveBitmapToSD(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, file.getParent(), file.getName())) {
            return null;
        }
        return file.getAbsolutePath();
    }

    public static final Object call$39(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Bitmap bitmap;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
        sb.append("_avatar");
        String strRelease = StringBuilderCache.release(sb);
        if (!DtfsUtils.isAndroidQOrLater()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(".png");
            strRelease = StringBuilderCache.release(sb2);
        }
        TeenHeaderDetailActivity teenHeaderDetailActivity = (TeenHeaderDetailActivity) aCallableS399S0100000_12.l0;
        teenHeaderDetailActivity.l = BitmapUtils.getBitmapFromSD(teenHeaderDetailActivity.Z3());
        TeenHeaderDetailActivity teenHeaderDetailActivity2 = (TeenHeaderDetailActivity) aCallableS399S0100000_12.l0;
        boolean z = true;
        try {
            Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(teenHeaderDetailActivity2, strRelease);
            if (uriCreateImageUri != null) {
                OutputStream outputStreamOpenOutputStream = teenHeaderDetailActivity2.getContentResolver().openOutputStream(uriCreateImageUri);
                if (outputStreamOpenOutputStream != null && (bitmap = teenHeaderDetailActivity2.l) != null) {
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStreamOpenOutputStream);
                }
            } else {
                z = false;
            }
            if (z) {
                ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
                String strConvertUriToPath = BdFileUtils.convertUriToPath(teenHeaderDetailActivity2, uriCreateImageUri);
                Intrinsics.checkNotNullExpressionValue(strConvertUriToPath, "convertUriToPath(...)");
                shareServiceLIZIZ.forceIgnoreCheckAfterImgSave(strConvertUriToPath);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.it.TeenHeaderDetailActivity$saveBitmap$2$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$40(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
        sb.append("_avatar");
        String strRelease = StringBuilderCache.release(sb);
        if (!DtfsUtils.isAndroidQOrLater()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(".png");
            strRelease = StringBuilderCache.release(sb2);
        }
        TeenHeaderDetailActivity teenHeaderDetailActivity = (TeenHeaderDetailActivity) aCallableS399S0100000_12.l0;
        teenHeaderDetailActivity.l = BitmapUtils.getBitmapFromSD(teenHeaderDetailActivity.Z3());
        TeenHeaderDetailActivity teenHeaderDetailActivity2 = (TeenHeaderDetailActivity) aCallableS399S0100000_12.l0;
        boolean z = true;
        try {
            Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(teenHeaderDetailActivity2, strRelease);
            if (uriCreateImageUri != null) {
                OutputStream outputStreamOpenOutputStream = teenHeaderDetailActivity2.getContentResolver().openOutputStream(uriCreateImageUri);
                Bitmap bitmap = teenHeaderDetailActivity2.l;
                if (bitmap != null) {
                    Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                    Intrinsics.checkNotNull(outputStreamOpenOutputStream);
                    bitmap.compress(compressFormat, 100, outputStreamOpenOutputStream);
                }
            } else {
                z = false;
            }
            if (z) {
                ShareService shareServiceLIZIZ = ShareServiceImpl.LIZIZ();
                String strConvertUriToPath = BdFileUtils.convertUriToPath(teenHeaderDetailActivity2, uriCreateImageUri);
                Intrinsics.checkNotNullExpressionValue(strConvertUriToPath, "convertUriToPath(...)");
                shareServiceLIZIZ.forceIgnoreCheckAfterImgSave(strConvertUriToPath);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.it.TeenHeaderDetailActivity$saveBitmapActually$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$28(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        int i;
        boolean z;
        List list = (List) aCallableS399S0100000_12.l0;
        Object objCreateFailure = null;
        if (list != null) {
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (true) {
                    boolean z2 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((Message) next).getMsgType() == 1) {
                        z2 = true;
                    }
                    if (z2) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    SystemContent systemContent = (SystemContent) GsonUtil.fromJson(((Message) next2).getContent(), SystemContent.class);
                    if (systemContent == null || systemContent.getType() != 133) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        arrayList2.add(next2);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Message message = (Message) it3.next();
                    String extValue = message.getExtValue("a:push_guide_rtv_notice_show");
                    IMModuleTag iMModuleTag = IMModuleTag.AUTH_GUIDE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("get not cal msg ");
                    sb.append(message.getMsgId());
                    sb.append(' ');
                    sb.append(extValue);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (extValue == null || Intrinsics.areEqual(extValue, "0")) {
                        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
                        PushGuideScene pushGuideScene = PushGuideScene.DEFAULT;
                        pushGuideManager.getClass();
                        if (PushGuideManager.LIZLLL("text_notice", false, pushGuideScene, false)) {
                            PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ("text_notice");
                            if (pushGuideLJIIJ != null) {
                                pushGuideLJIIJ.LJIILLIIL();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("on get msg pingkong show ");
                            sb2.append(message.getMsgId());
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                            i = 2;
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("on get msg pingkong ");
                            sb3.append(message.getMsgId());
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                            i = 0;
                        }
                        if (i != 0) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("setPsortResult msgid = ");
                            sb4.append(message.getMsgId());
                            sb4.append(" result = ");
                            sb4.append(i);
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                            CommonNetApiUtil.LIZ.setPsortResult(Long.valueOf(message.getConversationShortId()), Long.valueOf(message.getMsgId()), i).subscribeOn(Schedulers.io()).subscribe(new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(450), 59), new AConsumerS99S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(451), 59));
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.togetherseenotice.ChatCallNotGetNoticeManager$onGetMessage$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            IMModuleTag iMModuleTag2 = IMModuleTag.AUTH_GUIDE;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("exp ");
            sb5.append(thM1869exceptionOrNullimpl.getMessage());
            IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb5));
            return Unit.INSTANCE;
        }
        return objCreateFailure;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS399S0100000_12 r16) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS399S0100000_12.call$3(Y.ACallableS399S0100000_12):java.lang.Object");
    }

    public static final Object call$54(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        long jLongValue;
        Message lastMessage;
        for (Message message : (List) aCallableS399S0100000_12.l0) {
            if (message.getMsgType() == 5 && (C576640Mcl.LIZ(message) instanceof EmojiContent)) {
                BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
                Intrinsics.checkNotNull(baseContentLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent");
                final Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
                boolean showNotice = ((EmojiContent) baseContentLIZ).getShowNotice();
                if (!message.isSelf() && showNotice && !Intrinsics.areEqual("true", message.getLocalExt().get("l:user_need_show_sleep_remind_notice"))) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
                    if (lLIZIZ != null) {
                        jLongValue = lLIZIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if ((jCurrentTimeMillis + jLongValue) - message.getCreatedAt() <= 86400000 && conversationLJII != null && (lastMessage = conversationLJII.getLastMessage()) != null && lastMessage.getMsgId() == message.getMsgId()) {
                        int i = C1754050vdY.LJ().LIZ.getInt("key_actionbar_sleep_notice_count", 0);
                        Long lValueOf = Long.valueOf(C1754050vdY.LJ().LIZ.getLong("key_actionbar_sleep_notice_show_time", -1L));
                        Intrinsics.checkNotNullExpressionValue(lValueOf, "getKeyActionBarSleepNoticeShowTime(...)");
                        boolean zIsToday = DateUtils.isToday(lValueOf.longValue());
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("====?? add sleep remind notice : \nsleep remind remaining times = ");
                        sb.append(i);
                        sb.append(" \nsleep remind hasTodayShowed = ");
                        sb.append(zIsToday);
                        sb.append(" \nsleep remind max count = ");
                        int i2 = C088400Et.LIZ;
                        sb.append(i2);
                        sb.append(" \nsleep remind gif text = ");
                        sb.append(C375210Ege.LIZIZ);
                        IMLog.i(StringBuilderCache.release(sb));
                        if (!PlatformAbility.LIZIZ.getSecurityCompliance().LIZ() && i < i2 && !zIsToday) {
                            new PthreadTimer("UserSleepRemindHelper$addSleepRemindNoticeMessage$1").schedule(new TransmitTimerTask() { // from class: X.0MPq
                                public CallbackRunnable _d_p;

                                @Override // java.util.TimerTask, java.lang.Runnable
                                public final void run() {
                                    try {
                                        StackCarrier.replay(this);
                                        LIZ();
                                    } finally {
                                        StackCarrier.restore(this);
                                    }
                                }

                                public final void LIZ() {
                                    String strLJIILL;
                                    Conversation conversation = conversationLJII;
                                    if (conversation != null && conversation.isSingleChat()) {
                                        IMUser iMUserLJIILIIL = ConversationExtKt.LJIILIIL(conversation, "GifViewHolder-addSleepRemindNoticeMessage");
                                        if (iMUserLJIILIIL != null) {
                                            strLJIILL = PlatformAbility.LIZIZ.getAwemeUser().LJIILL(iMUserLJIILIIL);
                                        } else {
                                            strLJIILL = null;
                                        }
                                        SystemContent systemContent = new SystemContent();
                                        systemContent.setType(100601);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(strLJIILL);
                                        sb2.append(' ');
                                        sb2.append(C0FEA.LIZ(R.string.__res_0x7f1144f5));
                                        systemContent.setTips(StringBuilderCache.release(sb2));
                                        SystemContent.Key key = new SystemContent.Key();
                                        key.setAction(10);
                                        key.setKey(ProfileManager.VERSION);
                                        key.setName(C0FEA.LIZ(R.string.__res_0x7f1144f6));
                                        systemContent.setTemplate(new SystemContent.Key[]{key});
                                        InterfaceC557060LmH.LIZ.getClass();
                                        C0MPA.LIZ();
                                        Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                                        builderLIZ.conversation(conversation);
                                        builderLIZ.content(com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(systemContent));
                                        builderLIZ.msgType(1);
                                        Message messageBuild = builderLIZ.build();
                                        messageBuild.setMsgStatus(5);
                                        messageBuild.putLocalCache(-1, Boolean.TRUE);
                                        C1736770vBg.LIZ(messageBuild, null, null, null);
                                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                                        c1849320y7D.LJJIFFI("enter_from", "chat");
                                        C1866710yZG.LJFF("sleep_alert_notice_show", c1849320y7D.builder());
                                    }
                                }
                            }, 3500L);
                            String str = message.getLocalExt().get("l:user_need_show_sleep_remind_notice");
                            Map<String, String> localExt = message.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
                            localExt.put("l:user_need_show_sleep_remind_notice", "true");
                            if (!Intrinsics.areEqual(str, message.getLocalExt().get("l:user_need_show_sleep_remind_notice"))) {
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
                            }
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            c1754050vdYLJ.LIZ.storeInt("key_actionbar_sleep_notice_count", c1754050vdYLJ.LIZ.getInt("key_actionbar_sleep_notice_count", 0) + 1);
                            C1754050vdY.LJ().LIZ.storeLong("key_actionbar_sleep_notice_show_time", Long.valueOf(System.currentTimeMillis()).longValue());
                        } else {
                            String str2 = message.getLocalExt().get("l:user_need_show_sleep_remind_notice");
                            Map<String, String> localExt2 = message.getLocalExt();
                            Intrinsics.checkNotNullExpressionValue(localExt2, "getLocalExt(...)");
                            localExt2.put("l:user_need_show_sleep_remind_notice", "true");
                            if (!Intrinsics.areEqual(str2, message.getLocalExt().get("l:user_need_show_sleep_remind_notice"))) {
                                UpdateMessageParam.LJIIIIZZ.getClass();
                                C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS399S0100000_12 aCallableS399S0100000_12) {
        Pair pair;
        String absolutePath;
        MusiclistCoverCropActivity musiclistCoverCropActivity = (MusiclistCoverCropActivity) aCallableS399S0100000_12.l0;
        musiclistCoverCropActivity.getClass();
        String playListId = musiclistCoverCropActivity.s;
        Intrinsics.checkNotNullParameter(playListId, "playListId");
        String strLIZ = C500380Jd3.LIZ();
        File fileLJIIIZ = FileHelper.LJIIIZ("MusiclistCover");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayListCoverCrop_");
        sb.append(playListId);
        sb.append('_');
        sb.append(strLIZ);
        sb.append(".png");
        File file = new File(fileLJIIIZ, StringBuilderCache.release(sb));
        com.ss.android.ugc.aweme.dsp.playlist.edit.PinchImageView pinchImageView = musiclistCoverCropActivity.l;
        String absolutePath2 = null;
        if (pinchImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCoverImage");
            pinchImageView = null;
        }
        Bitmap bitmap = musiclistCoverCropActivity.n;
        if (bitmap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("originalBitmap");
            bitmap = null;
        }
        RectF rectFLJIIJ = pinchImageView.LJIIJ(null);
        if (musiclistCoverCropActivity.o == null) {
            CrashlyticsWrapper.log(4, "MusiclistCoverCrop", "getCropBitmap mWindowRect is null");
        }
        if (musiclistCoverCropActivity.o == null) {
            pair = new Pair(bitmap, Integer.valueOf(R.string.__res_0x7f112c1b));
        } else {
            float width = bitmap.getWidth() / rectFLJIIJ.width();
            float height = bitmap.getHeight() / rectFLJIIJ.height();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((int) ((r3.left - rectFLJIIJ.left) * width), 0);
            int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast((int) ((r3.top - rectFLJIIJ.top) * height), 0);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost((int) (r3.width() * width), bitmap.getWidth() - iCoerceAtLeast);
            int iCoerceAtMost2 = RangesKt___RangesKt.coerceAtMost((int) (r3.height() * height), bitmap.getHeight() - iCoerceAtLeast2);
            if (iCoerceAtMost >= musiclistCoverCropActivity.p && iCoerceAtMost2 >= musiclistCoverCropActivity.q) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, iCoerceAtLeast, iCoerceAtLeast2, iCoerceAtMost, iCoerceAtMost2);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                int iCoerceAtMost3 = RangesKt___RangesKt.coerceAtMost(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmap.getWidth() - iCoerceAtLeast);
                int iCoerceAtMost4 = RangesKt___RangesKt.coerceAtMost(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight(), bitmap.getHeight() - iCoerceAtLeast2);
                int i = 0;
                loop0: while (true) {
                    if (i < iCoerceAtMost3) {
                        for (int iCoerceAtLeast3 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtMost4 - 10, 0); iCoerceAtLeast3 < iCoerceAtMost4; iCoerceAtLeast3++) {
                            try {
                            } catch (IllegalArgumentException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.edi.mus31", "chimcon30", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e);
                            } catch (IllegalStateException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ds.pla6.edi.mus31", "chimcon30", "java/lang/IllegalStateException", ProfileManager.VERSION);
                                CrashlyticsWrapper.logException(e2);
                            }
                            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmap, iCoerceAtLeast + i, iCoerceAtLeast2 + iCoerceAtLeast3) != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, i, iCoerceAtLeast3)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("crop is failed ");
                                sb2.append(iCoerceAtLeast);
                                sb2.append(' ');
                                sb2.append(iCoerceAtLeast2);
                                sb2.append(' ');
                                sb2.append(iCoerceAtMost);
                                sb2.append(' ');
                                sb2.append(iCoerceAtMost2);
                                sb2.append(' ');
                                sb2.append(bitmap.getWidth());
                                sb2.append(' ');
                                sb2.append(bitmap.getHeight());
                                sb2.append(' ');
                                sb2.append(bitmap.getConfig());
                                CrashlyticsWrapper.log(6, "MusiclistCoverCrop", StringBuilderCache.release(sb2));
                                pair = new Pair(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f112c1b));
                                break loop0;
                            }
                        }
                        i++;
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("crop is successful ");
                        sb3.append(width);
                        sb3.append(' ');
                        sb3.append(height);
                        sb3.append(' ');
                        sb3.append(iCoerceAtLeast);
                        sb3.append(' ');
                        sb3.append(iCoerceAtLeast2);
                        sb3.append(' ');
                        sb3.append(iCoerceAtMost);
                        sb3.append(' ');
                        sb3.append(iCoerceAtMost2);
                        CrashlyticsWrapper.log(4, "MusiclistCoverCrop", StringBuilderCache.release(sb3));
                        pair = new Pair(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, Integer.valueOf(R.string.__res_0x7f112262));
                        break;
                    }
                }
                absolutePath2 = null;
            } else {
                absolutePath2 = null;
                pair = new Pair(null, Integer.valueOf(R.string.__res_0x7f116727));
            }
        }
        Bitmap bitmap2 = (Bitmap) pair.getFirst();
        if (bitmap2 == null) {
            return new Pair(absolutePath2, pair.getSecond());
        }
        boolean zSaveBitmapToSD = BitmapUtils.saveBitmapToSD(bitmap2, file.getParent(), file.getName());
        Intrinsics.checkNotNullExpressionValue(file.getAbsolutePath(), "getAbsolutePath(...)");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("saveToFile:");
        if (zSaveBitmapToSD) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = "null";
        }
        sb4.append(absolutePath);
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("saveBitmapToSD status: ");
        sb5.append(zSaveBitmapToSD);
        sb5.append(' ');
        sb5.append(file.length());
        CrashlyticsWrapper.log(4, "MusiclistCoverCrop", StringBuilderCache.release(sb5));
        if (zSaveBitmapToSD) {
            absolutePath2 = file.getAbsolutePath();
        }
        return new Pair(absolutePath2, Integer.valueOf(R.string.__res_0x7f112c1b));
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0224  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$50(Y.ACallableS399S0100000_12 r18) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 705
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS399S0100000_12.call$50(Y.ACallableS399S0100000_12):java.lang.Object");
    }

    public ACallableS399S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS399S0100000_12(IExternalService iExternalService, int i) {
        this.$t = i;
        if (41 - i != 0) {
            this.l0 = iExternalService;
        } else {
            this.l0 = iExternalService;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS399S0100000_12(List list, List<? extends MediaModel> list2) {
        this.$t = list2;
        switch (list2) {
            case 7:
            case MotionEventCompat.AXIS_GAS /* 22 */:
            case MotionEventCompat.AXIS_TILT /* 25 */:
            case 28:
            case 30:
            case 54:
                this.l0 = list;
                break;
            default:
                this.l0 = list;
                break;
        }
    }

    public ACallableS399S0100000_12(C537390Kve c537390Kve, File file, int i) {
        this.$t = i;
        this.l0 = c537390Kve;
    }
}
