package X;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import com.ss.android.deviceregister.dtrait.model.DTraitLogLevel;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0IA9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IA9 extends C0IA2 {
    public volatile C0IAT LJ;
    public final Map<String, JSONObject> LJFF;
    public final List<String> LJI;
    public final ReentrantLock LJII;
    public final ReentrantLock LJIIIIZZ;
    public volatile byte[] LJIIIZ;
    public volatile byte[] LJIIJ;
    public final Map<String, C0IBV> LJIIJJI;
    public final C0IAE LJIIL;
    public final CountDownLatch LJIILIIL;
    public final AtomicBoolean LJIILJJIL;
    public final Handler LJIILL;
    public int LJIILLIIL;

    @Override // X.C0IA2
    public final List<String> LIZIZ() {
        ((ArrayList) this.LJI).add("d_i0");
        ((ArrayList) this.LJI).add("d_a0");
        ((ArrayList) this.LJI).add("d_r0");
        ((ArrayList) this.LJI).add("d_b0");
        return this.LJI;
    }

    public final void LIZLLL() throws JSONException {
        if (((HashMap) this.LIZLLL.LJ).isEmpty()) {
            Logger.debug();
            String strLIZ = this.LIZJ.LIZ("d_data");
            if (!TextUtils.isEmpty(strLIZ)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("message", "ok");
                    jSONObject.putOpt("data", strLIZ);
                    this.LIZLLL.LIZJ(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.DTraitFactorHandlerImpl", "addCollectors", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (((HashMap) this.LIZLLL.LJ).isEmpty()) {
            C0IAC.LIZJ(DTraitLogLevel.ERROR, "[device]", "add_collect ", "again fetch config from cache error, return", null);
            return;
        }
        HashMap map = (HashMap) this.LIZLLL.LJ;
        if (map.isEmpty()) {
            return;
        }
        LIZ(map);
    }

    public final void LJFF() throws JSONException {
        C0IAC.LJ("01_collect_dtrait_map ");
        if (((ArrayList) this.LIZ).size() <= 0) {
            return;
        }
        Logger.debug();
        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
            try {
                C0IAL c0ialLIZ = ((C0IAM) ((ArrayList) this.LIZ).get(i)).LIZ();
                if (c0ialLIZ != null && !TextUtils.isEmpty(c0ialLIZ.LIZ)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("value", c0ialLIZ.LIZJ);
                    jSONObject.putOpt("index", Integer.valueOf(c0ialLIZ.LJFF));
                    ((ConcurrentHashMap) this.LJFF).put(c0ialLIZ.LIZ, jSONObject);
                    Logger.debug();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.DTraitFactorHandlerImpl", "col1", "java/lang/Exception", ProfileManager.VERSION);
                DTraitLogLevel dTraitLogLevel = DTraitLogLevel.ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("extraLoaderInfo error: ");
                sb.append(Log.getStackTraceString(e));
                C0IAC.LIZJ(dTraitLogLevel, "[device]", "01_collect_dtrait_map ", StringBuilderCache.release(sb), null);
            }
        }
        C0IAC.LJFF("01_collect_dtrait_map ");
        DTraitLogLevel dTraitLogLevel2 = DTraitLogLevel.DEBUG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("collect# d map:");
        sb2.append(((ConcurrentHashMap) this.LJFF).keySet());
        C0IAC.LIZJ(dTraitLogLevel2, "[device]", "01_collect_dtrait_map ", StringBuilderCache.release(sb2), null);
    }

    public final void LJIIJ(JSONObject jSONObject) throws JSONException {
        this.LJIIIIZZ.lock();
        try {
            LIZLLL();
            LJFF();
            LJ(this.LJFF, jSONObject);
            C0IAP.LIZLLL = System.currentTimeMillis();
            this.LJIIIIZZ.unlock();
            C0IAP.onEvent();
        } catch (Throwable th) {
            C0IAP.LIZLLL = System.currentTimeMillis();
            this.LJIIIIZZ.unlock();
            throw th;
        }
    }

    public final void LJI(String str) {
        boolean z;
        this.LJII.lock();
        try {
            C0IAC.LJ("02_generateBasicDTrait ");
            C0IAJ.LIZIZ = str;
            C0IAC.LJ("02_01_wait_dtrait_version ");
            if (this.LJIIIZ == null || this.LJIIIZ.length <= 0 || this.LJIIJ == null || this.LJIIJ.length <= 0) {
                String strLJIIIIZZ = LJIIIIZZ(str, "02_01_wait_dtrait_version ", "dtrait_version");
                if (TextUtils.equals(strLJIIIIZZ, String.valueOf(-1000))) {
                    DTraitLogLevel dTraitLogLevel = DTraitLogLevel.ERROR;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("gbd# device_register response's dtrait_version is empty, default dtrait_version: ");
                    sb.append(strLJIIIIZZ);
                    C0IAC.LIZJ(dTraitLogLevel, str, "02_generateBasicDTrait ", StringBuilderCache.release(sb), null);
                    LJIIIZ("dtrait version from server is empty", false);
                } else if (this.LJIIIZ == null || this.LJIIIZ.length <= 0) {
                    if (((ConcurrentHashMap) this.LJFF).isEmpty()) {
                        JSONObject jSONObject = new JSONObject();
                        C466210I9w.LJ(this.LIZIZ, jSONObject, false);
                        LJIIJ(jSONObject);
                        C0IAC.LIZJ(DTraitLogLevel.DEBUG, str, "02_generateBasicDTrait ", "gbd# basicDTraitMap is empty, again fetch collect().", null);
                    }
                    if (((ConcurrentHashMap) this.LJFF).isEmpty()) {
                        C0IAC.LIZJ(DTraitLogLevel.ERROR, str, "02_generateBasicDTrait ", "gbd# basicDTraitMap is empty, fetch collect() failure return.", null);
                        LJIIIZ("basicDTraitMap is empty", false);
                    } else {
                        this.LJIIIZ = this.LJIIL.LIZLLL(this.LJFF, Integer.parseInt(strLJIIIIZZ), DTraitRiskType.HIGH.getValue());
                        this.LJIIJ = this.LJIIL.LIZLLL(this.LJFF, Integer.parseInt(strLJIIIIZZ), DTraitRiskType.LOW.getValue());
                        if (TextUtils.equals(C466210I9w.LIZ, "local_test")) {
                            for (Map.Entry entry : ((ConcurrentHashMap) this.LJFF).entrySet()) {
                            }
                        }
                        if (this.LJIIIZ != null && this.LJIIIZ.length > 0 && this.LJIIJ != null && this.LJIIJ.length > 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        LJIIIZ("", z);
                    }
                }
            }
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void LJIIIZ(String str, boolean z) throws JSONException {
        C0IAC.LJFF("02_generateBasicDTrait ");
        C0IAJ.LIZ = z;
        C0IAJ.LIZLLL = str;
        C0IAJ.LIZJ = C0IAC.LIZIZ("02_generateBasicDTrait ");
        C0IAJ.onEvent();
    }

    public final void LJ(Map map, JSONObject jSONObject) throws JSONException {
        int i;
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            try {
                synchronized (C0I9B.class) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dev4.dtrait.ut.Utils", "cop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        HashMap map2 = (HashMap) this.LIZLLL.LJ;
        if (!map2.containsKey("d_i1")) {
            return;
        }
        C0IAC.LJ("03_appendCandidateFactorFromHeaders ");
        JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("ipv6_list");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                try {
                    JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                    if ("client_tun".equals(JSONObjectProtectorUtils.getString(jSONObject3, "type"))) {
                        JSONObject jSONObject4 = new JSONObject();
                        jSONObject4.putOpt("value", jSONObject3.optString("value"));
                        JSONObject jSONObject5 = (JSONObject) map2.get("d_i1");
                        if (jSONObject5 != null) {
                            i = JSONObjectProtectorUtils.getInt(jSONObject5, "index");
                        } else {
                            i = -1;
                        }
                        jSONObject4.putOpt("index", Integer.valueOf(i));
                        map.put("d_i1", jSONObject4);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.ha.DTraitFactorHandlerImpl", "appendCandidateFactorFromHeaders", "java/lang/Exception", ProfileManager.VERSION);
                    C0IAC.LJFF("03_appendCandidateFactorFromHeaders ");
                    C0IAC.LIZJ(DTraitLogLevel.DEBUG, "[device]", "03_appendCandidateFactorFromHeaders ", "appendCandidateFactorToMap# error:", e);
                }
            }
        }
    }

    public final String LJIIIIZZ(String str, String str2, String str3) {
        boolean z;
        String strLIZ = this.LIZJ.LIZ(str3);
        if (TextUtils.isEmpty(strLIZ)) {
            C0IAC.LJ(str2);
            C0IAH c0iah = this.LIZJ;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            c0iah.LIZIZ.writeLock().lock();
            do {
                try {
                    if (!c0iah.LIZ) {
                        try {
                        } catch (InterruptedException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.dev4.dtrait.man.DTraitCacheManager", "awaitUpdate", "java/lang/InterruptedException", ProfileManager.VERSION);
                        }
                    } else {
                        c0iah.LIZ = false;
                        Logger.debug();
                        c0iah.LIZIZ.writeLock().unlock();
                        z = true;
                        break;
                    }
                } catch (Throwable th) {
                    c0iah.LIZIZ.writeLock().unlock();
                    throw th;
                }
            } while (c0iah.LIZJ.await(30L, timeUnit));
            c0iah.LIZIZ.writeLock().unlock();
            z = false;
            if (z) {
                strLIZ = this.LIZJ.LIZ(str3);
            }
            C0IAC.LJFF(str2);
            C0IAC.LIZJ(DTraitLogLevel.DEBUG, str, str2, String.format("%s# wait value..., excepted time:%ss", str2, 30), null);
        }
        return strLIZ;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x01b7: INVOKE 
      (r2v2 ?? I:com.ss.android.deviceregister.dtrait.model.DTraitLogLevel)
      (r7 I:java.lang.String)
      (r6 I:java.lang.String)
      (r0 I:java.lang.String)
      (r4 I:java.lang.Throwable)
     STATIC call: X.0IAC.LIZJ(com.ss.android.deviceregister.dtrait.model.DTraitLogLevel, java.lang.String, java.lang.String, java.lang.String, java.lang.Throwable):void A[Catch: all -> 0x01e0, MD:(com.ss.android.deviceregister.dtrait.model.DTraitLogLevel, java.lang.String, java.lang.String, java.lang.String, java.lang.Throwable):void (m)] (LINE:50790839), block:B:59:0x0196 */
    public final String LJII(String str, DTraitRiskType dTraitRiskType, int i) {
        int i2;
        byte[] bArr;
        String str2;
        boolean z;
        byte[] bArrArray;
        String str3;
        boolean z2;
        this.LJII.lock();
        try {
            C0IAD.LIZJ = str;
            C0IAD.LJFF = i;
            C0IAC.LJ("04_generateBase64EncryptBasicDTrait ");
            if (dTraitRiskType == DTraitRiskType.HIGH) {
                i2 = 0;
            } else {
                i2 = 1;
            }
            C0IAD.LIZLLL = i2;
            if (this.LJ != null) {
                String str4 = this.LJ.LIZJ;
                if (!TextUtils.isEmpty(str4)) {
                    C0IAD.LJI = str4.substring(0, (int) (str4.length() * 0.25d));
                }
            }
            if (this.LJIIIZ != null && this.LJIIJ != null) {
                int i3 = C466340IAj.LIZ[dTraitRiskType.ordinal()];
                if (i3 != 1) {
                    if (i3 != 2) {
                        str2 = "";
                        bArr = null;
                    } else {
                        bArr = this.LJIIJ;
                        str2 = "dtrait_pk2";
                    }
                } else {
                    bArr = this.LJIIIZ;
                    str2 = "dtrait_pk1";
                }
                Pair pair = new Pair(str2, bArr);
                byte[] bArr2 = (byte[]) pair.second;
                String str5 = (String) pair.first;
                C0IBV c0ibv = (C0IBV) ((ConcurrentHashMap) this.LJIIJJI).get(str5);
                if (c0ibv != null && !TextUtils.isEmpty(c0ibv.LIZ)) {
                    if (System.currentTimeMillis() > c0ibv.LIZIZ) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        C0IAD.LIZ = true;
                        Logger.debug();
                        return c0ibv.LIZ;
                    }
                }
                String strLJIIIIZZ = LJIIIIZZ(str, "04_01_wait_public_key ", str5);
                if (this.LJ != null && !TextUtils.isEmpty(strLJIIIIZZ)) {
                    if (bArr2 == null) {
                        bArrArray = new byte[0];
                    } else {
                        byte[] bytes = "_".getBytes();
                        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[bArr2.length + bytes.length + 8]);
                        byteBufferWrap.order(ByteOrder.BIG_ENDIAN);
                        byteBufferWrap.put(bArr2);
                        byteBufferWrap.put(bytes);
                        byteBufferWrap.putLong((long) (System.currentTimeMillis() * 0.001d));
                        bArrArray = byteBufferWrap.array();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    C0IAT c0iat = this.LJ;
                    c0iat.getClass();
                    int i4 = C466330IAi.LIZ[dTraitRiskType.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            str3 = "";
                        } else {
                            str3 = c0iat.LJFF;
                        }
                    } else {
                        str3 = c0iat.LJ;
                    }
                    sb.append(str3);
                    sb.append("_");
                    sb.append(C465320I6l.LIZIZ(strLJIIIIZZ, bArrArray));
                    String strRelease = StringBuilderCache.release(sb);
                    ((ConcurrentHashMap) this.LJIIJJI).put(str5, new C0IBV(strRelease, System.currentTimeMillis() + this.LIZLLL.LIZJ));
                    if (!this.LJIILJJIL.get()) {
                        this.LJIILIIL.countDown();
                        this.LJIILJJIL.set(true);
                    }
                    return strRelease;
                }
                DTraitLogLevel dTraitLogLevel = DTraitLogLevel.ERROR;
                Object[] objArr = new Object[3];
                if (this.LJ == null) {
                    z = true;
                } else {
                    z = false;
                }
                objArr[0] = Boolean.valueOf(z);
                objArr[1] = Boolean.valueOf(TextUtils.isEmpty(strLJIIIIZZ));
                objArr[2] = dTraitRiskType;
                C0IAC.LIZJ(dTraitLogLevel, str, "04_generateBase64EncryptBasicDTrait ", String.format("ed# dt is null? %s or pk is empty? %s type: %s, return method", objArr), null);
            }
        } finally {
            try {
                return "";
            } finally {
            }
        }
        return "";
    }

    public C0IA9(Context context, C0IA6 c0ia6, C0IAH c0iah, C0IAE c0iae) {
        super(context, c0ia6, c0iah);
        this.LJII = new ReentrantLock();
        this.LJIIIIZZ = new ReentrantLock();
        this.LJIILIIL = new CountDownLatch(1);
        this.LJIILJJIL = new AtomicBoolean(false);
        this.LJIILLIIL = 0;
        String strLIZIZ = c0iah.LIZIZ("dtrait_pk1");
        if (!TextUtils.isEmpty(strLIZIZ)) {
            this.LJ = new C0IAT(strLIZIZ, c0iah.LIZIZ("dtrait_pk2"), c0iah.LIZIZ("dtrait_pk1_version"), c0iah.LIZIZ("dtrait_pk2_version"), c0iah.LIZIZ("dtrait_token"), c0iah.LIZIZ("dtrait_version"), false);
            DTraitLogLevel dTraitLogLevel = DTraitLogLevel.DEBUG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadInfo success: ");
            sb.append(this.LJ.toString());
            C0IAC.LIZJ(dTraitLogLevel, "[device]", "load_dtrait_info", StringBuilderCache.release(sb), null);
        }
        this.LJFF = new ConcurrentHashMap();
        this.LJIIJJI = new ConcurrentHashMap();
        this.LJI = new ArrayList();
        this.LJIILL = C0HH1.LJI.LIZIZ(new Object[0]);
        this.LJIIL = c0iae;
    }
}
