package X;

import O.O;
import Y.ACallableS109S0200000_12;
import Y.AObjectS303S0100000_12;
import Y.AObjectS43S0201000_12;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.fe.method.upload.UploadCompressImageHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536730Kua extends AbstractC1506330pC0 implements InterfaceC539370Kyq, ActivityResultListener {
    public String A;
    public String B;
    public final WeakReference<Context> a;
    public InterfaceC537170KvI b;
    public String c;
    public String d;
    public boolean e;
    public int f;
    public boolean g;
    public boolean h;
    public boolean i;
    public List<UploadCompressImageHelper> j;
    public SparseArray<AvatarUri> k;
    public List<String> l;

    /* renamed from: m, reason: collision with root package name */
    public AtomicInteger f1628m;
    public AtomicInteger n;
    public Function0<Unit> o;
    public List<WeakHandler.IHandler> p;
    public boolean q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public long f1629t;
    public boolean u;
    public float v;
    public int w;
    public int x;
    public boolean y;
    public boolean z;

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "uploadFile";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC539370Kyq
    public final void releaseListener() {
        this.o = null;
    }

    @Override // X.InterfaceC539370Kyq
    public final void cancelMultiUpload() {
        this.b.onFailed(0, "uploadFileCancel");
        this.q = true;
    }

    public C536730Kua(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        this.c = "";
        this.v = 1.0f;
        this.y = true;
        this.a = new WeakReference<>(getContext());
    }

    public final Context LIZLLL(Context context) {
        while (context != null) {
            if (context instanceof Activity) {
                return context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                return context;
            }
        }
        return null;
    }

    public final void LJIIIIZZ(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ImageChooseUploadActivity.class);
        intent.putExtra("shouldWithCamera", this.h);
        intent.putExtra("maxSelectNum", this.f);
        intent.putExtra("enter_from", this.s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.s);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_image_choose", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "startMultiUploadActivityReal", "(Landroid/app/Activity;)V", "0");
        ImageChooseUploadActivity.f9766t = this;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Context contextLIZLLL;
        WeakReference<Context> weakReference = this.a;
        if (weakReference != null && (contextLIZLLL = LIZLLL(weakReference.get())) != null) {
            Object obj = message.obj;
            if (obj instanceof ApiServerException) {
                DmtToast.makeNegativeToast(contextLIZLLL, ((ApiServerException) obj).getErrorMsg()).show();
                this.b.onFailed(0, "uploadFileFailed");
            } else {
                if (obj instanceof AvatarUri) {
                    AvatarUri avatarUri = (AvatarUri) obj;
                    if (avatarUri != null && avatarUri.getUrlList() != null && !avatarUri.getUrlList().isEmpty()) {
                        this.b.onSuccess(LIZIZ(avatarUri.getUrlList().get(0), avatarUri.getUri()));
                        return;
                    } else {
                        this.b.onFailed(0, "uploadFileFailed");
                        return;
                    }
                }
                this.b.onFailed(0, "uploadFileFailed");
            }
        }
    }

    public final void LJII(Activity activity) {
        long j;
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "lynx_upload");
            this.B = UUID.randomUUID().toString();
            AlbumSelectState albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
            String string = "";
            long j2 = this.f1629t;
            if (j2 != 0) {
                j = j2 / 1024;
                string = activity.getString(R.string.__res_0x7f116704, C5770026r.LIZ(j2));
            } else {
                j = -1;
            }
            C681840Qi3 c681840Qi3 = new C681840Qi3(15);
            c681840Qi3.LIZIZ = this.B;
            c681840Qi3.LIZLLL = "lynx_upload";
            c681840Qi3.LIZJ = "album_upload";
            c681840Qi3.LJJIIJ(albumSelectState);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, 1);
            c681840Qi3.LJIIL(activity.getString(R.string.__res_0x7f112264, 1));
            c681840Qi3.LJIJI(j, string);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
            eventMapBuilderNewBuilder.appendParam("type", "tools");
            eventMapBuilderNewBuilder.appendParam("creation_id", this.B);
            eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
            eventMapBuilderNewBuilder.appendParam("choose_num", 1);
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi.withDialog(activity);
            AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new AObjectS43S0201000_12(activity, bundleLIZLLL, 3));
            asyncResultExecute.onSuccess(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 9));
            asyncResultExecute.onFailure(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 10));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.lyn17", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            C531730KmW.LIZ(activity, null, 10003);
        }
    }

    public final void LIZJ(Context context, String str) {
        if (context instanceof Activity) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//profile/crop");
            smartRouteBuildRoute.withParam("original_url", str);
            smartRouteBuildRoute.withParam("is_oval", false);
            smartRouteBuildRoute.withParam("rect_ratio", this.v);
            smartRouteBuildRoute.withParam("rect_margin", (int) UIUtils.dip2Px(context, 16.0f));
            smartRouteBuildRoute.withParam("extra_min_width", this.w);
            smartRouteBuildRoute.withParam("extra_min_height", this.x);
            smartRouteBuildRoute.open(10004);
        }
    }

    public final void LJI(Activity activity, PermissionResultListener permissionResultListener) {
        List listSingletonList;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            listSingletonList = Arrays.asList("android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        } else if (i >= 33) {
            listSingletonList = Collections.singletonList("android.permission.READ_MEDIA_IMAGES");
        } else {
            listSingletonList = Collections.singletonList("android.permission.READ_EXTERNAL_STORAGE");
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.with("bpea-crossplatform_html_upload_request_storage"));
        ezPermissionRequestBuilderWith.permissions((String[]) listSingletonList.toArray(new String[0]));
        ezPermissionRequestBuilderWith.request(permissionResultListener);
    }

    public final JSONObject LIZIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            try {
                if (!this.e && FileUtils.LIZ(this.d)) {
                    ((IExternalService) ServiceManagerExt.LIZIZ(IExternalService.class)).abilityService().processService().compressPhoto(this.d, 216, 384, new IAVProcessService.IProcessCallback() { // from class: X.0Kug
                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
                        public final void finish(Object obj) {
                            taskCompletionSource.trySetResult(obj);
                        }
                    });
                } else {
                    taskCompletionSource.trySetResult(null);
                }
            } catch (Throwable th) {
                this.e = false;
                this.d = "";
                throw th;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.lyn17", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
            taskCompletionSource.trySetResult(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.e = false;
        this.d = "";
        Task task = taskCompletionSource.getTask();
        try {
            task.waitForCompletion();
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.lyn17", "buob", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        String strLIZLLL = (String) task.getResult();
        if (strLIZLLL != null) {
            try {
                strLIZLLL = FileUtils.LIZLLL(strLIZLLL);
            } catch (IOException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.lyn17", "buob", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        try {
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("url", str);
            }
            if (!TextUtils.isEmpty(str2)) {
                jSONObject.put("uri", str2);
            }
            if (!TextUtils.isEmpty(strLIZLLL)) {
                jSONObject.put("img_base64", strLIZLLL);
                return jSONObject;
            }
        } catch (JSONException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fe.met.lyn17", "buob", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0168  */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.content.Context] */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r8, X.InterfaceC537170KvI r9) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C536730Kua.handle(org.json.JSONObject, X.0KvI):void");
    }

    @Override // X.InterfaceC539370Kyq
    public final void multiUploadImages(List<String> list, Function0<Unit> function0) {
        Context contextLIZLLL;
        if (C619602Nb.LIZ(list)) {
            return;
        }
        if (this.u && list.size() == 1) {
            WeakReference<Context> weakReference = this.a;
            if (weakReference != null && (contextLIZLLL = LIZLLL(weakReference.get())) != null) {
                LIZJ(contextLIZLLL, list.get(0));
                return;
            }
            return;
        }
        this.o = function0;
        this.f1628m = new AtomicInteger(0);
        this.n = new AtomicInteger(0);
        this.l = list;
        this.k = new SparseArray<>();
        int size = this.l.size();
        this.p = new ArrayList();
        for (final int i = 0; i < size; i++) {
            ((ArrayList) this.p).add(new WeakHandler.IHandler() { // from class: X.0Kub
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                public final void handleMsg(Message message) throws JSONException {
                    WeakReference<Context> weakReference2;
                    String uri;
                    String str;
                    C536730Kua c536730Kua = this.b;
                    SparseArray<AvatarUri> sparseArray = c536730Kua.k;
                    if (sparseArray != null && c536730Kua.n != null && c536730Kua.f1628m != null && c536730Kua.l != null && c536730Kua.b != null && (weakReference2 = c536730Kua.a) != null && !c536730Kua.q) {
                        Object obj = message.obj;
                        if (obj instanceof ApiServerException) {
                            Context contextLIZLLL2 = c536730Kua.LIZLLL(weakReference2.get());
                            if (contextLIZLLL2 != null) {
                                DmtToast.makeNegativeToast(contextLIZLLL2, ((ApiServerException) message.obj).getErrorMsg()).show();
                            }
                            this.b.k.put(i, new AvatarUri());
                            this.b.n.incrementAndGet();
                        } else if (obj instanceof AvatarUri) {
                            AvatarUri avatarUri = (AvatarUri) obj;
                            if (C619602Nb.LIZIZ(avatarUri.getUrlList())) {
                                this.b.k.put(i, avatarUri);
                                this.b.f1628m.incrementAndGet();
                            } else {
                                this.b.k.put(i, new AvatarUri());
                                this.b.n.incrementAndGet();
                            }
                        } else {
                            sparseArray.put(i, new AvatarUri());
                            this.b.n.incrementAndGet();
                        }
                        if (this.b.z) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(((UploadCompressImageHelper) ((ArrayList) this.b.j).get(i)).LIZJ));
                        }
                        if (this.b.n.get() + this.b.f1628m.get() == this.b.l.size()) {
                            if (this.b.n.get() == this.b.l.size()) {
                                this.b.b.onFailed(0, "uploadFileFailed");
                            } else {
                                SparseArray<AvatarUri> sparseArray2 = this.b.k;
                                JSONArray jSONArray = new JSONArray();
                                for (int i2 = 0; i2 < sparseArray2.size(); i2++) {
                                    JSONObject jSONObject = new JSONObject();
                                    if (sparseArray2.get(i2) != null && C619602Nb.LIZIZ(sparseArray2.get(i2).getUrlList())) {
                                        uri = sparseArray2.get(i2).getUri();
                                        str = sparseArray2.get(i2).getUrlList().get(0);
                                    } else {
                                        uri = "";
                                        str = "";
                                    }
                                    try {
                                        jSONObject.put("url", str);
                                        jSONObject.put("uri", uri);
                                        jSONArray.put(jSONObject);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.lyn17", "bumulob", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                                this.b.b.onSuccess(jSONArray);
                            }
                            Function0<Unit> function02 = this.b.o;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            C531060KlR.LIZLLL(this.b.r);
                            List<UploadCompressImageHelper> list2 = this.b.j;
                            if (list2 != null) {
                                ((ArrayList) list2).clear();
                            }
                        }
                    }
                }
            });
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            String strLIZIZ = list.get(i2);
            if (StringUtils.isEmpty(strLIZIZ)) {
                this.k.put(i2, new AvatarUri());
                this.n.incrementAndGet();
            } else {
                File file = new File(strLIZIZ);
                if (!file.exists()) {
                    this.k.put(i2, new AvatarUri());
                    this.n.incrementAndGet();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C531060KlR.LIZJ(this.A));
                    sb.append("?uid=");
                    sb.append(AccountProxyService.userService().getCurUserId());
                    String strRelease = StringBuilderCache.release(sb);
                    if (!TextUtils.isEmpty(this.c)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strRelease);
                        sb2.append("&source=");
                        sb2.append(this.c);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    if (this.z) {
                        ((ArrayList) this.j).add(new UploadCompressImageHelper());
                        ArrayList arrayList = (ArrayList) this.j;
                        UploadCompressImageHelper uploadCompressImageHelper = (UploadCompressImageHelper) arrayList.get(arrayList.size() - 1);
                        long length = file.length();
                        WeakHandler weakHandler = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.p).get(i2));
                        QmiHandler.setName2(weakHandler, "LynxUploadFileMethod_multiUploadImages");
                        uploadCompressImageHelper.LIZ(length, strLIZIZ, weakHandler, strRelease);
                    } else {
                        WeakHandler weakHandler2 = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.p).get(i2));
                        QmiHandler.setName2(weakHandler2, "LynxUploadFileMethod_multiUploadImages");
                        WeakHandler weakHandler3 = weakHandler2;
                        if (this.y) {
                            strLIZIZ = C531060KlR.LIZIZ(file, strLIZIZ, this.r);
                        }
                        C531060KlR.LJ(4194304, weakHandler3, strRelease, strLIZIZ);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Context contextLIZLLL;
        Context contextLIZLLL2;
        Uri uri = null;
        if (i == 10002) {
            if (i2 == -1 && intent != null) {
                multiUploadImages(intent.getStringArrayListExtra("key.shooting.result"), null);
            } else {
                cancelMultiUpload();
                return true;
            }
        } else {
            if (i == 10003) {
                if (i2 != 0 && intent != null) {
                    WeakReference<Context> weakReference = this.a;
                    if (weakReference == null || (contextLIZLLL2 = LIZLLL(weakReference.get())) == null) {
                        return true;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "lynx_upload");
                    eventMapBuilderNewBuilder.appendParam("type", "tools");
                    eventMapBuilderNewBuilder.appendParam("creation_id", this.B);
                    ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_choose_media_data");
                    if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
                        MediaModel mediaModel = (MediaModel) parcelableArrayListExtra.get(0);
                        if (mediaModel != null) {
                            if (!TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                                uri = Uri.parse(mediaModel.getFileLocalUriPath());
                            } else if (TextUtils.isEmpty(mediaModel.getFileLocalUriPath())) {
                                eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "local uri path is empty");
                            }
                        } else {
                            eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "mediaModel is null");
                        }
                    } else {
                        eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "mediaModels are empty");
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "com.ss.android.ugc.aweme.fe.method.LynxUploadFileMethod", "onActivityResult", "(IILandroid/content/Intent;)Z", "0");
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(contextLIZLLL2, uri);
                    if (StringUtils.isEmpty(strConvertUriToPath)) {
                        UIUtils.displayToastWithIcon(contextLIZLLL2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    File file = new File(strConvertUriToPath);
                    if (!file.exists()) {
                        UIUtils.displayToastWithIcon(contextLIZLLL2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    if (this.u) {
                        LIZJ(contextLIZLLL2, strConvertUriToPath);
                        return true;
                    }
                    this.d = strConvertUriToPath;
                    if (this.i) {
                        Task.callInBackground(new ACallableS109S0200000_12(file, this, 13));
                        return true;
                    }
                    new StringBuilder();
                    String strC = O.C(C531060KlR.LIZJ(this.A), "?uid=", AccountProxyService.userService().getCurUserId());
                    if (!TextUtils.isEmpty(this.c)) {
                        new StringBuilder();
                        strC = O.C(strC, "&source=", this.c);
                    }
                    WeakHandler weakHandler = new WeakHandler(this);
                    QmiHandler.setName2(weakHandler, "LynxUploadFileMethod_onActivityResult");
                    C531060KlR.LJ(4194304, weakHandler, strC, strConvertUriToPath);
                    return true;
                }
                cancelMultiUpload();
                return true;
            }
            if (i == 10004) {
                if (i2 != 0 && intent != null) {
                    WeakReference<Context> weakReference2 = this.a;
                    if (weakReference2 == null || (contextLIZLLL = LIZLLL(weakReference2.get())) == null) {
                        return true;
                    }
                    String strConvertUriToPath2 = BdFileUtils.convertUriToPath(contextLIZLLL, intent.getData());
                    if (StringUtils.isEmpty(strConvertUriToPath2)) {
                        UIUtils.displayToastWithIcon(contextLIZLLL, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    File file2 = new File(strConvertUriToPath2);
                    if (!file2.exists()) {
                        UIUtils.displayToastWithIcon(contextLIZLLL, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    this.d = strConvertUriToPath2;
                    if (this.i) {
                        Task.callInBackground(new ACallableS109S0200000_12(file2, this, 13));
                        return true;
                    }
                    new StringBuilder();
                    String strC2 = O.C(C531060KlR.LIZJ(this.A), "?uid=", AccountProxyService.userService().getCurUserId());
                    if (!TextUtils.isEmpty(this.c)) {
                        new StringBuilder();
                        strC2 = O.C(strC2, "&source=", this.c);
                    }
                    WeakHandler weakHandler2 = new WeakHandler(this);
                    QmiHandler.setName2(weakHandler2, "LynxUploadFileMethod_onActivityResult");
                    C531060KlR.LJ(4194304, weakHandler2, strC2, strConvertUriToPath2);
                    return true;
                }
                cancelMultiUpload();
                return true;
            }
        }
        return true;
    }
}
