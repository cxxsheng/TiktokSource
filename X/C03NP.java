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

/* renamed from: X.03NP, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03NP extends C03NQ {
    public static final C03NP e = new C03NP();
    public final String b = "playlet";
    public final JSONObject c;
    public String d;

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return "series_drag_progress_bar_count";
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return "click_progress_bar";
    }

    @Override // X.C03NQ
    public final String LJIIJJI() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return new C03NR(this.d);
    }

    public C03NP() {
        this.c = new JSONObject();
        Object objLIZ = C414990G8w.LIZ("series_drag_progress_bar_count");
        if (objLIZ != null && (objLIZ instanceof JSONObject)) {
            this.c = (JSONObject) objLIZ;
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03NM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        Iterator<String> itKeys = this.a.c.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        C03NP c03np = this.a;
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            int iOptInt = c03np.c.optInt(next, 0);
                            c03np.d = next;
                            c03np.a.LIZ(Integer.valueOf(iOptInt));
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.pla2.SeriesFeedDragProgressBarCountProvider$initFeature$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // X.C03NQ
    public final void LJIIL(long j, JSONObject jSONObject) throws JSONException {
        String strOptString;
        if (jSONObject != null && (strOptString = jSONObject.optString("playlet_id")) != null) {
            try {
                if (strOptString.length() > 0) {
                    this.d = strOptString;
                    final int iOptInt = this.c.optInt(strOptString, 0) + 1;
                    this.c.put(strOptString, iOptInt);
                    SequenceWorkThread.LIZ(new Runnable() { // from class: X.03NN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.LIZ(Integer.valueOf(iOptInt));
                        }
                    });
                    Keva keva = C414990G8w.LIZ;
                    C414990G8w.LIZIZ(this.c, this.b, "series_drag_progress_bar_count");
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.pla2.SeriesFeedDragProgressBarCountProvider", "setValueInner", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
