package X;

import android.app.Activity;
import android.content.Intent;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KbD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524720KbD implements InterfaceC524990Kbe {
    public C524750KbG LIZ;
    public final WeakReference<Activity> LIZIZ;
    public final InterfaceC524770KbI LIZJ;
    public final ExecutorService LIZLLL = ThreadUtils.LIZIZ();
    public final ExecutorService LJ = ThreadUtils.LIZIZ();
    public String LJFF = "";
    public AsyncTaskC524690KbA LJI;

    public final void LIZ(C524750KbG c524750KbG) {
        InterfaceC524700KbB interfaceC524700KbB;
        this.LIZ = c524750KbG;
        final Activity activity = this.LIZIZ.get();
        if (activity != null) {
            C1256270igg c1256270igg = C1256270igg.LIZJ;
            if (c1256270igg.LIZIZ().LJFF != null && (interfaceC524700KbB = c1256270igg.LIZIZ().LJFF) != null) {
                ((C537230KvO) interfaceC524700KbB).LIZIZ(activity, c524750KbG.LIZJ, C524840KbP.d);
                return;
            }
            if (!activity.getPackageManager().hasSystemFeature("android.hardware.camera.any")) {
                this.LIZJ.onFailed(0, "Camera feature not found");
                return;
            }
            if (new Intent("android.media.action.IMAGE_CAPTURE").resolveActivity(activity.getPackageManager()) == null) {
                this.LIZJ.onFailed(0, "Camera app not found");
                return;
            }
            C0KSG.LIZ.getClass();
            if (C0KSG.LIZ(activity, "android.permission.CAMERA")) {
                AsyncTaskC524690KbA asyncTaskC524690KbA = this.LJI;
                if (asyncTaskC524690KbA != null) {
                    asyncTaskC524690KbA.cancel(false);
                }
                AsyncTaskC524690KbA asyncTaskC524690KbA2 = new AsyncTaskC524690KbA(activity, this);
                AsyncTaskHook.executeOnExecutor(asyncTaskC524690KbA2, this.LIZLLL, new Void[0]);
                this.LJI = asyncTaskC524690KbA2;
                return;
            }
            C0KSG.LIZJ(activity, new C0JYF() { // from class: X.0KbC
                @Override // X.C0JYF
                public final void onAllGranted() {
                    C524720KbD c524720KbD = this;
                    Activity activity2 = activity;
                    AsyncTaskC524690KbA asyncTaskC524690KbA3 = c524720KbD.LJI;
                    if (asyncTaskC524690KbA3 != null) {
                        asyncTaskC524690KbA3.cancel(false);
                    }
                    AsyncTaskC524690KbA asyncTaskC524690KbA4 = new AsyncTaskC524690KbA(activity2, c524720KbD);
                    AsyncTaskHook.executeOnExecutor(asyncTaskC524690KbA4, c524720KbD.LIZLLL, new Void[0]);
                    c524720KbD.LJI = asyncTaskC524690KbA4;
                }

                @Override // X.C0JYF
                public final void LIZ(String[] strArr) {
                    this.LIZJ.onFailed(0, "Camera permission denied");
                }
            }, "android.permission.CAMERA");
            return;
        }
        this.LIZJ.onFailed(0, "Activity not found");
    }

    public C524720KbD(WeakReference weakReference, C524860KbR c524860KbR) {
        this.LIZIZ = weakReference;
        this.LIZJ = c524860KbR;
    }

    @Override // X.InterfaceC524990Kbe
    public final void onActivityResult(int i, int i2, Intent intent) {
        byte[] bArrLIZJ;
        byte[] bArrLIZJ2 = null;
        if (i == 10002) {
            if (i2 == -1 && intent != null) {
                ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key.shooting.result");
                ArrayList arrayList = new ArrayList();
                if (stringArrayListExtra != null) {
                    Iterator<String> it = stringArrayListExtra.iterator();
                    while (it.hasNext()) {
                        String it2 = it.next();
                        long length = new File(it2).length();
                        C524750KbG c524750KbG = this.LIZ;
                        if (c524750KbG != null && c524750KbG.LJFF) {
                            bArrLIZJ = C453270HjG.LIZJ(it2);
                        } else {
                            bArrLIZJ = null;
                        }
                        Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                        arrayList.add(new C524900KbV(it2, length, "image", bArrLIZJ));
                    }
                }
                InterfaceC524770KbI interfaceC524770KbI = this.LIZJ;
                C524760KbH c524760KbH = new C524760KbH();
                c524760KbH.LIZ = arrayList;
                interfaceC524770KbI.LIZ(c524760KbH);
                return;
            }
            this.LIZJ.onFailed(0, "User cancel");
            return;
        }
        if (i2 == 0) {
            this.LIZJ.onFailed(0, "User cancel");
            return;
        }
        if (i2 == -1) {
            final Activity activity = this.LIZIZ.get();
            if (activity == null) {
                this.LIZJ.onFailed(0, "Activity not found");
                return;
            }
            C524750KbG c524750KbG2 = this.LIZ;
            if (c524750KbG2 != null && c524750KbG2.LIZLLL) {
                ExecutorService executorService = this.LJ;
                final String str = this.LJFF;
                final InterfaceC524770KbI interfaceC524770KbI2 = this.LIZJ;
                final C524750KbG c524750KbG3 = this.LIZ;
                executorService.execute(new Runnable(activity, str, interfaceC524770KbI2, c524750KbG3) { // from class: X.0KbE
                    public CallbackRunnable _d_p;
                    public final String a;
                    public final WeakReference<InterfaceC524770KbI> b;
                    public final WeakReference<Activity> c;
                    public final C524750KbG d;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i3;
                        int i4;
                        String str2 = this.a;
                        if (str2 != null) {
                            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
                            byte[] bArrLIZJ3 = null;
                            try {
                                C524750KbG c524750KbG4 = this.d;
                                if (c524750KbG4 != null && c524750KbG4.LJII > 0 && c524750KbG4.LJI > 0) {
                                    i3 = c524750KbG4.LJI;
                                    i4 = c524750KbG4.LJII;
                                } else {
                                    i3 = 216;
                                    i4 = 384;
                                }
                                Activity activity2 = this.c.get();
                                if (activity2 != null) {
                                    taskCompletionSource.trySetResult(C527100Kf3.LIZIZ(i3, i4, str2, C527100Kf3.LIZJ(activity2)));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.fea2.xta3", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            Task task = taskCompletionSource.getTask();
                            Intrinsics.checkExpressionValueIsNotNull(task, "taskCompletionSource.task");
                            try {
                                task.waitForCompletion();
                            } catch (InterruptedException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.xb.ut.fea2.xta3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            String compressFilePath = (String) task.getResult();
                            long length2 = new File(compressFilePath).length();
                            C524750KbG c524750KbG5 = this.d;
                            if (c524750KbG5 != null && c524750KbG5.LJFF) {
                                bArrLIZJ3 = C453270HjG.LIZJ(compressFilePath);
                            }
                            Intrinsics.checkExpressionValueIsNotNull(compressFilePath, "compressFilePath");
                            List<C524900KbV> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C524900KbV(compressFilePath, length2, "image", bArrLIZJ3));
                            InterfaceC524770KbI interfaceC524770KbI3 = this.b.get();
                            if (interfaceC524770KbI3 != null) {
                                C524760KbH c524760KbH2 = new C524760KbH();
                                c524760KbH2.LIZ = listListOf;
                                interfaceC524770KbI3.LIZ(c524760KbH2);
                            }
                        }
                    }

                    {
                        this.d = c524750KbG3;
                        this.a = str;
                        this.b = new WeakReference<>(interfaceC524770KbI2);
                        this.c = new WeakReference<>(activity);
                    }
                });
                return;
            }
            long length2 = new File(this.LJFF).length();
            C524750KbG c524750KbG4 = this.LIZ;
            if (c524750KbG4 != null && c524750KbG4.LJFF) {
                bArrLIZJ2 = C453270HjG.LIZJ(this.LJFF);
            }
            List<C524900KbV> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C524900KbV(this.LJFF, length2, "image", bArrLIZJ2));
            InterfaceC524770KbI interfaceC524770KbI3 = this.LIZJ;
            C524760KbH c524760KbH2 = new C524760KbH();
            c524760KbH2.LIZ = listListOf;
            interfaceC524770KbI3.LIZ(c524760KbH2);
        }
    }
}
