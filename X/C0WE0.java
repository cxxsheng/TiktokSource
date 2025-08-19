package X;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.DirectorModuleApi;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.model.BDRRUIGesture;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.view.panel.FloatPanel;
import com.bytedance.oscar.common.view.panel.RecordStatusEnum;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.oscar.module.director.business.DirectorTask;
import com.bytedance.oscar.threads.OscarDispatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WE0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WE0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DirectorTask a;
    public final /* synthetic */ Activity b;

    public C0WE0(DirectorTask directorTask, Activity activity) {
        this.a = directorTask;
        this.b = activity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objInvoke;
        DirectorModuleApi directorModuleApi;
        Object objInvoke2;
        final Boolean boolValueOf = null;
        if (C0WE2.LIZ) {
            Function0<Object> function0 = C823930WDs.LIZ.get(DirectorModuleApi.class);
            if (function0 != null) {
                objInvoke2 = function0.invoke();
            } else {
                objInvoke2 = null;
            }
            if (!(objInvoke2 instanceof DirectorModuleApi)) {
                objInvoke2 = null;
            }
            directorModuleApi = (DirectorModuleApi) objInvoke2;
            if (directorModuleApi == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get ");
                sb.append(DirectorModuleApi.class.getName());
                sb.append(" before init, ");
                sb.append("please check your init logic, and ensure deploy by reflect in SpearCollector");
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        } else {
            try {
                Function0<Object> function02 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                if (function02 != null) {
                    objInvoke = function02.invoke();
                } else {
                    objInvoke = null;
                }
                if (!(objInvoke instanceof DirectorModuleApi)) {
                    objInvoke = null;
                }
                directorModuleApi = (DirectorModuleApi) objInvoke;
                if (directorModuleApi != null) {
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.mod.director.bu.DirectorTask$onActivityResumed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            }
            Window window = this.b.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), new Runnable() { // from class: X.0WG5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws InterruptedException {
                    Window window2;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    Object objInvoke3;
                    DirectorModuleApi directorModuleApi2;
                    Object objInvoke4;
                    Window window3;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                    View rootView;
                    LLog.LIZIZ("DirectorTask", "isCapturing:" + boolValueOf + ",markGestureTypeLaunch:" + this.a.a.g, new Object[0]);
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        C0WE0 c0we0 = this.a;
                        if (!c0we0.a.g) {
                            LLog.LIZIZ("DirectorTask", "onStartCapture activity_name:".concat(c0we0.b.getClass().getSimpleName()), new Object[0]);
                            CmdManager.LJJI.getClass();
                            AppLifeCircleMgr.g.getClass();
                            Activity topActivity = AppLifeCircleMgr.getTopActivity();
                            if (topActivity != null && (window3 = topActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null && (rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getRootView()) != null) {
                                CmdManager.LJIIIZ(rootView, 2, new C0WTJ() { // from class: X.0WTI
                                    @Override // X.C0WTJ
                                    public void onGestureEvent(final BDRRUIGesture bDRRUIGesture) {
                                        LLog.LIZIZ("CmdManager", "onStartCapture", new Object[0]);
                                        OscarDispatcher.LJI.getClass();
                                        OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0WTK
                                            public CallbackRunnable _d_p;

                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                CmdManager.LJJI.getClass();
                                                CmdManager.LJI.add(bDRRUIGesture);
                                            }
                                        });
                                    }
                                });
                            }
                            this.a.a.g = true;
                            C823920WDr.LIZ("开始录制吧");
                            FloatPanel floatPanel = FloatPanel.LIZLLL;
                            RecordStatusEnum recordStatusEnum = RecordStatusEnum.RECORDING;
                            floatPanel.getClass();
                            FloatPanel.LIZ(recordStatusEnum);
                            Object obj = null;
                            if (C0WE2.LIZ) {
                                Function0<Object> function03 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                                if (function03 != null) {
                                    objInvoke4 = function03.invoke();
                                } else {
                                    objInvoke4 = null;
                                }
                                if (objInvoke4 instanceof DirectorModuleApi) {
                                    obj = objInvoke4;
                                }
                                directorModuleApi2 = (DirectorModuleApi) obj;
                                if (directorModuleApi2 == null) {
                                    throw new RuntimeException("get " + DirectorModuleApi.class.getName() + " before init, please check your init logic, and ensure deploy by reflect in SpearCollector");
                                }
                            } else {
                                try {
                                    Function0<Object> function04 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                                    if (function04 != null) {
                                        objInvoke3 = function04.invoke();
                                    } else {
                                        objInvoke3 = null;
                                    }
                                    if (!(objInvoke3 instanceof DirectorModuleApi)) {
                                        objInvoke3 = null;
                                    }
                                    directorModuleApi2 = (DirectorModuleApi) objInvoke3;
                                    if (directorModuleApi2 != null) {
                                    }
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.os.mod.director.bu.DirectorTask$onActivityResumed$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            }
                            directorModuleApi2.startRecord();
                        }
                    }
                    if (!DirectorTask.j) {
                        Activity activity = this.a.b;
                        ArrayList arrayList = new ArrayList();
                        if (ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") != 0) {
                            arrayList.add("android.permission.RECORD_AUDIO");
                        }
                        if (ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                        }
                        if (ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                        }
                        if (ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0) {
                            arrayList.add("android.permission.CAMERA");
                        }
                        if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                        }
                        if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_CONTACTS") != 0) {
                            arrayList.add("android.permission.READ_CONTACTS");
                        }
                        if (Build.VERSION.SDK_INT >= 30 && ContextCompat.checkSelfPermission(activity, "android.permission.QUERY_ALL_PACKAGES") != 0) {
                            arrayList.add("android.permission.QUERY_ALL_PACKAGES");
                        }
                        if (!arrayList.isEmpty()) {
                            Object[] array = arrayList.toArray(new String[0]);
                            if (array != null) {
                                ActivityCompat.requestPermissions(activity, (String[]) array, 1);
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                            }
                        }
                        DirectorTask.j = true;
                    }
                    CmdManager.LJJI.getClass();
                    if (CmdManager.LJ()) {
                        DirectorTask directorTask = this.a.a;
                        if (!directorTask.h) {
                            directorTask.h = true;
                            AppLifeCircleMgr.g.getClass();
                            Activity topActivity2 = AppLifeCircleMgr.getTopActivity();
                            if (topActivity2 != null && (window2 = topActivity2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView();
                            }
                        }
                    }
                }
            });
        }
        boolValueOf = Boolean.valueOf(directorModuleApi.isCapturing());
        Window window2 = this.b.getWindow();
        Intrinsics.checkExpressionValueIsNotNull(window2, "activity.window");
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2), new Runnable() { // from class: X.0WG5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws InterruptedException {
                Window window22;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                Object objInvoke3;
                DirectorModuleApi directorModuleApi2;
                Object objInvoke4;
                Window window3;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
                View rootView;
                LLog.LIZIZ("DirectorTask", "isCapturing:" + boolValueOf + ",markGestureTypeLaunch:" + this.a.a.g, new Object[0]);
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    C0WE0 c0we0 = this.a;
                    if (!c0we0.a.g) {
                        LLog.LIZIZ("DirectorTask", "onStartCapture activity_name:".concat(c0we0.b.getClass().getSimpleName()), new Object[0]);
                        CmdManager.LJJI.getClass();
                        AppLifeCircleMgr.g.getClass();
                        Activity topActivity = AppLifeCircleMgr.getTopActivity();
                        if (topActivity != null && (window3 = topActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null && (rootView = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getRootView()) != null) {
                            CmdManager.LJIIIZ(rootView, 2, new C0WTJ() { // from class: X.0WTI
                                @Override // X.C0WTJ
                                public void onGestureEvent(final BDRRUIGesture bDRRUIGesture) {
                                    LLog.LIZIZ("CmdManager", "onStartCapture", new Object[0]);
                                    OscarDispatcher.LJI.getClass();
                                    OscarDispatcher.LIZ().execute(new Runnable() { // from class: X.0WTK
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            CmdManager.LJJI.getClass();
                                            CmdManager.LJI.add(bDRRUIGesture);
                                        }
                                    });
                                }
                            });
                        }
                        this.a.a.g = true;
                        C823920WDr.LIZ("开始录制吧");
                        FloatPanel floatPanel = FloatPanel.LIZLLL;
                        RecordStatusEnum recordStatusEnum = RecordStatusEnum.RECORDING;
                        floatPanel.getClass();
                        FloatPanel.LIZ(recordStatusEnum);
                        Object obj = null;
                        if (C0WE2.LIZ) {
                            Function0<Object> function03 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                            if (function03 != null) {
                                objInvoke4 = function03.invoke();
                            } else {
                                objInvoke4 = null;
                            }
                            if (objInvoke4 instanceof DirectorModuleApi) {
                                obj = objInvoke4;
                            }
                            directorModuleApi2 = (DirectorModuleApi) obj;
                            if (directorModuleApi2 == null) {
                                throw new RuntimeException("get " + DirectorModuleApi.class.getName() + " before init, please check your init logic, and ensure deploy by reflect in SpearCollector");
                            }
                        } else {
                            try {
                                Function0<Object> function04 = C823930WDs.LIZ.get(DirectorModuleApi.class);
                                if (function04 != null) {
                                    objInvoke3 = function04.invoke();
                                } else {
                                    objInvoke3 = null;
                                }
                                if (!(objInvoke3 instanceof DirectorModuleApi)) {
                                    objInvoke3 = null;
                                }
                                directorModuleApi2 = (DirectorModuleApi) objInvoke3;
                                if (directorModuleApi2 != null) {
                                }
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.os.mod.director.bu.DirectorTask$onActivityResumed$1$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                        directorModuleApi2.startRecord();
                    }
                }
                if (!DirectorTask.j) {
                    Activity activity = this.a.b;
                    ArrayList arrayList = new ArrayList();
                    if (ContextCompat.checkSelfPermission(activity, "android.permission.RECORD_AUDIO") != 0) {
                        arrayList.add("android.permission.RECORD_AUDIO");
                    }
                    if (ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_FINE_LOCATION") != 0) {
                        arrayList.add("android.permission.ACCESS_FINE_LOCATION");
                    }
                    if (ContextCompat.checkSelfPermission(activity, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
                        arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if (ContextCompat.checkSelfPermission(activity, "android.permission.CAMERA") != 0) {
                        arrayList.add("android.permission.CAMERA");
                    }
                    if (ContextCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                    }
                    if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_CONTACTS") != 0) {
                        arrayList.add("android.permission.READ_CONTACTS");
                    }
                    if (Build.VERSION.SDK_INT >= 30 && ContextCompat.checkSelfPermission(activity, "android.permission.QUERY_ALL_PACKAGES") != 0) {
                        arrayList.add("android.permission.QUERY_ALL_PACKAGES");
                    }
                    if (!arrayList.isEmpty()) {
                        Object[] array = arrayList.toArray(new String[0]);
                        if (array != null) {
                            ActivityCompat.requestPermissions(activity, (String[]) array, 1);
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                        }
                    }
                    DirectorTask.j = true;
                }
                CmdManager.LJJI.getClass();
                if (CmdManager.LJ()) {
                    DirectorTask directorTask = this.a.a;
                    if (!directorTask.h) {
                        directorTask.h = true;
                        AppLifeCircleMgr.g.getClass();
                        Activity topActivity2 = AppLifeCircleMgr.getTopActivity();
                        if (topActivity2 != null && (window22 = topActivity2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window22)) != null) {
                            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getRootView();
                        }
                    }
                }
            }
        });
    }
}
