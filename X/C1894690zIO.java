package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import okhttp3.ttnet.TTConfigManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0zIO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894690zIO {
    public static volatile C1894690zIO LJIIL;
    public static final AtomicBoolean LJIILIIL = new AtomicBoolean(false);
    public Context LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(true);
    public final AtomicLong LIZJ = new AtomicLong(0);
    public final List<AbstractC1878890ysu> LIZLLL = new ArrayList();
    public final ReentrantReadWriteLock LJ = new ReentrantReadWriteLock();
    public final List<C02PR> LJFF = new ArrayList();
    public final ReentrantReadWriteLock LJI = new ReentrantReadWriteLock();
    public final AtomicInteger LJII = new AtomicInteger(0);
    public final AtomicLong LJIIIIZZ = new AtomicLong(0);
    public final ConcurrentMap<String, String> LJIIIZ = new ConcurrentHashMap();
    public String LJIIJ;
    public String LJIIJJI;

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final int LIZLLL() {
        return this.LJII.get();
    }

    public final long LJ() {
        return this.LJIIIIZZ.get();
    }

    public static C1894690zIO LJI() {
        if (LJIIL == null) {
            synchronized (C1894690zIO.class) {
                if (LJIIL == null) {
                    LJIIL = new C1894690zIO();
                }
            }
        }
        return LJIIL;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(org.json.JSONObject r18) {
        /*
            r17 = this;
            java.lang.String r1 = "act_priority"
            r0 = -1
            r2 = r18
            int r5 = r2.optInt(r1, r0)
            if (r5 >= 0) goto Lc
            return
        Lc:
            java.lang.String r0 = "param"
            org.json.JSONObject r4 = r2.optJSONObject(r0)
            if (r4 != 0) goto L15
            return
        L15:
            java.lang.String r0 = "lifecycle"
            java.lang.String r1 = r2.optString(r0)
            java.lang.String r0 = ""
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L47
            r6 = 0
        L25:
            r8 = r6
        L26:
            java.lang.String r3 = "delay"
            r10 = 0
            java.lang.String r12 = ""
            r1 = r17
            java.util.concurrent.atomic.AtomicLong r0 = r1.LIZJ
            long r13 = r0.get()
            r15 = 0
            r16 = 0
            com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction r2 = com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction.LIZ(r3, r4, r5, r6, r8, r10, r12, r13, r15, r16)
            boolean r0 = r2 instanceof X.C02PR
            if (r0 == 0) goto L46
            java.util.List<X.02PR> r0 = r1.LJFF
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r2)
        L46:
            return
        L47:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            boolean r0 = X.C437290Gya.LIZJ(r1, r3)
            r2 = 1
            if (r0 != r2) goto L70
            int r1 = r3.size()
            r0 = 2
            if (r1 != r0) goto L70
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            long r6 = r0.longValue()
            java.lang.Object r0 = r3.get(r2)
            java.lang.Long r0 = (java.lang.Long) r0
            long r8 = r0.longValue()
            goto L26
        L70:
            r6 = -1
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1894690zIO.LJIIIZ(org.json.JSONObject):void");
    }

    public final String LJFF(String str) {
        String protocol;
        ConcurrentMap<String, String> concurrentMap;
        if (!TextUtils.isEmpty(str) && !str.contains("/network/get_network") && !str.contains("/get_domains/v5") && !str.contains("/ies/speed")) {
            String host = null;
            try {
                URL url = new URL(str);
                protocol = url.getProtocol();
                try {
                    host = url.getHost();
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.ok3.im.urldispatcher.URLDispatcher", "handleHostMapping", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    if (!TextUtils.isEmpty(protocol)) {
                        concurrentMap = this.LJIIIZ;
                        if (concurrentMap == null) {
                        }
                        Logger.debug();
                    }
                    return str;
                }
            } catch (Throwable th2) {
                th = th2;
                protocol = null;
            }
            if (!TextUtils.isEmpty(protocol) && (("http".equals(protocol) || "https".equals(protocol)) && !TextUtils.isEmpty(host))) {
                concurrentMap = this.LJIIIZ;
                if (concurrentMap == null && ((ConcurrentHashMap) concurrentMap).containsKey(host)) {
                    String str2 = (String) ((ConcurrentHashMap) this.LJIIIZ).get(host);
                    if (TextUtils.isEmpty(str2)) {
                        return str;
                    }
                    Logger.debug();
                    new StringBuilder();
                    String strC = O.C(protocol, "://", host);
                    new StringBuilder();
                    String strC2 = O.C(protocol, "://", str2);
                    if (str.startsWith(strC)) {
                        str = str.replaceFirst(strC, strC2);
                    }
                    Logger.debug();
                    return str;
                }
                Logger.debug();
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e A[LOOP:0: B:17:0x004e->B:22:0x0061, LOOP_START, PHI: r3
      0x004e: PHI (r3v1 int) = (r3v0 int), (r3v2 int) binds: [B:16:0x004c, B:22:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(org.json.JSONObject r21) {
        /*
            r20 = this;
            java.lang.String r0 = "action"
            r2 = r21
            java.lang.String r6 = r2.optString(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto Lf
            return
        Lf:
            java.lang.String r1 = "act_priority"
            r0 = -1
            int r8 = r2.optInt(r1, r0)
            if (r8 >= 0) goto L19
            return
        L19:
            java.lang.String r0 = "param"
            org.json.JSONObject r7 = r2.optJSONObject(r0)
            if (r7 != 0) goto L22
            return
        L22:
            java.lang.String r0 = "lifecycle"
            java.lang.String r1 = r2.optString(r0)
            java.lang.String r0 = ""
            boolean r0 = r0.equals(r1)
            r3 = 0
            if (r0 == 0) goto L64
            r9 = 0
        L33:
            r11 = r9
        L34:
            java.lang.String r0 = "rule_id"
            int r0 = r2.optInt(r0)
            long r13 = (long) r0
            java.lang.String r0 = "sign"
            java.lang.String r15 = r2.optString(r0)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r0 = "request_method"
            org.json.JSONArray r5 = r2.optJSONArray(r0)
            if (r5 == 0) goto L8f
        L4e:
            int r0 = r5.length()
            if (r3 >= r0) goto L8f
            java.lang.String r4 = r5.optString(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto L61
            r1.add(r4)
        L61:
            int r3 = r3 + 1
            goto L4e
        L64:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            boolean r0 = X.C437290Gya.LIZJ(r1, r5)
            r4 = 1
            if (r0 != r4) goto L8c
            int r1 = r5.size()
            r0 = 2
            if (r1 != r0) goto L8c
            java.lang.Object r0 = r5.get(r3)
            java.lang.Long r0 = (java.lang.Long) r0
            long r9 = r0.longValue()
            java.lang.Object r0 = r5.get(r4)
            java.lang.Long r0 = (java.lang.Long) r0
            long r11 = r0.longValue()
            goto L34
        L8c:
            r9 = -1
            goto L33
        L8f:
            java.lang.String r0 = "set_req_priority"
            int r19 = r2.optInt(r0, r8)
            r2 = r20
            java.util.concurrent.atomic.AtomicLong r0 = r2.LIZJ
            long r16 = r0.get()
            r18 = r1
            com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction r1 = com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction.LIZ(r6, r7, r8, r9, r11, r13, r15, r16, r18, r19)
            boolean r0 = r1 instanceof X.AbstractC1878890ysu
            if (r0 == 0) goto Lae
            java.util.List<X.0ysu> r0 = r2.LIZLLL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.add(r1)
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1894690zIO.LJIIIIZZ(org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[LOOP:0: B:11:0x0043->B:54:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1894700zIP LIZ(X.C1894720zIR r13) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1894690zIO.LIZ(X.0zIR):X.0zIP");
    }

    public final void LJII(long j, String str, String str2, JSONObject jSONObject, int i) {
        boolean z;
        Logger.debug();
        this.LJII.set(i);
        this.LJIIJ = str;
        this.LJIIJJI = str2;
        this.LJIIIIZZ.set(j);
        int iOptInt = jSONObject.optInt("ignore_retrofit_slash_enabled_v2", -1);
        boolean z2 = true;
        if (iOptInt >= -1) {
            if (iOptInt == 1) {
                z = true;
            } else {
                z = false;
            }
            TTConfigManager.setIgnoreSlashEnabledV2(z);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("request_delay_actions");
        try {
            this.LJI.writeLock().lock();
            ((ArrayList) this.LJFF).clear();
            if (jSONArrayOptJSONArray != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject != null) {
                        LJIIIZ(jSONObjectOptJSONObject);
                    }
                }
            }
            if (!((ArrayList) this.LJFF).isEmpty()) {
                Collections.sort(this.LJFF, new Comparator<BaseDispatchAction>() { // from class: X.0zCV
                    @Override // java.util.Comparator
                    public final int compare(BaseDispatchAction baseDispatchAction, BaseDispatchAction baseDispatchAction2) {
                        return baseDispatchAction.LJIIIZ - baseDispatchAction2.LJIIIZ;
                    }
                });
            }
            this.LJI.writeLock().unlock();
            Logger.debug();
            int iOptInt2 = jSONObject.optInt("ttnet_url_dispatcher_enabled", -1);
            if (iOptInt2 >= 0) {
                AtomicBoolean atomicBoolean = this.LIZIZ;
                if (iOptInt2 != 1) {
                    z2 = false;
                }
                atomicBoolean.set(z2);
            }
            long jOptInt = jSONObject.optInt("ttnet_dispatch_actions_epoch", -1);
            if (jOptInt == this.LIZJ.get()) {
                Logger.debug();
                return;
            }
            this.LIZJ.set(jOptInt);
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("ttnet_dispatch_actions");
            if (jSONArrayOptJSONArray2 == null) {
                return;
            }
            try {
                this.LJ.writeLock().lock();
                ((ArrayList) this.LIZLLL).clear();
                for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i3);
                    if (jSONObjectOptJSONObject2 != null) {
                        LJIIIIZZ(jSONObjectOptJSONObject2);
                    }
                }
                if (!((ArrayList) this.LIZLLL).isEmpty()) {
                    Collections.sort(this.LIZLLL, new Comparator<BaseDispatchAction>() { // from class: X.0zCV
                        @Override // java.util.Comparator
                        public final int compare(BaseDispatchAction baseDispatchAction, BaseDispatchAction baseDispatchAction2) {
                            return baseDispatchAction.LJIIIZ - baseDispatchAction2.LJIIIZ;
                        }
                    });
                }
            } finally {
                this.LJ.writeLock().unlock();
                Logger.debug();
            }
        } catch (Throwable th) {
            this.LJI.writeLock().unlock();
            Logger.debug();
            throw th;
        }
    }
}
