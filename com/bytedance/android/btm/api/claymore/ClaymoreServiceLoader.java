package com.bytedance.android.btm.api.claymore;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ClaymoreServiceLoader {
    public static final ClaymoreServiceLoader INSTANCE = new ClaymoreServiceLoader();
    public static final CopyOnWriteArrayList<InjectBean> allInjectBeans = new CopyOnWriteArrayList<>();
    public static final Map<Class<?>, Function0<Unit>> allInjectTasks = new LinkedHashMap();

    public static final class InjectBean {
        public Object instance;
        public final boolean isNoop;
        public final Class<?> service;
        public final Class<?> serviceInterface;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isNoop), this.serviceInterface, this.service, this.instance};
        }

        public final InjectBean copy(boolean z, Class<?> cls, Class<?> cls2, Object obj) {
            return new InjectBean(z, cls, cls2, obj);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof InjectBean) {
                return CheckNpe.checkEqual(((InjectBean) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("ClaymoreServiceLoader$InjectBean:%s,%s,%s,%s", getObjects());
        }

        public final Object getInstance() {
            return this.instance;
        }

        public final Class<?> getService() {
            return this.service;
        }

        public final Class<?> getServiceInterface() {
            return this.serviceInterface;
        }

        public final boolean isNoop() {
            return this.isNoop;
        }

        public final void setInstance(Object obj) {
            this.instance = obj;
        }

        public InjectBean(boolean z, Class<?> cls, Class<?> cls2, Object obj) {
            this.isNoop = z;
            this.serviceInterface = cls;
            this.service = cls2;
            this.instance = obj;
        }
    }

    public final void injectInterfaceIfNeed(Class<?> cls) {
        Function0<Unit> function0;
        if (!hadInjected(cls) && (function0 = allInjectTasks.get(cls)) != null) {
            function0.invoke();
        }
    }

    private final Object createService(String str) {
        try {
            Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str).getDeclaredConstructor(new Class[0]);
            Intrinsics.checkExpressionValueIsNotNull(constructor, "constructor");
            constructor.setAccessible(true);
            return constructor.newInstance(new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.claymore.ClaymoreServiceLoader", "cser", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                return null;
            }
            return objCreateFailure;
        }
    }

    public final boolean hadInjected(Class<?> cls) {
        Iterator<InjectBean> it = allInjectBeans.iterator();
        while (it.hasNext()) {
            InjectBean next = it.next();
            if (Intrinsics.areEqual(next.getServiceInterface(), cls)) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final Object load(Class<?> cls) {
        Object objCreateFailure;
        InjectBean next;
        InjectBean injectBean;
        Object next2;
        InjectBean injectBean2;
        injectInterfaceIfNeed(cls);
        try {
            Iterator<InjectBean> it = allInjectBeans.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getServiceInterface(), cls)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            injectBean = next;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.claymore.ClaymoreServiceLoader", "lo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (injectBean != null) {
            synchronized (injectBean.getServiceInterface()) {
                CopyOnWriteArrayList<InjectBean> copyOnWriteArrayList = allInjectBeans;
                ArrayList arrayList = new ArrayList();
                Iterator<InjectBean> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    InjectBean next3 = it2.next();
                    if (Intrinsics.areEqual(next3.getServiceInterface(), cls)) {
                        arrayList.add(next3);
                    }
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                if (arrayList.size() == 1) {
                    injectBean2 = (InjectBean) arrayList.get(0);
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (!((InjectBean) next2).isNoop()) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    injectBean2 = (InjectBean) next2;
                    if (injectBean2 == null) {
                        injectBean2 = (InjectBean) arrayList.get(0);
                    }
                }
                if (injectBean2.getInstance() == null) {
                    ClaymoreServiceLoader claymoreServiceLoader = INSTANCE;
                    String name = injectBean2.getService().getName();
                    Intrinsics.checkExpressionValueIsNotNull(name, "bean.service.name");
                    injectBean2.setInstance(claymoreServiceLoader.createService(name));
                }
                return injectBean2.getInstance();
            }
        }
        Result.m1866constructorimpl(null);
        objCreateFailure = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }

    public final void addInjectTask(Class<?> cls, Function0<Unit> function0) {
        allInjectTasks.put(cls, function0);
    }

    public final void injectService(Class<?> cls, Class<?> cls2, boolean z) {
        allInjectBeans.add(new InjectBean(z, cls, cls2, null));
    }

    public final void injectService(Class<?> cls, String str, boolean z) {
        try {
            Class implClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            CopyOnWriteArrayList<InjectBean> copyOnWriteArrayList = allInjectBeans;
            Intrinsics.checkExpressionValueIsNotNull(implClass, "implClass");
            Result.m1866constructorimpl(Boolean.valueOf(copyOnWriteArrayList.add(new InjectBean(z, cls, implClass, null))));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.api.claymore.ClaymoreServiceLoader", "injectService", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
