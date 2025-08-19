package Y;

import X.C0I8P;
import X.C0KV4;
import X.C0LBI;
import X.C0RJA;
import X.C1740710vI2;
import X.C1754270vdu;
import X.C1865570yXQ;
import X.C1865580yXR;
import X.C1900090zR6;
import X.C1A6S;
import X.C2317371Fga;
import X.C501440Jel;
import X.C515730K4i;
import X.C515740K4j;
import X.C515750K4k;
import X.C520480KMp;
import X.C520900KOf;
import X.C535670Kss;
import X.C535690Ksu;
import X.C536730Kua;
import X.C536780Kuf;
import X.C536860Kun;
import X.C536930Kuu;
import X.C536980Kuz;
import X.C537020Kv3;
import X.C537410Kvg;
import X.C720260S6z;
import X.InterfaceC1745160vPD;
import X.InterfaceC708950Rkg;
import android.app.Activity;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.android.ug.UGPermissionsCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.service.base.IPreLoadService;
import com.bytedance.ies.bullet.service.base.PreloadConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import com.im.platform.PlatformAbility;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.album.utils.AlbumExtensionKt;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.enterprise.bridge.bullet.UploadBusinessLicenseBulletMethod;
import com.ss.android.ugc.aweme.enterprise.bridge.crossplatform.UploadBusinessLicenseMethod;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.H5UploadFileMethod;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.helper.IMEditMediaHelper$saveMediaToAlbum$1;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.batchoperation.send.BatchSendComponent;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.download.IDownloadVideoService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.ui.PublishFailBannerView;
import com.ss.android.ugc.aweme.story.shootvideo.send.IMStoryPublisher;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarUploadSlotItem;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ACallableS109S0200000_12 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object call$12(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        return ((H5UploadFileMethod) aCallableS109S0200000_12.l0).lambda$postSensitiveData$8((File) aCallableS109S0200000_12.l1);
    }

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
            default:
                return null;
        }
    }

    public static final Object call$10(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        ((Function1) aCallableS109S0200000_12.l0).invoke(null);
        ((C501440Jel) aCallableS109S0200000_12.l1).LIZ = true;
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        BaseCommonJavaMethod.IReturn iReturn = (BaseCommonJavaMethod.IReturn) aCallableS109S0200000_12.l0;
        Map map = (Map) aCallableS109S0200000_12.l1;
        Intrinsics.checkNotNull(map, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
        iReturn.onSuccess(new JSONObject(map));
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        C536730Kua c536730Kua = (C536730Kua) aCallableS109S0200000_12.l0;
        File file = (File) aCallableS109S0200000_12.l1;
        c536730Kua.getClass();
        C0I8P.LIZ(file, new C536780Kuf(c536730Kua));
        return null;
    }

    public static final Object call$14(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        C536860Kun c536860Kun = (C536860Kun) aCallableS109S0200000_12.l0;
        File file = (File) aCallableS109S0200000_12.l1;
        c536860Kun.getClass();
        C0I8P.LIZ(file, new C536930Kuu(c536860Kun));
        return null;
    }

    public static final Object call$18(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        ((IExternalService) aCallableS109S0200000_12.l0).publishService().initCheckPointService((Context) aCallableS109S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$19(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        C520900KOf c520900KOf = (C520900KOf) aCallableS109S0200000_12.l0;
        String str = ((C520480KMp) aCallableS109S0200000_12.l1).LIZIZ;
        if (str == null) {
            str = "";
        }
        c520900KOf.getClass();
        return C520900KOf.LIZIZ(str, false).getResult();
    }

    public static final Object call$20(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        final AwemeDraft awemeDraftQueryFirstNormalDraft = ((IAVDraftService) aCallableS109S0200000_12.l0).queryFirstNormalDraft();
        final PostDraftComponent postDraftComponent = (PostDraftComponent) aCallableS109S0200000_12.l1;
        Worker.postMain(new Runnable() { // from class: X.0L9u
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                AwemeDraft awemeDraft = awemeDraftQueryFirstNormalDraft;
                if (awemeDraft == null) {
                    postDraftComponent.LJIIJ();
                    InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) postDraftComponent.LIZJ(InterfaceC19307810Yv.class);
                    if (interfaceC19307810Yv != null) {
                        interfaceC19307810Yv.zh();
                        return;
                    }
                    return;
                }
                postDraftComponent.LJIILJJIL(awemeDraft, false);
            }
        });
        return null;
    }

    public static final Object call$21(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        IPreLoadService iPreLoadService = (IPreLoadService) StandardServiceManager.INSTANCE.get(IPreLoadService.class);
        if (iPreLoadService != null) {
            IPreLoadService.DefaultImpls.preload$default(iPreLoadService, (PreloadConfig) aCallableS109S0200000_12.l0, null, (Function2) aCallableS109S0200000_12.l1, 2, null);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$24(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        ((IMStoryPublisher) aCallableS109S0200000_12.l0).LIZ.setResult(7, null);
        ((IMStoryPublisher) aCallableS109S0200000_12.l0).LIZ.finish();
        Runnable runnable = (Runnable) aCallableS109S0200000_12.l1;
        if (runnable == null) {
            return null;
        }
        runnable.run();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$28(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        ((C0LBI) aCallableS109S0200000_12.l0).LIZJ((Drawable) ((Ref.ObjectRef) aCallableS109S0200000_12.l1).element);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        C536980Kuz c536980Kuz = (C536980Kuz) aCallableS109S0200000_12.l0;
        File file = (File) aCallableS109S0200000_12.l1;
        c536980Kuz.getClass();
        C0I8P.LIZ(file, new C537020Kv3(c536980Kuz));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$7(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        return Api.LJFF((String) ((Ref.ObjectRef) aCallableS109S0200000_12.l0).element, 20971520, ((UploadBusinessLicenseBulletMethod) aCallableS109S0200000_12.l1).d, AvatarUri.class, "data", null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object call$8(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        return Api.LJFF((String) ((Ref.ObjectRef) aCallableS109S0200000_12.l0).element, 20971520, ((UploadBusinessLicenseMethod) aCallableS109S0200000_12.l1).d, AvatarUri.class, "data", null);
    }

    public static final Object call$0(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        List<Effect> effects = ((CategoryEffectModel) aCallableS109S0200000_12.l0).getEffects();
        InterfaceC708950Rkg interfaceC708950Rkg = (InterfaceC708950Rkg) aCallableS109S0200000_12.l1;
        Iterator<T> it = effects.iterator();
        while (it.hasNext()) {
            interfaceC708950Rkg.LIZJ((Effect) it.next(), false);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) aCallableS109S0200000_12.l0).iterator();
        while (it.hasNext()) {
            IMBaseSession iMBaseSessionLJJIJIIJIL = C1754270vdu.LJI().LJJIJIIJIL((Conversation) it.next(), "BatchSendComponent", true);
            if (iMBaseSessionLJJIJIIJIL != null) {
                arrayList.add(iMBaseSessionLJJIJIIJIL);
            }
        }
        Collections.sort(arrayList, ((BatchSendComponent) aCallableS109S0200000_12.l1).g);
        return arrayList;
    }

    public static final Object call$2(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        String fileLocalUriPath = ((MediaModel) aCallableS109S0200000_12.l0).getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(fileLocalUriPath);
        if (vEVideoFileInfoLIZIZ != null) {
            AlbumExtensionKt.LJJ((MediaModel) aCallableS109S0200000_12.l0, vEVideoFileInfoLIZIZ);
            ((Ref.IntRef) aCallableS109S0200000_12.l1).element = vEVideoFileInfoLIZIZ.codec;
            return 0;
        }
        return -1;
    }

    public static final Object call$23(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        List<Effect> effects = ((CategoryEffectModel) aCallableS109S0200000_12.l0).getEffects();
        InterfaceC708950Rkg interfaceC708950Rkg = (InterfaceC708950Rkg) aCallableS109S0200000_12.l1;
        Iterator<T> it = effects.iterator();
        while (it.hasNext()) {
            interfaceC708950Rkg.LIZJ((Effect) it.next(), false);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$25(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        PublishVideoJumpActivity publishVideoJumpActivity = (PublishVideoJumpActivity) aCallableS109S0200000_12.l0;
        IExternalService iExternalService = (IExternalService) aCallableS109S0200000_12.l1;
        publishVideoJumpActivity.getClass();
        IDownloadVideoService iDownloadVideoServiceDownloadVideoService = iExternalService.downloadVideoService();
        if (!TextUtils.isEmpty(publishVideoJumpActivity.I) && iDownloadVideoServiceDownloadVideoService.isFileReady(publishVideoJumpActivity.I)) {
            String localPath = iDownloadVideoServiceDownloadVideoService.getLocalPath(publishVideoJumpActivity.I);
            if (!TextUtils.isEmpty(localPath) && FileHelper.LIZ(localPath)) {
                return localPath;
            }
            return null;
        }
        return null;
    }

    public static final Object call$3(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        String fileLocalUriPath = ((MediaModel) aCallableS109S0200000_12.l0).getFileLocalUriPath();
        Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZIZ = C720260S6z.LIZIZ(fileLocalUriPath);
        if (vEVideoFileInfoLIZIZ != null) {
            AlbumExtensionKt.LJJ((MediaModel) aCallableS109S0200000_12.l0, vEVideoFileInfoLIZIZ);
            ((Ref.IntRef) aCallableS109S0200000_12.l1).element = vEVideoFileInfoLIZIZ.codec;
            return 0;
        }
        return -1;
    }

    public static final Object call$1(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        List<MediaModel> list = (List) aCallableS109S0200000_12.l0;
        Intrinsics.checkNotNull(list);
        C0RJA c0rja = (C0RJA) aCallableS109S0200000_12.l1;
        for (MediaModel mediaModel : list) {
            if (mediaModel.getType() == 4) {
                if (((LinkedHashMap) c0rja.l).get(mediaModel.getFileLocalUriPath()) != null) {
                    return ((LinkedHashMap) c0rja.l).get(mediaModel.getFileLocalUriPath());
                }
                return VEUtils.getVideoFileInfo(mediaModel.getFileLocalUriPath());
            }
        }
        return null;
    }

    public static final Object call$17(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        for (C1865580yXR c1865580yXR : (List) aCallableS109S0200000_12.l0) {
            int iIndexOf = ((C1865570yXQ) aCallableS109S0200000_12.l1).mItems.indexOf(c1865580yXR);
            if (iIndexOf < 0) {
                ((C1865570yXQ) aCallableS109S0200000_12.l1).mItems.add(c1865580yXR);
                ((C1865570yXQ) aCallableS109S0200000_12.l1).y.add(c1865580yXR.LIZIZ());
            } else {
                ((C1865570yXQ) aCallableS109S0200000_12.l1).mItems.set(iIndexOf, c1865580yXR);
            }
        }
        List<T> list = ((C1865570yXQ) aCallableS109S0200000_12.l1).mItems;
        Intrinsics.checkNotNullExpressionValue(list, "access$getMItems$p$s159178911(...)");
        CollectionsKt__MutableCollectionsJVMKt.sort(list);
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        ArrayList arrayList = new ArrayList(2);
        int size = ((List) aCallableS109S0200000_12.l0).size();
        for (int i = 0; i < size; i++) {
            MediaModel mediaModel = (MediaModel) ((List) aCallableS109S0200000_12.l0).get(i);
            if (mediaModel != null) {
                String fileLocalUriPath = mediaModel.getFileLocalUriPath();
                Intrinsics.checkNotNullExpressionValue(fileLocalUriPath, "getFileLocalUriPath(...)");
                arrayList.add(fileLocalUriPath);
            }
            if (arrayList.size() >= 2) {
                break;
            }
        }
        Keva.getRepo("repo_album_cover_cache").storeStringArray("key_album_cover_cache", (String[]) arrayList.toArray(new String[0]));
        ((RecordDockBarUploadSlotItem) aCallableS109S0200000_12.l1).o = false;
        return Unit.INSTANCE;
    }

    public static final Object call$29(final ACallableS109S0200000_12 aCallableS109S0200000_12) {
        final String externalStorageDirectory;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
            sb.append(".png");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("/Camera");
            sb2.append(File.separator);
            sb2.append(strRelease);
            externalStorageDirectory = UGFileUtilsKt.getExternalStorageDirectory(StringBuilderCache.release(sb2), true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fre1.FreeFlowCardPhoto$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!UGFileUtilsKt.saveBitmap((Bitmap) aCallableS109S0200000_12.l0, externalStorageDirectory, UGPermissionsCert.LIZ.getProviderQrcodeCert())) {
            externalStorageDirectory = "";
        }
        Worker.postMain(new Runnable() { // from class: X.0L6S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!TextUtils.isEmpty(externalStorageDirectory)) {
                    AhaUtil.Companion.getClass();
                    File file = new File(externalStorageDirectory);
                    Application application = C440190H7u.LIZ;
                    if (application != null && file.exists()) {
                        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                        intent.setData(Uri.fromFile(file));
                        application.sendBroadcast(intent);
                    }
                    C0L6T c0l6t = (C0L6T) this.b.l1;
                    if (c0l6t != null) {
                        c0l6t.LIZ(externalStorageDirectory);
                        return;
                    }
                    return;
                }
                C0L6T c0l6t2 = (C0L6T) this.b.l1;
                if (c0l6t2 == null) {
                    return;
                }
                c0l6t2.LIZIZ();
            }
        });
        return null;
    }

    public static final Object call$4(final ACallableS109S0200000_12 aCallableS109S0200000_12) {
        final CountDownLatch countDownLatch = new CountDownLatch(((List) aCallableS109S0200000_12.l0).size());
        final String[] strArr = new String[((List) aCallableS109S0200000_12.l0).size()];
        final int i = 0;
        for (final String str : (List) aCallableS109S0200000_12.l0) {
            strArr[i] = str;
            ThreadPoolHelper.getBackgroundExecutor().submit(new Runnable() { // from class: X.0Kv8
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:34:0x0190  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 410
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC537070Kv8.run():void");
                }
            });
            i++;
        }
        if (!countDownLatch.await(60L, TimeUnit.SECONDS)) {
            ALog.e("HostUploadMultiFileAbility", "convertHeicImageFormat time out!");
        }
        return Arrays.asList(strArr);
    }

    public static final Object call$22(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        Bitmap bitmap = (Bitmap) aCallableS109S0200000_12.l0;
        ((PublishFailBannerView) aCallableS109S0200000_12.l1).getClass();
        int iDip2Px = (int) UIUtils.dip2Px(C2317371Fga.LIZ, 42);
        ((PublishFailBannerView) aCallableS109S0200000_12.l1).getClass();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, iDip2Px, (int) UIUtils.dip2Px(C2317371Fga.LIZ, 56), true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
        ((PublishFailBannerView) aCallableS109S0200000_12.l1).getClass();
        float fDip2Px = (int) UIUtils.dip2Px(C2317371Fga.LIZ, 4);
        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight(), Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, fDip2Px, fDip2Px, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, rect, rect, paint);
        final PublishFailBannerView publishFailBannerView = (PublishFailBannerView) aCallableS109S0200000_12.l1;
        TimonTransmit.android_view_View_post(publishFailBannerView.LJII, new Runnable() { // from class: X.0L2h
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                publishFailBannerView.LJII.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
        });
        ((Bitmap) aCallableS109S0200000_12.l0).recycle();
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x009a  */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, android.graphics.drawable.BitmapDrawable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$27(Y.ACallableS109S0200000_12 r8) {
        /*
            java.lang.Object r0 = r8.l0
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = (com.ss.android.socialbase.downloader.model.DownloadInfo) r0
            if (r0 == 0) goto L26
            java.lang.String r0 = r0.getTargetFilePath()
            if (r0 == 0) goto L26
            java.io.File r2 = new java.io.File
            r2.<init>(r0)
        L11:
            java.lang.String r6 = "ShareCoinTaskDownloadListener"
            if (r2 == 0) goto L9a
            java.lang.Object r4 = r8.l1
            X.0LBI r4 = (X.C0LBI) r4
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "file is not null"
            r1.i(r6, r0)
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            goto L28
        L26:
            r2 = 0
            goto L11
        L28:
            android.graphics.BitmapFactory$Options r1 = new android.graphics.BitmapFactory$Options     // Catch: java.io.FileNotFoundException -> L5c
            r1.<init>()     // Catch: java.io.FileNotFoundException -> L5c
            r0 = 1
            r1.inScaled = r0     // Catch: java.io.FileNotFoundException -> L5c
            android.content.Context r0 = com.bytedance.android.ug.UGFileUtilsKt.getContext()     // Catch: java.io.FileNotFoundException -> L5c
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.io.FileNotFoundException -> L5c
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.io.FileNotFoundException -> L5c
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()     // Catch: java.io.FileNotFoundException -> L5c
            int r0 = r0.densityDpi     // Catch: java.io.FileNotFoundException -> L5c
            r1.inDensity = r0     // Catch: java.io.FileNotFoundException -> L5c
            java.lang.String r0 = r2.getPath()     // Catch: java.io.FileNotFoundException -> L5c
            android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(r0, r1)     // Catch: java.io.FileNotFoundException -> L5c
            android.graphics.drawable.BitmapDrawable r1 = new android.graphics.drawable.BitmapDrawable     // Catch: java.io.FileNotFoundException -> L5c
            android.content.Context r0 = com.bytedance.android.ug.UGFileUtilsKt.getContext()     // Catch: java.io.FileNotFoundException -> L5c
            android.content.res.Resources r0 = r0.getResources()     // Catch: java.io.FileNotFoundException -> L5c
            r1.<init>(r0, r2)     // Catch: java.io.FileNotFoundException -> L5c
            r3.element = r1     // Catch: java.io.FileNotFoundException -> L5c
            goto L89
        L5c:
            r7 = move-exception
            java.lang.String r5 = "c.s.a.u.cam.coi.ta.com.ShareCoinTaskDownloadListener$onSuccessed$1"
            java.lang.String r2 = "cal"
            java.lang.String r1 = "java/io/FileNotFoundException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r5, r2, r1, r0)
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "file read err: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r6, r0)
            Y.ACallableS399S0100000_12 r1 = new Y.ACallableS399S0100000_12
            r0 = 47
            r1.<init>(r4, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task.call(r1, r0)
        L89:
            T r0 = r3.element
            if (r0 == 0) goto L9a
            Y.ACallableS109S0200000_12 r1 = new Y.ACallableS109S0200000_12
            r0 = 28
            r1.<init>(r3, r4, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task.call(r1, r0)
            goto Lb1
        L9a:
            com.ss.android.ugc.campaign.log.CampaignLogger r1 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.String r0 = "ShareCoinTaskDownloadListener on file null"
            r1.i(r6, r0)
            Y.ACallableS399S0100000_12 r2 = new Y.ACallableS399S0100000_12
            java.lang.Object r1 = r8.l1
            X.0LBI r1 = (X.C0LBI) r1
            r0 = 48
            r2.<init>(r1, r0)
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
            bolts.Task.call(r2, r0)
        Lb1:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS109S0200000_12.call$27(Y.ACallableS109S0200000_12):java.lang.Object");
    }

    public static final Object call$6(ACallableS109S0200000_12 aCallableS109S0200000_12) throws Throwable {
        int iIntValue;
        String strExecutePost;
        ContentResolver contentResolver;
        InputStream inputStreamOpenInputStream;
        Integer intOrNull;
        C535670Kss c535670Kss = (C535670Kss) aCallableS109S0200000_12.l0;
        String str = C535670Kss.k;
        String url = C535670Kss.k;
        Uri uri = (Uri) aCallableS109S0200000_12.l1;
        String str2 = c535670Kss.b;
        if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        c535670Kss.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            Context context = c535670Kss.a;
            if (context != null && (contentResolver = context.getContentResolver()) != null && (inputStreamOpenInputStream = contentResolver.openInputStream(uri)) != null) {
                C1A6S c1a6s = new C1A6S();
                long jAvailable = inputStreamOpenInputStream.available();
                String path = uri.getPath();
                if (jAvailable <= 2147483647L) {
                    int i = (int) jAvailable;
                    byte[] bArr = new byte[i];
                    int i2 = 0;
                    while (i2 < i) {
                        int i3 = inputStreamOpenInputStream.read(bArr, i2, i - i2);
                        if (i3 < 0) {
                            break;
                        }
                        i2 += i3;
                    }
                    if (i2 >= i) {
                        inputStreamOpenInputStream.close();
                        c1a6s.LIZ("file", path, bArr);
                        strExecutePost = NetworkUtils.executePost(0, iIntValue, url, c1a6s);
                    } else {
                        throw new IOException("Could not completely read file ");
                    }
                } else {
                    throw new IOException("File is too large");
                }
            } else {
                strExecutePost = null;
            }
            Object objLJIIIIZZ = Api.LJIIIIZZ(strExecutePost, C535690Ksu.LIZ, "", url);
            Intrinsics.checkNotNullExpressionValue(objLJIIIIZZ, "processResponse(...)");
            return objLJIIIIZZ;
        }
        throw new IOException();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$9(Y.ACallableS109S0200000_12 r7) {
        /*
            java.lang.Object r2 = r7.l0
            com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity r2 = (com.ss.android.ugc.aweme.enterprise.certification.UploadBusinessLicenseActivity) r2
            java.lang.Object r6 = r7.l1
            android.net.Uri r6 = (android.net.Uri) r6
            boolean r0 = r2.x     // Catch: java.lang.Throwable -> L8e
            if (r0 == 0) goto L23
            android.content.ContentResolver r3 = r2.getContentResolver()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "getContentResolver(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)     // Catch: java.lang.Throwable -> L8e
            android.webkit.MimeTypeMap r1 = android.webkit.MimeTypeMap.getSingleton()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = r3.getType(r6)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r7 = r1.getExtensionFromMimeType(r0)     // Catch: java.lang.Throwable -> L8e
            if (r7 != 0) goto L25
        L23:
            java.lang.String r7 = "jpg"
        L25:
            bytedance.io.BdFile r4 = new bytedance.io.BdFile     // Catch: java.lang.Throwable -> L8e
            java.lang.String r5 = "y+2T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZS46vS"
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = java.io.File.separator     // Catch: java.lang.Throwable -> L8e
            r3.append(r0)     // Catch: java.lang.Throwable -> L8e
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L8e
            r3.append(r0)     // Catch: java.lang.Throwable -> L8e
            r0 = 46
            r3.append(r0)     // Catch: java.lang.Throwable -> L8e
            r3.append(r7)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)     // Catch: java.lang.Throwable -> L8e
            r4.<init>(r5, r0)     // Catch: java.lang.Throwable -> L8e
            bytedance.io.BdFile r0 = r4.getParentFile()     // Catch: java.lang.Throwable -> L8e
            boolean r0 = r0.exists()     // Catch: java.lang.Throwable -> L8e
            if (r0 != 0) goto L59
            bytedance.io.BdFile r0 = r4.getParentFile()     // Catch: java.lang.Throwable -> L8e
            r0.mkdirs()     // Catch: java.lang.Throwable -> L8e
        L59:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE     // Catch: java.lang.Throwable -> L8e
            android.content.Context r0 = r0.getApplicationContext()     // Catch: java.lang.Throwable -> L8e
            android.content.ContentResolver r0 = r0.getContentResolver()     // Catch: java.lang.Throwable -> L8e
            java.io.InputStream r1 = r0.openInputStream(r6)     // Catch: java.lang.Throwable -> L8e
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L8e
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L8e
            bytedance.io.BdFileSystem.LJ(r1, r0)     // Catch: java.lang.Throwable -> L8e
            java.lang.String r1 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L8e
            java.lang.String r0 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L8e
            r2.f = r1     // Catch: java.lang.Throwable -> L8e
            r0 = 4
            r2.n = r0     // Catch: java.lang.Throwable -> L8e
            Y.ACallableS399S0100000_12 r1 = new Y.ACallableS399S0100000_12     // Catch: java.lang.Throwable -> L8e
            r0 = 13
            r1.<init>(r2, r0)     // Catch: java.lang.Throwable -> L8e
            java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR     // Catch: java.lang.Throwable -> L8e
            bolts.Task r0 = bolts.Task.call(r1, r0)     // Catch: java.lang.Throwable -> L8e
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L8e
            goto La1
        L8e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.en.cer11.UploadBusinessLicenseActivity$onActivityResult$1"
            java.lang.String r2 = "call-xLWZpok"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La1:
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS109S0200000_12.call$9(Y.ACallableS109S0200000_12):java.lang.Object");
    }

    public static final Object call$15(ACallableS109S0200000_12 aCallableS109S0200000_12) {
        Pair pair;
        C515750K4k c515750K4k = (C515750K4k) aCallableS109S0200000_12.l0;
        if (c515750K4k.LIZJ) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            if (platformAbility.getAvTools().LJII()) {
                C515750K4k c515750K4k2 = (C515750K4k) aCallableS109S0200000_12.l0;
                String str = c515750K4k2.LIZLLL;
                String str2 = c515750K4k2.LJ;
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveLivePhotoToAlbum start livePhotoImagePath ");
                sb.append(str);
                sb.append(" livePhotoVideoPath ");
                sb.append(str2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (C1900090zR6.LIZ(str) && C1900090zR6.LIZ(str2)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C0KV4.LIZ);
                    sb2.append("decode_live_photo_");
                    sb2.append(System.currentTimeMillis());
                    String strRelease = StringBuilderCache.release(sb2);
                    C515730K4i c515730K4iLIZ = C515740K4j.LIZ(str, str2, strRelease);
                    boolean z = c515730K4iLIZ.LIZIZ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("saveLivePhotoToAlbum hasSaveToAlbum ");
                    sb3.append(z);
                    sb3.append(" encodeLivePhoto result ");
                    sb3.append(c515730K4iLIZ);
                    sb3.append(" checkFileExists ");
                    sb3.append(C1900090zR6.LIZ(strRelease));
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                    String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) c515730K4iLIZ.LIZ);
                    if (!z) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("DOUYIN_LP_");
                        sb4.append(System.currentTimeMillis());
                        StringBuilderCache.release(sb4);
                        InterfaceC1745160vPD avTools = platformAbility.getAvTools();
                        Context contextLIZJ = C1740710vI2.LIZJ();
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("DOUYIN_LP_");
                        sb5.append(System.currentTimeMillis());
                        Uri uriLIZLLL = avTools.LIZLLL(contextLIZJ, str3, StringBuilderCache.release(sb5), null, null);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("saveLivePhotoToAlbum saveToAlbum uri ");
                        sb6.append(uriLIZLLL);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb6), null);
                    }
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("saveLivePhotoToAlbum livePhotoImagePath !checkFileExists ");
                    sb7.append(str);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb7), null);
                }
            } else {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "saveImMediaToAlbum !deviceSupportLivePhoto save fail", null);
            }
        } else {
            Activity activity = (Activity) aCallableS109S0200000_12.l1;
            if (!C1900090zR6.LIZ(c515750K4k.LIZ)) {
                IMLog2.LJIIJ(IMModuleTag.IM_MEDIA, "saveMediaToAlbum !checkFileExists", null);
            } else {
                if (c515750K4k.LIZIZ) {
                    pair = TuplesKt.to(TimonMediaType.VIDEO, "bpea-im_video_detail_save_to_local");
                } else {
                    pair = TuplesKt.to(TimonMediaType.IMAGE, "bpea-im_image_detail_save_to_local");
                }
                String str4 = c515750K4k.LIZ;
                if (str4 == null) {
                    str4 = "";
                }
                C537410Kvg.LIZ(str4, activity, (TimonMediaType) pair.getFirst(), (String) pair.getSecond(), (IMEditMediaHelper$saveMediaToAlbum$1) new Function1<Triple<? extends Boolean, ? extends String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.helper.IMEditMediaHelper$saveMediaToAlbum$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Triple<? extends Boolean, ? extends String, ? extends String> triple) {
                        Triple<? extends Boolean, ? extends String, ? extends String> it = triple;
                        Intrinsics.checkNotNullParameter(it, "it");
                        boolean zBooleanValue = it.getFirst().booleanValue();
                        String second = it.getSecond();
                        String third = it.getThird();
                        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("saveMediaToAlbum result isSuc ");
                        sb8.append(zBooleanValue);
                        sb8.append(" msg ");
                        sb8.append(second);
                        sb8.append(" newPath ");
                        sb8.append(third);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb8), null);
                        return Unit.INSTANCE;
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public ACallableS109S0200000_12(C515750K4k c515750K4k, int i) {
        this.$t = i;
        this.l0 = c515750K4k;
        this.l1 = null;
    }

    public ACallableS109S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
