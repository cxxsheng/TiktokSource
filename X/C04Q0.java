package X;

import androidx.fragment.app.Fragment;
import com.bytedance.android.live.middlelayer.alog.ILiveALogService;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.04Q0, reason: invalid class name */
/* loaded from: classes23.dex */
public abstract class C04Q0<T extends LiveContext> {
    public final T LIZ;
    public final LiveScope LIZIZ;
    public final C1132804Ol LIZJ;
    public final int LIZLLL;
    public final Map<String, C04Q2> LJ;
    public final Map<String, String> LJFF;
    public final Map<String, Map<String, C04Q2>> LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public abstract boolean LIZ(String str, Map<String, String> map);

    public abstract boolean LIZJ(String str);

    public final boolean LIZIZ() {
        C1132804Ol c1132804Ol = this.LIZJ;
        if (c1132804Ol == null || !c1132804Ol.LIZIZ) {
            return false;
        }
        return true;
    }

    public final void LJ(String nodeName) {
        C04Q2 c04q2;
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        if (!LIZIZ()) {
            return;
        }
        if (this.LJ.containsKey(nodeName)) {
            c04q2 = (C04Q2) ((LinkedHashMap) this.LJ).get(nodeName);
            if (c04q2 == null) {
                return;
            }
        } else {
            c04q2 = new C04Q2(0L, 3);
        }
        c04q2.LIZ = System.currentTimeMillis();
        this.LJ.put(nodeName, c04q2);
    }

    public final void LJI(String nodeName) throws JSONException {
        Long l;
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        if (!LIZIZ()) {
            return;
        }
        C04Q2 c04q2 = (C04Q2) ((LinkedHashMap) this.LJ).get(nodeName);
        if (c04q2 != null) {
            c04q2.LIZIZ = System.currentTimeMillis();
        }
        long j = 0L;
        T t2 = this.LIZ;
        if (t2 instanceof C1116104Ia) {
            C1116104Ia c1116104Ia = (C1116104Ia) t2;
            j = c1116104Ia.LIZJ;
            Fragment fragment = c1116104Ia.LJII;
            if (fragment != null) {
                fragment.hashCode();
            }
        } else if (t2 instanceof C1161304Zk) {
            j = 0L;
            this.LIZ.hashCode();
        }
        if (LIZIZ()) {
            if (LIZJ(nodeName)) {
                LiveScope liveScope = this.LIZIZ;
                int[] iArr = C1136504Pw.LIZ;
                int i = iArr[liveScope.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        T t3 = this.LIZ;
                        Intrinsics.checkNotNull(t3, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.data.LiveSessionContext");
                        l = ((C1161304Zk) t3).LJIIJ;
                    }
                } else {
                    T t4 = this.LIZ;
                    Intrinsics.checkNotNull(t4, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.data.LiveBaseRoomContext");
                    l = ((C1116104Ia) t4).LJIILIIL;
                }
                if (l != null) {
                    long jLongValue = l.longValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    int i2 = iArr[this.LIZIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 != 2) {
                            linkedHashMap.put("live_scope", this.LIZIZ.name());
                        } else {
                            T t5 = this.LIZ;
                            Intrinsics.checkNotNull(t5, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.data.LiveSessionContext");
                            if (((C1161304Zk) t5).LIZJ) {
                                linkedHashMap.put("live_scope", "OUT_SESSION");
                            } else {
                                linkedHashMap.put("live_scope", "SESSION");
                            }
                        }
                    } else {
                        linkedHashMap.put("live_scope", this.LIZIZ.name());
                        T t6 = this.LIZ;
                        Intrinsics.checkNotNull(t6, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.data.LiveBaseRoomContext");
                        C1116104Ia c1116104Ia2 = (C1116104Ia) t6;
                        Long l2 = c1116104Ia2.LIZJ;
                        if (l2 != null) {
                            linkedHashMap.put("room_id", String.valueOf(l2.longValue()));
                        }
                        linkedHashMap.put("is_first_room", String.valueOf(c1116104Ia2.LJIIL));
                    }
                    for (Map.Entry entry : ((LinkedHashMap) this.LJ).entrySet()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((String) entry.getKey());
                        sb.append("_duration");
                        String strRelease = StringBuilderCache.release(sb);
                        C04Q2 c04q22 = (C04Q2) entry.getValue();
                        linkedHashMap.put(strRelease, String.valueOf(c04q22.LIZIZ - c04q22.LIZ));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append((String) entry.getKey());
                        sb2.append("_total_duration");
                        linkedHashMap.put(StringBuilderCache.release(sb2), String.valueOf(((C04Q2) entry.getValue()).LIZIZ - jLongValue));
                    }
                    this.LJFF.putAll(linkedHashMap);
                    ((LinkedHashMap) this.LJ).clear();
                }
            }
            if (LIZ(nodeName, this.LJFF)) {
                C1136204Pt.LIZJ(this.LIZIZ.name(), this.LJFF.toString());
                C04QF c04qfLJI = C936980aNh.LJI();
                boolean z = false;
                if (c04qfLJI != null) {
                    c04qfLJI.sendLog(this.LJII, this.LJFF, new Object[0]);
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scope", this.LIZIZ.name());
                if (this.LIZIZ == LiveScope.ROOM) {
                    T t7 = this.LIZ;
                    Intrinsics.checkNotNull(t7, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.data.LiveBaseRoomContext");
                    z = ((C1116104Ia) t7).LJIIL;
                }
                jSONObject.put("is_first_room", z);
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry2 : ((LinkedHashMap) this.LJI).entrySet()) {
                    for (Map.Entry entry3 : ((Map) entry2.getValue()).entrySet()) {
                        if (((C04Q2) entry3.getValue()).LIZ > 0 && ((C04Q2) entry3.getValue()).LIZIZ > 0) {
                            long j2 = (((C04Q2) entry3.getValue()).LIZIZ - ((C04Q2) entry3.getValue()).LIZ) / 1000000;
                            if (j2 > 0 && j2 >= this.LIZLLL) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append((String) entry3.getKey());
                                sb3.append('_');
                                sb3.append((String) entry2.getKey());
                                jSONObject2.put(StringBuilderCache.release(sb3), j2);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append((String) entry3.getKey());
                                sb4.append('_');
                                sb4.append((String) entry2.getKey());
                                sb4.append(" is slow, time = ");
                                sb4.append(j2);
                                String msg = StringBuilderCache.release(sb4);
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                ILiveALogService iLiveALogServiceLJFF = C936980aNh.LJFF();
                                if (iLiveALogServiceLJFF != null) {
                                    iLiveALogServiceLJFF.w("liveLifecyclePer_w", msg);
                                }
                            }
                        }
                    }
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("room_id", j);
                String strName = this.LIZIZ.name();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(" category = ");
                sb5.append(jSONObject);
                sb5.append(", metric = ");
                sb5.append(jSONObject2);
                sb5.append(", extra = ");
                sb5.append(jSONObject3);
                C1136204Pt.LIZJ(strName, StringBuilderCache.release(sb5));
                InterfaceC919900Zw9 interfaceC919900Zw9LJII = C936980aNh.LJII();
                if (interfaceC919900Zw9LJII != null) {
                    interfaceC919900Zw9LJII.zi(this.LJIIIIZZ, jSONObject, jSONObject2, jSONObject3);
                }
            }
        }
    }

    public final void LIZLLL(String nodeName, String businessName) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        if (!LIZIZ()) {
            return;
        }
        if (((LinkedHashMap) this.LJI).get(nodeName) == null) {
            this.LJI.put(nodeName, new LinkedHashMap());
        }
        Map map = (Map) ((LinkedHashMap) this.LJI).get(nodeName);
        if (map != null) {
            map.put(businessName, new C04Q2(System.nanoTime(), 2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nodeName);
        sb.append(", ");
        sb.append(businessName);
        C1136204Pt.LIZJ("startExecutionBusiness", StringBuilderCache.release(sb));
    }

    public final void LJFF(String nodeName, String businessName) {
        C04Q2 c04q2;
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        if (!LIZIZ()) {
            return;
        }
        Map map = (Map) ((LinkedHashMap) this.LJI).get(nodeName);
        if (map != null && (c04q2 = (C04Q2) map.get(businessName)) != null) {
            c04q2.LIZIZ = System.nanoTime();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nodeName);
        sb.append(", ");
        sb.append(businessName);
        C1136204Pt.LIZJ("stopExecutionBusiness", StringBuilderCache.release(sb));
    }

    public C04Q0(T mContext, LiveScope scope, C1132804Ol c1132804Ol) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = mContext;
        this.LIZIZ = scope;
        this.LIZJ = c1132804Ol;
        this.LIZLLL = 2;
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = "livesdk_enter_room_node_monitor";
        this.LJIIIIZZ = "livesdk_enter_room_business_monitor";
    }
}
