package X;

import android.text.TextUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Ze, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20073113Ze implements InterfaceC20093713cy, InterfaceC20087513by {
    public static final C20073113Ze a = new C20073113Ze();
    public static final AnonymousClass0252 b;
    public static final ConcurrentHashMap<String, InterfaceC20087513by> c;
    public static final ConcurrentHashMap<String, Boolean> d;
    public static boolean e;
    public static String f;
    public static String g;

    @Override // X.InterfaceC20087513by
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20087513by
    public final boolean isIdle() {
        return false;
    }

    @Override // X.InterfaceC20087513by
    public final void sleep() {
    }

    static {
        AnonymousClass0252 anonymousClass0252 = new AnonymousClass0252();
        QmiHandler.setName2(anonymousClass0252, "VideoCallbackMainHandler_<clinit>_handler");
        b = anonymousClass0252;
        c = new ConcurrentHashMap<>();
        d = new ConcurrentHashMap<>();
    }

    public final void LIZJ(AbstractC20074613Zt callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        callback.LIZ();
        LIZ(callback);
    }

    @JvmStatic
    public static final void LJ(String str) {
        if (str != null) {
            d.put(str, Boolean.TRUE);
            InterfaceC20087513by interfaceC20087513by = c.get(str);
            if (interfaceC20087513by != null) {
                interfaceC20087513by.sleep();
            }
        }
    }

    @JvmStatic
    public static final void LJFF(String str) {
        if (str != null) {
            d.remove(str);
            InterfaceC20087513by interfaceC20087513by = c.get(str);
            if (interfaceC20087513by != null) {
                interfaceC20087513by.LIZIZ();
            }
        }
    }

    public final synchronized void LIZLLL(String str) {
        if (!Intrinsics.areEqual(str, g)) {
            f = g;
            g = str;
            Long l = C20051013Qr.LJ;
            if (l.longValue() > 0 && !TextUtils.isEmpty(f)) {
                LJ(f);
                b.postDelayed(new Runnable() { // from class: X.0tzH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C20073113Ze.LJFF(C20073113Ze.f);
                    }
                }, l.longValue());
            }
            if (e || PlayerSettingCenter.isEnableClickItemCallbackSleep().booleanValue()) {
                Long l2 = C20051013Qr.LJFF;
                if (l2.longValue() > 0 && !TextUtils.isEmpty(g)) {
                    LJ(g);
                    b.postDelayed(new Runnable() { // from class: X.0tzI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C20073113Ze.LJFF(C20073113Ze.g);
                        }
                    }, l2.longValue());
                }
            }
        }
    }

    @Override // X.InterfaceC20087513by
    public final void LIZ(AbstractC20074613Zt callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ConcurrentHashMap<String, InterfaceC20087513by> concurrentHashMap = c;
        String strLIZJ = callback.LIZJ();
        InterfaceC20087513by runnableC20076113a8 = concurrentHashMap.get(strLIZJ);
        if (runnableC20076113a8 == null) {
            runnableC20076113a8 = new RunnableC20076113a8(callback.LIZJ(), b);
            if (d.containsKey(callback.LIZJ())) {
                runnableC20076113a8.sleep();
            }
            InterfaceC20087513by interfaceC20087513byPutIfAbsent = concurrentHashMap.putIfAbsent(strLIZJ, runnableC20076113a8);
            if (interfaceC20087513byPutIfAbsent != null) {
                runnableC20076113a8 = interfaceC20087513byPutIfAbsent;
            }
        }
        runnableC20076113a8.LIZ(callback);
        if (concurrentHashMap.size() > 32) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, InterfaceC20087513by> entry : concurrentHashMap.entrySet()) {
                if (entry.getValue().isIdle()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.keySet().iterator();
            while (it.hasNext()) {
                c.remove(it.next());
            }
        }
    }
}
