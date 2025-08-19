package X;

import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.monitor.SessionStatus;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hZl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1213540hZl extends ViewModel {
    public final TransmitHandler a;
    public C1213550hZm b;
    public String c;

    public final void Yk1() {
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        this.b.LJIILJJIL++;
    }

    public final void Zk1() {
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        this.b.LJIILIIL++;
    }

    public final void al1() {
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        this.b.LJIILL++;
    }

    public final void el1() {
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        C1213550hZm c1213550hZm = this.b;
        if (c1213550hZm.LIZ == SessionStatus.PAUSED) {
            c1213550hZm.LIZIZ = System.currentTimeMillis();
            c1213550hZm.LIZ = SessionStatus.WORKING;
        }
    }

    public C1213540hZl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SearchResultSessionTracker_<init>_handler");
        this.a = transmitHandler;
        this.b = new C1213550hZm();
        this.c = "";
    }

    public final void cl1() {
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        C1213550hZm c1213550hZm = this.b;
        if (c1213550hZm.LIZ == SessionStatus.WORKING) {
            c1213550hZm.LIZJ += System.currentTimeMillis() - c1213550hZm.LIZIZ;
            c1213550hZm.LIZ = SessionStatus.PAUSED;
        }
    }

    public final void fl1() {
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        C1213550hZm c1213550hZm = new C1213550hZm();
        this.b = c1213550hZm;
        if (c1213550hZm.LIZ == SessionStatus.RESET) {
            c1213550hZm.LIZIZ = System.currentTimeMillis();
            c1213550hZm.LIZ = SessionStatus.WORKING;
        }
    }

    public final void gl1() {
        long jCurrentTimeMillis;
        float f;
        final float f2;
        float size;
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        C1213550hZm c1213550hZm = this.b;
        if (c1213550hZm.LIZ == SessionStatus.RESET) {
            return;
        }
        SessionStatus sessionStatus = SessionStatus.STOP;
        Intrinsics.checkNotNullParameter(sessionStatus, "<set-?>");
        c1213550hZm.LIZ = sessionStatus;
        if (sessionStatus == SessionStatus.WORKING) {
            jCurrentTimeMillis = c1213550hZm.LIZJ + (System.currentTimeMillis() - c1213550hZm.LIZIZ);
        } else {
            jCurrentTimeMillis = c1213550hZm.LIZJ;
        }
        final int i = c1213550hZm.LJ;
        final float f3 = c1213550hZm.LJFF;
        final long j = c1213550hZm.LIZLLL;
        final float f4 = c1213550hZm.LJI;
        int i2 = c1213550hZm.LJIIIIZZ;
        float fFloatValue = 0.0f;
        if (i2 > 0) {
            f = c1213550hZm.LJII / i2;
        } else {
            f = 0.0f;
        }
        int size2 = ((ArrayList) c1213550hZm.LJIIJ).size();
        if (size2 == 0) {
            f2 = 0.0f;
        } else {
            Iterator it = ((ArrayList) c1213550hZm.LJIIJ).iterator();
            float fFloatValue2 = 0.0f;
            while (it.hasNext()) {
                fFloatValue2 += ((Number) it.next()).floatValue();
            }
            f2 = fFloatValue2 / size2;
        }
        if (((ArrayList) c1213550hZm.LJIIIZ).size() > 0) {
            Iterator it2 = ((ArrayList) c1213550hZm.LJIIIZ).iterator();
            while (it2.hasNext()) {
                fFloatValue += ((Number) it2.next()).floatValue();
            }
            size = fFloatValue / ((ArrayList) c1213550hZm.LJIIIZ).size();
        } else {
            size = c1213550hZm.LJIIJJI;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.LongRef longRef = new Ref.LongRef();
        Iterator it3 = ((LinkedHashMap) c1213550hZm.LJIIZILJ).values().iterator();
        while (it3.hasNext()) {
            long jLongValue = ((Number) it3.next()).longValue();
            longRef.element += jLongValue;
            if (jLongValue >= 5000) {
                intRef.element++;
            }
        }
        final int i3 = c1213550hZm.LJIILIIL;
        final int i4 = c1213550hZm.LJIILJJIL;
        final int i5 = c1213550hZm.LJIILL;
        final int i6 = c1213550hZm.LJIILLIIL;
        final int i7 = c1213550hZm.LJIIL;
        final float f5 = f;
        final float f6 = size;
        final long j2 = jCurrentTimeMillis;
        Task.callInBackground(new Callable() { // from class: X.0UmY
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(Scene.SCENE_SERVICE, this.a.c);
                jSONObject.put("stay_duration", j2);
                jSONObject.put("browsing_depth", 0);
                jSONObject.put("jank_duration", (int) f3);
                jSONObject.put("jank_times", i);
                jSONObject.put("jank_rate_by_scroll", Float.valueOf(f5));
                jSONObject.put("jank_count_per_sec", Float.valueOf(f2));
                jSONObject.put("fps", Float.valueOf(f6));
                jSONObject.put("jank_proportion", Float.valueOf(f3 / j2));
                if (System.currentTimeMillis() - j < 5000) {
                    jSONObject.put("leave_reasion", "jank");
                    jSONObject.put("last_jank_duration", (int) f4);
                }
                jSONObject.put("video_play_duration", longRef.element);
                jSONObject.put("video_cnt_play_5s", intRef.element);
                jSONObject.put("click_like_cnt", i3);
                jSONObject.put("click_comment_cnt", i4);
                jSONObject.put("click_share_cnt", i5);
                jSONObject.put("click_user_profile_cnt", i6);
                jSONObject.put("enter_video_detail_cnt", i7);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_result_session", jSONObject, "com.ss.android.ugc.aweme.search.monitor.SearchResultSessionTracker", "com.ss.android.ugc.aweme.search.monitor.SearchResultSessionTracker$stopSession$1", "call", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    public final void dl1(C1213490hZg data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (!Intrinsics.areEqual("general", this.c)) {
            return;
        }
        final C1213550hZm c1213550hZm = this.b;
        final int i = data.LJIIIZ;
        final float f = data.LJIIJJI;
        final float f2 = data.LJIIL;
        final int i2 = data.LIZJ;
        final long j = data.LJIIJ;
        this.a.post(new Runnable() { // from class: X.0hZn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1213550hZm c1213550hZm2 = c1213550hZm;
                if (c1213550hZm2.LIZ != SessionStatus.WORKING) {
                    return;
                }
                if (i > 0) {
                    c1213550hZm2.LJII++;
                }
                c1213550hZm2.LJIIIIZZ++;
                ((ArrayList) c1213550hZm2.LJIIIZ).add(Float.valueOf(f));
                C1213550hZm c1213550hZm3 = c1213550hZm;
                int i3 = c1213550hZm3.LJ;
                int i4 = i;
                c1213550hZm3.LJ = i3 + i4;
                float f3 = f2;
                if (f3 > 0.0f) {
                    ((ArrayList) c1213550hZm3.LJIIJ).add(Float.valueOf((i4 * 1000.0f) / f3));
                }
                float f4 = i2 * 16.6f;
                C1213550hZm c1213550hZm4 = c1213550hZm;
                c1213550hZm4.LJFF += f4;
                c1213550hZm4.LIZLLL = j;
                c1213550hZm4.LJI = f4;
            }
        });
    }

    public final void bl1(long j, String str) {
        if (Intrinsics.areEqual("general", this.c) && str != null) {
            Long l = (Long) ((LinkedHashMap) this.b.LJIIZILJ).get(str);
            if (l == null) {
                this.b.LJIIZILJ.put(str, Long.valueOf(j));
            } else {
                this.b.LJIIZILJ.put(str, Long.valueOf(l.longValue() + j));
            }
        }
    }
}
