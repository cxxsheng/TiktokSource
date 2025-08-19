package X;

import android.view.MotionEvent;
import com.ss.android.ugc.aweme.feature.api.PitayaFeatureCenterService;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.ml.impl.ohr.SmartOHRServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.139N, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C139N {
    public boolean LIZ;
    public boolean LIZIZ;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public C200053139c LJIILJJIL;
    public C200053139c LJIILL;
    public int LJIILLIIL;
    public boolean LJIIZILJ;
    public final /* synthetic */ SmartOHRServiceImpl LJIJ;
    public int LIZJ = 15;
    public int LIZLLL = 1;
    public int LJIIIIZZ = 4;
    public int LJIIIZ = 10;
    public int LJIIJ = 10;
    public long LJIIJJI = 1500;
    public int LJIIL = 3;
    public final ConcurrentLinkedDeque<Pair<String, Pair<Float, Float>>> LJIILIIL = new ConcurrentLinkedDeque<>();

    public C139N(SmartOHRServiceImpl smartOHRServiceImpl) {
        this.LJIJ = smartOHRServiceImpl;
    }

    public final void LIZ(MotionEvent ev, boolean z) {
        String str;
        float x;
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    this.LJI++;
                    return;
                }
                return;
            }
            if (this.LJII) {
                final int i = this.LJI;
                final float x2 = ev.getX();
                final float y = ev.getY();
                LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.139O
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        int i2;
                        C200053139c c200053139c;
                        C139N c139n = this.a;
                        float f = x2;
                        float f2 = y;
                        int i3 = i;
                        C200053139c c200053139c2 = c139n.LJIILJJIL;
                        if (c200053139c2 != null) {
                            int i4 = c200053139c2.LIZJ;
                            if (i4 < 0) {
                                c200053139c2.LIZJ = i3;
                                return;
                            }
                            if (c139n.LJIIZILJ && i3 <= (i2 = c139n.LJIIL) && i4 <= i2) {
                                int i5 = c139n.LJIILLIIL + 1;
                                c139n.LJIILLIIL = i5;
                                if (i5 == c139n.LJIIIIZZ && (c200053139c = c139n.LJIILL) != null) {
                                    SmartOHRServiceImpl smartOHRServiceImpl = c139n.LJIJ;
                                    PitayaFeatureCenterService.Companion.getClass();
                                    C199947135a.LIZ.onContinuousClicksUpdate(c200053139c.LIZ, c200053139c.LIZIZ, f, f2);
                                    if (!smartOHRServiceImpl.LJFF.isEmpty()) {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("top_x", Float.valueOf(c200053139c.LIZ));
                                        jSONObject.put("top_y", Float.valueOf(c200053139c.LIZIZ));
                                        jSONObject.put("start_timestamp", c200053139c.LIZLLL);
                                        jSONObject.put("down_x", Float.valueOf(f));
                                        jSONObject.put("down_y", Float.valueOf(f2));
                                        jSONObject.put("end_timestamp", System.currentTimeMillis());
                                        jSONObject.put("click_cnt", c139n.LJIILLIIL + 1);
                                        Iterator<InterfaceC200067139q> it = smartOHRServiceImpl.LJFF.iterator();
                                        while (it.hasNext()) {
                                            it.next().LIZ();
                                        }
                                    }
                                }
                            } else {
                                c139n.LJIILLIIL = 0;
                                if (c139n.LJIILL != null) {
                                    c139n.LJIILL = null;
                                }
                            }
                            C200053139c c200053139c3 = c139n.LJIILJJIL;
                            if (c200053139c3 != null) {
                                c200053139c3.LIZJ = i3;
                            }
                            c139n.LJIIZILJ = false;
                        }
                    }
                });
            }
            if (z) {
                return;
            }
            if (this.LJI > this.LIZLLL) {
                str = "move";
            } else {
                str = "click";
            }
            float y2 = -1.0f;
            if (this.LJFF == 0) {
                x = -1.0f;
            } else {
                x = ev.getX() / this.LJFF;
            }
            if (this.LJ != 0) {
                y2 = ev.getY() / this.LJ;
            }
            this.LJIILIIL.addFirst(new Pair<>(str, new Pair(Float.valueOf(x), Float.valueOf(y2))));
            if (this.LJIILIIL.size() <= this.LIZJ) {
                return;
            }
            this.LJIILIIL.pollLast();
            return;
        }
        this.LJI = 0;
        if (!this.LJII) {
            return;
        }
        final float x3 = ev.getX();
        final float y3 = ev.getY();
        LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.139X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float f;
                float f2;
                C139N c139n = this.a;
                float f3 = x3;
                float f4 = y3;
                C200053139c c200053139c = c139n.LJIILJJIL;
                if (c200053139c == null) {
                    C200053139c c200053139c2 = new C200053139c();
                    c139n.LJIILJJIL = c200053139c2;
                    c200053139c2.LIZ = f3;
                    c200053139c2.LIZIZ = f4;
                    c200053139c2.LIZLLL = System.currentTimeMillis();
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - c200053139c.LIZLLL <= c139n.LJIIJJI) {
                    C200053139c c200053139c3 = c139n.LJIILL;
                    if (c200053139c3 != null) {
                        f = c200053139c3.LIZ;
                        f2 = c200053139c3.LIZIZ;
                    } else {
                        f = c200053139c.LIZ;
                        f2 = c200053139c.LIZIZ;
                    }
                    if (Math.abs(f3 - f) <= c139n.LJIIIZ && Math.abs(f4 - f2) <= c139n.LJIIJ) {
                        c139n.LJIIZILJ = true;
                        if (c139n.LJIILL == null) {
                            C200053139c c200053139c4 = new C200053139c();
                            c139n.LJIILL = c200053139c4;
                            c200053139c4.LIZ = f3;
                            c200053139c4.LIZIZ = f4;
                            c200053139c4.LIZLLL = jCurrentTimeMillis;
                        }
                    }
                }
                c200053139c.LIZ = f3;
                c200053139c.LIZIZ = f4;
                c200053139c.LIZLLL = jCurrentTimeMillis;
            }
        });
    }
}
