package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import bolts.Task;
import bolts.TaskCompletionSource;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.aweme.utils.FileUtils;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0KWO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KWO implements InterfaceC523110KWs {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final WeakReference<Activity> LIZ;
    public final InterfaceC502180Jfx LIZIZ;
    public final ExecutorService LIZJ;
    public final ExecutorService LIZLLL;
    public Uri LJ;
    public String LJFF;
    public AsyncTaskC522970KWe LJI;
    public String LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public C0KWO(WeakReference activity, C0KWS onFileSelected) {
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

    @Override // X.InterfaceC523110KWs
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
                final InterfaceC502180Jfx interfaceC502180Jfx = this.LIZIZ;
                final boolean z = this.LJIIIZ;
                executorService.execute(new Runnable(weakReference, strValueOf, interfaceC502180Jfx, z) { // from class: X.0Jfw
                    public CallbackRunnable _d_p;
                    public final WeakReference<Activity> a;
                    public final boolean b;
                    public final String c;
                    public final WeakReference<InterfaceC502180Jfx> d;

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
                            asyncService.execute(AFLambdaS365S0000000_12.get$arr$(913)).onComplete(new ALambdaS137S1100000_12(taskCompletionSource, (TaskCompletionSource<String>) str, (String) 106));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xb.ut.fea2.xta3", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            taskCompletionSource.trySetResult(null);
                        }
                        Task task = taskCompletionSource.getTask();
                        Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
                        try {
                            task.waitForCompletion();
                        } catch (InterruptedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xb.ut.fea2.xta3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                        String str2 = (String) task.getResult();
                        if (str2 != null) {
                            C0KSM c0ksm = new C0KSM(str2, new File(str2).length(), "image", null);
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
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.xb.ut.fea2.xta9", "encfipattbas2bin", "java/io/IOException", ProfileManager.VERSION);
                                }
                                c0ksm.LJ = str3;
                            }
                            List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c0ksm);
                            InterfaceC502180Jfx interfaceC502180Jfx2 = this.d.get();
                            if (interfaceC502180Jfx2 != null) {
                                C502210Jg0 c502210Jg0 = new C502210Jg0();
                                c502210Jg0.LIZ = listListOf;
                                interfaceC502180Jfx2.LIZ(c502210Jg0);
                                if (Unit.INSTANCE != null) {
                                    return;
                                }
                            }
                        }
                        InterfaceC502180Jfx interfaceC502180Jfx3 = this.d.get();
                        if (interfaceC502180Jfx3 != null) {
                            interfaceC502180Jfx3.onFailed(0, "CompressFilePath is null");
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(weakReference, "ctxRef");
                        Intrinsics.checkNotNullParameter(interfaceC502180Jfx, "callback");
                        this.a = weakReference;
                        this.b = z;
                        this.c = strValueOf;
                        this.d = new WeakReference<>(interfaceC502180Jfx);
                    }
                });
                return;
            }
            long length = BdMediaFileSystem.getLength(this.LIZ.get(), this.LJ);
            String strValueOf2 = this.LJFF;
            if (strValueOf2 == null) {
                strValueOf2 = String.valueOf(this.LJ);
            }
            List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0KSM(strValueOf2, length, "image", null));
            InterfaceC502180Jfx interfaceC502180Jfx2 = this.LIZIZ;
            C502210Jg0 c502210Jg0 = new C502210Jg0();
            c502210Jg0.LIZ = listListOf;
            interfaceC502180Jfx2.LIZ(c502210Jg0);
        }
    }
}
