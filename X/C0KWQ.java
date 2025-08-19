package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaParams;
import com.bytedance.sdk.xbridge.cn.runtime.model.XChooseMediaResults;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.xbridge.utils.BDXFileSelectionMethodHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS537S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0KWQ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KWQ implements InterfaceC523100KWr {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final WeakReference<Activity> LIZ;
    public final InterfaceC502160Jfv LIZIZ;
    public final ExecutorService LIZJ;
    public final ExecutorService LIZLLL;
    public Uri LJ;
    public String LJFF;
    public AsyncTaskC522960KWd LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public final void LIZ(XChooseMediaParams params) {
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
        Activity activity = this.LIZ.get();
        boolean z = false;
        if (activity == null) {
            this.LIZIZ.onFailed(0, "Activity not found");
            return;
        }
        if (!activity.getPackageManager().hasSystemFeature("android.hardware.camera.any")) {
            this.LIZIZ.onFailed(0, "Camera feature not found");
            return;
        }
        if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(activity.getPackageManager()) == null) {
            this.LIZIZ.onFailed(0, "Camera app not found");
            return;
        }
        this.LJII = params.getCameraType();
        Boolean compressImage = params.getCompressImage();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(compressImage, bool) || params.getNeedBase64Data()) {
            z = true;
        }
        this.LJIIIIZZ = z;
        this.LJIIIZ = params.getNeedBase64Data();
        this.LJIIJ = Intrinsics.areEqual(params.getSaveToPhotoAlbum(), bool);
        C0KT6 c0kt6 = params.LIZ;
        if (c0kt6 != null && (num = c0kt6.LIZ) != null) {
            num.intValue();
        }
        final ALambdaS537S0200000_12 aLambdaS537S0200000_12 = new ALambdaS537S0200000_12(this, activity, 96);
        Activity activity2 = this.LIZ.get();
        if (activity2 != null) {
            if (EzPermission.isGranted(activity2, "android.permission.CAMERA")) {
                aLambdaS537S0200000_12.invoke();
                return;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity2, TokenCert.Companion.with("bpea-bdxbridge_upload_image_request_permission"));
            ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0KWZ
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z2, List<String> list, List<String> list2) {
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    if (z2) {
                        aLambdaS537S0200000_12.invoke();
                    } else {
                        this.LIZIZ.onFailed(-6, "Camera permission rejected");
                    }
                }
            });
        }
    }

    public C0KWQ(WeakReference activity, BDXFileSelectionMethodHelper onFileSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.LIZ = activity;
        this.LIZIZ = onFileSelected;
        ThreadPoolType threadPoolType = ThreadPoolType.SERIAL;
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(threadPoolType);
        builderNewBuilder.LIZIZ = "takePhoto";
        this.LIZJ = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        ThreadPoolOptions.Builder builderNewBuilder2 = ThreadPoolOptions.newBuilder(threadPoolType);
        builderNewBuilder2.LIZIZ = "compressPhoto";
        this.LIZLLL = ThreadPoolHelper.createExecutor(builderNewBuilder2.build());
        this.LJII = "";
    }

    @Override // X.InterfaceC523100KWr
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i2 == 0) {
            this.LIZIZ.onFailed(-7, "User cancel");
            return;
        }
        if (i2 == -1) {
            if (this.LJIIIIZZ) {
                ExecutorService executorService = this.LIZLLL;
                final WeakReference<Activity> weakReference = this.LIZ;
                final String strValueOf = String.valueOf(this.LJ);
                final InterfaceC502160Jfv interfaceC502160Jfv = this.LIZIZ;
                final boolean z = this.LJIIIZ;
                executorService.execute(new Runnable(weakReference, strValueOf, interfaceC502160Jfv, z) { // from class: X.0Jfu
                    public CallbackRunnable _d_p;
                    public final WeakReference<Activity> a;
                    public final boolean b;
                    public final String c;
                    public final WeakReference<InterfaceC502160Jfv> d;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity activity;
                        String str = this.c;
                        if (str == null) {
                            return;
                        }
                        WeakReference<Activity> weakReference2 = this.a;
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        if (weakReference2.get() == null) {
                            taskCompletionSource.getTask();
                        }
                        try {
                            AsyncService asyncService = ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class));
                            Activity activity2 = weakReference2.get();
                            Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type android.app.Activity");
                            asyncService.withDialog(activity2);
                            asyncService.execute(AFLambdaS365S0000000_12.get$arr$(911)).onComplete(new ALambdaS137S1100000_12(taskCompletionSource, (TaskCompletionSource<String>) str, (String) 105));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.ut.fea2.bdx2", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("func:takePhotoFeature#compressUploadImageTask,msg:");
                            sb.append(e.getMessage());
                            C1499270p0c.LIZ(StringBuilderCache.release(sb));
                            taskCompletionSource.trySetResult(null);
                        }
                        Task task = taskCompletionSource.getTask();
                        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                        try {
                            task.waitForCompletion();
                        } catch (InterruptedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.ut.fea2.bdx2", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("func:GenerateResponseTask,msg:");
                            sb2.append(e2.getMessage());
                            C1499270p0c.LIZ(StringBuilderCache.release(sb2));
                        }
                        String str2 = (String) task.getResult();
                        if (str2 != null) {
                            XChooseMediaResults.FileInfo fileInfo = new XChooseMediaResults.FileInfo(str2, new File(str2).length(), "image", null);
                            if (this.b && (activity = this.a.get()) != null) {
                                String strLIZ = C453090Hiy.LIZ(activity, Uri.parse(str2));
                                String str3 = "";
                                if (strLIZ == null) {
                                    strLIZ = "";
                                }
                                try {
                                    String strLIZLLL = FileUtils.LIZLLL(strLIZ);
                                    Intrinsics.checkNotNull(strLIZLLL);
                                    str3 = strLIZLLL;
                                } catch (IOException e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xb.ut.fea2.bdx5", "encfipattbas2bin", "java/io/IOException", ProfileManager.VERSION);
                                }
                                fileInfo.setBase64Data(str3);
                            }
                            List<XChooseMediaResults.FileInfo> listListOf = CollectionsKt__CollectionsJVMKt.listOf(fileInfo);
                            InterfaceC502160Jfv interfaceC502160Jfv2 = this.d.get();
                            if (interfaceC502160Jfv2 != null) {
                                XChooseMediaResults xChooseMediaResults = new XChooseMediaResults();
                                xChooseMediaResults.setTempFiles(listListOf);
                                interfaceC502160Jfv2.LIZ(xChooseMediaResults);
                                if (Unit.INSTANCE != null) {
                                    return;
                                }
                            }
                        }
                        InterfaceC502160Jfv interfaceC502160Jfv3 = this.d.get();
                        if (interfaceC502160Jfv3 != null) {
                            interfaceC502160Jfv3.onFailed(0, "CompressFilePath is null");
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(weakReference, "ctxRef");
                        Intrinsics.checkNotNullParameter(interfaceC502160Jfv, "callback");
                        this.a = weakReference;
                        this.b = z;
                        this.c = strValueOf;
                        this.d = new WeakReference<>(interfaceC502160Jfv);
                    }
                });
                return;
            }
            long length = BdMediaFileSystem.getLength(this.LIZ.get(), this.LJ);
            String strValueOf2 = this.LJFF;
            if (strValueOf2 == null) {
                strValueOf2 = String.valueOf(this.LJ);
            }
            List<XChooseMediaResults.FileInfo> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new XChooseMediaResults.FileInfo(strValueOf2, length, "image", null));
            InterfaceC502160Jfv interfaceC502160Jfv2 = this.LIZIZ;
            XChooseMediaResults xChooseMediaResults = new XChooseMediaResults();
            xChooseMediaResults.setTempFiles(listListOf);
            interfaceC502160Jfv2.LIZ(xChooseMediaResults);
        }
    }
}
