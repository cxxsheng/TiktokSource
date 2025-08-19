package X;

import O.O;
import Y.ACallableS109S0200000_12;
import Y.AConsumerS179S0000000_12;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS362S0200000_12;
import Y.AOSubscribeS83S1100000_12;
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
import androidx.fragment.app.Fragment;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdFile;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.hybrid.IECSendJsEventCallBack;
import com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility;
import com.bytedance.android.ec.sdk.helper.ECommerceLogUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.imageformat.ImageFormatChecker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.album.AlbumSelectState;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECAfterSaleUploadHeicImgCvtAB;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECUncommonImageFormatSetting;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.ab.ECUncommonImageFormatUploadAdaptAb;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.ImageUploadFailType;
import com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.VideoUploadFailType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.fe.method.upload.ImageChooseUploadActivity;
import com.ss.android.ugc.aweme.fe.method.upload.UploadCompressImageHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kuz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536980Kuz implements InterfaceC539370Kyq, IUploadMultiFileAbility {
    public static final String p1;
    public static final String u1;
    public boolean B;
    public String C;
    public boolean D;
    public JSONObject E;
    public int K;
    public JSONObject L;
    public boolean M;
    public String U;
    public Fragment V;
    public IECSendJsEventCallBack W;
    public Context a;
    public String c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public List<UploadCompressImageHelper> i;
    public SparseArray<AvatarUri> j;
    public List<String> k;
    public AtomicInteger l;

    /* renamed from: m, reason: collision with root package name */
    public AtomicInteger f1638m;
    public Function0<Unit> n;
    public List<WeakHandler.IHandler> o;
    public WeakHandler.IHandler p;
    public final WeakHandler q;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f1639t;
    public String u;
    public long v;
    public boolean w;
    public int y;
    public int z;
    public String b = "";
    public float x = 1.0f;
    public boolean A = true;
    public String F = "";
    public String G = "";
    public String H = "";
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public String f1634J = "";
    public JSONObject N = new JSONObject();

    /* renamed from: O, reason: collision with root package name */
    public boolean f1635O = false;
    public boolean P = true;
    public ArrayList<String> Q = new ArrayList<>();
    public int R = 0;
    public ArrayList<String> S = new ArrayList<>();
    public String T = "";

    /* renamed from: X, reason: collision with root package name */
    public boolean f1636X = false;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f1637Y = false;
    public boolean Z = false;
    public BDVideoUploader H0 = null;
    public long L0 = 0;
    public final HashMap<String, Long> P0 = new HashMap<>();
    public List<Long> V0 = null;
    public List<Long> b1 = null;
    public Boolean g1 = Boolean.FALSE;
    public final WeakHandler.IHandler r = new WeakHandler.IHandler() { // from class: X.0Kv4
        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
        public final void handleMsg(Message message) {
            ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error: uploadTimeOut for index = ");
            sb.append(message.what);
            String strRelease = StringBuilderCache.release(sb);
            eCommerceLogUtil.getClass();
            ECommerceLogUtil.LIZIZ(strRelease);
        }
    };

    @Override // X.InterfaceC539370Kyq
    public final void releaseListener() {
        this.n = null;
    }

    @Override // X.InterfaceC539370Kyq
    public final void cancelMultiUpload() throws JSONException {
        LJII(ProfileManager.VERSION);
        this.s = true;
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(FileHelper.LJI());
        String str = File.separator;
        sb.append(str);
        sb.append("ec_upload_multi_file_old");
        p1 = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(FileHelper.LJI());
        sb2.append(str);
        sb2.append("ec_upload_multi_file_heic_cvt");
        u1 = StringBuilderCache.release(sb2);
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.I);
        sb.append(", ");
        sb.append(this.H);
        sb.append(", ");
        sb.append(this.G);
        sb.append(", ");
        sb.append(this.F);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility
    public final void release() {
        this.V = null;
        if (this.H0 != null) {
            ECommerceLogUtil.INSTANCE.getClass();
            ECommerceLogUtil.LIZIZ("JSB release,uploader cancel");
            ALog.i("HostUploadMultiFileAbility", "JSB release,uploader cancel");
            this.H0.cancelUpload();
        }
        ECommerceLogUtil.INSTANCE.getClass();
        ECommerceLogUtil.LIZIZ("JSB release, cleanUp uploadTimeOut messages");
        int i = 0;
        while (true) {
            List<String> list = this.k;
            if (list != null && i < list.size()) {
                QmiHandler.removeMessages2(this.q, i);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility
    public final void updateSendJsEventEmitter(IECSendJsEventCallBack iECSendJsEventCallBack) {
        this.W = iECSendJsEventCallBack;
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility
    public final void setFragment(Fragment fragment) {
        this.V = fragment;
        this.a = fragment.getContext();
    }

    public static String LIZLLL(String str) {
        String str2 = File.separator;
        if (!str.startsWith(str2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    public final Context LIZJ(Context context) {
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

    public final void LIZIZ(String str) {
        Observable.create(new AOSubscribeS83S1100000_12(this, str, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS179S0000000_12(1), new AConsumerS179S0000000_12(3));
    }

    public C536980Kuz(IECSendJsEventCallBack iECSendJsEventCallBack) {
        this.W = iECSendJsEventCallBack;
        WeakHandler weakHandler = new WeakHandler(this.r);
        QmiHandler.setName2(weakHandler, "HostUploadMultiFileAbility_<init>_mUploadTimeoutHandler");
        this.q = weakHandler;
    }

    public final void LJII(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            jSONObject.put("code", 1);
            jSONObject2.put("type", "image");
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "H5_uploadFileCancel");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "sencan1etjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IECSendJsEventCallBack iECSendJsEventCallBack = this.W;
        if (iECSendJsEventCallBack != null) {
            iECSendJsEventCallBack.sendJsEvent("H5_uploadFileCancel", jSONObject2);
        }
        ALog.i("HostUploadMultiFileAbility", "sendCancelEventToJsBridge type:image,reason:".concat(str));
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) throws JSONException {
        JSONObject jSONObjectLIZ;
        Context contextLIZJ = LIZJ(this.a);
        if (contextLIZJ != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            Object obj = message.obj;
            if (obj instanceof ApiServerException) {
                DmtToast.makeNegativeToast(contextLIZJ, ((ApiServerException) obj).getErrorMsg()).show();
                jSONObjectLIZ = LIZ(0, "", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleMsg, ApiServerException:");
                sb.append(((ApiServerException) message.obj).getErrorMsg());
                ALog.e("HostUploadMultiFileAbility", StringBuilderCache.release(sb));
            } else if (obj instanceof AvatarUri) {
                AvatarUri avatarUri = (AvatarUri) obj;
                if (avatarUri.getUrlList() != null && !avatarUri.getUrlList().isEmpty()) {
                    jSONObjectLIZ = LIZ(1, avatarUri.getUrlList().get(0), avatarUri.getUri());
                } else {
                    jSONObjectLIZ = LIZ(0, "", "");
                    ALog.e("HostUploadMultiFileAbility", "handleMsg, uri is null or empty");
                }
            } else {
                jSONObjectLIZ = LIZ(0, "", "");
                ALog.e("HostUploadMultiFileAbility", "handleMsg,other error");
            }
            try {
                jSONObject2.put(UGCMonitor.TYPE_VIDEO, this.f1634J);
                jSONObject2.put("code", 1);
                jSONObject.put("code", 1);
                jSONObject.put("url", jSONObjectLIZ.optString("url"));
                jSONObject.put("uri", jSONObjectLIZ.optString("uri"));
                jSONObject.put("img_base64", jSONObjectLIZ.optString("img_base64", ""));
                jSONObject.put("image", jSONObjectLIZ);
                jSONObject.put(UGCMonitor.TYPE_VIDEO, jSONObject2);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "hms", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LJIIIIZZ("image", jSONObject);
        }
    }

    public static void LJI(Fragment fragment, PermissionResultListener permissionResultListener) {
        ArrayList arrayList = new ArrayList();
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            if (Build.VERSION.SDK_INT >= 34) {
                arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
            arrayList.add("android.permission.READ_MEDIA_IMAGES");
            arrayList.add("android.permission.READ_MEDIA_VIDEO");
        } else {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(fragment, TokenCert.with("bpea-live_upload_request_storage"));
        ezPermissionRequestBuilderWith.permissions(arrayList);
        ezPermissionRequestBuilderWith.request(permissionResultListener);
    }

    public final void LJIIIIZZ(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            this.N.put("image", jSONObject);
            jSONObject2.put("type", "image");
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "uploadFile");
            jSONObject2.put("ec_args", this.N);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "senetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "sendEventToJsBridge 1", e);
        }
        this.f1635O = true;
        IECSendJsEventCallBack iECSendJsEventCallBack = this.W;
        if (iECSendJsEventCallBack != null && this.P) {
            iECSendJsEventCallBack.sendJsEvent("H5_uploadFile", jSONObject2);
        }
        ALog.i("HostUploadMultiFileAbility", O.C("sendEventToJsBridge type:image,args:", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
    }

    public final void LJIIIZ(int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", "image");
            jSONObject.put("error_code", i);
            jSONObject.put("message", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "senfaetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            ECommerceLogUtil.INSTANCE.getClass();
            ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "sendFailEventToJsBridge 1", e);
        }
        this.f1635O = true;
        IECSendJsEventCallBack iECSendJsEventCallBack = this.W;
        if (iECSendJsEventCallBack != null && this.P) {
            iECSendJsEventCallBack.sendJsEvent("H5_uploadFile", jSONObject);
        }
        ALog.i("HostUploadMultiFileAbility", "sendFailEventToJsBridge type:image,code:" + i + ",errorMsg:" + str);
    }

    public final void LJIIJ(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            this.N.put(UGCMonitor.TYPE_VIDEO, jSONObject);
            jSONObject2.put("type", UGCMonitor.TYPE_VIDEO);
            jSONObject2.put("args", jSONObject);
            jSONObject2.put("msg", "uploadFile");
            jSONObject2.put("ec_args", this.N);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "senviupetjsbr", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.P = true;
        IECSendJsEventCallBack iECSendJsEventCallBack = this.W;
        if (iECSendJsEventCallBack != null && this.f1635O) {
            iECSendJsEventCallBack.sendJsEvent("H5_uploadFile", jSONObject2);
        }
        ALog.i("HostUploadMultiFileAbility", O.C("sendVideoUploadEventToJsBridge type:video,args:", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)));
    }

    @Override // X.InterfaceC539370Kyq
    public final void multiUploadImages(List<String> list, final Function0<Unit> function0) {
        if (C619602Nb.LIZ(list)) {
            return;
        }
        boolean z = false;
        if (!this.M && "18".equals(this.b) && ((Boolean) ECAfterSaleUploadHeicImgCvtAB.LIZ.getValue()).booleanValue()) {
            ECommerceLogUtil.INSTANCE.getClass();
            ECommerceLogUtil.LIZIZ("heif fmt branch");
            if (this.p == null) {
                this.p = new WeakHandler.IHandler() { // from class: X.0Kv6
                    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                    public final void handleMsg(Message message) {
                        Object obj = message.obj;
                        if (obj instanceof List) {
                            this.b.LJFF((List) obj, function0);
                        }
                    }
                };
            }
            C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
            WeakHandler weakHandler = new WeakHandler(this.p);
            QmiHandler.setName2(weakHandler, "HostUploadMultiFileAbility_handleHeicFmtCvt");
            c1008460cEzLIZIZ.LIZ(weakHandler, new ACallableS109S0200000_12(this, list, 4), 0);
            return;
        }
        if (((Boolean) ECUncommonImageFormatUploadAdaptAb.LIZ.getValue()).booleanValue()) {
            AObjectS187S0200000_12 aObjectS187S0200000_12 = new AObjectS187S0200000_12(this, function0, 1);
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                String strConvertUriToPath = BdFileUtils.convertUriToPath(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(it.next()));
                if (strConvertUriToPath == null || strConvertUriToPath.isEmpty()) {
                    strConvertUriToPath = "";
                }
                arrayList.add(strConvertUriToPath);
                if (!z && ECUncommonImageFormatSetting.LIZ(C530810Kl2.LIZJ(strConvertUriToPath))) {
                    z = true;
                }
            }
            if (!z) {
                aObjectS187S0200000_12.invoke(arrayList);
                return;
            } else {
                Observable.create(new AOSubscribeS362S0200000_12(this, arrayList, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Object) aObjectS187S0200000_12, 18), new AConsumerS99S0100000_12((Object) aObjectS187S0200000_12, 19));
                return;
            }
        }
        LJFF(list, function0);
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility
    public final void invoke(JSONObject jSONObject, ECBaseBridgeMethod.IReturn iReturn) {
        try {
            String string = JSONObjectProtectorUtils.getString(jSONObject, "type");
            boolean zOptBoolean = jSONObject.optBoolean("big_file_compress", false);
            this.B = zOptBoolean;
            if (zOptBoolean) {
                this.i = new ArrayList();
            }
            this.b = jSONObject.optString("source");
            this.d = jSONObject.optBoolean("skip_img_base64", false);
            this.e = jSONObject.optInt("maxSelectNum", 1);
            this.f = jSONObject.optBoolean("isMultiSelect", false);
            this.g = jSONObject.optBoolean("shouldWithCamera", false);
            this.h = jSONObject.optBoolean("use_sensitive_server", false);
            this.f1639t = jSONObject.optInt("image_width", -1);
            this.u = jSONObject.optString("from", "");
            this.v = jSONObject.optLong("maxFileSize", 0L);
            this.w = jSONObject.optBoolean("isNeedCut", false);
            this.y = jSONObject.optInt("minImageWidth");
            this.z = jSONObject.optInt("minImageHeight");
            this.A = jSONObject.optBoolean("need_resize", true);
            this.L = jSONObject.optJSONObject("track_params");
            this.M = jSONObject.optBoolean("is_from_comment_scene", false);
            this.C = jSONObject.optString("upload_image_path");
            int iOptInt = jSONObject.optInt("cropRatioWidth", 0);
            int iOptInt2 = jSONObject.optInt("cropRatioHeight", 0);
            if (iOptInt * iOptInt2 != 0) {
                this.x = (iOptInt2 * 1.0f) / iOptInt;
            }
            final int iOptInt3 = jSONObject.optInt("ability", 0);
            final String strOptString = jSONObject.optString("camera_tips");
            this.D = jSONObject.optBoolean("support_video");
            jSONObject.optString("auth_token");
            jSONObject.optString("access_key");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("auth_info");
            this.E = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null) {
                this.F = jSONObjectOptJSONObject.optString("space_name");
                this.G = this.E.optString("session_token");
                this.H = this.E.optString("secret_access_key");
                this.I = this.E.optString("access_key_id");
            }
            this.K = jSONObject.optInt("maxSelectVideoCount");
            this.T = jSONObject.optString("preferCameraType");
            this.g1 = Boolean.valueOf(jSONObject.optBoolean("blockAlbum", false));
            this.s = false;
            if (this.V == null) {
                ALog.e("HostUploadMultiFileAbility", "invoke, fragment is null");
                iReturn.onFailed(-1, "fragment is null");
            }
            if (TextUtils.equals("image", string)) {
                if (this.f) {
                    final Fragment fragment = this.V;
                    LJI(fragment, new PermissionResultListener() { // from class: X.0Kv1
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List list, List list2) throws JSONException {
                            C536980Kuz c536980Kuz = this.a;
                            Fragment fragment2 = fragment;
                            c536980Kuz.getClass();
                            if (z) {
                                Intent intent = new Intent(fragment2.getContext(), (Class<?>) ImageChooseUploadActivity.class);
                                intent.putExtra("shouldWithCamera", c536980Kuz.g);
                                intent.putExtra("maxSelectNum", c536980Kuz.e);
                                intent.putExtra("enter_from", c536980Kuz.u);
                                fragment2.startActivity(intent);
                                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                                eventMapBuilder.appendParam("enter_from", c536980Kuz.u);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_image_choose", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "lambda$startMultiUploadActivity$5", "(Landroidx/fragment/app/Fragment;ZLjava/util/List;Ljava/util/List;)V", "0");
                                ImageChooseUploadActivity.f9766t = c536980Kuz;
                                return;
                            }
                            DmtToast.makeNeutralToast(fragment2.getContext(), fragment2.getString(R.string.__res_0x7f1166c4)).show();
                            c536980Kuz.LJII("0");
                            ECommerceLogUtil.INSTANCE.getClass();
                            ECommerceLogUtil.LIZIZ("startMultiUploadActivity() no permission");
                        }
                    });
                    return;
                } else {
                    final Fragment fragment2 = this.V;
                    LJI(fragment2, new PermissionResultListener() { // from class: X.0Kux
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List list, List list2) throws JSONException {
                            long j;
                            C536980Kuz c536980Kuz = this.a;
                            Fragment fragment3 = fragment2;
                            c536980Kuz.getClass();
                            if (z) {
                                try {
                                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                    eventMapBuilderNewBuilder.appendParam("enter_from", "h5_upload");
                                    AlbumSelectState albumSelectState = AlbumSelectState.ONLY_SINGLE_PHOTO;
                                    c536980Kuz.U = UUID.randomUUID().toString();
                                    String string2 = "";
                                    long j2 = c536980Kuz.v;
                                    if (j2 != 0) {
                                        j = j2 / 1024;
                                        string2 = fragment3.getString(R.string.__res_0x7f116704, C5770026r.LIZ(j2));
                                    } else {
                                        j = -1;
                                    }
                                    C681840Qi3 c681840Qi3 = new C681840Qi3(15);
                                    c681840Qi3.LIZIZ = c536980Kuz.U;
                                    c681840Qi3.LIZLLL = "h5_upload";
                                    c681840Qi3.LIZJ = "album_upload";
                                    c681840Qi3.LJJIIJ(albumSelectState);
                                    c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_TICK);
                                    c681840Qi3.LJFF(0, 1);
                                    c681840Qi3.LJIIL(fragment3.getString(R.string.__res_0x7f112264, 1));
                                    c681840Qi3.LJIJI(j, string2);
                                    Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
                                    bundleLIZLLL.putBoolean("key_photo_select_show_gif", true);
                                    eventMapBuilderNewBuilder.appendParam("type", "tools");
                                    eventMapBuilderNewBuilder.appendParam("creation_id", c536980Kuz.U);
                                    eventMapBuilderNewBuilder.appendParam("select_state", albumSelectState.name());
                                    eventMapBuilderNewBuilder.appendParam("choose_num", 1);
                                    AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi();
                                    asyncServiceAsyncSpi.withDialog(fragment3.getContext());
                                    AsyncResult<R> asyncResultExecute = asyncServiceAsyncSpi.execute(new AObjectS43S0201000_12(fragment3, bundleLIZLLL, 0));
                                    asyncResultExecute.onSuccess(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 2));
                                    asyncResultExecute.onFailure(new AObjectS303S0100000_12(eventMapBuilderNewBuilder, 3));
                                    return;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "stgalacrea1", "java/lang/Exception", ProfileManager.VERSION);
                                    CrashlyticsWrapper.catchException(e);
                                    C531730KmW.LIZ(fragment3.getActivity(), fragment3, 10003);
                                    ECommerceLogUtil.INSTANCE.getClass();
                                    ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "startGalleryActivityReal()", e);
                                    return;
                                }
                            }
                            DmtToast.makeNeutralToast(fragment3.getContext(), fragment3.getString(R.string.__res_0x7f1166c4)).show();
                            c536980Kuz.cancelMultiUpload();
                            ECommerceLogUtil.INSTANCE.getClass();
                            ECommerceLogUtil.LIZIZ("startGalleryActivity() not granted");
                        }
                    });
                    return;
                }
            }
            if ("camera".equals(string)) {
                AsyncService.from(IExternalService.class).execute(new Function1() { // from class: X.0Kv5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        final C536980Kuz c536980Kuz = this.a;
                        final int i = iOptInt3;
                        final String str = strOptString;
                        c536980Kuz.getClass();
                        ((IExternalService) obj).asyncService("take_photo_or_pick_images", new IExternalService.ServiceLoadCallback() { // from class: X.0Kv2
                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onDismiss() {
                            }

                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onFailed() {
                            }

                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onOK() {
                            }

                            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                            public final void onLoad(AsyncAVService asyncAVService, long j) {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                                ECommerceLogUtil.INSTANCE.getClass();
                                ECommerceLogUtil.LIZIZ("invoke(),onLoad() enter shotting page from writecomment page ");
                                c536980Kuz.N = new JSONObject();
                                c536980Kuz.Q = new ArrayList<>();
                                c536980Kuz.S = new ArrayList<>();
                                C536980Kuz c536980Kuz2 = c536980Kuz;
                                int i2 = 0;
                                c536980Kuz2.R = 0;
                                boolean z = c536980Kuz2.D;
                                IRecordService iRecordServiceRecordService = asyncAVService.uiService().recordService();
                                C536980Kuz c536980Kuz3 = c536980Kuz;
                                Fragment fragment3 = c536980Kuz3.V;
                                int i3 = c536980Kuz3.e;
                                int i4 = c536980Kuz3.K;
                                if (i != 0) {
                                    i2 = 3;
                                }
                                String str2 = str;
                                boolean zEquals = UGCMonitor.TYPE_VIDEO.equals(c536980Kuz3.T);
                                JSONObject jSONObject2 = c536980Kuz.L;
                                if (jSONObject2 == null) {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                                } else {
                                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                }
                                iRecordServiceRecordService.startRecordAndChooseMediaFromGalleryUseFragment(fragment3, BuildConfig.VERSION_CODE, i3, i4, z ? 1 : 0, i2, str2, zEquals, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, Boolean.valueOf(c536980Kuz.M), c536980Kuz.g1);
                            }
                        });
                        return null;
                    }
                });
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "inv1", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke");
            sb.append(e.getMessage());
            ALog.e("HostUploadMultiFileAbility", StringBuilderCache.release(sb));
            iReturn.onFailed(-1, e.getMessage());
            ECommerceLogUtil.INSTANCE.getClass();
            ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "invoke,JSONException", e);
        }
    }

    public final void LJFF(List<String> list, Function0<Unit> function0) {
        String imgUri;
        this.f1637Y = false;
        this.f1636X = false;
        this.Z = false;
        this.n = function0;
        this.l = new AtomicInteger(0);
        this.f1638m = new AtomicInteger(0);
        this.k = list;
        this.j = new SparseArray<>();
        this.V0 = new ArrayList(this.k.size());
        this.b1 = new ArrayList(this.k.size());
        Iterator<String> it = this.k.iterator();
        while (it.hasNext()) {
            this.P0.put(it.next(), Long.valueOf(System.currentTimeMillis()));
        }
        int size = this.k.size();
        final List<String> list2 = this.k;
        this.W.sendJsEvent("H5_uploadFileStart", new JSONObject());
        this.o = new ArrayList();
        for (final int i = 0; i < size; i++) {
            ((ArrayList) this.o).add(new WeakHandler.IHandler() { // from class: X.0Kv0
                /* JADX WARN: Removed duplicated region for block: B:27:0x00db  */
                /* JADX WARN: Removed duplicated region for block: B:30:0x0104  */
                /* JADX WARN: Removed duplicated region for block: B:93:0x0300  */
                @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void handleMsg(android.os.Message r20) throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 1164
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C536990Kv0.handleMsg(android.os.Message):void");
                }
            });
        }
        ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiUploadImages(),fileNum:");
        sb.append(list.size());
        sb.append(", uploadImagePath = ");
        sb.append(this.C);
        sb.append(", bigFileCompress = ");
        sb.append(this.B);
        String strRelease = StringBuilderCache.release(sb);
        eCommerceLogUtil.getClass();
        ECommerceLogUtil.LIZIZ(strRelease);
        for (int i2 = 0; i2 < list.size(); i2++) {
            String imgUri2 = list.get(i2);
            ECommerceLogUtil eCommerceLogUtil2 = ECommerceLogUtil.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("multiUploadImages(),fileName:");
            sb2.append(imgUri2);
            String strRelease2 = StringBuilderCache.release(sb2);
            eCommerceLogUtil2.getClass();
            ECommerceLogUtil.LIZIZ(strRelease2);
            if (StringUtils.isEmpty(imgUri2)) {
                this.j.put(i2, new AvatarUri());
                this.f1638m.incrementAndGet();
                C530990KlK.LIZ(list, null, ImageUploadFailType.FILE_PATH_EMPTY);
            } else {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "mulupimarea1", "java/lang/Exception", ProfileManager.VERSION);
                    ECommerceLogUtil.INSTANCE.getClass();
                    ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "multiUploadImages(),inputStream error", e);
                    C530990KlK.LIZ(list, e, ImageUploadFailType.INPUT_STREAM_EXCEPTION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("multiUploadImages error:");
                    sb3.append(e.getMessage());
                    ALog.e("HostUploadMultiFileAbility", StringBuilderCache.release(sb3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    this.f1637Y = true;
                }
                if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(imgUri2)) == null) {
                    this.j.put(i2, new AvatarUri());
                    this.f1638m.incrementAndGet();
                    C530990KlK.LIZ(list, null, ImageUploadFailType.INPUT_STREAM_EMPTY);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(C531060KlR.LIZJ(this.C));
                    sb4.append("?uid=");
                    sb4.append(AccountProxyService.userService().getCurUserId());
                    String strRelease3 = StringBuilderCache.release(sb4);
                    if (!TextUtils.isEmpty(this.b)) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(strRelease3);
                        sb5.append("&source=");
                        sb5.append(this.b);
                        strRelease3 = StringBuilderCache.release(sb5);
                    }
                    if (this.B) {
                        ((ArrayList) this.i).add(new UploadCompressImageHelper());
                        ArrayList arrayList = (ArrayList) this.i;
                        UploadCompressImageHelper uploadCompressImageHelper = (UploadCompressImageHelper) arrayList.get(arrayList.size() - 1);
                        long length = BdMediaFileSystem.getLength(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(imgUri2));
                        WeakHandler weakHandler = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.o).get(i2));
                        QmiHandler.setName2(weakHandler, "HostUploadMultiFileAbility_multiUploadImagesReal");
                        uploadCompressImageHelper.LIZ(length, imgUri2, weakHandler, strRelease3);
                    } else {
                        C531750KmY.LIZ.getClass();
                        String strLIZJ = C531750KmY.LIZJ(imgUri2);
                        try {
                            if (this.A) {
                                imgUri = C531060KlR.LIZIZ(new BdFile(strLIZJ), imgUri2, this.f1639t);
                            } else {
                                imgUri = imgUri2;
                            }
                            ECommerceLogUtil eCommerceLogUtil3 = ECommerceLogUtil.INSTANCE;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("multiUploadImages(),startToUpload, localImagePath = ");
                            sb6.append(imgUri2);
                            sb6.append(", fmt = ");
                            Intrinsics.checkNotNullParameter(imgUri2, "imgUri");
                            String name = ImageFormatChecker.getImageFormat(C530810Kl2.LIZIZ(imgUri2)).getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            sb6.append(name);
                            sb6.append(", resizeImagePath = ");
                            sb6.append(imgUri);
                            sb6.append(", fmt = ");
                            Intrinsics.checkNotNullParameter(imgUri, "imgUri");
                            String name2 = ImageFormatChecker.getImageFormat(C530810Kl2.LIZIZ(imgUri)).getName();
                            Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                            sb6.append(name2);
                            String strRelease4 = StringBuilderCache.release(sb6);
                            eCommerceLogUtil3.getClass();
                            ECommerceLogUtil.LIZIZ(strRelease4);
                            WeakHandler weakHandler2 = new WeakHandler((WeakHandler.IHandler) ((ArrayList) this.o).get(i2));
                            QmiHandler.setName2(weakHandler2, "HostUploadMultiFileAbility_multiUploadImagesReal");
                            C531060KlR.LJ(4194304, weakHandler2, strRelease3, imgUri);
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "mulupimarea1", "java/io/IOException", ProfileManager.VERSION);
                            ECommerceLogUtil.INSTANCE.getClass();
                            ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "multiUploadImages(),UploadImageUtils.INSTANCE.uploadFile error", e2);
                            C530990KlK.LIZ(list, e2, ImageUploadFailType.UPLOAD_EXCEPTION);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("multiUploadImages IOException:");
                            sb7.append(e2.getMessage());
                            ALog.e("HostUploadMultiFileAbility", StringBuilderCache.release(sb7));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    ECommerceLogUtil.INSTANCE.getClass();
                    ECommerceLogUtil.LIZIZ("send uploadTimeOutMsg for index = " + i2 + ", localImagePath = " + imgUri2);
                    this.q.sendEmptyMessageDelayed(i2, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                }
            }
        }
    }

    public final JSONObject LIZ(int i, String str, String str2) throws JSONException {
        String strLIZLLL = "";
        JSONObject jSONObject = new JSONObject();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        try {
            try {
                if (!this.d && BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), Uri.parse(this.c)) != null) {
                    AsyncService.from(IExternalService.class).execute(new AObjectS187S0200000_12(this, taskCompletionSource, 0));
                } else {
                    taskCompletionSource.trySetResult(null);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                ALog.e("HostUploadMultiFileAbility", O.C("compressUploadImageTask error:", e.getMessage()));
                taskCompletionSource.trySetResult(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.d = false;
            this.c = "";
            Task task = taskCompletionSource.getTask();
            try {
                task.waitForCompletion();
            } catch (InterruptedException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "buob", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (task.getResult() != null) {
                try {
                    strLIZLLL = FileUtils.LIZLLL((String) task.getResult());
                } catch (IOException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "buob", "java/io/IOException", ProfileManager.VERSION);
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
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "buob", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
            }
            return jSONObject;
        } catch (Throwable th) {
            this.d = false;
            this.c = "";
            throw th;
        }
    }

    @Override // com.bytedance.android.ec.host.api.media.IUploadMultiFileAbility
    public final boolean onActivityResult(int i, int i2, Intent intent) throws JSONException {
        Uri uri;
        boolean z;
        boolean z2;
        ECommerceLogUtil.INSTANCE.getClass();
        ECommerceLogUtil.LIZIZ("requestCode:" + i + " resultCode:" + i2 + " data:" + intent);
        if (i == 10002) {
            if (i2 == -1 && intent != null) {
                this.Q = intent.getStringArrayListExtra("key.shooting.image.result");
                this.S = intent.getStringArrayListExtra("key.shooting.video.result");
                ArrayList<String> arrayList = this.Q;
                if (arrayList != null && !arrayList.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                this.f1635O = z;
                ArrayList<String> arrayList2 = this.S;
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                this.P = z2;
                ArrayList<String> arrayList3 = this.S;
                if (arrayList3 != null && !arrayList3.isEmpty()) {
                    try {
                        ECommerceLogUtil.LIZIZ("onActivityResult(),upload video,videofile:" + this.S.get(0));
                        BDVideoUploader bDVideoUploader = new BDVideoUploader();
                        this.H0 = bDVideoUploader;
                        bDVideoUploader.setUploadDomain("vas-lf-x.snssdk.com");
                        this.H0.setTopAccessKey(this.I);
                        this.H0.setTopSecretKey(this.H);
                        this.H0.setTopSessionToken(this.G);
                        this.H0.setSpaceName(this.F);
                        BDVideoUploader bDVideoUploader2 = this.H0;
                        C531750KmY c531750KmY = C531750KmY.LIZ;
                        String str = this.S.get(0);
                        c531750KmY.getClass();
                        bDVideoUploader2.setPathName(C531750KmY.LIZJ(str));
                        this.H0.setServerParameter("&region=CN&appid=1128");
                        this.H0.setListener(new BDVideoUploaderListener() { // from class: X.0Kuy
                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final String getStringFromExtern(int i3) {
                                return null;
                            }

                            @Override // com.ss.bduploader.BDVideoUploaderListener
                            public final void onLog(int i3, int i4, String str2) {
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
                                    this.LIZ.f1634J = bDVideoInfo.toString();
                                    try {
                                        JSONObject jSONObject2 = new JSONObject(bDVideoInfo.mVideoMediaInfo);
                                        jSONObject.put("Bitrate", jSONObject2.optString("Bitrate"));
                                        jSONObject.put("Duration", jSONObject2.optString("Duration"));
                                        jSONObject.put("FileType", UGCMonitor.TYPE_VIDEO);
                                        jSONObject.put("Format", jSONObject2.optString("Format"));
                                        jSONObject.put("Height", jSONObject2.optString("Height"));
                                        jSONObject.put("Width", jSONObject2.optString("Width"));
                                        jSONObject.put("Md5", jSONObject2.optString("Md5"));
                                        jSONObject.put("Size", jSONObject2.optString("Size"));
                                        jSONObject.put("upload_duration", System.currentTimeMillis() - this.LIZ.L0);
                                        jSONObject.put("Uri", bDVideoInfo.mCoverUri);
                                        jSONObject.put("vid", bDVideoInfo.mVideoId);
                                        ArrayList<String> arrayList4 = this.LIZ.S;
                                        if (arrayList4 != null && !arrayList4.isEmpty()) {
                                            jSONObject.put("local_path", this.LIZ.S.get(0));
                                        }
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.HostUploadMultiFileAbility$3", "ono", "org/json/JSONException", ProfileManager.VERSION);
                                        ECommerceLogUtil.INSTANCE.getClass();
                                        ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "upload video MsgIsComplete JSONException", e);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        C536980Kuz c536980Kuz = this.LIZ;
                                        C530990KlK.LIZLLL(c536980Kuz.S, c536980Kuz.LJ(), bDVideoInfo, e, VideoUploadFailType.AFTER_UPLOAD_JSON_EXCEPTION);
                                    }
                                    this.LIZ.LJIIJ(UGCMonitor.TYPE_VIDEO, jSONObject);
                                    this.LIZ.H0.close();
                                    ECommerceLogUtil.INSTANCE.getClass();
                                    ECommerceLogUtil.LIZIZ("upload video,onNotify,upload success");
                                    return;
                                }
                                if (i3 == 2) {
                                    this.LIZ.LJIIJ(UGCMonitor.TYPE_VIDEO, jSONObject);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("upload video,onNotify,MsgIsFail");
                                    sb.append(bDVideoInfo.mErrorMsg);
                                    ALog.e("HostUploadMultiFileAbility", StringBuilderCache.release(sb));
                                    ECommerceLogUtil eCommerceLogUtil = ECommerceLogUtil.INSTANCE;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("upload video,onNotify,MsgIsFail");
                                    sb2.append(bDVideoInfo.mErrorMsg);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    eCommerceLogUtil.getClass();
                                    ECommerceLogUtil.LIZIZ(strRelease);
                                    C536980Kuz c536980Kuz2 = this.LIZ;
                                    C530990KlK.LIZLLL(c536980Kuz2.S, c536980Kuz2.LJ(), bDVideoInfo, null, VideoUploadFailType.UPLOAD_FAIL);
                                    C536980Kuz c536980Kuz3 = this.LIZ;
                                    String strValueOf = String.valueOf(bDVideoInfo.mErrorCode);
                                    String str2 = bDVideoInfo.mErrorMsg;
                                    c536980Kuz3.getClass();
                                    JSONObject jSONObject3 = new JSONObject();
                                    try {
                                        jSONObject3.put("type", UGCMonitor.TYPE_VIDEO);
                                        jSONObject3.put("error_code", strValueOf);
                                        jSONObject3.put("message", str2);
                                    } catch (JSONException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "senvifaetjsbr", "org/json/JSONException", ProfileManager.VERSION);
                                        ECommerceLogUtil.INSTANCE.getClass();
                                        ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "sendFailEventToJsBridge 1", e2);
                                    }
                                    c536980Kuz3.P = true;
                                    IECSendJsEventCallBack iECSendJsEventCallBack = c536980Kuz3.W;
                                    if (iECSendJsEventCallBack != null && c536980Kuz3.f1635O) {
                                        iECSendJsEventCallBack.sendJsEvent("H5_uploadFile", jSONObject3);
                                    }
                                    ALog.i("HostUploadMultiFileAbility", "sendFailEventToJsBridge type:video,code:" + strValueOf + ",errorMsg:" + str2);
                                    this.LIZ.H0.close();
                                }
                            }
                        });
                        this.H0.start();
                        this.L0 = System.currentTimeMillis();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "oacres", "java/lang/Exception", ProfileManager.VERSION);
                        ECommerceLogUtil.INSTANCE.getClass();
                        ECommerceLogUtil.LIZ("HostUploadMultiFileAbility", "upload video Exception", e);
                        C530990KlK.LIZLLL(this.S, LJ(), null, e, VideoUploadFailType.UPLOAD_EXCEPTION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                multiUploadImages(this.Q, null);
            } else {
                cancelMultiUpload();
                return true;
            }
        } else {
            if (i == 10003) {
                if (i2 != 0 && intent != null) {
                    Context contextLIZJ = LIZJ(this.a);
                    if (contextLIZJ == null) {
                        return true;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "h5_upload");
                    eventMapBuilderNewBuilder.appendParam("type", "tools");
                    eventMapBuilderNewBuilder.appendParam("creation_id", this.U);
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
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_album", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media.HostUploadMultiFileAbility", "onActivityResult", "(IILandroid/content/Intent;)Z", "0");
                    if (uri != null && !StringUtils.isEmpty(uri.toString())) {
                        try {
                            if (BdFileSystem.getInputStream(AppContextManager.INSTANCE.getApplicationContext(), uri) == null) {
                                UIUtils.displayToastWithIcon(contextLIZJ, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                                return true;
                            }
                        } catch (FileNotFoundException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "oacres", "java/io/FileNotFoundException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        if (this.w) {
                            if (contextLIZJ instanceof Activity) {
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(contextLIZJ, "//profile/crop");
                                smartRouteBuildRoute.withParam("original_url", BdFileUtils.convertUriToPath(contextLIZJ, uri));
                                smartRouteBuildRoute.withParam("is_oval", false);
                                smartRouteBuildRoute.withParam("rect_ratio", this.x);
                                smartRouteBuildRoute.withParam("rect_margin", (int) UIUtils.dip2Px(contextLIZJ, 16.0f));
                                smartRouteBuildRoute.withParam("extra_min_width", this.y);
                                smartRouteBuildRoute.withParam("extra_min_height", this.z);
                                smartRouteBuildRoute.open(10004);
                            }
                            return true;
                        }
                        String string = uri.toString();
                        this.c = string;
                        if (this.h) {
                            try {
                                C531750KmY.LIZ.getClass();
                                Task.callInBackground(new ACallableS109S0200000_12(new BdFile(C531750KmY.LIZJ(string)), this, 5));
                                return true;
                            } catch (IOException e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.hos1.med.hos3", "oacres", "java/io/IOException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                return true;
                            }
                        }
                        String str2 = C531060KlR.LIZJ(this.C) + "?uid=" + AccountProxyService.userService().getCurSecUserId();
                        if (!TextUtils.isEmpty(this.b)) {
                            str2 = str2 + "&source=" + this.b;
                        }
                        WeakHandler weakHandler = new WeakHandler(this);
                        QmiHandler.setName2(weakHandler, "HostUploadMultiFileAbility_onActivityResult");
                        C531060KlR.LJ(4194304, weakHandler, str2, this.c);
                        return true;
                    }
                    UIUtils.displayToastWithIcon(contextLIZJ, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                    return true;
                }
                LJII(ProfileManager.VERSION);
                return true;
            }
            if (i == 10004) {
                if (i2 != 0 && intent != null) {
                    Context contextLIZJ2 = LIZJ(this.a);
                    if (contextLIZJ2 == null) {
                        return true;
                    }
                    String strConvertUriToPath = BdFileUtils.convertUriToPath(contextLIZJ2, intent.getData());
                    if (StringUtils.isEmpty(strConvertUriToPath)) {
                        UIUtils.displayToastWithIcon(contextLIZJ2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    File file = new File(strConvertUriToPath);
                    if (!file.exists()) {
                        UIUtils.displayToastWithIcon(contextLIZJ2, R.drawable.__res_0x7f08105e, R.string.__res_0x7f116707);
                        return true;
                    }
                    this.c = strConvertUriToPath;
                    if (this.h) {
                        Task.callInBackground(new ACallableS109S0200000_12(file, this, 5));
                        return true;
                    }
                    String str3 = C531060KlR.LIZJ(this.C) + "?uid=" + AccountProxyService.userService().getCurUserId();
                    if (!TextUtils.isEmpty(this.b)) {
                        str3 = str3 + "&source=" + this.b;
                    }
                    WeakHandler weakHandler2 = new WeakHandler(this);
                    QmiHandler.setName2(weakHandler2, "HostUploadMultiFileAbility_onActivityResult");
                    C531060KlR.LJ(4194304, weakHandler2, str3, strConvertUriToPath);
                    return true;
                }
                LJII(ProfileManager.VERSION);
                return true;
            }
        }
        return true;
    }
}
