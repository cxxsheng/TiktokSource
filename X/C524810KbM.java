package X;

import android.app.Activity;
import android.content.Intent;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.xbridge.utils.upload.RifleImageChooseUploadActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524810KbM implements InterfaceC524990Kbe {
    public C524750KbG LIZ;
    public final WeakReference<Activity> LIZIZ;
    public final InterfaceC524770KbI LIZJ;
    public int LIZLLL = 1;
    public String LJ = "";
    public final ExecutorService LJFF = ThreadUtils.LIZIZ();

    public static void LIZJ(Activity activity) {
        if (!Intrinsics.areEqual("mounted", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState())) {
            return;
        }
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction("android.intent.action.GET_CONTENT");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 10003);
    }

    public final void LIZ(C524750KbG c524750KbG) {
        this.LIZ = c524750KbG;
        int i = c524750KbG.LIZJ;
        this.LIZLLL = i;
        boolean z = true;
        if (i <= 1) {
            z = false;
        }
        if (z) {
            Activity activity = this.LIZIZ.get();
            if (activity != null) {
                final Activity activity2 = activity;
                if (C524940KbZ.LIZ(activity2)) {
                    Intent intent = new Intent(activity2, (Class<?>) RifleImageChooseUploadActivity.class);
                    intent.putExtra("maxSelectNum", this.LIZLLL);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
                    RifleImageChooseUploadActivity.k = this;
                    return;
                }
                C0KSG.LIZ.getClass();
                C0KSG.LIZJ(activity2, new C0JYF() { // from class: X.0KbQ
                    @Override // X.C0JYF
                    public final void onAllGranted() {
                        C524810KbM c524810KbM = this.LIZ;
                        Activity activity3 = activity2;
                        c524810KbM.getClass();
                        Intent intent2 = new Intent(activity3, (Class<?>) RifleImageChooseUploadActivity.class);
                        intent2.putExtra("maxSelectNum", c524810KbM.LIZLLL);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity3, intent2);
                        RifleImageChooseUploadActivity.k = c524810KbM;
                    }

                    @Override // X.C0JYF
                    public final void LIZ(String[] strArr) {
                        this.LIZ.LIZJ.onFailed(0, "Permission rejected");
                    }
                }, "android.permission.WRITE_EXTERNAL_STORAGE");
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
        }
        Activity activity3 = this.LIZIZ.get();
        if (activity3 != null) {
            final Activity activity4 = activity3;
            if (C524940KbZ.LIZ(activity4)) {
                LIZJ(activity4);
                return;
            }
            C0KSG.LIZ.getClass();
            C0KSG.LIZJ(activity4, new C0JYF() { // from class: X.0KbS
                @Override // X.C0JYF
                public final void onAllGranted() {
                    C524810KbM c524810KbM = this.LIZ;
                    Activity activity5 = activity4;
                    c524810KbM.getClass();
                    C524810KbM.LIZJ(activity5);
                }

                @Override // X.C0JYF
                public final void LIZ(String[] strArr) {
                    this.LIZ.LIZJ.onFailed(0, "Permission rejected");
                }
            }, "android.permission.WRITE_EXTERNAL_STORAGE");
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
    }

    public final void LIZIZ(List<String> list) {
        byte[] bArrLIZJ;
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            long length = new File(str).length();
            C524750KbG c524750KbG = this.LIZ;
            if (c524750KbG != null && c524750KbG.LJFF) {
                bArrLIZJ = C453270HjG.LIZJ(str);
            } else {
                bArrLIZJ = null;
            }
            arrayList.add(new C524900KbV(str, length, "image", bArrLIZJ));
        }
        InterfaceC524770KbI interfaceC524770KbI = this.LIZJ;
        C524760KbH c524760KbH = new C524760KbH();
        c524760KbH.LIZ = arrayList;
        interfaceC524770KbI.LIZ(c524760KbH);
    }

    public C524810KbM(WeakReference weakReference, C524860KbR c524860KbR) {
        this.LIZIZ = weakReference;
        this.LIZJ = c524860KbR;
    }

    @Override // X.InterfaceC524990Kbe
    public final void onActivityResult(int i, int i2, Intent intent) {
        byte[] bArrLIZJ;
        if (i2 != 0 && intent != null) {
            String fileName = C453270HjG.LIZ(this.LIZIZ.get(), intent.getData());
            if (StringUtils.isEmpty(fileName)) {
                this.LIZJ.onFailed(0, "Path empty");
                return;
            }
            if (!new File(fileName).exists()) {
                this.LIZJ.onFailed(0, "User cancelled");
                return;
            }
            Intrinsics.checkExpressionValueIsNotNull(fileName, "fileName");
            this.LJ = fileName;
            final Activity activity = this.LIZIZ.get();
            if (activity == null) {
                this.LIZJ.onFailed(0, "Activity not found");
                return;
            }
            C524750KbG c524750KbG = this.LIZ;
            if (c524750KbG != null && c524750KbG.LIZLLL) {
                ExecutorService executorService = this.LJFF;
                final String str = this.LJ;
                final InterfaceC524770KbI interfaceC524770KbI = this.LIZJ;
                final C524750KbG c524750KbG2 = this.LIZ;
                executorService.execute(new Runnable(activity, str, interfaceC524770KbI, c524750KbG2) { // from class: X.0KbF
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
                            byte[] bArrLIZJ2 = null;
                            try {
                                C524750KbG c524750KbG3 = this.d;
                                if (c524750KbG3 != null && c524750KbG3.LJII > 0 && c524750KbG3.LJI > 0) {
                                    i3 = c524750KbG3.LJI;
                                    i4 = c524750KbG3.LJII;
                                } else {
                                    i3 = 216;
                                    i4 = 384;
                                }
                                Activity activity2 = this.c.get();
                                if (activity2 != null) {
                                    taskCompletionSource.trySetResult(C527100Kf3.LIZIZ(i3, i4, str2, C527100Kf3.LIZJ(activity2)));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.xb.ut.fea2.xpi1", "com3upimta", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            Task task = taskCompletionSource.getTask();
                            Intrinsics.checkExpressionValueIsNotNull(task, "taskCompletionSource.task");
                            try {
                                task.waitForCompletion();
                            } catch (InterruptedException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.ie.a.rif.xb.ut.fea2.xpi1", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                            }
                            String compressFilePath = (String) task.getResult();
                            long length = new File(compressFilePath).length();
                            C524750KbG c524750KbG4 = this.d;
                            if (c524750KbG4 != null && c524750KbG4.LJFF) {
                                bArrLIZJ2 = C453270HjG.LIZJ(compressFilePath);
                            }
                            Intrinsics.checkExpressionValueIsNotNull(compressFilePath, "compressFilePath");
                            List<C524900KbV> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C524900KbV(compressFilePath, length, "image", bArrLIZJ2));
                            InterfaceC524770KbI interfaceC524770KbI2 = this.b.get();
                            if (interfaceC524770KbI2 != null) {
                                C524760KbH c524760KbH = new C524760KbH();
                                c524760KbH.LIZ = listListOf;
                                interfaceC524770KbI2.LIZ(c524760KbH);
                            }
                        }
                    }

                    {
                        this.d = c524750KbG2;
                        this.a = str;
                        this.b = new WeakReference<>(interfaceC524770KbI);
                        this.c = new WeakReference<>(activity);
                    }
                });
                return;
            }
            long length = new File(this.LJ).length();
            C524750KbG c524750KbG3 = this.LIZ;
            if (c524750KbG3 != null && c524750KbG3.LJFF) {
                bArrLIZJ = C453270HjG.LIZJ(this.LJ);
            } else {
                bArrLIZJ = null;
            }
            List<C524900KbV> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C524900KbV(this.LJ, length, "image", bArrLIZJ));
            InterfaceC524770KbI interfaceC524770KbI2 = this.LIZJ;
            C524760KbH c524760KbH = new C524760KbH();
            c524760KbH.LIZ = listListOf;
            interfaceC524770KbI2.LIZ(c524760KbH);
            return;
        }
        this.LIZJ.onFailed(0, "User cancelled");
    }
}
