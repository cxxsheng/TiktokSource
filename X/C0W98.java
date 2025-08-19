package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.IManager;
import com.bytedance.webx.WebX;
import com.bytedance.webx.WebXEnv;
import com.bytedance.webx.core.IExtendableControl;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.0W98, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W98 implements C0W96 {
    public final String LIZ;
    public HashMap<Class<? extends IManager>, IManager> LIZIZ = new HashMap<>();

    public C0W98(String str) {
        this.LIZ = str;
    }

    public static <T> T LIZIZ(Class<? extends T> cls) {
        Constructor<?> constructor;
        try {
            Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
            int length = declaredConstructors.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    constructor = declaredConstructors[i];
                    if (constructor.getParameterTypes().length == 0) {
                        break;
                    }
                    i++;
                } else {
                    constructor = null;
                    break;
                }
            }
            if (constructor != null) {
                try {
                    try {
                        try {
                            constructor.setAccessible(true);
                            return (T) constructor.newInstance(new Object[0]);
                        } catch (IllegalAccessException e) {
                            CatcherTrace.reportThrowable(e, "c.b.webx.im.WebXImpl", "neins1", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                            throw new RuntimeException(e);
                        }
                    } catch (InstantiationException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.webx.im.WebXImpl", "neins1", "java/lang/InstantiationException", ProfileManager.VERSION);
                        throw new RuntimeException(e2);
                    }
                } catch (InvocationTargetException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.webx.im.WebXImpl", "neins1", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                    throw new RuntimeException(e3);
                }
            }
            throw new RuntimeException();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.webx.im.WebXImpl", "neins1", "java/lang/Throwable", ProfileManager.VERSION);
            Objects.toString(cls);
            C0H2Q.LIZ("WebXImpl");
            WebXEnv.LJII.getClass();
            throw null;
        }
    }

    @Override // X.C0W96
    public final <T extends IManager> T LIZ(Class<T> cls) {
        T t2;
        T t3 = (T) this.LIZIZ.get(cls);
        if (t3 == null) {
            synchronized (WebX.class) {
                t2 = (T) this.LIZIZ.get(cls);
                if (t2 == null) {
                    WebXEnv webXEnvLIZ = WebXEnv.LIZ(cls, this.LIZ);
                    if (webXEnvLIZ != null) {
                        t2 = (T) LIZIZ(webXEnvLIZ.LIZ);
                        if (!(t2 instanceof IExtendableControl)) {
                            t2 = null;
                        } else {
                            IExtendableControl iExtendableControl = (IExtendableControl) t2;
                            iExtendableControl.init(webXEnvLIZ);
                            iExtendableControl.getExtendableContext().LIZIZ(webXEnvLIZ.LIZIZ);
                        }
                        HashMap<Class<? extends IManager>, IManager> map = new HashMap<>(this.LIZIZ);
                        map.put(cls, t2);
                        this.LIZIZ = map;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("nameSpace ");
                        sb.append(this.LIZ);
                        sb.append("& class ");
                        sb.append(cls.getCanonicalName());
                        sb.append(" 's env is null");
                        throw new Error(StringBuilderCache.release(sb));
                    }
                }
            }
            return t2;
        }
        return t3;
    }
}
