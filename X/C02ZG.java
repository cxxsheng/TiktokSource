package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.session.DataSessionPool;
import com.ss.android.ugc.aweme.session.annotation.Persistent;
import com.ss.android.ugc.aweme.session.cleaner.SessionHistory;
import com.ss.android.ugc.aweme.session.model.DatabaseException;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.02ZG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02ZG {
    public static final HashMap<String, WeakReference<C1279320jHr>> LIZ = new HashMap<>();

    @JvmStatic
    public static final <T> T LIZ(final String sessionId, final Class<T> clazz) {
        C1279320jHr c1279320jHr;
        C1279320jHr c1279320jHr2;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(sessionId);
        sb.append('-');
        sb.append(clazz.getCanonicalName());
        String strRelease = StringBuilderCache.release(sb);
        HashMap<String, WeakReference<C1279320jHr>> map = LIZ;
        if (!map.containsKey(strRelease)) {
            map.put(strRelease, new WeakReference<>(new InvocationHandler(sessionId, clazz) { // from class: X.0jHr
                public final Class<?> a;
                public final Object b;
                public final Object c;

                {
                    HashMap<Class<?>, Class<?>> map2;
                    HashMap<Class<?>, Class<?>> map3;
                    if (DataSessionPool.LJI == null) {
                        try {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.session.ModelReferenceRegister").getMethod("getMap", new Class[0]), null, new Object[0]);
                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type java.util.HashMap<java.lang.Class<*>, java.lang.Class<*>>");
                            map2 = (HashMap) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.dat22", "gmodref8regma", "java/lang/Exception", ProfileManager.VERSION);
                            map2 = new HashMap<>();
                        }
                        DataSessionPool.LJI = map2;
                    }
                    HashMap<Class<?>, Class<?>> map4 = DataSessionPool.LJI;
                    Intrinsics.checkNotNull(map4);
                    Class<?> type = map4.get(clazz);
                    if (DataSessionPool.LJII == null) {
                        try {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.session.ModelReferenceRegister").getMethod("getDelegateMap", new Class[0]), null, new Object[0]);
                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, "null cannot be cast to non-null type java.util.HashMap<java.lang.Class<*>, java.lang.Class<*>>");
                            map3 = (HashMap) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ses.dat22", "gmoddel2regma", "java/lang/Exception", ProfileManager.VERSION);
                            map3 = new HashMap<>();
                        }
                        DataSessionPool.LJII = map3;
                    }
                    HashMap<Class<?>, Class<?>> map5 = DataSessionPool.LJII;
                    Intrinsics.checkNotNull(map5);
                    Class<?> cls = map5.get(clazz);
                    this.a = cls;
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(type, "type");
                    DataSessionPool dataSessionPool = DataSessionPool.LIZ;
                    dataSessionPool.getClass();
                    C1257840ijD c1257840ijD = DataSessionPool.LIZJ;
                    KProperty<?>[] kPropertyArr = DataSessionPool.LIZIZ;
                    if (c1257840ijD.getValue(dataSessionPool, kPropertyArr[0]) != null) {
                        C0G62 c0g62 = new C0G62(sessionId, type);
                        ConcurrentHashMap<C0G62, C1279270jHm> concurrentHashMap = DataSessionPool.LIZLLL;
                        C1279270jHm c1279270jHm = concurrentHashMap.get(c0g62);
                        if (c1279270jHm == null) {
                            SessionHistory sessionHistory = (SessionHistory) DataSessionPool.LJIIIIZZ.getValue();
                            String sessionId2 = c0g62.LIZ();
                            sessionHistory.getClass();
                            Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
                            sessionHistory.LIZIZ();
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList = sessionHistory.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList);
                            if (!copyOnWriteArrayList.contains(C1279350jHu.LIZ(sessionId2))) {
                                CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList2 = sessionHistory.LIZIZ;
                                Intrinsics.checkNotNull(copyOnWriteArrayList2);
                                copyOnWriteArrayList2.add(C1279350jHu.LIZ(sessionId2));
                                sessionHistory.LIZJ().storeString("sessionIds", C1279310jHq.LIZ(new ArrayList(sessionHistory.LIZIZ)));
                            }
                            String simpleName = type.getSimpleName();
                            Persistent persistent = (Persistent) type.getAnnotation(Persistent.class);
                            simpleName = persistent != null ? persistent.value() : simpleName;
                            Context context = (Context) c1257840ijD.getValue(dataSessionPool, kPropertyArr[0]);
                            Intrinsics.checkNotNull(context);
                            Intrinsics.checkNotNull(simpleName);
                            C1279260jHl c1279260jHl = DataSessionPool.LJ;
                            Intrinsics.checkNotNull(c1279260jHl);
                            C1279380jHx c1279380jHx = DataSessionPool.LJFF;
                            Intrinsics.checkNotNull(c1279380jHx);
                            c1279270jHm = new C1279270jHm(context, sessionId, simpleName, c1279260jHl, c1279380jHx);
                        } else {
                            SessionHistory sessionHistory2 = (SessionHistory) DataSessionPool.LJIIIIZZ.getValue();
                            String sessionId3 = c0g62.LIZ();
                            sessionHistory2.getClass();
                            Intrinsics.checkNotNullParameter(sessionId3, "sessionId");
                            sessionHistory2.LIZIZ();
                            C1279330jHs c1279330jHsLIZ = C1279350jHu.LIZ(sessionId3);
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList3 = sessionHistory2.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList3);
                            if (copyOnWriteArrayList3.contains(c1279330jHsLIZ)) {
                                CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList4 = sessionHistory2.LIZIZ;
                                Intrinsics.checkNotNull(copyOnWriteArrayList4);
                                copyOnWriteArrayList4.remove(c1279330jHsLIZ);
                            }
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList5 = sessionHistory2.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList5);
                            copyOnWriteArrayList5.add(c1279330jHsLIZ);
                            sessionHistory2.LIZJ().storeString("sessionIds", C1279310jHq.LIZ(new ArrayList(sessionHistory2.LIZIZ)));
                        }
                        concurrentHashMap.put(c0g62, c1279270jHm);
                        try {
                            Object objLIZ = C02ZH.LIZ(type);
                            this.b = objLIZ;
                            try {
                                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(type, C1279270jHm.class);
                                declaredConstructor.setAccessible(true);
                                this.c = declaredConstructor.newInstance(objLIZ, c1279270jHm);
                                return;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ses.mo.dat20", "nepro32del2", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("no such constructor in delegate class ");
                                sb2.append(cls.getName());
                                throw new DatabaseException(StringBuilderCache.release(sb2));
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ses.mo.dat20", "nepro32tar", "java/lang/Exception", ProfileManager.VERSION);
                            throw new DatabaseException("Class " + type.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.");
                        }
                    }
                    throw new RuntimeException("DataSessionPool#init is not called");
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    try {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.a.getMethod(method.getName(), method.getParameterTypes()), this.c, objArr);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.mo.dat20", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        DatabaseException databaseException = new DatabaseException("method " + method.getName() + " crashed in delegate class " + this.a.getName() + " with args " + Arrays.toString(objArr) + " " + e);
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(databaseException, "DataSession");
                        throw databaseException;
                    }
                }
            }));
        }
        WeakReference<C1279320jHr> weakReference = map.get(strRelease);
        if (weakReference != null) {
            c1279320jHr = weakReference.get();
        } else {
            c1279320jHr = null;
        }
        if (c1279320jHr == null) {
            map.put(strRelease, new WeakReference<>(new InvocationHandler(sessionId, clazz) { // from class: X.0jHr
                public final Class<?> a;
                public final Object b;
                public final Object c;

                {
                    HashMap<Class<?>, Class<?>> map2;
                    HashMap<Class<?>, Class<?>> map3;
                    if (DataSessionPool.LJI == null) {
                        try {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.session.ModelReferenceRegister").getMethod("getMap", new Class[0]), null, new Object[0]);
                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type java.util.HashMap<java.lang.Class<*>, java.lang.Class<*>>");
                            map2 = (HashMap) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.dat22", "gmodref8regma", "java/lang/Exception", ProfileManager.VERSION);
                            map2 = new HashMap<>();
                        }
                        DataSessionPool.LJI = map2;
                    }
                    HashMap<Class<?>, Class<?>> map4 = DataSessionPool.LJI;
                    Intrinsics.checkNotNull(map4);
                    Class<?> type = map4.get(clazz);
                    if (DataSessionPool.LJII == null) {
                        try {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.session.ModelReferenceRegister").getMethod("getDelegateMap", new Class[0]), null, new Object[0]);
                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, "null cannot be cast to non-null type java.util.HashMap<java.lang.Class<*>, java.lang.Class<*>>");
                            map3 = (HashMap) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ses.dat22", "gmoddel2regma", "java/lang/Exception", ProfileManager.VERSION);
                            map3 = new HashMap<>();
                        }
                        DataSessionPool.LJII = map3;
                    }
                    HashMap<Class<?>, Class<?>> map5 = DataSessionPool.LJII;
                    Intrinsics.checkNotNull(map5);
                    Class<?> cls = map5.get(clazz);
                    this.a = cls;
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(type, "type");
                    DataSessionPool dataSessionPool = DataSessionPool.LIZ;
                    dataSessionPool.getClass();
                    C1257840ijD c1257840ijD = DataSessionPool.LIZJ;
                    KProperty<?>[] kPropertyArr = DataSessionPool.LIZIZ;
                    if (c1257840ijD.getValue(dataSessionPool, kPropertyArr[0]) != null) {
                        C0G62 c0g62 = new C0G62(sessionId, type);
                        ConcurrentHashMap<C0G62, C1279270jHm> concurrentHashMap = DataSessionPool.LIZLLL;
                        C1279270jHm c1279270jHm = concurrentHashMap.get(c0g62);
                        if (c1279270jHm == null) {
                            SessionHistory sessionHistory = (SessionHistory) DataSessionPool.LJIIIIZZ.getValue();
                            String sessionId2 = c0g62.LIZ();
                            sessionHistory.getClass();
                            Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
                            sessionHistory.LIZIZ();
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList = sessionHistory.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList);
                            if (!copyOnWriteArrayList.contains(C1279350jHu.LIZ(sessionId2))) {
                                CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList2 = sessionHistory.LIZIZ;
                                Intrinsics.checkNotNull(copyOnWriteArrayList2);
                                copyOnWriteArrayList2.add(C1279350jHu.LIZ(sessionId2));
                                sessionHistory.LIZJ().storeString("sessionIds", C1279310jHq.LIZ(new ArrayList(sessionHistory.LIZIZ)));
                            }
                            String simpleName = type.getSimpleName();
                            Persistent persistent = (Persistent) type.getAnnotation(Persistent.class);
                            simpleName = persistent != null ? persistent.value() : simpleName;
                            Context context = (Context) c1257840ijD.getValue(dataSessionPool, kPropertyArr[0]);
                            Intrinsics.checkNotNull(context);
                            Intrinsics.checkNotNull(simpleName);
                            C1279260jHl c1279260jHl = DataSessionPool.LJ;
                            Intrinsics.checkNotNull(c1279260jHl);
                            C1279380jHx c1279380jHx = DataSessionPool.LJFF;
                            Intrinsics.checkNotNull(c1279380jHx);
                            c1279270jHm = new C1279270jHm(context, sessionId, simpleName, c1279260jHl, c1279380jHx);
                        } else {
                            SessionHistory sessionHistory2 = (SessionHistory) DataSessionPool.LJIIIIZZ.getValue();
                            String sessionId3 = c0g62.LIZ();
                            sessionHistory2.getClass();
                            Intrinsics.checkNotNullParameter(sessionId3, "sessionId");
                            sessionHistory2.LIZIZ();
                            C1279330jHs c1279330jHsLIZ = C1279350jHu.LIZ(sessionId3);
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList3 = sessionHistory2.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList3);
                            if (copyOnWriteArrayList3.contains(c1279330jHsLIZ)) {
                                CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList4 = sessionHistory2.LIZIZ;
                                Intrinsics.checkNotNull(copyOnWriteArrayList4);
                                copyOnWriteArrayList4.remove(c1279330jHsLIZ);
                            }
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList5 = sessionHistory2.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList5);
                            copyOnWriteArrayList5.add(c1279330jHsLIZ);
                            sessionHistory2.LIZJ().storeString("sessionIds", C1279310jHq.LIZ(new ArrayList(sessionHistory2.LIZIZ)));
                        }
                        concurrentHashMap.put(c0g62, c1279270jHm);
                        try {
                            Object objLIZ = C02ZH.LIZ(type);
                            this.b = objLIZ;
                            try {
                                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(type, C1279270jHm.class);
                                declaredConstructor.setAccessible(true);
                                this.c = declaredConstructor.newInstance(objLIZ, c1279270jHm);
                                return;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ses.mo.dat20", "nepro32del2", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("no such constructor in delegate class ");
                                sb2.append(cls.getName());
                                throw new DatabaseException(StringBuilderCache.release(sb2));
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ses.mo.dat20", "nepro32tar", "java/lang/Exception", ProfileManager.VERSION);
                            throw new DatabaseException("Class " + type.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.");
                        }
                    }
                    throw new RuntimeException("DataSessionPool#init is not called");
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    try {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.a.getMethod(method.getName(), method.getParameterTypes()), this.c, objArr);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.mo.dat20", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        DatabaseException databaseException = new DatabaseException("method " + method.getName() + " crashed in delegate class " + this.a.getName() + " with args " + Arrays.toString(objArr) + " " + e);
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(databaseException, "DataSession");
                        throw databaseException;
                    }
                }
            }));
        }
        WeakReference<C1279320jHr> weakReference2 = map.get(strRelease);
        if (weakReference2 == null || (c1279320jHr2 = weakReference2.get()) == null) {
            c1279320jHr2 = new InvocationHandler(sessionId, clazz) { // from class: X.0jHr
                public final Class<?> a;
                public final Object b;
                public final Object c;

                {
                    HashMap<Class<?>, Class<?>> map2;
                    HashMap<Class<?>, Class<?>> map3;
                    if (DataSessionPool.LJI == null) {
                        try {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.session.ModelReferenceRegister").getMethod("getMap", new Class[0]), null, new Object[0]);
                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type java.util.HashMap<java.lang.Class<*>, java.lang.Class<*>>");
                            map2 = (HashMap) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.dat22", "gmodref8regma", "java/lang/Exception", ProfileManager.VERSION);
                            map2 = new HashMap<>();
                        }
                        DataSessionPool.LJI = map2;
                    }
                    HashMap<Class<?>, Class<?>> map4 = DataSessionPool.LJI;
                    Intrinsics.checkNotNull(map4);
                    Class<?> type = map4.get(clazz);
                    if (DataSessionPool.LJII == null) {
                        try {
                            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.ugc.aweme.session.ModelReferenceRegister").getMethod("getDelegateMap", new Class[0]), null, new Object[0]);
                            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2, "null cannot be cast to non-null type java.util.HashMap<java.lang.Class<*>, java.lang.Class<*>>");
                            map3 = (HashMap) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ses.dat22", "gmoddel2regma", "java/lang/Exception", ProfileManager.VERSION);
                            map3 = new HashMap<>();
                        }
                        DataSessionPool.LJII = map3;
                    }
                    HashMap<Class<?>, Class<?>> map5 = DataSessionPool.LJII;
                    Intrinsics.checkNotNull(map5);
                    Class<?> cls = map5.get(clazz);
                    this.a = cls;
                    Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                    Intrinsics.checkNotNullParameter(type, "type");
                    DataSessionPool dataSessionPool = DataSessionPool.LIZ;
                    dataSessionPool.getClass();
                    C1257840ijD c1257840ijD = DataSessionPool.LIZJ;
                    KProperty<?>[] kPropertyArr = DataSessionPool.LIZIZ;
                    if (c1257840ijD.getValue(dataSessionPool, kPropertyArr[0]) != null) {
                        C0G62 c0g62 = new C0G62(sessionId, type);
                        ConcurrentHashMap<C0G62, C1279270jHm> concurrentHashMap = DataSessionPool.LIZLLL;
                        C1279270jHm c1279270jHm = concurrentHashMap.get(c0g62);
                        if (c1279270jHm == null) {
                            SessionHistory sessionHistory = (SessionHistory) DataSessionPool.LJIIIIZZ.getValue();
                            String sessionId2 = c0g62.LIZ();
                            sessionHistory.getClass();
                            Intrinsics.checkNotNullParameter(sessionId2, "sessionId");
                            sessionHistory.LIZIZ();
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList = sessionHistory.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList);
                            if (!copyOnWriteArrayList.contains(C1279350jHu.LIZ(sessionId2))) {
                                CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList2 = sessionHistory.LIZIZ;
                                Intrinsics.checkNotNull(copyOnWriteArrayList2);
                                copyOnWriteArrayList2.add(C1279350jHu.LIZ(sessionId2));
                                sessionHistory.LIZJ().storeString("sessionIds", C1279310jHq.LIZ(new ArrayList(sessionHistory.LIZIZ)));
                            }
                            String simpleName = type.getSimpleName();
                            Persistent persistent = (Persistent) type.getAnnotation(Persistent.class);
                            simpleName = persistent != null ? persistent.value() : simpleName;
                            Context context = (Context) c1257840ijD.getValue(dataSessionPool, kPropertyArr[0]);
                            Intrinsics.checkNotNull(context);
                            Intrinsics.checkNotNull(simpleName);
                            C1279260jHl c1279260jHl = DataSessionPool.LJ;
                            Intrinsics.checkNotNull(c1279260jHl);
                            C1279380jHx c1279380jHx = DataSessionPool.LJFF;
                            Intrinsics.checkNotNull(c1279380jHx);
                            c1279270jHm = new C1279270jHm(context, sessionId, simpleName, c1279260jHl, c1279380jHx);
                        } else {
                            SessionHistory sessionHistory2 = (SessionHistory) DataSessionPool.LJIIIIZZ.getValue();
                            String sessionId3 = c0g62.LIZ();
                            sessionHistory2.getClass();
                            Intrinsics.checkNotNullParameter(sessionId3, "sessionId");
                            sessionHistory2.LIZIZ();
                            C1279330jHs c1279330jHsLIZ = C1279350jHu.LIZ(sessionId3);
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList3 = sessionHistory2.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList3);
                            if (copyOnWriteArrayList3.contains(c1279330jHsLIZ)) {
                                CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList4 = sessionHistory2.LIZIZ;
                                Intrinsics.checkNotNull(copyOnWriteArrayList4);
                                copyOnWriteArrayList4.remove(c1279330jHsLIZ);
                            }
                            CopyOnWriteArrayList<C1279330jHs> copyOnWriteArrayList5 = sessionHistory2.LIZIZ;
                            Intrinsics.checkNotNull(copyOnWriteArrayList5);
                            copyOnWriteArrayList5.add(c1279330jHsLIZ);
                            sessionHistory2.LIZJ().storeString("sessionIds", C1279310jHq.LIZ(new ArrayList(sessionHistory2.LIZIZ)));
                        }
                        concurrentHashMap.put(c0g62, c1279270jHm);
                        try {
                            Object objLIZ = C02ZH.LIZ(type);
                            this.b = objLIZ;
                            try {
                                Constructor<?> declaredConstructor = cls.getDeclaredConstructor(type, C1279270jHm.class);
                                declaredConstructor.setAccessible(true);
                                this.c = declaredConstructor.newInstance(objLIZ, c1279270jHm);
                                return;
                            } catch (Exception e3) {
                                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ses.mo.dat20", "nepro32del2", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("no such constructor in delegate class ");
                                sb2.append(cls.getName());
                                throw new DatabaseException(StringBuilderCache.release(sb2));
                            }
                        } catch (Exception e4) {
                            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ses.mo.dat20", "nepro32tar", "java/lang/Exception", ProfileManager.VERSION);
                            throw new DatabaseException("Class " + type.getName() + " does not define a no-argument constructor. If you are using ProGuard, make sure these constructors are not stripped.");
                        }
                    }
                    throw new RuntimeException("DataSessionPool#init is not called");
                }

                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    try {
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.a.getMethod(method.getName(), method.getParameterTypes()), this.c, objArr);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.mo.dat20", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        DatabaseException databaseException = new DatabaseException("method " + method.getName() + " crashed in delegate class " + this.a.getName() + " with args " + Arrays.toString(objArr) + " " + e);
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(databaseException, "DataSession");
                        throw databaseException;
                    }
                }
            };
        }
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(clazz.getClassLoader(), new Class[]{clazz}, c1279320jHr2);
        try {
            T tCast = clazz.cast(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
            Intrinsics.checkNotNull(tCast);
            return tCast;
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ses.mo.dat51", "c", "java/lang/ClassCastException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("couldn't cast ");
            sb2.append(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
            sb2.append(" to ");
            sb2.append(clazz);
            sb2.append(' ');
            throw new DatabaseException(StringBuilderCache.release(sb2), e);
        }
    }
}
