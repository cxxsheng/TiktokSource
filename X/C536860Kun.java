package X;

import O.O;
import Y.ACallableS109S0200000_12;
import Y.AObjectS187S0200000_12;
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
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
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
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileNotFoundException;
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

/* renamed from: X.0Kun, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536860Kun implements IJavaMethod, InterfaceC539370Kyq, ActivityResultListener {
    public String A;
    public boolean B;
    public JSONObject E;
    public int K;
    public String S;
    public final WeakReference<Context> a;
    public final IKitViewService b;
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
    public AtomicInteger f1632m;
    public AtomicInteger n;
    public Function0<Unit> o;
    public List<WeakHandler.IHandler> p;
    public boolean q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public long f1633t;
    public boolean u;
    public int w;
    public int x;
    public boolean z;
    public String c = "";
    public float v = 1.0f;
    public boolean y = true;
    public String C = "";
    public String D = "";
    public String F = "";
    public String G = "";
    public String H = "";
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public String f1630J = "";
    public JSONObject L = new JSONObject();
    public boolean M = false;
    public boolean N = true;

    /* renamed from: O, reason: collision with root package name */
    public ArrayList<String> f1631O = new ArrayList<>();
    public int P = 0;
    public ArrayList<String> Q = new ArrayList<>();
    public String R = "";

    @Override // X.InterfaceC539370Kyq
    public final void releaseListener() {
        this.o = null;
    }

    @Override // X.InterfaceC539370Kyq
    public final void cancelMultiUpload() throws JSONException {
        LJ(ProfileManager.VERSION);
        this.q = true;
    }

    public final Context LIZIZ(Context context) {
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

    public final void LJ(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            jSONObject.put("code", 1);
            jSONObject2.put("type", "image");
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "H5_uploadFileCancel");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "sencan1etjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IKitViewService iKitViewService = this.b;
        if (iKitViewService != null) {
            iKitViewService.sendEvent("H5_uploadFileCancel", jSONObject2);
        }
    }

    public final void LJIIIZ(Activity activity) {
        Intent intent = new Intent(activity, (Class<?>) ImageChooseUploadActivity.class);
        intent.putExtra("shouldWithCamera", this.h);
        intent.putExtra("maxSelectNum", this.f);
        intent.putExtra("enter_from", this.s);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("enter_from", this.s);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_image_choose", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "startMultiUploadActivity", "(Landroid/app/Activity;)V", "0");
        ImageChooseUploadActivity.f9766t = this;
    }

    public final void LJIIIIZZ(Activity activity) {
        long j;
        try {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "h5_upload");
            AlbumSelectState albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
            this.S = UUID.randomUUID().toString();
            String string = "";
            long j2 = this.f1633t;
            if (j2 != 0) {
                j = j2 / 1024;
                string = activity.getString(R.string.__res_0x7f116704, C5770026r.LIZ(j2));
            } else {
                j = -1;
            }
            C681840Qi3 c681840Qi3 = new C681840Qi3(15);
            c681840Qi3.LIZIZ = this.S;
            c681840Qi3.LIZLLL = "h5_upload";
            c681840Qi3.LIZJ = "album_upload";
            c681840Qi3.LJJIIJ(albumSelectState);
            c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
            c681840Qi3.LJFF(0, 1);
            c681840Qi3.LJIIL(activity.getString(R.string.__res_0x7f112264, 1));
            c681840Qi3.LJIJI(j, string);
            Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
            bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
            eventMapBuilderNewBuilder.appendParam("type", "tools");
            eventMapBuilderNewBuilder.appendParam("creation_id", this.S);
            eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
            eventMapBuilderNewBuilder.appendParam("choose_num", 1);
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
            asyncServiceAsyncSpi.withDialog(activity);
            AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new AObjectS43S0201000_12(activity, bundleLIZLLL, 1));
            asyncResultExecute.onSuccess(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 5));
            asyncResultExecute.onFailure(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 6));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            C531730KmW.LIZ(activity, null, 10003);
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws JSONException {
        JSONObject jSONObjectLIZ;
        Context contextLIZIZ = LIZIZ(this.a.get());
        if (contextLIZIZ != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Object obj = message.obj;
            if (obj instanceof ApiServerException) {
                DmtToast.makeNegativeToast(contextLIZIZ, ((ApiServerException) obj).getErrorMsg()).show();
                jSONObjectLIZ = LIZ(0, "", "");
            } else if (obj instanceof AvatarUri) {
                AvatarUri avatarUri = (AvatarUri) obj;
                if (avatarUri.getUrlList() != null && !avatarUri.getUrlList().isEmpty()) {
                    jSONObjectLIZ = LIZ(1, avatarUri.getUrlList().get(0), avatarUri.getUri());
                } else {
                    jSONObjectLIZ = LIZ(0, "", "");
                }
            } else {
                jSONObjectLIZ = LIZ(0, "", "");
            }
            try {
                jSONObject2.put(UGCMonitor.TYPE_VIDEO, this.f1630J);
                jSONObject2.put("code", 1);
                jSONObject.put("code", 1);
                jSONObject.put("url", jSONObjectLIZ.optString("url"));
                jSONObject.put("uri", jSONObjectLIZ.optString("uri"));
                jSONObject.put("img_base64", jSONObjectLIZ.optString("img_base64", ""));
                jSONObject.put("image", jSONObjectLIZ);
                jSONObject.put(UGCMonitor.TYPE_VIDEO, jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "hms", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LJFF("image", jSONObject);
        }
    }

    public final void LIZLLL(Activity activity, PermissionResultListener permissionResultListener) {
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

    public C536860Kun(WeakReference<Context> weakReference, IBulletContainer iBulletContainer) {
        this.a = weakReference;
        this.b = iBulletContainer.getKitView();
    }

    public final void LJFF(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            this.L.put("image", jSONObject);
            jSONObject2.put("type", "image");
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "uploadFile");
            jSONObject2.put("ec_args", this.L);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.M = true;
        IKitViewService iKitViewService = this.b;
        if (iKitViewService != null && this.N) {
            iKitViewService.sendEvent("H5_uploadFile", jSONObject2);
        }
    }

    @Override // X.InterfaceC539370Kyq
    public final void multiUploadImages(List<String> list, Function0<Unit> function0) {
        if (C619602Nb.LIZ(list)) {
            return;
        }
        this.o = function0;
        this.f1632m = new AtomicInteger(0);
        this.n = new AtomicInteger(0);
        this.l = list;
        this.k = new SparseArray<>();
        int size = this.l.size();
        this.p = new ArrayList();
        for (final int i = 0; i < size; i++) {
            ((ArrayList) this.p).add(new WeakHandler.IHandler() { // from class: X.0Kuo
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                public final void handleMsg(Message message) throws JSONException {
                    WeakReference<Context> weakReference;
                    String uri;
                    String str;
                    String str2;
                    C536860Kun c536860Kun = this.a;
                    int i2 = i;
                    SparseArray<AvatarUri> sparseArray = c536860Kun.k;
                    if (sparseArray != null && c536860Kun.n != null && c536860Kun.f1632m != null && c536860Kun.l != null && (weakReference = c536860Kun.a) != null && !c536860Kun.q) {
                        Object obj = message.obj;
                        if (obj instanceof ApiServerException) {
                            Context contextLIZIZ = c536860Kun.LIZIZ(weakReference.get());
                            if (contextLIZIZ != null) {
                                DmtToast.makeNegativeToast(contextLIZIZ, ((ApiServerException) message.obj).getErrorMsg()).show();
                            }
                            c536860Kun.k.put(i2, new AvatarUri());
                            c536860Kun.n.incrementAndGet();
                        } else if (obj instanceof AvatarUri) {
                            AvatarUri avatarUri = (AvatarUri) obj;
                            if (C619602Nb.LIZIZ(avatarUri.getUrlList())) {
                                c536860Kun.k.put(i2, avatarUri);
                                c536860Kun.f1632m.incrementAndGet();
                            } else {
                                c536860Kun.k.put(i2, new AvatarUri());
                                c536860Kun.n.incrementAndGet();
                            }
                        } else {
                            sparseArray.put(i2, new AvatarUri());
                            c536860Kun.n.incrementAndGet();
                        }
                        if (c536860Kun.z) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(((UploadCompressImageHelper) ((ArrayList) c536860Kun.j).get(i2)).LIZJ));
                        }
                        if (c536860Kun.n.get() + c536860Kun.f1632m.get() == c536860Kun.l.size()) {
                            int i3 = 0;
                            if (c536860Kun.n.get() == c536860Kun.l.size()) {
                                c536860Kun.LJFF("image", c536860Kun.LIZ(0, "", ""));
                            } else {
                                SparseArray<AvatarUri> sparseArray2 = c536860Kun.k;
                                JSONArray jSONArray = new JSONArray();
                                int i4 = 0;
                                while (i4 < sparseArray2.size()) {
                                    JSONObject jSONObject = new JSONObject();
                                    if (sparseArray2.get(i4) == null || !C619602Nb.LIZIZ(sparseArray2.get(i4).getUrlList())) {
                                        uri = "";
                                        str = "";
                                    } else {
                                        uri = sparseArray2.get(i4).getUri();
                                        str = sparseArray2.get(i4).getUrlList().get(i3);
                                    }
                                    ArrayList<String> arrayList = c536860Kun.f1631O;
                                    if (arrayList == null || c536860Kun.P >= arrayList.size() || c536860Kun.f1631O.isEmpty()) {
                                        str2 = "";
                                    } else {
                                        str2 = c536860Kun.f1631O.get(c536860Kun.P);
                                        c536860Kun.P++;
                                    }
                                    try {
                                        jSONObject.put("url", str);
                                        jSONObject.put("uri", uri);
                                        jSONObject.put("local_path", str2);
                                        jSONArray.put(jSONObject);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "bumulob", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    i4++;
                                    i3 = 0;
                                }
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    c536860Kun.L.put("image", jSONArray);
                                    jSONObject2.put("type", "image");
                                    jSONObject2.put("args", jSONArray);
                                    jSONObject2.put("msg", "uploadFile");
                                    jSONObject2.put("ec_args", c536860Kun.L);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u1", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                                c536860Kun.M = true;
                                IKitViewService iKitViewService = c536860Kun.b;
                                if (iKitViewService != null && c536860Kun.N) {
                                    iKitViewService.sendEvent("H5_uploadFile", jSONObject2);
                                }
                            }
                            Function0<Unit> function02 = c536860Kun.o;
                            if (function02 != null) {
                                function02.invoke();
                            }
                            C531060KlR.LIZLLL(c536860Kun.r);
                            List<UploadCompressImageHelper> list2 = c536860Kun.j;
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
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "mulupima", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(strLIZIZ)) == null) {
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
                        UploadCompressImageHelper uploadCompressImageHelper = (UploadCompressImageHelper) ((ArrayList) this.j).get(r6.size() - 1);
                        long length = BdMediaFileSystem.getLength(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(strLIZIZ));
                        WeakHandler weakHandler = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.p).get(i2));
                        QmiHandler.setName2(weakHandler, "H5UploadFileMethodForBullet_multiUploadImages");
                        uploadCompressImageHelper.LIZ(length, strLIZIZ, weakHandler, strRelease);
                    } else {
                        C531750KmY.LIZ.getClass();
                        String strLIZJ = C531750KmY.LIZJ(strLIZIZ);
                        try {
                            WeakHandler weakHandler2 = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.p).get(i2));
                            QmiHandler.setName2(weakHandler2, "H5UploadFileMethodForBullet_multiUploadImages");
                            WeakHandler weakHandler3 = weakHandler2;
                            if (this.y) {
                                strLIZIZ = C531060KlR.LIZIZ(new BdFile(strLIZJ), strLIZIZ, this.r);
                            }
                            C531060KlR.LJ(4194304, weakHandler3, strRelease, strLIZIZ);
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u1", "mulupima", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x020d  */
    @Override // com.bytedance.ies.web.jsbridge.IJavaMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void call(com.bytedance.ies.web.jsbridge.JsMsg r13, org.json.JSONObject r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C536860Kun.call(com.bytedance.ies.web.jsbridge.JsMsg, org.json.JSONObject):void");
    }

    public final JSONObject LIZ(int i, String str, String str2) throws JSONException {
        String strLIZLLL = "";
        JSONObject jSONObject = new JSONObject();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            try {
                if (!this.e && BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(this.d)) != null) {
                    AsyncService.from(IExternalService.class).execute(new AObjectS187S0200000_12(this, taskCompletionSource, 3));
                } else {
                    taskCompletionSource.trySetResult(null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                taskCompletionSource.trySetResult(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.e = false;
            this.d = "";
            Task task = taskCompletionSource.getTask();
            try {
                task.waitForCompletion();
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u1", "buob", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (task.getResult() != null) {
                try {
                    strLIZLLL = FileUtils.LIZLLL((String) task.getResult());
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.h5u1", "buob", "java/io/IOException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                }
            }
            try {
                jSONObject.put("code", i);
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
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.fe.met.h5u1", "buob", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            return jSONObject;
        } catch (Throwable th) {
            this.e = false;
            this.d = "";
            throw th;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        Uri uri;
        boolean z;
        boolean z2;
        if (i == 10002) {
            if (i2 == -1 && intent != null) {
                this.f1631O = intent.getStringArrayListExtra("key.shooting.image.result");
                this.Q = intent.getStringArrayListExtra("key.shooting.video.result");
                ArrayList<String> arrayList = this.f1631O;
                if (arrayList != null && !arrayList.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                this.M = z;
                ArrayList<String> arrayList2 = this.Q;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.N = z2;
                ArrayList<String> arrayList3 = this.Q;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    try {
                        final BDVideoUploader bDVideoUploader = new BDVideoUploader();
                        bDVideoUploader.setUploadDomain("vas-lf-x.snssdk.com");
                        bDVideoUploader.setTopAccessKey(this.I);
                        bDVideoUploader.setTopSecretKey(this.H);
                        bDVideoUploader.setTopSessionToken(this.G);
                        bDVideoUploader.setSpaceName(this.F);
                        bDVideoUploader.setPathName(C531750KmY.LIZJ(this.Q.get(0)));
                        bDVideoUploader.setServerParameter("&region=CN&appid=1128");
                        bDVideoUploader.setListener(new BDVideoUploaderListener() { // from class: X.0Kup
                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final String getStringFromExtern(int i3) {
                                return null;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onLog(int i3, int i4, String str) {
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onUploadVideoStage(int i3, long j) {
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final int videoUploadCheckNetState(int i3, int i4) {
                                return 0;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onNotify(int i3, long j, BDVideoInfo bDVideoInfo) throws JSONException {
                                JSONObject jSONObject = new JSONObject();
                                if (i3 == 0) {
                                    this.LIZIZ.f1630J = bDVideoInfo.toString();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject(bDVideoInfo.mVideoMediaInfo);
                                        jSONObject.put("Bitrate", jSONObject2.optString("bitrate"));
                                        jSONObject.put("Duration", jSONObject2.optString("duration"));
                                        jSONObject.put("FileType", UGCMonitor.TYPE_VIDEO);
                                        jSONObject.put("Format", jSONObject2.optString("format"));
                                        jSONObject.put("Height", jSONObject2.optString("height"));
                                        jSONObject.put("Width", jSONObject2.optString("width"));
                                        jSONObject.put("Md5", jSONObject2.optString("md5"));
                                        jSONObject.put("Size", jSONObject2.optString("size"));
                                        jSONObject.put("Uri", bDVideoInfo.mCoverUri);
                                        jSONObject.put("vid", bDVideoInfo.mVideoId);
                                        ArrayList<String> arrayList4 = this.LIZIZ.Q;
                                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                                            jSONObject.put("local_path", this.LIZIZ.Q.get(0));
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.H5UploadFileMethodForBullet$2", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                } else if (i3 != 2) {
                                    return;
                                }
                                C536860Kun c536860Kun = this.LIZIZ;
                                c536860Kun.getClass();
                                JSONObject jSONObject3 = new JSONObject();
                                try {
                                    c536860Kun.L.put(UGCMonitor.TYPE_VIDEO, jSONObject);
                                    jSONObject3.put("type", UGCMonitor.TYPE_VIDEO);
                                    jSONObject3.put("args", jSONObject);
                                    jSONObject3.put("msg", "uploadFile");
                                    jSONObject3.put("ec_args", c536860Kun.L);
                                } catch (JSONException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u1", "senviupetjsbr", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                                c536860Kun.N = true;
                                IKitViewService iKitViewService = c536860Kun.b;
                                if (iKitViewService != null && c536860Kun.M) {
                                    iKitViewService.sendEvent("H5_uploadFile", jSONObject3);
                                }
                                bDVideoUploader.close();
                            }
                        });
                        bDVideoUploader.start();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.h5u1", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                multiUploadImages(this.f1631O, null);
                return true;
            }
            cancelMultiUpload();
        } else {
            if (i == 10003) {
                if (i2 != 0 && intent != null) {
                    Context contextLIZIZ = LIZIZ(this.a.get());
                    if (contextLIZIZ == null) {
                        return true;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "h5_upload");
                    eventMapBuilderNewBuilder.appendParam("type", "tools");
                    eventMapBuilderNewBuilder.appendParam("creation_id", this.S);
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
                        uri = null;
                    } else {
                        eventMapBuilderNewBuilder.appendParam(BgAudioManagerClient.API_CALLBACK_EXCEPTION, "mediaModels are empty");
                        uri = null;
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "com.ss.android.ugc.aweme.fe.method.H5UploadFileMethodForBullet", "onActivityResult", "(IILandroid/content/Intent;)Z", "0");
                    if (uri != null && !StringUtils.isEmpty(uri.toString())) {
                        try {
                            if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), uri) == null) {
                                UIUtils.displayToastWithIcon(contextLIZIZ, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                                return true;
                            }
                        } catch (FileNotFoundException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fe.met.h5u1", "oacres", "java/io/FileNotFoundException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        if (this.u) {
                            if (contextLIZIZ instanceof Activity) {
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(contextLIZIZ, "//profile/crop");
                                smartRouteBuildRoute.withParam("original_url", BdFileUtils.convertUriToPath(contextLIZIZ, uri));
                                smartRouteBuildRoute.withParam("is_oval", false);
                                smartRouteBuildRoute.withParam("rect_ratio", this.v);
                                smartRouteBuildRoute.withParam("rect_margin", (int) UIUtils.dip2Px(contextLIZIZ, 16.0f));
                                smartRouteBuildRoute.withParam("extra_min_width", this.w);
                                smartRouteBuildRoute.withParam("extra_min_height", this.x);
                                smartRouteBuildRoute.open(10004);
                            }
                            return true;
                        }
                        String string = uri.toString();
                        this.d = string;
                        if (this.i) {
                            try {
                                Task.callInBackground(new ACallableS109S0200000_12(new BdFile(C531750KmY.LIZJ(string)), this, 14));
                                return true;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.fe.met.h5u1", "oacres", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                return true;
                            }
                        }
                        new StringBuilder();
                        String strC = O.C(C531060KlR.LIZJ(this.A), "?uid=", AccountProxyService.userService().getCurSecUserId());
                        if (!TextUtils.isEmpty(this.c)) {
                            new StringBuilder();
                            strC = O.C(strC, "&source=", this.c);
                        }
                        WeakHandler weakHandler = new WeakHandler(this);
                        QmiHandler.setName2(weakHandler, "H5UploadFileMethodForBullet_onActivityResult");
                        C531060KlR.LJ(4194304, weakHandler, strC, this.d);
                        return true;
                    }
                    UIUtils.displayToastWithIcon(contextLIZIZ, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                    return true;
                }
                LJ(ProfileManager.VERSION);
                return true;
            }
            if (i == 10004) {
                if (i2 != 0 && intent != null) {
                    Context contextLIZIZ2 = LIZIZ(this.a.get());
                    if (contextLIZIZ2 == null) {
                        return true;
                    }
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(contextLIZIZ2, intent.getData());
                    if (StringUtils.isEmpty(strConvertUriToPath)) {
                        UIUtils.displayToastWithIcon(contextLIZIZ2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    File file = new File(strConvertUriToPath);
                    if (!file.exists()) {
                        UIUtils.displayToastWithIcon(contextLIZIZ2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    this.d = strConvertUriToPath;
                    if (this.i) {
                        Task.callInBackground(new ACallableS109S0200000_12(file, this, 14));
                        return true;
                    }
                    new StringBuilder();
                    String strC2 = O.C(C531060KlR.LIZJ(this.A), "?uid=", AccountProxyService.userService().getCurUserId());
                    if (!TextUtils.isEmpty(this.c)) {
                        new StringBuilder();
                        strC2 = O.C(strC2, "&source=", this.c);
                    }
                    WeakHandler weakHandler2 = new WeakHandler(this);
                    QmiHandler.setName2(weakHandler2, "H5UploadFileMethodForBullet_onActivityResult");
                    C531060KlR.LJ(4194304, weakHandler2, strC2, strConvertUriToPath);
                    return true;
                }
                LJ(ProfileManager.VERSION);
                return true;
            }
        }
        return true;
    }
}
