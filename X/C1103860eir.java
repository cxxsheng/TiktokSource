package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.aweme_ug_compiler.ITaskHandlerMappingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0eir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103860eir {
    public static final C1103860eir LIZ = new C1103860eir();
    public static final HashMap<String, String> LIZIZ = new HashMap<>();
    public static final HashMap<String, String> LIZJ = new HashMap<>();
    public static final HashMap<String, String> LIZLLL = new HashMap<>();
    public static final HashMap<String, String> LJ = new HashMap<>();
    public static final HashMap<String, String> LJFF = new HashMap<>();
    public static final AtomicBoolean LJI = new AtomicBoolean(false);

    public final void LIZ() {
        AtomicBoolean atomicBoolean = LJI;
        if (!atomicBoolean.get()) {
            synchronized (this) {
                try {
                    if (!atomicBoolean.get()) {
                        ALog.i("TaskHandlerMappingsInitHelper", "start init");
                        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.mapping.TaskHandlerMappingsManager").newInstance();
                        if (objNewInstance instanceof ITaskHandlerMappingsManager) {
                            HashMap<String, String> map = LIZIZ;
                            ((ITaskHandlerMappingsManager) objNewInstance).getDefaultHandlers(map);
                            HashMap<String, String> map2 = LJFF;
                            ((ITaskHandlerMappingsManager) objNewInstance).getColdStartInitHandlers(map2);
                            ALog.i("TaskHandlerMappingsInitHelper", "default " + map.size() + ' ' + map + " \ncold start init " + map2.size() + ' ' + map2);
                        } else {
                            ALog.e("TaskHandlerMappingsInitHelper", "instance type error");
                        }
                        Object objNewInstance2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.mapping.TaskManagerMappingsManager").newInstance();
                        if (objNewInstance2 instanceof InterfaceC962550b2w) {
                            HashMap<String, String> map3 = LIZJ;
                            ((InterfaceC962550b2w) objNewInstance2).getDefaultManagers(map3);
                            ALog.i("TaskHandlerMappingsInitHelper", "default manager " + map3.size() + ' ' + map3 + " \n");
                        } else {
                            ALog.e("TaskHandlerMappingsInitHelper", "instance type error");
                        }
                        Object objNewInstance3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.mapping.TaskDelegateMappingsManager").newInstance();
                        if (objNewInstance3 instanceof InterfaceC962540b2v) {
                            HashMap<String, String> map4 = LIZLLL;
                            ((InterfaceC962540b2v) objNewInstance3).getDefaultDelegates(map4);
                            ALog.i("TaskHandlerMappingsInitHelper", "default delegate " + map4.size() + ' ' + map4 + " \n");
                        } else {
                            ALog.e("TaskHandlerMappingsInitHelper", "instance type error");
                        }
                        Object objNewInstance4 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.mapping.TaskTriggerMappingsManager").newInstance();
                        if (objNewInstance4 instanceof InterfaceC962560b2x) {
                            HashMap<String, String> map5 = LJ;
                            ((InterfaceC962560b2x) objNewInstance4).getDefaultTriggers(map5);
                            ALog.i("TaskHandlerMappingsInitHelper", "default trigger " + map5.size() + ' ' + map5 + " \n");
                        } else {
                            ALog.e("TaskHandlerMappingsInitHelper", "instance type error");
                        }
                        ALog.i("TaskHandlerMappingsInitHelper", "finish init");
                        atomicBoolean.set(true);
                    }
                } catch (ClassNotFoundException e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.awe136.tas60", "ensin", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
                    ALog.e("TaskHandlerMappingsInitHelper", "load class error " + e);
                }
            }
        }
    }
}
