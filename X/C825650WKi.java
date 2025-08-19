package X;

import Y.ARunnableS356S0100000_20;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdturing.setting.DefaultSettings;
import com.bytedance.bdturing.setting.Region;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.AuthorBox;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0WKi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825650WKi implements InterfaceC825660WKj {
    public static int LIZIZ;
    public static TransmitHandler LIZLLL;
    public static C0WNF LJ;
    public static boolean LJIIIIZZ;
    public static final C825650WKi LIZ = new C825650WKi();
    public static JSONObject LIZJ = DefaultSettings.LIZIZ;
    public static final List<InterfaceC825660WKj> LJFF = new LinkedList();
    public static final List<InterfaceC825660WKj> LJI = new LinkedList();
    public static final C0WNE LJII = new Runnable() { // from class: X.0WNE
        public CallbackRunnable _d_p;

        /* JADX WARN: Removed duplicated region for block: B:112:0x03c1  */
        /* JADX WARN: Removed duplicated region for block: B:115:0x03cb  */
        /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void run() throws java.security.NoSuchAlgorithmException, java.io.UnsupportedEncodingException {
            /*
                Method dump skipped, instructions count: 1221
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C0WNE.run():void");
        }
    };

    public static int LJII() {
        return LJ("common").optInt("use_dialog_size_v2", 0);
    }

    public static boolean LJIIIIZZ() {
        if (LJ("common").optInt("verify_cancellable", 1) == 1) {
            return true;
        }
        return false;
    }

    public static String LIZLLL(String service) {
        Intrinsics.checkNotNullParameter(service, "service");
        return LIZJ(service, "host");
    }

    public static void LIZIZ(InterfaceC825660WKj pxy) {
        Intrinsics.checkNotNullParameter(pxy, "pxy");
        List<InterfaceC825660WKj> list = LJFF;
        synchronized (list) {
            ((LinkedList) list).add(pxy);
        }
    }

    public static void LJIIJJI(long j) {
        TransmitHandler transmitHandler = LIZLLL;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, LJII);
        }
        TransmitHandler transmitHandler2 = LIZLLL;
        if (transmitHandler2 != null) {
            transmitHandler2.postDelayed(LJII, j);
        }
    }

    public static JSONObject LJ(String service) {
        Intrinsics.checkNotNullParameter(service, "service");
        JSONObject jSONObjectOptJSONObject = LIZJ.optJSONObject(service);
        if (jSONObjectOptJSONObject == null && (jSONObjectOptJSONObject = DefaultSettings.LIZIZ.optJSONObject(service)) == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        C0WNF c0wnf = LJ;
        if (c0wnf != null) {
            c0wnf.LIZJ();
        }
        return jSONObjectOptJSONObject;
    }

    public static String LJFF(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        String strOptString = LJ(AuthorBox.TYPE).optString(type);
        if (!TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        JSONObject jSONObjectOptJSONObject = DefaultSettings.LIZIZ.optJSONObject(AuthorBox.TYPE);
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optString(type);
        }
        return null;
    }

    public static void LJIIL(String str) {
        try {
            LIZJ = new JSONObject(str);
            LIZJ.put("available_time", System.currentTimeMillis() + LJ("common").optLong("period", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL));
            C825620WKf.LIZ.LIZLLL(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.set.SettingsManager", "uset1", "java/lang/Exception", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
        }
    }

    public static long LJI(boolean z) {
        if (!z && LIZIZ < LJ("common").optInt("retry_count", 0) && LJ("common").optLong("retry_interval", 30000L) != 0) {
            LIZIZ++;
            return LJ("common").optLong("retry_interval", 30000L);
        }
        return Math.max(Math.min(LIZJ.optLong("available_time") - System.currentTimeMillis(), LJ("common").optLong("period", Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL)), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
    }

    public final void LJIIJ(boolean z, InterfaceC825660WKj callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        boolean z2 = false;
        if (!z && LIZJ.optLong("available_time") > System.currentTimeMillis()) {
            callback.LIZ(CameraPositionSearchWaitTime.DEFAULT, 0L, null);
            return;
        }
        synchronized (this) {
            List<InterfaceC825660WKj> list = LJI;
            if (((LinkedList) list).size() == 0) {
                z2 = true;
            }
            ((LinkedList) list).add(callback);
            if (z2) {
                LJIIJJI(0L);
            }
        }
    }

    public static String LIZJ(String service, String type) {
        String strOptString;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(type, "type");
        String value = Region.CN.getValue();
        C0WNF c0wnf = LJ;
        if (c0wnf != null) {
            value = c0wnf.getRegion();
        }
        JSONObject jSONObjectOptJSONObject2 = LJ(service).optJSONObject(type);
        if (jSONObjectOptJSONObject2 != null) {
            strOptString = jSONObjectOptJSONObject2.optString(value);
        } else {
            strOptString = null;
        }
        if (!TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        JSONObject jSONObjectOptJSONObject3 = DefaultSettings.LIZIZ.optJSONObject(service);
        if (jSONObjectOptJSONObject3 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject(type)) == null) {
            return null;
        }
        return jSONObjectOptJSONObject.optString(value);
    }

    public final void LJIIIZ(Context context, C0WNF provider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(provider, "provider");
        synchronized (this) {
            if (!LJIIIIZZ) {
                LJ = provider;
                if (provider.LIZIZ() != null) {
                    C0WNF c0wnf = LJ;
                    if (c0wnf == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configProvider");
                        c0wnf = null;
                    }
                    TransmitHandler transmitHandler = new TransmitHandler(c0wnf.LIZIZ());
                    QmiHandler.setName2(transmitHandler, "SettingsManager_init_workHandler");
                    LIZLLL = transmitHandler;
                }
                TransmitHandler transmitHandler2 = LIZLLL;
                if (transmitHandler2 != null) {
                    transmitHandler2.post(new ARunnableS356S0100000_20(context, 17));
                }
                LJIIIIZZ = true;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e A[LOOP:0: B:10:0x0028->B:12:0x002e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0057 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.util.ArrayList] */
    @Override // X.InterfaceC825660WKj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r5, long r6, java.lang.String r8) {
        /*
            r4 = this;
            r0 = 200(0xc8, float:2.8E-43)
            r2 = 0
            if (r5 != r0) goto L38
            r3 = 1
            if (r8 == 0) goto L39
            int r0 = r8.length()
            if (r0 == 0) goto L39
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pull settings success,"
            r1.append(r0)
            r1.append(r8)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            LJIIL(r8)
            X.C825650WKi.LIZIZ = r2
        L22:
            java.util.List<X.0WKj> r0 = X.C825650WKi.LJFF
            java.util.Iterator r1 = r0.iterator()
        L28:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L51
            java.lang.Object r0 = r1.next()
            X.0WKj r0 = (X.InterfaceC825660WKj) r0
            r0.LIZ(r5, r6, r8)
            goto L28
        L38:
            r3 = 0
        L39:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pull settings fail,code:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ",content:"
            r1.append(r0)
            r1.append(r8)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L22
        L51:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            monitor-enter(r4)
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L89
            r1.<init>()     // Catch: java.lang.Throwable -> L89
            java.util.List<X.0WKj> r0 = X.C825650WKi.LJI     // Catch: java.lang.Throwable -> L89
            r1.addAll(r0)     // Catch: java.lang.Throwable -> L89
            r2.element = r1     // Catch: java.lang.Throwable -> L89
            java.util.LinkedList r0 = (java.util.LinkedList) r0     // Catch: java.lang.Throwable -> L89
            r0.clear()     // Catch: java.lang.Throwable -> L89
            monitor-exit(r4)
            T r0 = r2.element
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r1 = r0.iterator()
        L71:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L81
            java.lang.Object r0 = r1.next()
            X.0WKj r0 = (X.InterfaceC825660WKj) r0
            r0.LIZ(r5, r6, r8)
            goto L71
        L81:
            long r0 = LJI(r3)
            LJIIJJI(r0)
            return
        L89:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C825650WKi.LIZ(int, long, java.lang.String):void");
    }
}
