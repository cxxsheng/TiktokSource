package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.03Ne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C874703Ne extends C03NQ {
    public static final C874703Ne e = new C874703Ne();
    public final String b = "playlet";
    public final JSONObject c;
    public String d;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return "series_stay_ms";
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return "play_time";
    }

    @Override // X.C03NQ
    public final String LJIIJJI() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return new C03NR(this.d);
    }

    public C874703Ne() {
        this.c = new JSONObject();
        Object objLIZ = C414990G8w.LIZ("series_stay_ms");
        if (objLIZ != null && (objLIZ instanceof JSONObject)) {
            this.c = (JSONObject) objLIZ;
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Nf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Iterator<String> itKeys = this.a.c.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        C874703Ne c874703Ne = this.a;
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            long jOptLong = c874703Ne.c.optLong(next, 0L);
                            c874703Ne.d = next;
                            c874703Ne.a.LIZ(Long.valueOf(jOptLong));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.pla2.SeriesFeedStayMsFeatureProvider$initFeature$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.C03NQ
    public final void LJIIL(long j, JSONObject jSONObject) throws JSONException {
        String strOptString;
        if (jSONObject != null && (strOptString = jSONObject.optString("ce_content_id")) != null) {
            try {
                if (strOptString.length() > 0) {
                    long jOptLong = jSONObject.optLong("duration");
                    this.d = strOptString;
                    final long jOptLong2 = this.c.optLong(strOptString, 0L) + jOptLong;
                    this.c.put(strOptString, jOptLong2);
                    SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Ng
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.LIZ(Long.valueOf(jOptLong2));
                        }
                    });
                    Keva keva = C414990G8w.LIZ;
                    C414990G8w.LIZIZ(this.c, this.b, "series_stay_ms");
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.pla2.SeriesFeedStayMsFeatureProvider", "setValueInner", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
