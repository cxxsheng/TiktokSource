package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimAudioBitrate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import java.util.HashSet;

/* renamed from: X.13O1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13O1 extends C13NP {
    public String B;
    public boolean g;
    public int i;
    public boolean j;
    public boolean k;
    public HashSet<String> l;

    /* renamed from: m, reason: collision with root package name */
    public int f4087m;
    public long u;
    public String v;
    public C13NO w;
    public InterfaceC20043313Ns z;
    public int h = -1;
    public int n = -1;
    public int o = -1;
    public boolean p = PlayerSettingCenter.getEnableBmfMultiSharpenSr();
    public String q = "";
    public int r = -1;
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public int f4088t = 0;
    public int x = 0;
    public SimAudioBitrate y = null;
    public int A = 1;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WrapperedSelectedBitrate{isOpenSuperResolution=");
        sb.append(this.g);
        sb.append(", preResolution=");
        sb.append(this.i);
        sb.append(", isSharpen=");
        sb.append(this.j);
        sb.append(", preSharpen=");
        sb.append(this.f4087m);
        sb.append(", changedReason='");
        sb.append(this.q);
        sb.append('\'');
        sb.append(", nativeBrSelectDiff=");
        sb.append(this.r);
        sb.append(", speed=");
        sb.append(this.f4088t);
        sb.append(", timeCostForSDK=");
        sb.append(this.u);
        sb.append(", selectDiffStrForSDK='");
        sb.append(this.v);
        sb.append('\'');
        sb.append(", videoBitrateBeforeCache=");
        sb.append(this.w);
        sb.append(", autoBitrateSet=");
        sb.append(this.z);
        sb.append(", bitrateQuality=");
        sb.append(this.A);
        sb.append(", aK='");
        sb.append(this.B);
        sb.append('\'');
        sb.append(", bitRate=");
        sb.append(this.a);
        sb.append(", exception=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", calcBitRate=");
        sb.append(this.d);
        sb.append(", selectReason=");
        sb.append((Object) this.e);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static C13O1 LIZ(C13NO c13no) {
        C13O1 c13o1;
        if (c13no instanceof C13NP) {
            C13NP c13np = (C13NP) c13no;
            c13o1 = new C13O1();
            c13o1.a = c13np.a;
            c13o1.d = c13np.d;
            c13o1.b = c13np.b;
            c13o1.c = c13np.c;
            c13o1.f = c13np.f;
            C13NO c13no2 = c13np.a;
            if (c13no2 instanceof SimBitRate) {
                SimBitRate simBitRate = (SimBitRate) c13no2;
                if (simBitRate.getPlayAddr() != null) {
                    c13o1.B = simBitRate.getPlayAddr().getaK();
                }
            }
            if (c13no instanceof C13O1) {
                C13O1 c13o12 = (C13O1) c13no;
                c13o1.u = c13o12.u;
                c13o1.v = c13o12.v;
                c13o1.q = c13o12.q;
                c13o1.w = c13o12.w;
                c13o1.x = c13o12.x;
                c13o1.s = c13o12.s;
                c13o1.r = c13o12.r;
                c13o1.f = c13o12.f;
                c13o1.l = c13o12.l;
                c13o1.k = c13o12.k;
                c13o1.f4087m = c13o12.f4087m;
                c13o1.i = c13o12.i;
                c13o1.g = c13o12.g;
                c13o1.j = c13o12.j;
                c13o1.o = c13o12.o;
                c13o1.h = c13o12.h;
                c13o1.y = c13o12.y;
            }
        } else {
            c13o1 = null;
            if (c13no instanceof SimBitRate) {
                C13O1 c13o13 = new C13O1();
                c13o13.a = c13no;
                return c13o13;
            }
        }
        return c13o1;
    }

    public static C13O1 LIZIZ(C13NP c13np, SimAudioBitrate simAudioBitrate) {
        C13O1 c13o1 = new C13O1();
        c13o1.a = c13np.a;
        c13o1.d = c13np.d;
        c13o1.b = c13np.b;
        c13o1.c = c13np.c;
        c13o1.f = c13np.f;
        C13NO c13no = c13np.a;
        if (c13no instanceof SimBitRate) {
            SimBitRate simBitRate = (SimBitRate) c13no;
            if (simBitRate.getPlayAddr() != null) {
                c13o1.B = simBitRate.getPlayAddr().getaK();
            }
        }
        if (simAudioBitrate != null) {
            c13o1.y = simAudioBitrate;
        }
        return c13o1;
    }
}
