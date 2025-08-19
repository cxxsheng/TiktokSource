package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* renamed from: X.0Hub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460300Hub {
    public static final ArrayList<InterfaceC460310Huc> LIZ = new ArrayList<>();

    public static void LIZ(Context context) {
        Window window;
        LruCache<String, String> lruCache = CastSettingHelper.LIZ;
        while (true) {
            Window.Callback callback = null;
            if (context != null) {
                if (context instanceof Activity) {
                    Activity activity = (Activity) context;
                    if (activity != null && (window = activity.getWindow()) != null) {
                        try {
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro20.con7.cas18", "att", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        if (!(Proxy.getInvocationHandler(window.getCallback()) instanceof C460290Hua)) {
                            final Window.Callback callback2 = window.getCallback();
                            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C460290Hua.class.getClassLoader(), new Class[]{Window.Callback.class}, new InvocationHandler(callback2) { // from class: X.0Hua
                                public Reflect a;
                                public final Window.Callback b;

                                {
                                    this.b = callback2;
                                }

                                public static Object LIZ(Class cls) {
                                    if (cls == Boolean.class) {
                                        return Boolean.FALSE;
                                    }
                                    if (cls != Integer.class && cls != Short.class && cls != Byte.class) {
                                        if (cls == Double.class) {
                                            return Double.valueOf(0.0d);
                                        }
                                        if (cls == Character.class) {
                                            return "";
                                        }
                                        if (cls == Long.class) {
                                            return 0L;
                                        }
                                        if (cls == Float.class) {
                                            return Float.valueOf(0.0f);
                                        }
                                        return null;
                                    }
                                    return 0;
                                }

                                @Override // java.lang.reflect.InvocationHandler
                                public final Object invoke(Object obj, Method method, Object[] objArr) {
                                    Window.Callback callback3;
                                    boolean z;
                                    Object obj2 = null;
                                    if (method == null) {
                                        return null;
                                    }
                                    if (objArr != null && objArr.length > 0) {
                                        obj2 = objArr[0];
                                    }
                                    Class<?> clsWrapper = Reflect.wrapper(method.getReturnType());
                                    try {
                                        if ("dispatchKeyEvent".equals(method.getName()) && objArr != null && objArr.length > 0 && (obj2 instanceof KeyEvent)) {
                                            KeyEvent keyEvent = (KeyEvent) obj2;
                                            if (keyEvent != null) {
                                                Iterator<InterfaceC460310Huc> it = C460300Hub.LIZ.iterator();
                                                z = false;
                                                while (it.hasNext()) {
                                                    if (it.next().onKeyEvent(keyEvent)) {
                                                        z = true;
                                                    }
                                                }
                                            } else {
                                                z = false;
                                            }
                                            if (z && clsWrapper == Boolean.class) {
                                                return Boolean.TRUE;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pro20.con7.cas8", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                    if (this.a == null && (callback3 = this.b) != null) {
                                        this.a = Reflect.on(callback3);
                                    }
                                    Reflect reflect = this.a;
                                    if (reflect == null) {
                                        return LIZ(clsWrapper);
                                    }
                                    try {
                                        if (objArr != null) {
                                            return reflect.call(method.getName(), method.getParameterTypes(), objArr).get();
                                        }
                                        return reflect.call(method.getName(), method.getParameterTypes(), new Object[0]).get();
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.pro20.con7.cas8", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                                        return LIZ(clsWrapper);
                                    }
                                }
                            });
                            if ((objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance instanceof Window.Callback) && (callback = (Window.Callback) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance) != null) {
                                window.setCallback(callback);
                            }
                            Objects.toString(callback);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (context instanceof ContextWrapper) {
                    context = ((ContextWrapper) context).getBaseContext();
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
