package X;

import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ml.ab.OHRHistoryRecordExperiment$OHRHistoryRecordModel;
import com.ss.android.ugc.aweme.ml.impl.ohr.SmartOHRServiceImpl;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135M, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135M implements InterfaceC200055139e, InterfaceC19936012sd {
    public int b;
    public boolean d;
    public int e;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f4069m;
    public int n;

    /* renamed from: t, reason: collision with root package name */
    public volatile boolean f4070t;
    public final /* synthetic */ SmartOHRServiceImpl u;
    public int a = 5;
    public final LinkedList<Integer> c = new LinkedList<>();
    public int f = 100;
    public final String g = "history_ohr_left_count_mostusedhand";
    public final String h = "history_ohr_right_count_mostusedhand";
    public final String o = "history_ohr_left_session_preferred";
    public final String p = "history_ohr_right_session_preferred";
    public final String q = "history_ohr_left_count_mostusedhand_before";
    public final String r = "history_ohr_right_count_mostusedhand_before";
    public final String s = "history_ohr_count_timestamp";

    @Override // X.InterfaceC200055139e
    public final void LIZ() {
    }

    public final void LIZLLL() {
        if (this.f4070t) {
            return;
        }
        this.f4070t = true;
        OHRHistoryRecordExperiment$OHRHistoryRecordModel oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ = C135K.LIZ();
        if (oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ == null || !oHRHistoryRecordExperiment$OHRHistoryRecordModelLIZ.recordEnable) {
            return;
        }
        LIZJ();
        LJ();
        LJFF();
    }

    public final void LJ() {
        int i = this.i;
        if (i == 0 && this.j == 0) {
            return;
        }
        SmartOHRServiceImpl smartOHRServiceImpl = this.u;
        int i2 = this.j;
        float f = i + i2;
        smartOHRServiceImpl.LJI = new C962250b2S(i / f, i2 / f, 0.0f, 0.0f);
    }

    public final void LJFF() {
        int i = this.f4069m;
        if (i == 0 && this.n == 0) {
            return;
        }
        SmartOHRServiceImpl smartOHRServiceImpl = this.u;
        int i2 = this.n;
        float f = i + i2;
        smartOHRServiceImpl.LJII = new C962250b2S(i / f, i2 / f, 0.0f, 0.0f);
    }

    public final void LIZJ() {
        int i;
        this.i = C199926134f.LIZIZ(this.g, 0);
        this.j = C199926134f.LIZIZ(this.h, 0);
        this.f4069m = C199926134f.LIZIZ(this.o, 0);
        this.n = C199926134f.LIZIZ(this.p, 0);
        if (this.d) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - C199926134f.LJ(this.s, this.e * (-1)) >= this.e) {
                int iLIZIZ = C199926134f.LIZIZ(this.q, 0);
                int iLIZIZ2 = C199926134f.LIZIZ(this.r, 0);
                int i2 = this.i;
                if (iLIZIZ <= i2 && iLIZIZ2 <= (i = this.j) && ((i2 + i) - (iLIZIZ + iLIZIZ2) >= this.f || (iLIZIZ == 0 && iLIZIZ2 == 0))) {
                    this.i = i2 - iLIZIZ;
                    this.j = i - iLIZIZ2;
                    C199926134f.LJIIL(this.s, jCurrentTimeMillis);
                    C199926134f.LJIIJJI(this.q, this.i);
                    C199926134f.LJIIJJI(this.r, this.j);
                    C199926134f.LJIIJJI(this.g, this.i);
                    C199926134f.LJIIJJI(this.h, this.j);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateMostHandCountByWindow,historyLeftHandUseCount:");
                sb.append(this.i);
                sb.append(",historyRightHandUseCount:");
                sb.append(this.j);
                StringBuilderCache.release(sb);
            }
        }
    }

    public C135M(SmartOHRServiceImpl smartOHRServiceImpl) {
        this.u = smartOHRServiceImpl;
    }

    @Override // X.InterfaceC200055139e
    public final void LIZIZ(C962240b2R result) {
        int i;
        Intrinsics.checkNotNullParameter(result, "result");
        float f = result.LIZIZ;
        float f2 = result.LIZJ;
        if (f + f2 < 1.0E-4f) {
            return;
        }
        int i2 = 1;
        if (f > f2) {
            i = 1;
            this.k++;
            this.i++;
        } else {
            if (f >= f2) {
                return;
            }
            i = 2;
            this.l++;
            this.j++;
        }
        LJ();
        this.b += i - 1;
        this.c.offerLast(Integer.valueOf(i));
        if (this.c.size() > this.a) {
            this.b -= this.c.removeFirst().intValue() - 1;
        }
        float size = this.b / this.c.size();
        C962250b2S c962250b2S = new C962250b2S(1 - size, size, 0.0f, 0.0f);
        int i3 = this.b;
        int i4 = this.a / 2;
        if (i3 != i4 && i3 != i4 + 1) {
            i2 = 0;
        }
        c962250b2S.LJ.put("cross_hand", Integer.valueOf(i2));
        this.u.LIZLLL = c962250b2S;
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_background")) {
            if (AppMonitor.INSTANCE.isAppBackground()) {
                C199926134f.LJIIJJI(this.g, this.i);
                C199926134f.LJIIJJI(this.h, this.j);
                int i = this.k;
                if (i != 0 || this.l != 0) {
                    this.f4069m = i;
                    this.n = this.l;
                    C199926134f.LJIIJJI(this.o, i);
                    C199926134f.LJIIJJI(this.p, this.n);
                    return;
                }
                return;
            }
            LJFF();
        }
    }
}
