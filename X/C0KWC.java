package X;

import android.app.Activity;
import android.content.Intent;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.bridges.utils.SifAdExecutors;
import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KWC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KWC implements C0KXI, InterfaceC540550L1u {
    public final C0KWE LIZ;
    public C0KWH LIZIZ;
    public final WeakReference<Activity> LIZJ;
    public int LIZLLL;
    public String LJ;
    public final Executor LJFF;

    @Override // X.InterfaceC540550L1u
    public final void cancelMultiUpload() {
        this.LIZ.onFailed(0, "Sif User cancelled");
    }

    public static void LIZIZ(Activity activity) {
        if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            return;
        }
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10003);
    }

    @Override // X.InterfaceC540550L1u
    public final void LIZ(List<String> list) throws Throwable {
        byte[] bArrLJ;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            long length = new File(str).length();
            C0KWH c0kwh = this.LIZIZ;
            if (c0kwh != null && c0kwh.LJI) {
                bArrLJ = C527090Kf2.LJ(str);
            } else {
                bArrLJ = null;
            }
            arrayList.add(new C0KSM(str, length, "image", bArrLJ));
        }
        C0KWE c0kwe = this.LIZ;
        C502210Jg0 c502210Jg0 = new C502210Jg0();
        c502210Jg0.LIZ = arrayList;
        c0kwe.LIZ(c502210Jg0);
    }

    public C0KWC(WeakReference activity, C0KXD onFileSelected) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onFileSelected, "onFileSelected");
        this.LIZ = onFileSelected;
        this.LIZJ = activity;
        this.LIZLLL = 1;
        this.LJ = "";
        this.LJFF = SifAdExecutors.LIZ();
    }

    @Override // X.C0KXI
    public final void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        byte[] bArrLJ;
        if (i2 != 0 && intent != null) {
            String fileName = C453100Hiz.LIZ(this.LIZJ.get(), intent.getData());
            if (StringUtils.isEmpty(fileName)) {
                this.LIZ.onFailed(0, "Path empty");
                return;
            }
            if (!new File(fileName).exists()) {
                this.LIZ.onFailed(0, "User cancelled");
                return;
            }
            Intrinsics.checkNotNullExpressionValue(fileName, "fileName");
            this.LJ = fileName;
            final Activity activity = this.LIZJ.get();
            if (activity == null) {
                this.LIZ.onFailed(0, "Activity not found");
                return;
            }
            C0KWH c0kwh = this.LIZIZ;
            if (c0kwh != null && Intrinsics.areEqual(c0kwh.LIZLLL, Boolean.TRUE)) {
                Executor executor = this.LJFF;
                final String str = this.LJ;
                final C0KWE c0kwe = this.LIZ;
                final C0KWH c0kwh2 = this.LIZIZ;
                executor.execute(new Runnable(activity, str, c0kwe, c0kwh2) { // from class: X.0Jgb
                    public CallbackRunnable _d_p;
                    public final C0KWH a;
                    public final String b;
                    public final WeakReference<C0KWE> c;
                    public final WeakReference<Activity> d;

                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        int i3;
                        int i4;
                        String str2 = "";
                        String str3 = this.b;
                        if (str3 == null) {
                            return;
                        }
                        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                        byte[] bArrLJ2 = null;
                        try {
                            C0KWH c0kwh3 = this.a;
                            if (c0kwh3 != null && c0kwh3.LJIIIIZZ > 0 && c0kwh3.LJII > 0) {
                                i3 = c0kwh3.LJII;
                                i4 = c0kwh3.LJIIIIZZ;
                            } else {
                                i3 = 216;
                                i4 = 384;
                            }
                            Activity activity2 = this.d.get();
                            if (activity2 != null) {
                                taskCompletionSource.trySetResult(C527090Kf2.LIZ.LIZ(i3, i4, str3, C527090Kf2.LIZIZ(activity2)));
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.sif.fea.xpi1", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            SifLogger.e("compressUploadImageTask", message, null);
                        }
                        Task task = taskCompletionSource.getTask();
                        Intrinsics.checkNotNullExpressionValue(task, "taskCompletionSource.task");
                        try {
                            task.waitForCompletion();
                        } catch (InterruptedException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.sif.fea.xpi1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                            String message2 = e2.getMessage();
                            if (message2 != null) {
                                str2 = message2;
                            }
                            SifLogger.e("GenerateResponseTask", str2, null);
                        }
                        String compressFilePath = (String) task.getResult();
                        long length = new File(compressFilePath).length();
                        C0KWH c0kwh4 = this.a;
                        if (c0kwh4 != null && c0kwh4.LJI) {
                            bArrLJ2 = C527090Kf2.LJ(compressFilePath);
                        }
                        Intrinsics.checkNotNullExpressionValue(compressFilePath, "compressFilePath");
                        List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0KSM(compressFilePath, length, "image", bArrLJ2));
                        C0KWE c0kwe2 = this.c.get();
                        if (c0kwe2 != null) {
                            C502210Jg0 c502210Jg0 = new C502210Jg0();
                            c502210Jg0.LIZ = listListOf;
                            c0kwe2.LIZ(c502210Jg0);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter(c0kwe, "callback");
                        this.a = c0kwh2;
                        this.b = str;
                        this.c = new WeakReference<>(c0kwe);
                        this.d = new WeakReference<>(activity);
                    }
                });
                return;
            }
            long length = new File(this.LJ).length();
            C0KWH c0kwh3 = this.LIZIZ;
            if (c0kwh3 != null && c0kwh3.LJI) {
                bArrLJ = C527090Kf2.LJ(this.LJ);
            } else {
                bArrLJ = null;
            }
            List<C0KSM> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C0KSM(this.LJ, length, "image", bArrLJ));
            C0KWE c0kwe2 = this.LIZ;
            C502210Jg0 c502210Jg0 = new C502210Jg0();
            c502210Jg0.LIZ = listListOf;
            c0kwe2.LIZ(c502210Jg0);
            return;
        }
        this.LIZ.onFailed(0, "User cancelled");
    }
}
