package X;

import O.O;
import Y.AFunctionS469S0200000_30;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.Surface;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.UploadResult;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.live.core.utils.TTLiveFileProvider;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.common.internal.ImmutableList;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.engine.IShortVideoPushManager;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.ShortVideoPushManager;
import com.ss.avframework.livestreamv2.capture.AudioCapturerExternal;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.livestreamv2.recorder.RecorderManager;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploader;
import com.ss.bduploader.BDImageXUploaderListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0oXL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481120oXL extends BaseStatefulMethod<JSONObject, C1481210oXU> {
    public int A;
    public String B;
    public String C;
    public InterfaceC1449200nhr F;
    public C1427730n9E G;
    public boolean H;
    public final boolean I;

    /* renamed from: J, reason: collision with root package name */
    public Uri f3389J;
    public Uri K;
    public boolean L;
    public int M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f3390O;
    public ByteArrayOutputStream P;
    public Bitmap Q;
    public int R;
    public final String a;
    public Disposable b;
    public Disposable c;
    public Fragment e;
    public ProgressDialog f;
    public CallContext g;
    public C1481140oXN h;
    public String i;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f3391m;
    public int n;
    public String o;
    public boolean q;
    public JSONObject r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f3392t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final CompositeDisposable d = new CompositeDisposable();
    public final String j = "upload_photo";
    public long p = 0;
    public TokenCert D = TokenCert.with("bpea-live_upload_jsb_encrypted_upload_method");
    public TokenCert E = TokenCert.with("bpea-live_upload_jsb_encrypted_upload_method_camera");

    public static int LJIIIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("_display_name");
        }
        Object[] objArr = {"_display_name"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("_display_name");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(1726650576);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("_display_name");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public final void LJIJJ() {
        ProgressDialog progressDialog = this.f;
        if (progressDialog != null && progressDialog.isShowing()) {
            this.f.dismiss();
        }
    }

    public final String LJIILLIIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.j);
        sb.append("_");
        sb.append(this.i);
        sb.append("crop");
        return StringBuilderCache.release(sb);
    }

    public final void LJJ() {
        LJIJJ();
        int i = 1;
        LJIIL(new C1481210oXU(i, i, "失败", new C1481250oXY()), false);
    }

    public final void LJJIFFI() {
        LJIJJ();
        int i = 1;
        LJIIL(new C1481210oXU(i, i, "失败", new C1481250oXY()), false);
    }

    public final String LJIILJJIL() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.j);
        sb2.append("_");
        sb2.append(this.i);
        sb.append(StringBuilderCache.release(sb2));
        sb.append(".jpeg");
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d.clear();
        C1481140oXN c1481140oXN = this.h;
        if (c1481140oXN != null) {
            c1481140oXN.LJIJJ = false;
            c1481140oXN.LIZ();
        }
        Disposable disposable2 = this.c;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.c.dispose();
        }
        this.e = null;
        this.g = null;
        this.F = null;
    }

    public final String LJIILIIL() {
        if (this.z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append("/");
            sb.append(LJIILJJIL());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.e.getContext()));
        sb2.append("/");
        sb2.append("live_jsb_photo");
        sb2.append("/");
        sb2.append(LJIILJJIL());
        return StringBuilderCache.release(sb2);
    }

    public final Uri LJIILL() throws IOException {
        File file = new File(LJIILIIL());
        if (!file.exists()) {
            try {
                File file2 = new File(this.a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "gcamtem1uri", "java/io/IOException", ProfileManager.VERSION);
                LiveTraceLogger.inst();
                AbstractC212611182c.LJIILJJIL(e.getStackTrace(), 6);
            }
        }
        FragmentActivity activity = this.e.getActivity();
        new StringBuilder();
        return TTLiveFileProvider.getUri(activity, O.C(this.e.getActivity().getPackageName(), ".ttlive_provider"), file);
    }

    public final Uri LJIIZILJ() throws IOException {
        String strLJIILLIIL = LJIILLIIL();
        if (strLJIILLIIL == null) {
            strLJIILLIIL = "";
        }
        new StringBuilder();
        File file = new File(O.C(this.a, "/", strLJIILLIIL));
        if (!file.exists()) {
            try {
                File file2 = new File(this.a);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                file.createNewFile();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "guribna", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return Uri.fromFile(file);
    }

    public final void LJIIIIZZ(String str) throws Throwable {
        FragmentActivity activity = this.e.getActivity();
        if (activity == null) {
            LJJ();
        } else if (!LJIJJLI(this.l, this.k, str)) {
            C1480860oWv.LJIILJJIL(activity, this.e);
        } else {
            LJIL(str);
        }
    }

    public final void LJJIII(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("progress", i);
            jSONObject.put("phases", "zip/uplaod");
            CallContext callContext = this.g;
            if (callContext != null) {
                callContext.sendJsEvent("H5_uploadProgress", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "senuppro2", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public C1481120oXL(Fragment fragment) {
        this.a = "";
        TokenCert.with("bpea-live_upload_jsb_encrypted_upload_method_gallery");
        this.F = null;
        this.G = null;
        this.f3389J = null;
        this.K = null;
        this.L = false;
        this.M = 0;
        this.N = true;
        this.f3390O = false;
        this.P = null;
        this.Q = null;
        this.R = 0;
        this.e = fragment;
        int i = Build.VERSION.SDK_INT;
        if (i > 29) {
            this.I = true;
        } else if (i == 29) {
            this.I = !Environment.isExternalStorageLegacy();
        } else {
            this.I = false;
        }
        try {
            String str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(fragment.getContext(), Environment.DIRECTORY_DCIM) + "/Camera";
            this.a = str;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "<i", "java/lang/Exception", ProfileManager.VERSION);
            this.a = C1480860oWv.LJII(fragment.getContext(), Environment.DIRECTORY_DCIM + "/Camera").getAbsolutePath();
        }
        try {
            C1457290nuu.LIZIZ.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(fragment.getContext()).getCanonicalPath());
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.up.enc", "<i", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public final void LJJIIJ(Uri uri) {
        Uri uriLJIIZILJ;
        if (uri == null) {
            return;
        }
        Intent intent = new Intent("com.android.camera.action.CROP");
        try {
            intent.addFlags(1);
            intent.addFlags(2);
            intent.setDataAndType(uri, "image/*");
            intent.putExtra("crop", "true");
            intent.putExtra("scale", true);
            intent.putExtra("aspectX", this.s);
            intent.putExtra("aspectY", this.f3392t);
            intent.putExtra("return-data", false);
            intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
            intent.putExtra("noFaceDetection", true);
            intent.putExtra("scaleUpIfNeeded", true);
            if (this.I) {
                String strLJIILLIIL = LJIILLIIL();
                Uri uri2 = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                ContentValues contentValues = new ContentValues();
                contentValues.put(MiPushMessage.KEY_TITLE, strLJIILLIIL);
                contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
                FragmentActivity activity = this.e.getActivity();
                if (activity != null && (uriLJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(activity.getContentResolver(), uri2, contentValues)) != null) {
                    this.f3389J = uriLJIIZILJ;
                    intent.putExtra("output", uriLJIIZILJ);
                }
            } else {
                uriLJIIZILJ = LJIIZILJ();
                if (uriLJIIZILJ != null) {
                    intent.putExtra("output", uriLJIIZILJ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            Fragment fragment = this.e;
            if (fragment != null) {
                fragment.startActivityForResult(intent, 40002);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.up.enc", "stcroimac", "java/lang/Exception", ProfileManager.VERSION);
            UIUtils.displayToast(this.e.getContext(), R.string.__res_0x7f11aa38);
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [X.0oXT] */
    public final void LJIL(final String str) throws Throwable {
        final File file = new File(str);
        if (!file.exists()) {
            LJJ();
            return;
        }
        if (this.f == null) {
            ProgressDialog progressDialog = new ProgressDialog(this.e.getActivity());
            this.f = progressDialog;
            progressDialog.setMessage(C1621630sBy.LJJIII(R.string.__res_0x7f11a515));
            this.f.setCancelable(false);
        }
        if (!this.f.isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this.f);
        }
        C1427730n9E c1427730n9E = this.G;
        if (c1427730n9E != null) {
            String[] strArr = {str};
            final ?? r2 = new BDImageXUploaderListener() { // from class: X.0oXT
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onLog(int i, int i2, String str2) {
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final int imageXUploadCheckNetState(int i, int i2) {
                    return NetworkUtils.LJ(this.LIZIZ.g.getContext()) ? 1 : 0;
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
                    if (i == 6) {
                        UploadResult uploadResult = new UploadResult();
                        uploadResult.setUri(bDImageXInfo.mImageTosKey);
                        this.LIZIZ.LJJI(uploadResult, str);
                    } else {
                        if (i != 7) {
                            return;
                        }
                        this.LIZIZ.LJJ();
                    }
                }
            };
            final BDImageXUploader bDImageXUploader = new BDImageXUploader();
            bDImageXUploader.setUploadDomain(c1427730n9E.LIZ);
            bDImageXUploader.setTopAccessKey(c1427730n9E.LIZIZ);
            bDImageXUploader.setTopSecretKey(c1427730n9E.LIZJ);
            bDImageXUploader.setTopSessionToken(c1427730n9E.LIZLLL);
            bDImageXUploader.setServiceID(c1427730n9E.LJ);
            bDImageXUploader.setTraceId(c1427730n9E.LJFF);
            IService iServiceLJIIJ = ServiceManager.LJIIJ(IHostContext.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            IHostContext iHostContext = (IHostContext) iServiceLJIIJ;
            int iAppId = iHostContext.appId();
            String serverDeviceId = iHostContext.getServerDeviceId();
            IService iServiceLJIIJ2 = ServiceManager.LJIIJ(IUserService.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ2, "requireService(...)");
            String currentUserIdStr = ((IUserService) iServiceLJIIJ2).user().getCurrentUserIdStr();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appid=");
            sb.append(iAppId);
            sb.append("&did=");
            sb.append(serverDeviceId);
            sb.append("&uid=");
            sb.append(currentUserIdStr);
            sb.append("&Region=cn&StoreRegion=cn");
            bDImageXUploader.setServerParameter(StringBuilderCache.release(sb));
            bDImageXUploader.setObjectType("image");
            bDImageXUploader.setRWTimeout(40);
            bDImageXUploader.setMaxFailTime(70);
            bDImageXUploader.setTranTimeOutUnit(8);
            bDImageXUploader.setFileRetryCount(1);
            bDImageXUploader.setEnableHttps(1);
            int i = c1427730n9E.LJI;
            if (i > 0) {
                bDImageXUploader.setSliceSize(i);
            }
            int i2 = c1427730n9E.LJII;
            if (i2 > 0) {
                bDImageXUploader.setSocketNum(i2);
            }
            bDImageXUploader.setFilePath(1, strArr);
            bDImageXUploader.setListener(new BDImageXUploaderListener() { // from class: X.0oXh
                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final int imageXUploadCheckNetState(int i3, int i4) {
                    return r2.imageXUploadCheckNetState(i3, i4);
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onLog(int i3, int i4, String str2) {
                    r2.onLog(i3, i4, str2);
                }

                @Override // com.ss.bduploader.BDImageXUploaderListener
                public final void onNotify(int i3, long j, BDImageXInfo bDImageXInfo) {
                    r2.onNotify(i3, j, bDImageXInfo);
                    if (i3 == 0) {
                        bDImageXUploader.close();
                    }
                }
            });
            bDImageXUploader.start();
            return;
        }
        Single.just(this.o).subscribeOn(Schedulers.io()).map(new Function() { // from class: X.0oXM
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
            /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x0148  */
            @Override // io.reactivex.functions.Function
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object apply(java.lang.Object r10) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 337
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1481130oXM.apply(java.lang.Object):java.lang.Object");
            }
        }).zipWith(Single.just(str).subscribeOn(Schedulers.io()).map(new AFunctionS469S0200000_30(this, file, 2)), new BiFunction() { // from class: X.0nxv
            /* JADX WARN: Multi-variable type inference failed */
            @Override // io.reactivex.functions.BiFunction
            public final Object apply(Object obj, Object obj2) throws IOException {
                C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                C1457360nv1 c1457360nv1 = (C1457360nv1) obj2;
                if (c1457360nv1.LIZ) {
                    ((UploadResult) c1430760nE7.data).LIZIZ = c1457360nv1.LIZIZ;
                    return c1430760nE7;
                }
                throw new IOException(c1457360nv1.LIZIZ);
            }
        }).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C941030aUE<UploadResult>>() { // from class: X.0nyO
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.b.b = disposable;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C941030aUE<UploadResult> c941030aUE) {
                String str2;
                UploadResult uploadResult = c941030aUE.data;
                if (uploadResult == null) {
                    str2 = "";
                } else {
                    str2 = uploadResult.LIZIZ;
                }
                this.b.LJJI(uploadResult, str2);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                Context context = this.b.e.getContext();
                if (context != null) {
                    ExceptionUtils.handleException(context, th);
                }
                if (file.length() <= 0) {
                    this.b.getClass();
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11aa34);
                    this.b.LJJ();
                }
            }
        });
    }

    public static ParcelFileDescriptor LJIJI(Context context, Uri uri) {
        if (context != null && uri != null) {
            try {
                return context.getContentResolver().openFileDescriptor(uri, "r");
            } catch (FileNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "gpar3fides8", "java/io/FileNotFoundException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    public final void LJIIL(C1481210oXU c1481210oXU, boolean z) {
        InterfaceC1449200nhr interfaceC1449200nhr = this.F;
        if (interfaceC1449200nhr != null) {
            if (z) {
                interfaceC1449200nhr.onUploadSuccess(c1481210oXU.LIZLLL.LIZ);
                return;
            } else {
                interfaceC1449200nhr.onUploadFail();
                return;
            }
        }
        finishWithResult(c1481210oXU);
    }

    public final void LJJI(UploadResult uploadResult, String str) {
        String strLIZ;
        LJIJJ();
        C1481250oXY c1481250oXY = new C1481250oXY();
        if (uploadResult == null) {
            strLIZ = null;
        } else {
            strLIZ = uploadResult.LIZ();
        }
        c1481250oXY.LIZ = strLIZ;
        C1457290nuu.LIZIZ.getClass();
        c1481250oXY.LIZJ = C1457290nuu.LIZ(str);
        LJIIL(new C1481210oXU(1, 0, "成功", c1481250oXY), true);
    }

    public static String LJIJ(ContentResolver contentResolver, Uri uri) {
        String string = "";
        Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = null;
        try {
            try {
                cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(contentResolver, uri, null, null, null, null);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null && cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                    string = cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(LJIIIZ(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "gdis1na", "java/lang/Exception", ProfileManager.VERSION);
                if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    return string;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.up.enc", "gdis1na", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            return string;
        } catch (Throwable th) {
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                    throw th;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.bro1.j.up.enc", "gdis1na", "java/lang/Exception", ProfileManager.VERSION);
                    throw th;
                }
            }
            throw th;
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JSONObject jSONObject, final CallContext callContext) {
        boolean z;
        boolean z2;
        int iOptInt;
        ImmutableList immutableListOf;
        this.g = callContext;
        String strOptString = jSONObject.optString("type");
        final JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "args");
        if (jSONObject2 == null) {
            LJIIL(new C1481210oXU(1, 4, "参数为空", new C1481250oXY()), false);
            return;
        }
        int i = 1;
        if (Build.VERSION.SDK_INT >= 29) {
            z = true;
        } else {
            z = false;
        }
        this.H = z;
        this.A = jSONObject2.optInt("action_type", 0);
        if (jSONObject2.optInt("disable_edit", 0) != 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.q = z2;
        this.o = jSONObject2.optString("url");
        this.v = jSONObject2.optInt("min_upload_duration_limit");
        this.w = jSONObject2.optInt("max_upload_duration_limit");
        this.B = jSONObject2.optString("min_upload_limit_error_msg");
        this.C = jSONObject2.optString("max_upload_limit_error_msg");
        this.x = jSONObject2.optBoolean("hide_loading");
        this.y = jSONObject2.optBoolean("show_progress");
        this.r = new JSONObject();
        if (JSONObjectProtectorUtils.getJSONObject(jSONObject2, "params") != null) {
            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "params");
            this.r = jSONObject3;
            iOptInt = jSONObject3.optInt("encrypt", -1);
        } else {
            iOptInt = -1;
        }
        if (TextUtils.isEmpty(this.o) || (!this.o.startsWith("https") && iOptInt == 1)) {
            LJIIL(new C1481210oXU(1, 5, "加密情况下必须是https请求", new C1481250oXY()), false);
            return;
        }
        String strOptString2 = jSONObject.optString("token", "");
        if (strOptString2 != null && !strOptString2.isEmpty()) {
            this.D = TokenCert.with(strOptString2);
        }
        if (TextUtils.equals(UGCMonitor.TYPE_VIDEO, strOptString) && (callContext.getContext() instanceof Activity)) {
            int i2 = this.A;
            if (i2 == 0) {
                if (this.H) {
                    immutableListOf = ImmutableList.of((Object[]) new String[]{"android.permission.CAMERA"});
                } else {
                    immutableListOf = ImmutableList.of((Object[]) new String[]{"android.permission.CAMERA", "android.permission.READ_EXTERNAL_STORAGE"});
                }
                Activity activity = (Activity) callContext.getContext();
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8(activity).LIZ(new InterfaceC1774330wAG() { // from class: X.0nul
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... strArr) {
                        UIUtils.displayToastWithIcon(callContext.getContext(), R.drawable.__res_0x7f08667c, R.string.__res_0x7f119482);
                        this.LIZJ.finishWithFailure();
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... strArr) {
                        int iOptInt2 = jSONObject2.optInt("duration_limit", 10000) / 1000;
                        Intent intent = new Intent("android.media.action.VIDEO_CAPTURE");
                        intent.putExtra("android.intent.extra.durationLimit", iOptInt2);
                        intent.putExtra("android.intent.extra.videoQuality", 1);
                        if (this.LIZJ.e.getActivity() == null) {
                            this.LIZJ.finishWithFailure();
                        } else {
                            this.LIZJ.e.startActivityForResult(intent, 9001);
                        }
                    }
                }, this.D, immutableListOf);
                return;
            }
            if (i2 != 1) {
                return;
            }
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            if (jSONObject2.optInt("duration_limit", -1) != -1) {
                LJIIL(new C1481210oXU(i, i, "本地视频不支持duration_limit参数", new C1481250oXY()), false);
                return;
            }
            intent.setType("video/*");
            if (this.e.getActivity() == null) {
                finishWithFailure();
                return;
            } else {
                this.e.startActivityForResult(intent, 9002);
                return;
            }
        }
        if (!TextUtils.equals("picture", strOptString)) {
            return;
        }
        this.i = String.valueOf(System.currentTimeMillis());
        this.l = jSONObject2.optInt("min_width");
        this.k = jSONObject2.optInt("min_height");
        this.f3391m = jSONObject2.optInt("max_width");
        this.n = jSONObject2.optInt("max_height");
        this.s = jSONObject2.optInt("aspect_x", 1);
        this.f3392t = jSONObject2.optInt("aspect_y", 1);
        this.u = jSONObject2.optInt("max_length");
        this.z = jSONObject2.optBoolean("save_album", true);
        final FragmentActivity activity2 = this.e.getActivity();
        String strOptString3 = jSONObject.optString("token", "");
        int i3 = this.A;
        if (i3 == 0) {
            if (strOptString3 != null && !strOptString3.isEmpty()) {
                this.E = TokenCert.with(strOptString3);
            }
            if (this.z) {
                if (this.H) {
                    C1480860oWv.LJIIJ(activity2, this.e, 40004, this.a, LJIILJJIL(), this.E, null);
                    return;
                } else {
                    C1480860oWv.LJIIIZ(activity2, this.e, 40004, this.a, LJIILJJIL(), this.E, null);
                    return;
                }
            }
            final Fragment fragment = this.e;
            final String strLJIILJJIL = LJIILJJIL();
            TokenCert tokenCert = this.E;
            TokenCert tokenCert2 = C1480860oWv.LIZ;
            SettingKey<Boolean> settingKey2 = C0WW3.LIZ;
            C21244117y8 c21244117y8 = new C21244117y8(activity2);
            c21244117y8.LIZLLL = new RunnableC1480880oWx();
            c21244117y8.LJ = new RunnableC1480880oWx();
            c21244117y8.LIZIZ(new InterfaceC1774330wAG() { // from class: X.0nyF
                public final /* synthetic */ String LIZIZ = "/";
                public final /* synthetic */ int LJ = 40004;

                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... strArr) {
                    TokenCert tokenCert3 = C1480860oWv.LIZ;
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... strArr) {
                    Intent intent2 = new Intent("android.media.action.IMAGE_CAPTURE");
                    new StringBuilder();
                    File file = new File(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(activity2).getPath(), this.LIZIZ), "live_jsb_photo");
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file2 = new File(file, strLJIILJJIL);
                    Activity activity3 = activity2;
                    new StringBuilder();
                    Uri uri = TTLiveFileProvider.getUri(activity3, O.C(activity2.getPackageName(), ".ttlive_provider"), file2);
                    if (Build.VERSION.SDK_INT >= 24) {
                        intent2.addFlags(1);
                        intent2.addFlags(2);
                    }
                    intent2.putExtra("output", uri);
                    try {
                        Fragment fragment2 = fragment;
                        if (fragment2 != null) {
                            fragment2.startActivityForResult(intent2, this.LJ);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity2, intent2, this.LJ);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.AppUtil$6", "onPermissionGrant", "java/lang/Exception", ProfileManager.VERSION);
                        UIUtils.displayToastWithIcon(activity2, R.drawable.__res_0x7f08667c, R.string.__res_0x7f119482);
                    }
                }
            }, null, tokenCert, "android.permission.CAMERA");
            return;
        }
        if (i3 != 1) {
            return;
        }
        ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
        if (strOptString3 != null && !strOptString3.isEmpty()) {
            TokenCert.with(strOptString3);
        }
        C1480860oWv.LJIILJJIL(activity2, this.e);
    }

    public static C1457360nv1 LJIIJJI(Context context, ParcelFileDescriptor parcelFileDescriptor, String str) {
        if (parcelFileDescriptor == null) {
            return new C1457360nv1(false, "copy failed");
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context), str);
        FileUtils.writeStreamToFile(new FileInputStream(parcelFileDescriptor.getFileDescriptor()), file.getAbsolutePath());
        if (file.exists()) {
            return new C1457360nv1(true, file.getPath());
        }
        return new C1457360nv1(false, "copy failed");
    }

    public final boolean LJIJJLI(int i, int i2, String str) throws Throwable {
        FileInputStream fileInputStream;
        int i3;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                try {
                    fileInputStream = new FileInputStream(str);
                } catch (FileNotFoundException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
                if (fileInputStream2 != null) {
                }
                throw th;
            }
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.up.enc", "isimsival", "java/io/IOException", ProfileManager.VERSION);
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(fileInputStream, null, options);
            int i4 = options.outWidth;
            if (i <= i4 && i2 <= (i3 = options.outHeight)) {
                if (i4 * i3 > 20971520) {
                    ToastUtil.centerToast(R.string.__res_0x7f11aa3a);
                    try {
                        fileInputStream.close();
                        return false;
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.l.bro1.j.up.enc", "isimsival", "java/io/IOException", ProfileManager.VERSION);
                        return false;
                    }
                }
                fileInputStream.close();
                return true;
            }
            ToastUtil.centerToast(R.string.__res_0x7f11aa3b);
            try {
                fileInputStream.close();
                return false;
            } catch (IOException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.l.bro1.j.up.enc", "isimsival", "java/io/IOException", ProfileManager.VERSION);
                return false;
            }
        } catch (FileNotFoundException e5) {
            e = e5;
            fileInputStream2 = fileInputStream;
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "isimsival", "java/io/FileNotFoundException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (fileInputStream2 != null) {
                fileInputStream2.close();
                return true;
            }
            return true;
        } catch (Throwable th2) {
            th = th2;
            fileInputStream2 = fileInputStream;
            try {
                fileInputStream2.close();
                throw th;
            } catch (IOException e6) {
                CatcherTrace.reportThrowable(e6, "c.b.a.l.bro1.j.up.enc", "isimsival", "java/io/IOException", ProfileManager.VERSION);
                throw th;
            }
        }
    }

    public final void LJJII(UploadResult uploadResult, String str, String str2) {
        LJIJJ();
        try {
            C1481250oXY c1481250oXY = new C1481250oXY();
            c1481250oXY.LIZ = uploadResult.LIZ();
            C1457290nuu.LIZIZ.getClass();
            c1481250oXY.LIZIZ = C1457290nuu.LIZ(str);
            c1481250oXY.LIZJ = C1457290nuu.LIZ(str2);
            C1481210oXU c1481210oXU = new C1481210oXU(1, 0, "成功", c1481250oXY);
            LJJIII(100);
            this.g.sendJsEvent("H5_uploadVideoStatus", c1481210oXU);
            LJIIL(c1481210oXU, true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "oupvisuc1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static C941030aUE LJJIIJZLJL(String str, File file, JSONObject jSONObject) {
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("data", new TypedFile("multipart/form-data", file));
        IHostNetwork iHostNetwork = (IHostNetwork) ServiceManager.getService(INetworkService.class);
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                builderBuildUpon.appendQueryParameter(next, String.valueOf(jSONObject.opt(next)));
            }
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            multipartTypedOutput.writeTo(byteArrayOutputStream);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "upfi", "java/io/IOException", ProfileManager.VERSION);
        }
        String string = builderBuildUpon.build().toString();
        ALogger.d("EncryptedUploadMethod", string);
        String str2 = new String(iHostNetwork.uploadFile(-1, string, new ArrayList(1), multipartTypedOutput.mimeType(), byteArrayOutputStream.toByteArray(), multipartTypedOutput.length(), multipartTypedOutput.md5Stub()).LIZ().LJ);
        C941030aUE c941030aUE = (C941030aUE) GsonProtectorUtils.fromJson(GsonHelper.get(), str2, new TypeToken<C941030aUE<UploadResult>>() { // from class: X.0oXc
        }.getType());
        if (c941030aUE == null) {
            return new C941030aUE();
        }
        try {
            if (c941030aUE.statusCode == 0) {
                return c941030aUE;
            }
            c941030aUE.error = (RequestError) GsonProtectorUtils.fromJson(GsonHelper.get(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str2), "data")), RequestError.class);
            return c941030aUE;
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.bro1.j.up.enc", "upfi", "org/json/JSONException", ProfileManager.VERSION);
            return c941030aUE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActivityResult(int r18, final int r19, android.content.Intent r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1481120oXL.onActivityResult(int, int, android.content.Intent):void");
    }

    public final void LJIIJ(ParcelFileDescriptor parcelFileDescriptor, String str, Context context, C1481230oXW c1481230oXW) throws JSONException, IllegalArgumentException {
        int iIntValue;
        int iIntValue2;
        if (TextUtils.isEmpty(null) && parcelFileDescriptor == null) {
            finishWithFailure();
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        if (parcelFileDescriptor != null) {
            mediaMetadataRetriever.setDataSource(parcelFileDescriptor.getFileDescriptor());
        } else {
            mediaMetadataRetriever.setDataSource((String) null);
        }
        int iIntValue3 = 1960;
        int iIntValue4 = 1080;
        try {
            iIntValue3 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18)).intValue();
            iIntValue4 = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19)).intValue();
            iIntValue = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 20)).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.up.enc", "com3vi", "java/lang/Exception", ProfileManager.VERSION);
            iIntValue = 1600000;
        }
        C1146404Tr c1146404Tr = new SSettingKey<Integer>() { // from class: X.04Tr
        };
        if (c1146404Tr.getValue().intValue() > 0) {
            iIntValue2 = c1146404Tr.getValue().intValue();
        } else {
            iIntValue2 = 8;
        }
        int i = (iIntValue3 * 2) / 3;
        int i2 = (iIntValue4 * 2) / 3;
        int i3 = iIntValue / iIntValue2;
        if (i3 < 600000) {
            i3 = 600000;
        }
        if (i % 2 != 0) {
            i--;
        }
        if (i2 % 2 != 0) {
            i2--;
        }
        if (i3 % 2 != 0) {
            i3--;
        }
        C1481140oXN c1481140oXN = new C1481140oXN(context);
        this.h = c1481140oXN;
        if (parcelFileDescriptor != null) {
            c1481140oXN.LIZIZ = parcelFileDescriptor.getFileDescriptor();
            c1481140oXN.LIZJ = parcelFileDescriptor.getStatSize();
        } else {
            c1481140oXN.LIZ = null;
        }
        final C1481140oXN c1481140oXN2 = this.h;
        c1481140oXN2.LIZLLL = str;
        c1481140oXN2.LJI = iIntValue3;
        c1481140oXN2.LJII = iIntValue4;
        c1481140oXN2.LJ = i;
        c1481140oXN2.LJFF = i2;
        c1481140oXN2.LJIJI = 15;
        c1481140oXN2.LJIJ = i3;
        c1481140oXN2.LJIIIIZZ = c1481230oXW;
        FileDescriptor fileDescriptor = c1481140oXN2.LIZIZ;
        if (fileDescriptor != null) {
            c1481140oXN2.LJIIIZ.setDataSource(fileDescriptor, 0L, c1481140oXN2.LIZJ);
        } else {
            c1481140oXN2.LJIIIZ.setDirectURL(c1481140oXN2.LIZ);
        }
        C1481240oXX c1481240oXX = new C1481240oXX();
        AudioCapturerExternal audioCapturerExternal = new AudioCapturerExternal(44100, 2, 16, null, new AudioCapturer.AudioCaptureObserver() { // from class: X.0oXe
            @Override // com.ss.avframework.capture.audio.AudioCapturer.AudioCaptureObserver
            public final void onAudioCaptureError(int i4, Exception exc) {
            }
        });
        c1481140oXN2.LJIIJJI = audioCapturerExternal;
        audioCapturerExternal.start();
        ExternalVideoCapturer externalVideoCapturer = new ExternalVideoCapturer(null, GLThreadManager.getMainGlHandle());
        c1481140oXN2.LJIIL = externalVideoCapturer;
        externalVideoCapturer.start(c1481140oXN2.LJ, c1481140oXN2.LJFF, c1481140oXN2.LJIJI);
        c1481240oXX.LIZIZ = new C1481300oXd(c1481140oXN2);
        c1481140oXN2.LJIIIZ.setAudioProcessor(c1481240oXX);
        c1481140oXN2.LJIIIZ.setIntOption(430, 2);
        c1481140oXN2.LJIIIZ.setIntOption(199, 1);
        c1481140oXN2.LJIIIZ.setIntOption(610, 0);
        c1481140oXN2.LJIIIZ.setIntOption(666, 1);
        c1481140oXN2.LJIIIZ.setIntOption(665, 1);
        c1481140oXN2.LJIIIZ.setIntOption(7, 0);
        c1481140oXN2.LJIIIZ.setIntOption(216, 1);
        c1481140oXN2.LJIIIZ.setIntOption(4, 1);
        c1481140oXN2.LJIIIZ.setVideoEngineCallback(new C2351041Gtn() { // from class: X.0oXb
            @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
            public final void onCompletion(TTVideoEngine tTVideoEngine) {
                C1481140oXN c1481140oXN3 = c1481140oXN2;
                c1481140oXN3.LJIJJ = true;
                c1481140oXN3.LIZ();
                ALogger.i("VideoCompressManager", "onVideoEngineCompletion");
            }
        });
        c1481140oXN2.LJIILLIIL = true;
        IShortVideoPushManager iShortVideoPushManagerCreateShortVideoPushManager = ShortVideoPushManager.createShortVideoPushManager(c1481140oXN2.LJIILJJIL, c1481140oXN2.LJ, c1481140oXN2.LJFF, 1000, new ShortVideoPushManager.IFrameAvailableListener() { // from class: X.0oXV
            @Override // com.ss.avframework.engine.ShortVideoPushManager.IFrameAvailableListener
            public final void onFrameAvailable(int i4, int i5, int i6, long j) {
                long currentPlaybackTime;
                C1481140oXN c1481140oXN3 = c1481140oXN2;
                if (c1481140oXN3.LJIILLIIL) {
                    c1481140oXN3.LJIIZILJ = j;
                    c1481140oXN3.LJIILLIIL = false;
                }
                ExternalVideoCapturer externalVideoCapturer2 = c1481140oXN3.LJIIL;
                if (externalVideoCapturer2 != null) {
                    if (c1481140oXN3.LJIILLIIL) {
                        currentPlaybackTime = 0;
                    } else {
                        currentPlaybackTime = c1481140oXN3.LJIIIZ.getCurrentPlaybackTime() * 1000;
                    }
                    externalVideoCapturer2.pushVideoFrame(i4, false, i5, i6, (Matrix) null, currentPlaybackTime, (Bundle) null, j - c1481140oXN2.LJIIZILJ);
                }
            }
        });
        c1481140oXN2.LJIILIIL = iShortVideoPushManagerCreateShortVideoPushManager;
        Surface surface = iShortVideoPushManagerCreateShortVideoPushManager.getSurface();
        c1481140oXN2.LJIILL = surface;
        c1481140oXN2.LJIILIIL.activeSurface(surface, c1481140oXN2.LJI, c1481140oXN2.LJII);
        c1481140oXN2.LJIIIZ.setSurface(c1481140oXN2.LJIILL);
        c1481140oXN2.LJIIIZ.setLooping(false);
        c1481140oXN2.LJIIIZ.play();
        if (c1481140oXN2.LJIIJ == null) {
            c1481140oXN2.LJIIJ = RecorderManager.create(null, MediaEngineFactory.create());
        }
        IRecorderManager iRecorderManager = c1481140oXN2.LJIIJ;
        if (iRecorderManager != null) {
            AudioCapturerExternal audioCapturerExternal2 = c1481140oXN2.LJIIJJI;
            if (audioCapturerExternal2 != null) {
                iRecorderManager.setupAudioSource(audioCapturerExternal2);
            }
            ExternalVideoCapturer externalVideoCapturer2 = c1481140oXN2.LJIIL;
            if (externalVideoCapturer2 != null) {
                c1481140oXN2.LJIIJ.setupVideoSource(externalVideoCapturer2);
            }
            IRecorderManager.Config config = c1481140oXN2.LJIIJ.getConfig();
            config.havaVideo = true;
            config.haveAudio = true;
            config.useMediaMuxer = true;
            config.videoWidth = c1481140oXN2.LJ;
            config.videoHeight = c1481140oXN2.LJFF;
            config.videoBitrate = c1481140oXN2.LJIJ;
            config.videoFps = c1481140oXN2.LJIJI;
            config.audioChannel = 2;
            config.audioSample = 44100;
            config.audioBitrate = 64000;
            config.isAlign16 = false;
            c1481140oXN2.LJIIJ.start(c1481140oXN2.LIZLLL, new IRecorderManager.IRecorderListener() { // from class: X.0oXO
                @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
                public final void onRecorderStarted() {
                }

                @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
                public final void onRecorderStoped(String str2) throws JSONException {
                    ALogger.i("VideoCompressManager", "onMgrStoped");
                    C1481140oXN c1481140oXN3 = c1481140oXN2;
                    InterfaceC1481330oXg interfaceC1481330oXg = c1481140oXN3.LJIIIIZZ;
                    if (interfaceC1481330oXg != null && c1481140oXN3.LJIJJ) {
                        c1481140oXN3.LJIJJ = false;
                        C1481230oXW c1481230oXW2 = (C1481230oXW) interfaceC1481330oXg;
                        c1481230oXW2.LJ.LJJIII(50);
                        c1481230oXW2.LJ.p = System.currentTimeMillis() - c1481230oXW2.LIZ;
                        if (!c1481230oXW2.LJ.L && c1481230oXW2.LIZIZ.exists() && c1481230oXW2.LIZIZ.length() != 0) {
                            C1481120oXL c1481120oXL = c1481230oXW2.LJ;
                            if (!c1481120oXL.f3390O) {
                                c1481120oXL.f3390O = true;
                                c1481230oXW2.LIZLLL.onNext(c1481230oXW2.LIZIZ);
                                return;
                            }
                            return;
                        }
                        C1481120oXL c1481120oXL2 = c1481230oXW2.LJ;
                        if (c1481120oXL2.f3390O) {
                            return;
                        }
                        c1481120oXL2.f3390O = true;
                        C1457360nv1 c1457360nv1LJIIJJI = C1481120oXL.LJIIJJI(c1481120oXL2.g.getContext(), C1481120oXL.LJIJI(c1481230oXW2.LJ.e.getContext(), c1481230oXW2.LJ.K), c1481230oXW2.LIZJ);
                        if (c1457360nv1LJIIJJI.LIZ) {
                            c1481230oXW2.LIZLLL.onNext(new File(c1457360nv1LJIIJJI.LIZIZ));
                        } else {
                            c1481230oXW2.LIZLLL.onError(new Throwable(c1457360nv1LJIIJJI.LIZIZ));
                        }
                    }
                }

                @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager.IRecorderListener
                public final void onRecorderError(int i4, Exception exc) {
                    InterfaceC1481330oXg interfaceC1481330oXg = c1481140oXN2.LJIIIIZZ;
                    if (interfaceC1481330oXg != null) {
                        ((C1481230oXW) interfaceC1481330oXg).LJ.L = true;
                    }
                    if (exc != null && !TextUtils.isEmpty(exc.getMessage())) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onMgrError:");
                        sb.append(exc.getMessage());
                        ALogger.i("VideoCompressManager", StringBuilderCache.release(sb));
                        return;
                    }
                    ALogger.i("VideoCompressManager", "onMgrError");
                }
            }, config, 3);
        }
        InterfaceC1481330oXg interfaceC1481330oXg = c1481140oXN2.LJIIIIZZ;
        if (interfaceC1481330oXg == null) {
            return;
        }
        ((C1481230oXW) interfaceC1481330oXg).LJ.LJJIII(1);
    }
}
