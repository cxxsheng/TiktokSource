package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.model.AdPlayletExtraInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.SequenceWorkThread;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C876403Nv extends C03NQ implements InterfaceC875503Nm {
    public static final C876403Nv e = new C876403Nv();
    public int c;
    public final String b = "playlet";
    public final List<Integer> d = new ArrayList();

    @Override // X.InterfaceC886503Rs
    public final String LJII() {
        return "playlet_insert_ad_click_block_count";
    }

    @Override // X.AbstractC8318036r
    public final String LJIIIZ() {
        return "realtime_click";
    }

    @Override // X.C03NQ
    public final String LJIIJJI() {
        return this.b;
    }

    @Override // X.InterfaceC886503Rs
    public final InterfaceC885603Rj LJI() {
        return new C8151030g();
    }

    public C876403Nv() {
        Object objLIZ = C414990G8w.LIZ("playlet_insert_ad_click_block_count");
        if (objLIZ != null && (objLIZ instanceof Integer)) {
            this.c = ((Number) objLIZ).intValue();
            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Nw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C876403Nv c876403Nv = this.a;
                    c876403Nv.a.LIZ(Integer.valueOf(c876403Nv.c));
                }
            });
        }
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZJ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(this.d);
    }

    @Override // X.InterfaceC875503Nm
    public final void LJFF(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ((ArrayList) this.d).add(0);
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC875503Nm
    public final void LIZIZ(Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // X.InterfaceC875503Nm
    public final void LJJIII(Aweme aweme, String enterFrom) {
        int forcePlayTime;
        AdPlayletExtraInfo adPlayletExtraInfo;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C1695730u7U.LJJIJIIJIL(aweme) && (adPlayletExtraInfo = aweme.getAdPlayletExtraInfo()) != null) {
            forcePlayTime = adPlayletExtraInfo.getForcePlayTime();
        } else {
            forcePlayTime = 0;
        }
        if (!((ArrayList) this.d).isEmpty()) {
            ((ArrayList) this.d).set(r2.size() - 1, Integer.valueOf(forcePlayTime));
        }
    }

    @Override // X.C03NQ
    public final void LJIIL(long j, JSONObject jSONObject) {
        String strOptString;
        try {
            Integer num = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) this.d);
            if (num != null) {
                int iIntValue = num.intValue();
                if (jSONObject != null && (strOptString = jSONObject.optString("ad_extra_data")) != null) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    if (jSONObject2.optBoolean("is_first_show")) {
                        int iOptInt = jSONObject2.optInt("duration");
                        if (iOptInt == 0) {
                            iOptInt = (int) jSONObject2.optLong("click_at");
                        }
                        if (iOptInt >= 0 && iOptInt < iIntValue * 1000) {
                            this.c++;
                            SequenceWorkThread.LIZ(new Runnable() { // from class: X.03Nx
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C876403Nv c876403Nv = this.a;
                                    c876403Nv.a.LIZ(Integer.valueOf(c876403Nv.c));
                                }
                            });
                            Keva keva = C414990G8w.LIZ;
                            C414990G8w.LIZIZ(Integer.valueOf(this.c), this.b, "playlet_insert_ad_click_block_count");
                        }
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.pla1.bu.exp2.v2s.bu.ent3.insertad.EntertainmentInsertAdClickBlockProvider", "setValueInner", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
