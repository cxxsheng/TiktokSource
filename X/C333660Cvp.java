package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333660Cvp implements ByteXGenericLifecycleObserver {
    public final C0B0T a;
    public final LinkedHashMap<Class<? extends Object>, C333800Cw3> b;
    public volatile boolean c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C333660Cvp(C0B0T lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = new LinkedHashMap<>();
    }

    public final synchronized <T> T LIZ(Class<T> clazz) {
        T t2;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        t2 = (T) LIZIZ(this.b.get(clazz));
        if (t2 == null) {
            t2 = null;
        }
        return t2;
    }

    public final Object LIZIZ(C333800Cw3 c333800Cw3) {
        Object obj;
        InterfaceC333860Cw9 interfaceC333860Cw9;
        if (c333800Cw3 != null) {
            obj = c333800Cw3.LJ;
        } else {
            obj = null;
        }
        if (obj == null) {
            synchronized (this) {
                if (c333800Cw3 != null) {
                    if (c333800Cw3.LIZ.LIZ != 2 && c333800Cw3.LJ == null && !c333800Cw3.LIZJ) {
                        Object objInvoke = c333800Cw3.LIZIZ.invoke();
                        if (objInvoke != null) {
                            interfaceC333860Cw9 = (InterfaceC333860Cw9) objInvoke;
                        } else {
                            interfaceC333860Cw9 = null;
                        }
                        if (interfaceC333860Cw9 == null) {
                            interfaceC333860Cw9 = null;
                        } else {
                            interfaceC333860Cw9.LJJIIZ(this);
                        }
                        c333800Cw3.LJ = interfaceC333860Cw9;
                        c333800Cw3.LIZJ = true;
                        LIZLLL(c333800Cw3);
                    }
                }
            }
        }
        if (c333800Cw3 == null) {
            return null;
        }
        return c333800Cw3.LJ;
    }

    public final void LIZLLL(final C333800Cw3 c333800Cw3) {
        InterfaceC333860Cw9 interfaceC333860Cw9;
        Object obj = c333800Cw3.LJ;
        if ((obj instanceof InterfaceC333860Cw9) && (interfaceC333860Cw9 = (InterfaceC333860Cw9) obj) != null) {
            Lazy lazy = UIUtils.LIZ;
            if (!UIUtils.LIZJ()) {
                UIUtils.LIZIZ().post(new Runnable() { // from class: X.0CwR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZLLL(c333800Cw3);
                    }
                });
                return;
            }
            if (this.c) {
                c333800Cw3.LIZLLL = true;
                return;
            }
            if (this.a.b.getCurrentState() == Lifecycle.State.DESTROYED) {
                interfaceC333860Cw9.onCreate();
                interfaceC333860Cw9.onDestroy();
            } else {
                if (this.a.b.getCurrentState().compareTo(Lifecycle.State.CREATED) >= 0) {
                    interfaceC333860Cw9.onCreate();
                }
                if (this.a.b.getCurrentState().compareTo(Lifecycle.State.STARTED) >= 0) {
                    interfaceC333860Cw9.onStart();
                }
                if (this.a.b.getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0) {
                    interfaceC333860Cw9.onResume();
                }
            }
            c333800Cw3.LIZLLL = true;
        }
    }

    public final <T> void LIZJ(Class<T> clazz, C331840Cst config, Function0<? extends T> creator) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(creator, "creator");
        C333800Cw3 c333800Cw3 = new C333800Cw3(config, creator);
        this.b.put(clazz, c333800Cw3);
        if (c333800Cw3.LIZ.LIZ == 0) {
            LIZ(clazz);
        }
    }
}
