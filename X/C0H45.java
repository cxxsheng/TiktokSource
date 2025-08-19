package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0H45, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H45 extends C0H46 implements C0H4D {
    public final int LJFF;
    public int LJI;
    public final int[] LJII;
    public C0H46 LJIIIIZZ;
    public final Context LJIIIZ;
    public boolean LJIIJ;
    public final C0H48 LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public JSONObject LJIJ;
    public long LJIJI;
    public long LJIJJ;

    @Override // X.C0H4D
    public final void onCancelled() {
    }

    @Override // X.C0H4D
    public final void onRetry(Error error) {
    }

    @Override // X.C0H46
    public final void LIZ() {
        if (this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        C0H46 c0h46 = this.LJIIIIZZ;
        if (c0h46 != null) {
            c0h46.LIZ();
        }
    }

    public final void LJ() {
        int i = this.LJII[this.LJI];
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    this.LJIIIIZZ = new C0H49(this.LIZJ, this.LJ, 2);
                }
            } else {
                this.LJIIIIZZ = new C0H49(this.LIZJ, this.LJ, 1);
            }
        } else {
            this.LJIIIIZZ = new C0H44(this.LIZJ);
        }
        C0H46 c0h46 = this.LJIIIIZZ;
        if (c0h46 != null) {
            c0h46.LIZLLL = this;
            c0h46.LIZLLL();
        }
    }

    public final String LJFF() {
        if (this.LJIILLIIL) {
            return "FromCache";
        }
        if (this.LJIIZILJ) {
            return "FromServer";
        }
        int i = this.LJII[this.LJI];
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                return "TT_HTTP";
            }
            return "HTTP AL";
        }
        return "local";
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f9, code lost:
    
        if (r13 != false) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0155  */
    @Override // X.C0H46
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 483
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H45.LIZLLL():void");
    }

    public final void LJI(long j, JSONObject jSONObject) {
        if (this.LJIIJJI != null) {
            C0H4C c0h4c = new C0H4C();
            c0h4c.LIZ = jSONObject;
            c0h4c.LIZIZ = SystemClock.elapsedRealtime() + (j * 1000);
            C0H48 c0h48 = this.LJIIJJI;
            String str = this.LIZJ;
            ConcurrentHashMap<String, C0H4C> concurrentHashMap = c0h48.LIZ;
            if (concurrentHashMap != null) {
                concurrentHashMap.put(str, c0h4c);
            }
        }
    }

    @Override // X.C0H4D
    public final void onCompletion(JSONObject jSONObject, Error error) throws JSONException {
        JSONArray jSONArrayOptJSONArray;
        if (this.LIZIZ) {
            if (!this.LJIIJ || this.LJIIL) {
                sendEmptyMessage(0);
                return;
            }
            return;
        }
        if (error == null) {
            if (jSONObject != null) {
                jSONArrayOptJSONArray = jSONObject.optJSONArray("ips");
            } else {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("ip", jSONArrayOptJSONArray.optString(0));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.ne.dns", "ocom22", "java/lang/Exception", ProfileManager.VERSION);
                }
                long jOptLong = jSONObject.optLong("ttl");
                if (jOptLong == 0) {
                    jOptLong = this.LJIILL;
                }
                LJI(jOptLong, jSONObject2);
                if (!this.LJIIJ || this.LJIIL) {
                    try {
                        jSONObject2.put("time", jSONObject.optLong("time"));
                        jSONObject2.put("dns_type", jSONObject.optString("dns_type"));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.tt.ne.dns", "ocom22", "java/lang/Exception", ProfileManager.VERSION);
                        TTVideoEngineLog.d("DNSParser", e2.toString());
                    }
                    sendMessage(obtainMessage(3, jSONObject2));
                    return;
                }
                return;
            }
            if (this.LJII[this.LJI] == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dns result empty,type:");
                sb.append(this.LJII[this.LJI]);
                LIZJ(new Error("kTTVideoErrorDomainLocalDNS", -9997, StringBuilderCache.release(sb)));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dns result empty,type:");
                sb2.append(this.LJII[this.LJI]);
                LIZJ(new Error("kTTVideoErrorDomainHTTPDNS", -9997, StringBuilderCache.release(sb2)));
            }
            TTVideoEngineLog.d("DNSParser", "ips empty");
            return;
        }
        if (this.LJI == this.LJFF - 1) {
            if (!this.LJIIJ || this.LJIIL) {
                LIZJ(error);
                return;
            }
            return;
        }
        if (!this.LJIIJ || this.LJIIL) {
            sendMessage(obtainMessage(1, error));
        }
        this.LJI++;
        LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0H45(android.content.Context r7, com.ss.ttvideoengine.net.TTVNetClient r8, java.lang.String r9) {
        /*
            r6 = this;
            r6.<init>(r9, r8)
            r5 = 2
            int[] r1 = new int[r5]
            r1 = {x007e: FILL_ARRAY_DATA , data: [0, 2} // fill-array
            r6.LJII = r1
            r0 = 120(0x78, float:1.68E-43)
            r6.LJIILL = r0
            r6.LJIIIZ = r7
            int r0 = r1.length
            r6.LJFF = r0
            int[] r4 = com.ss.ttvideoengine.TTVideoEngine.getDNSType()
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L37
            int r0 = r4.length
            if (r0 <= 0) goto L37
        L1f:
            int r0 = r4.length
            if (r2 >= r0) goto L41
            r1 = r4[r2]
            if (r1 == 0) goto L32
            if (r1 == r3) goto L2d
            if (r1 == r5) goto L32
        L2a:
            int r2 = r2 + 1
            goto L1f
        L2d:
            int[] r0 = r6.LJII
            r0[r2] = r5
            goto L2a
        L32:
            int[] r0 = r6.LJII
            r0[r2] = r1
            goto L2a
        L37:
            boolean r0 = com.ss.ttvideoengine.TTVideoEngine.isHttpDnsFirst()
            if (r0 == 0) goto L41
            r1[r2] = r5
            r1[r3] = r2
        L41:
            boolean r0 = com.ss.ttvideoengine.utils.TTVideoEngineLog.disableStringBuilderOptimize()
            if (r0 == 0) goto L62
            java.lang.String r2 = "DNSParser"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "DNSType:"
            r1.append(r0)
            int[] r0 = r6.LJII
            java.lang.String r0 = java.util.Arrays.toString(r0)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.ttvideoengine.utils.TTVideoEngineLog.i(r2, r0)
        L62:
            X.0H48 r0 = X.C0H48.LIZLLL
            if (r0 != 0) goto L79
            java.lang.Class<X.0H48> r1 = X.C0H48.class
            monitor-enter(r1)
            X.0H48 r0 = X.C0H48.LIZLLL     // Catch: java.lang.Throwable -> L76
            if (r0 != 0) goto L74
            X.0H48 r0 = new X.0H48     // Catch: java.lang.Throwable -> L76
            r0.<init>()     // Catch: java.lang.Throwable -> L76
            X.C0H48.LIZLLL = r0     // Catch: java.lang.Throwable -> L76
        L74:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L76
            goto L79
        L76:
            r0 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L76
            throw r0
        L79:
            X.0H48 r0 = X.C0H48.LIZLLL
            r6.LJIIJJI = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0H45.<init>(android.content.Context, com.ss.ttvideoengine.net.TTVNetClient, java.lang.String):void");
    }
}
