package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.ShootTogetherPageText;
import com.ss.android.ugc.aweme.im.ShootTogetherStepData;
import com.ss.android.ugc.aweme.im.business.mangguo.MangguoNetpi;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.UploadManager;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.comment.ImCommentReplyDialog;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.RecognizeSenseExerciseUploadResponse;
import com.ss.android.ugc.aweme.im.service.model.SenseExercisePicEnum;
import com.ss.android.ugc.aweme.im.service.service.IExternalMessageService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.FacialGuessCardData;
import com.ss.android.ugc.aweme.im.setting.FacialGuessMessageCard;
import com.ss.android.ugc.aweme.im.setting.SpringFacialSettings;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.tools.infini.flow.IMShootTogetherFlowControl$doNextAction$1;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18pP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21444818pP extends C1745470vPi implements IExternalMessageService {
    public static final C21444818pP LIZIZ = new C21444818pP();

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final void LIZLLL() {
        C1856250yIO.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final boolean LIZ() {
        return C1754270vdu.LJI().LIZ();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final boolean LJI() {
        return SpringFacialSettings.LIZ().getFixGlobalEnable();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final boolean LJIL() {
        return SpringFacialSettings.LIZ().getNleDestroyInMainThread();
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final Observable<RecognizeSenseExerciseUploadResponse> LJIIIZ(C504640Jjv request) {
        Intrinsics.checkNotNullParameter(request, "request");
        MangguoNetpi mangguoNetpi = C533370KpA.LIZ;
        IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generateExercise api");
        MangguoNetpi mangguoNetpi2 = C533370KpA.LIZ;
        sb.append(mangguoNetpi2.hashCode());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Observable<RecognizeSenseExerciseUploadResponse> observableObserveOn = mangguoNetpi2.generateExercise(request).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final void launchShootTogether(ShootTogetherEntryData data) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(data, "data");
        EventBusWrapper.post(new C0CVU(data.getConversationId()));
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        if ((validTopActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) validTopActivity) != null) {
            C0MHB c0mhb = new C0MHB(fragmentActivity);
            c0mhb.LIZIZ = data.getEnterFrom();
            c0mhb.LIZJ = data.getEnterMethod();
            c0mhb.LJ = data.getConversationId();
            new C0MHL(c0mhb).LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final Triple<String, String, String> getShootTogetherAgainText(boolean z) {
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        String str = "";
        if (z) {
            C2405581IzZ c2405581IzZ = (C2405581IzZ) ShootTogetherHelper.LJI().getFirst();
            String strLJIJJLI = c2405581IzZ.LJIJJLI();
            if (strLJIJJLI == null) {
                strLJIJJLI = "";
            }
            String strLJIJI = c2405581IzZ.LJIJI();
            if (strLJIJI == null) {
                strLJIJI = "";
            }
            String strLJIJJ = c2405581IzZ.LJIJJ();
            if (strLJIJJ != null) {
                str = strLJIJJ;
            }
            return new Triple<>(strLJIJJLI, strLJIJI, str);
        }
        C2405591Iza c2405591Iza = (C2405591Iza) ShootTogetherHelper.LJI().getSecond();
        String strLJIJJLI2 = c2405591Iza.LJIJJLI();
        if (strLJIJJLI2 == null) {
            strLJIJJLI2 = "";
        }
        String strLJIJI2 = c2405591Iza.LJIJI();
        if (strLJIJI2 == null) {
            strLJIJI2 = "";
        }
        String strLJIJJ2 = c2405591Iza.LJIJJ();
        if (strLJIJJ2 != null) {
            str = strLJIJJ2;
        }
        return new Triple<>(strLJIJJLI2, strLJIJI2, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final Pair<String, String> getShootTogetherBtnText(boolean z) {
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        String str = "";
        if (z) {
            C2405581IzZ c2405581IzZ = (C2405581IzZ) ShootTogetherHelper.LJI().getFirst();
            String strLJIJ = c2405581IzZ.LJIJ();
            if (strLJIJ == null) {
                strLJIJ = "";
            }
            String strLJIIZILJ = c2405581IzZ.LJIIZILJ();
            if (strLJIIZILJ != null) {
                str = strLJIIZILJ;
            }
            return new Pair<>(strLJIJ, str);
        }
        C2405591Iza c2405591Iza = (C2405591Iza) ShootTogetherHelper.LJI().getSecond();
        String strLJIJ2 = c2405591Iza.LJIJ();
        if (strLJIJ2 == null) {
            strLJIJ2 = "";
        }
        String strLJIIZILJ2 = c2405591Iza.LJIIZILJ();
        if (strLJIIZILJ2 != null) {
            str = strLJIIZILJ2;
        }
        return new Pair<>(strLJIJ2, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final ShootTogetherPageText getShootTogetherPageText(boolean z) {
        ShootTogetherHelper shootTogetherHelper = ShootTogetherHelper.LIZ;
        String str = "";
        if (z) {
            C2405581IzZ c2405581IzZ = (C2405581IzZ) ShootTogetherHelper.LJI().getFirst();
            String strLJIILLIIL = c2405581IzZ.LJIILLIIL();
            if (strLJIILLIIL == null) {
                strLJIILLIIL = "";
            }
            String strLJIILJJIL = c2405581IzZ.LJIILJJIL();
            if (strLJIILJJIL == null) {
                strLJIILJJIL = "";
            }
            String strLJIILL = c2405581IzZ.LJIILL();
            if (strLJIILL == null) {
                strLJIILL = "";
            }
            String strLJIIJJI = c2405581IzZ.LJIIJJI();
            if (strLJIIJJI == null) {
                strLJIIJJI = "";
            }
            String strLJIILIIL = c2405581IzZ.LJIILIIL();
            if (strLJIILIIL == null) {
                strLJIILIIL = "";
            }
            String strLJIIL = c2405581IzZ.LJIIL();
            if (strLJIIL != null) {
                str = strLJIIL;
            }
            return new ShootTogetherPageText(strLJIILLIIL, strLJIILJJIL, strLJIILL, strLJIIJJI, strLJIILIIL, str);
        }
        C2405591Iza c2405591Iza = (C2405591Iza) ShootTogetherHelper.LJI().getSecond();
        String strLJIILLIIL2 = c2405591Iza.LJIILLIIL();
        if (strLJIILLIIL2 == null) {
            strLJIILLIIL2 = "";
        }
        String strLJIILJJIL2 = c2405591Iza.LJIILJJIL();
        if (strLJIILJJIL2 == null) {
            strLJIILJJIL2 = "";
        }
        String strLJIILL2 = c2405591Iza.LJIILL();
        if (strLJIILL2 == null) {
            strLJIILL2 = "";
        }
        String strLJIIJJI2 = c2405591Iza.LJIIJJI();
        if (strLJIIJJI2 == null) {
            strLJIIJJI2 = "";
        }
        String strLJIILIIL2 = c2405591Iza.LJIILIIL();
        if (strLJIILIIL2 == null) {
            strLJIILIIL2 = "";
        }
        String strLJIIL2 = c2405591Iza.LJIIL();
        if (strLJIIL2 != null) {
            str = strLJIIL2;
        }
        return new ShootTogetherPageText(strLJIILLIIL2, strLJIILJJIL2, strLJIILL2, strLJIIJJI2, strLJIILIIL2, str);
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final void LJIIIIZZ(Context context, AmeBaseFragment ameBaseFragment) {
        InterfaceC1754870ves interfaceC1754870vesLJL = C1754270vdu.LIZIZ().LJL(context);
        if (interfaceC1754870vesLJL != null) {
            interfaceC1754870vesLJL.AS(null, "notice_fragment", ameBaseFragment);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final ImCommentReplyDialog LJIJ(Context context, C0MPG imComment) {
        Intrinsics.checkNotNullParameter(imComment, "imComment");
        C15OV c15ov = new C15OV(context);
        c15ov.LIZIZ = imComment;
        c15ov.LIZLLL = new C1744290vNo(context, imComment);
        c15ov.LIZJ = new C0BC3() { // from class: X.18pQ
            @Override // X.C0BC3
            public final void LIZ(String str) {
            }
        };
        ImCommentReplyDialog imCommentReplyDialog = new ImCommentReplyDialog(c15ov, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(imCommentReplyDialog);
        return imCommentReplyDialog;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final void LJIJJ(final ImEditOutData data, final IMShootTogetherFlowControl$doNextAction$1 callback) {
        EncryptUrlModel encryptUrlModel;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start uploading images: ");
        sb.append(data.getLocalPath());
        ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb));
        final long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC558330LoK interfaceC558330LoK = new InterfaceC558330LoK() { // from class: X.0vPH
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                Long l;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Uploaded failed: ");
                sb2.append(c558620Lon);
                ShootTogetherHelper.LJIILL(StringBuilderCache.release(sb2));
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                InterfaceC683850QlI interfaceC683850QlI = callback;
                String str = null;
                if (c558620Lon != null) {
                    l = c558620Lon.LIZIZ;
                    str = c558620Lon.LIZJ;
                } else {
                    l = null;
                }
                interfaceC683850QlI.uploadCallback(new ShootTogetherStepData(false, jCurrentTimeMillis2, l, str, null, 48));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                ImEditOutData imEditOutData = data;
                eventMapBuilderNewBuilder.appendParam("upload_duration", jCurrentTimeMillis2);
                eventMapBuilderNewBuilder.appendParam("upload_type", "tt_uploader");
                eventMapBuilderNewBuilder.appendParam("log_extra", imEditOutData.getLocalPath());
                eventMapBuilderNewBuilder.appendParam("is_success", 0);
                if (c558620Lon != null) {
                    eventMapBuilderNewBuilder.appendParam("error_stage", c558620Lon.LIZ);
                    eventMapBuilderNewBuilder.appendParam("error_code", c558620Lon.LIZIZ);
                    eventMapBuilderNewBuilder.appendParam("error_msg", c558620Lon.LIZJ);
                    eventMapBuilderNewBuilder.appendParam("error_source", c558620Lon.LIZLLL);
                }
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                LIZLLL(imEditOutData, eventMapBuilderNewBuilder);
            }

            public static void LIZLLL(ImEditOutData data2, EventMapBuilder builder) {
                Intrinsics.checkNotNullParameter(data2, "data");
                Intrinsics.checkNotNullParameter(builder, "builder");
                ShootTogetherEntryData shootTogetherEntryData = data2.getShootTogetherEntryData();
                Intrinsics.checkNotNull(shootTogetherEntryData);
                builder.appendParam("conversation_id", shootTogetherEntryData.getConversationId());
                builder.appendParam("origin_size", Double.valueOf(C1900090zR6.LJIIJJI(data2.getLocalPath())));
                builder.appendParam("file_type", "pic");
                builder.appendParam("real_message_type", 153);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_file_upload", builder.builder(), "com.ss.android.ugc.aweme.im.sdk.service.ImMessageServiceExtImpl", "com.ss.android.ugc.aweme.im.sdk.service.ImMessageServiceExtImpl$onUploadImage$uploadCallback$1", "reportMob", "(Lcom/ss/android/ugc/aweme/im/camera/ImEditOutData;Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
            }

            @Override // X.InterfaceC558330LoK
            public final void LJIILL(UrlModel urlModel, String str, boolean z) {
                long jCurrentTimeMillis2;
                String str2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Uploaded successful: ");
                sb2.append(str);
                sb2.append(" : ");
                sb2.append(urlModel);
                sb2.append(" : ");
                sb2.append(z);
                ShootTogetherHelper.LJIILLIIL(StringBuilderCache.release(sb2));
                if (z) {
                    jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                } else {
                    jCurrentTimeMillis2 = 0;
                }
                if (!(urlModel instanceof EncryptUrlModel)) {
                    callback.uploadCallback(new ShootTogetherStepData(false, jCurrentTimeMillis2, null, null, null, 60));
                    return;
                }
                callback.uploadCallback(new ShootTogetherStepData(true, jCurrentTimeMillis2, null, null, urlModel, 12));
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                ImEditOutData imEditOutData = data;
                eventMapBuilderNewBuilder.appendParam("url", GsonUtil.LJIIJJI(urlModel));
                eventMapBuilderNewBuilder.appendParam("upload_duration", jCurrentTimeMillis2);
                if (z) {
                    str2 = "tt_uploader";
                } else {
                    str2 = "res_uploader";
                }
                eventMapBuilderNewBuilder.appendParam("upload_type", str2);
                eventMapBuilderNewBuilder.appendParam("is_success", 1);
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                LIZLLL(imEditOutData, eventMapBuilderNewBuilder);
            }
        };
        ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
        ImResCacheModel imResCacheModelLIZJ = C525130Kbs.LIZJ(3, Boolean.TRUE, data.getLocalPath());
        if (imResCacheModelLIZJ != null && (encryptUrlModel = imResCacheModelLIZJ.getEncryptUrlModel()) != null) {
            interfaceC558330LoK.LJIILL(encryptUrlModel, data.getLocalPath(), false);
        } else {
            UploadManager.LIZJ().LJI(data.getLocalPath(), 1, 3, interfaceC558330LoK, data.getLocalPath(), true, false);
        }
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0Kp3] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final void LJII(List pathList, final C542550L9m callback) {
        Intrinsics.checkNotNullParameter(pathList, "pathList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        final ?? r6 = new InterfaceC21444018pH() { // from class: X.0Kp3
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            @Override // X.InterfaceC21444018pH
            public final void LJFF() {
                C0KVC c0kvc;
                C0KVD c0kvd;
                C0KVD c0kvd2;
                IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "all completed", null);
                C0KVC c0kvc2 = objectRef.element;
                if (c0kvc2 != null && (c0kvc = objectRef2.element) != null && (c0kvd = objectRef3.element) != null && (c0kvd2 = objectRef4.element) != null) {
                    callback.LIZ(new C0KVG(true, c0kvc2, c0kvc, c0kvd, c0kvd2, 14));
                } else {
                    callback.onFail();
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                callback.onFail();
                IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Uploaded failed: ");
                sb.append(c558620Lon);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r1v5, types: [T, X.0KVD] */
            /* JADX WARN: Type inference failed for: r1v8, types: [T, X.0KVD] */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, X.0KVC] */
            /* JADX WARN: Type inference failed for: r3v2, types: [T, X.0KVC] */
            @Override // X.InterfaceC21444018pH
            public final void LJIIIZ(int i, String str, UrlModel urlModel) {
                if (urlModel instanceof EncryptUrlModel) {
                    IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Uploaded successful: ");
                    sb.append(i);
                    sb.append(" : ");
                    sb.append(str);
                    sb.append(" uri : ");
                    EncryptUrlModel encryptUrlModel = (EncryptUrlModel) urlModel;
                    sb.append(encryptUrlModel.getOid());
                    sb.append(" : ");
                    sb.append(true);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    if (i != 0) {
                        if (i == 1) {
                            objectRef2.element = new C0KVC(encryptUrlModel.getOid(), encryptUrlModel.getSkey(), encryptUrlModel.getMd5(), null, C0HNO.LIZIZ(objectRef5.element, encryptUrlModel.getMd5()));
                            objectRef4.element = new C0KVD(str, Integer.valueOf(SenseExercisePicEnum.PicOrigin.getValue()));
                            return;
                        }
                        return;
                    }
                    objectRef5.element = encryptUrlModel.getSkey();
                    objectRef.element = new C0KVC(encryptUrlModel.getOid(), encryptUrlModel.getSkey(), encryptUrlModel.getMd5(), null, C0HNO.LIZIZ(objectRef5.element, encryptUrlModel.getMd5()));
                    objectRef3.element = new C0KVD(str, Integer.valueOf(SenseExercisePicEnum.PicOrigin.getValue()));
                }
            }
        };
        UploadManager uploadManagerLIZJ = UploadManager.LIZJ();
        uploadManagerLIZJ.getClass();
        C1744840vOh c1744840vOh = new C1744840vOh();
        C1744940vOr c1744940vOr = new C1744940vOr();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ImageListUpLoad] before upload, path = ");
        sb.append(pathList);
        sb.append(" origin path = ");
        sb.append("");
        IMLog.i(StringBuilderCache.release(sb));
        Iterator it = pathList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (C1900090zR6.LIZ(str)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[ImageListUpLoad] before upload file exist, and it size = ");
                sb2.append(C1900090zR6.LJIIJJI(str));
                IMLog.i(StringBuilderCache.release(sb2));
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("uploadImageList isSendVideoCheckPic ");
        sb3.append(false);
        sb3.append(" localPath ");
        sb3.append(pathList);
        IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("uploadImageList originPath ");
        sb4.append("");
        sb4.append(" isSendRaw ");
        sb4.append(true);
        IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb4));
        uploadManagerLIZJ.LIZ.LJI(pathList, 1, c1744840vOh, c1744940vOr, new InterfaceC21443818pF() { // from class: X.18pA
            public final /* synthetic */ String a = "";
            public final /* synthetic */ int b = 1;
            public final /* synthetic */ int c = 3;

            @Override // X.InterfaceC21443818pF
            public final void LJFF() {
                InterfaceC21444018pH interfaceC21444018pH = r6;
                if (interfaceC21444018pH != null) {
                    interfaceC21444018pH.LJFF();
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
                InterfaceC21444018pH interfaceC21444018pH = r6;
                if (interfaceC21444018pH != null) {
                    interfaceC21444018pH.LIZIZ(d);
                }
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("uploadImage onError");
                sb5.append(c558620Lon);
                IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb5));
                InterfaceC21444018pH interfaceC21444018pH = r6;
                if (interfaceC21444018pH != null) {
                    interfaceC21444018pH.LIZJ(c558620Lon);
                }
            }

            @Override // X.InterfaceC21443818pF
            public final void LJIJI(int i, UrlModel urlModel, String str2) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("uploadImageList originPath ");
                sb5.append(this.a);
                sb5.append(" uploadPath ");
                sb5.append(str2);
                sb5.append(" urlModel ");
                sb5.append(urlModel);
                sb5.append(" actionType ");
                sb5.append(this.b);
                sb5.append(" saveType ");
                sb5.append(this.c);
                IMLog.i("UploadManager-im-media", StringBuilderCache.release(sb5));
                InterfaceC21444018pH interfaceC21444018pH = r6;
                if (interfaceC21444018pH != null) {
                    interfaceC21444018pH.LJIIIZ(i, str2, urlModel);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IExternalMessageService
    public final void LJIJJLI(C0KVD c0kvd, C0KVD c0kvd2, Map<String, String> map, RecognizeSenseExerciseUploadResponse serverResp, String contentSource) throws JSONException {
        String cardSchema;
        String str;
        String str2;
        List<String> urlList;
        FacialGuessCardData game;
        Intrinsics.checkNotNullParameter(serverResp, "serverResp");
        Intrinsics.checkNotNullParameter(contentSource, "contentSource");
        try {
            IMLog2.LJIIJ(IMModuleTag.RECOGNIZE_SENSE, "server response to enter hunter exercise preview page", null);
            FacialGuessMessageCard facialGuessCardData = SpringFacialSettings.LIZ().getFacialGuessCardData();
            if (facialGuessCardData != null && (game = facialGuessCardData.getGame()) != null) {
                cardSchema = game.getCardSchema();
            } else {
                cardSchema = null;
            }
            IMUser iMUserFromUser = IMUser.Companion.fromUser(PlatformAbility.LIZIZ.getAccount().getCurUser());
            UrlModel avatarThumb = iMUserFromUser.getAvatarThumb();
            if (avatarThumb != null && (urlList = avatarThumb.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0);
            } else {
                str = null;
            }
            JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(new C0KVE(new C0KVI(str, iMUserFromUser.getNickname()), c0kvd, c0kvd2));
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put("content_source", contentSource);
            if (cardSchema != null) {
                InterfaceC1747610vTA hunter = PlatformAbility.LIZIZ.getHunter();
                if (map != null) {
                    str2 = map.get("conversation_id");
                } else {
                    str2 = null;
                }
                hunter.LJFF(cardSchema, null, str2, null, FormatExtensionKtKt.toJSONString(serverResp), jSONObject, null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.se.imm17", "oppre4pag", "java/lang/Exception", ProfileManager.VERSION);
            IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openHunterPage failed: ");
            sb.append(e);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        }
    }
}
