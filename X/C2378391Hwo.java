package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Hwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2378391Hwo {
    public final ArrayList<Integer> A;
    public ArrayList<String> A0;
    public int A1;
    public final ArrayList<Integer> B;
    public ArrayList<String> B0;
    public boolean B1;
    public final ArrayList<Float> C;
    public ArrayList<String> C0;
    public ArrayList C1;
    public int D;
    public ArrayList<String> D0;
    public C470230IPi D1;
    public int E;
    public boolean E0;
    public String E1;
    public int F;
    public int F0;
    public String F1;
    public double G;
    public String G0;
    public C440260H8b G1;
    public Map H;
    public int H0;
    public int H1;
    public long I;
    public double I0;
    public int I1;

    /* renamed from: J, reason: collision with root package name */
    public long f5006J;
    public double J0;
    public boolean J1;
    public long K;
    public double K0;
    public int K1;
    public long L;
    public double L0;
    public int L1;
    public long LIZ = -2147483648L;
    public long LIZIZ = -2147483648L;
    public long LIZJ = -2147483648L;
    public long LIZLLL = -2147483648L;
    public long LJ = -2147483648L;
    public long LJFF = -2147483648L;
    public long LJI = -2147483648L;
    public long LJII = -2147483648L;
    public long LJIIIIZZ = -2147483648L;
    public long LJIIIZ = -2147483648L;
    public long LJIIJ = -2147483648L;
    public long LJIIJJI = -2147483648L;
    public long LJIIL = -2147483648L;
    public long LJIILIIL = -2147483648L;
    public long LJIILJJIL = -2147483648L;
    public long LJIILL = -2147483648L;
    public long LJIILLIIL = -2147483648L;
    public long LJIIZILJ = -2147483648L;
    public long LJIJ = -2147483648L;
    public long LJIJI = -2147483648L;
    public long LJIJJ = -2147483648L;
    public long LJIJJLI = -2147483648L;
    public long LJIL = -2147483648L;
    public long LJJ = -2147483648L;
    public long LJJI = -2147483648L;
    public long LJJIFFI = -2147483648L;
    public long LJJII = -2147483648L;
    public long LJJIII = -2147483648L;
    public long LJJIIJ = -2147483648L;
    public long LJJIIJZLJL = -2147483648L;
    public long LJJIIZ = -2147483648L;
    public long LJJIIZI = -2147483648L;
    public final long LJJIJ = -2147483648L;
    public int LJJIJIIJI = Integer.MIN_VALUE;
    public int LJJIJIIJIL = Integer.MIN_VALUE;
    public ArrayList LJJIJIL = new ArrayList();
    public long LJJIJL = -2147483648L;
    public long LJJIJLIJ = -2147483648L;
    public long LJJIL = -2147483648L;
    public int LJJIZ = Integer.MIN_VALUE;
    public int LJJJ = Integer.MIN_VALUE;
    public final int LJJJI = Integer.MIN_VALUE;
    public String LJJJIL = "";
    public String LJJJJ = "";
    public int LJJJJI = Integer.MIN_VALUE;
    public int LJJJJIZL = Integer.MIN_VALUE;
    public int LJJJJJ = Integer.MIN_VALUE;
    public int LJJJJJL = Integer.MIN_VALUE;
    public int LJJJJL = Integer.MIN_VALUE;
    public int LJJJJLI = Integer.MIN_VALUE;
    public String LJJJJLL = "";
    public String LJJJJZ = "";
    public String LJJJJZI = "";
    public String LJJJLIIL = "";
    public String LJJJLL = "";
    public String LJJJLZIJ = "";
    public String LJJJZ = "";
    public String LJJL = "";
    public int LJJLI = Integer.MIN_VALUE;
    public final int LJJLIIIIJ = Integer.MIN_VALUE;
    public int LJJLIIIJ = Integer.MIN_VALUE;
    public String LJJLIIIJILLIZJL = "";
    public int LJJLIIIJJI = Integer.MIN_VALUE;
    public Map LJJLIIIJJIZ = null;
    public long LJJLIIIJL = -2147483648L;
    public long LJJLIIIJLJLI = -2147483648L;
    public long LJJLIIIJLLLLLLLZ = -2147483648L;
    public long LJJLIIJ = -2147483648L;
    public long LJJLIL = -2147483648L;
    public long LJJLJ = -2147483648L;
    public long LJJLJLI = -2147483648L;
    public long LJJLL = -2147483648L;
    public long LJJZ = -2147483648L;
    public long LJJZZI = -2147483648L;
    public long LJJZZIII = -2147483648L;
    public long LJL = -2147483648L;
    public long LJLI = -2147483648L;
    public long LJLIIIL = -2147483648L;
    public float LJLIIL;
    public float LJLIL;
    public long LJLILLLLZI;
    public int LJLJI;
    public long LJLJJI;
    public long LJLJJL;
    public long LJLJJLL;
    public long LJLJL;
    public long LJLJLJ;
    public String LJLJLLL;
    public String LJLL;
    public int LJLLI;
    public int LJLLILLLL;
    public int LJLLJ;
    public String LJLLL;
    public String LJLLLL;
    public int LJLLLLLL;
    public int LJLZ;
    public String LJZ;
    public Map LJZI;
    public int LJZL;
    public int LL;
    public int LLD;
    public int LLF;
    public int LLFF;
    public int LLFFF;
    public int LLFII;
    public int LLFZ;
    public long LLI;
    public long LLIFFJFJJ;
    public int LLII;
    public int LLIIII;
    public int LLIIIILZ;
    public int LLIIIJ;
    public String LLIIIL;
    public String LLIIIZ;
    public String LLIIJI;
    public int LLIIJLIL;
    public int LLIIL;
    public int LLIILII;
    public int LLIILZL;
    public int LLIIZ;
    public int LLIL;
    public int LLILII;
    public int LLILIL;
    public String LLILL;
    public String LLILLIZIL;
    public int LLILLJJLI;
    public int LLILLL;
    public int LLILZ;
    public int LLILZIL;
    public String LLILZLL;
    public int LLIZ;
    public String LLIZLLLIL;
    public int LLJ;
    public int LLJI;
    public String LLJIJIL;
    public String LLJILJIL;
    public String LLJILJILJ;
    public int LLJILLL;
    public int LLJJ;
    public int LLJJI;
    public int LLJJIII;
    public long LLJJIJI;
    public long LLJJIJIIJIL;
    public long LLJJIJIL;
    public Map LLJJJ;
    public Map LLJJJIL;
    public int LLJJJJ;
    public int LLJJJJJIL;
    public int LLJJJJLIIL;
    public int LLJJL;
    public long LLJJLIIIJLLLLLLLZ;
    public long LLJL;
    public long LLJLIL;
    public long LLJLILLLLZIIL;
    public long LLJLL;
    public long LLJLLIL;
    public int LLJLLL;
    public long LLJZ;
    public String LLJZIJLIL;
    public int LLL;
    public int LLLF;
    public int LLLFF;
    public int LLLFFI;
    public long LLLFZ;
    public long LLLI;
    public int LLLII;
    public int LLLIIII;
    public int LLLIIIIL;
    public int LLLIIIL;
    public long LLLIIL;
    public long LLLIILIL;
    public long LLLIL;
    public int LLLILZ;
    public int LLLILZJ;
    public int LLLILZLLLI;
    public int LLLIZZ;
    public final double LLLJ;
    public final double LLLJIL;
    public int LLLJL;
    public int LLLL;
    public int LLLLII;
    public String LLLLIIIILLL;
    public int LLLLIIL;
    public int LLLLIILL;
    public long LLLLIILLL;
    public long LLLLIL;
    public long LLLLILI;
    public long LLLLJ;
    public int LLLLJI;
    public long LLLLL;
    public long LLLLLIL;
    public long LLLLLILLIL;
    public long LLLLLJIL;
    public long LLLLLJLJLL;
    public long LLLLLL;
    public long LLLLLLIL;
    public long LLLLLLJ;
    public int LLLLLLL;
    public int LLLLLLLLL;
    public int LLLLLLLLLL;
    public int LLLLLLLZIL;
    public int LLLLLLZ;
    public int LLLLLLZZ;
    public int LLLLLZ;
    public int LLLLLZIL;
    public int LLLLLZL;
    public int LLLLZ;
    public int LLLLZI;
    public int LLLLZIL;
    public int LLLLZLL;
    public final int LLLLZLLIL;
    public int LLLLZLLLI;
    public int LLLZ;
    public int LLLZI;
    public int LLLZIIL;
    public float LLLZIL;
    public int LLLZL;
    public float LLLZLL;
    public long LLLZLZ;
    public int LLLZZ;
    public boolean LLLZZIL;
    public boolean LLZ;
    public int LLZIL;
    public int LLZILL;
    public int LLZL;
    public int LLZLI;
    public int LLZLL;
    public String LLZLLIL;
    public String LLZLLLL;
    public String LLZZ;
    public String LLZZJLIL;
    public String LLZZLLIL;
    public String LLZZZIL;
    public String LLZZZZ;
    public final Map M;
    public int M0;
    public int M1;
    public final Map N;
    public int N0;
    public int N1;

    /* renamed from: O, reason: collision with root package name */
    public Map f5007O;
    public float O0;
    public int O1;
    public ArrayList<String> P;
    public int P0;
    public int P1;
    public ArrayList<String> Q;
    public int Q0;
    public String Q1;
    public ArrayList<String> R;
    public long R0;
    public int R1;
    public ArrayList<String> S;
    public long S0;
    public int S1;
    public ArrayList<String> T;
    public int T0;
    public float T1;
    public ArrayList<String> U;
    public int U0;
    public float U1;
    public ArrayList<String> V;
    public int V0;
    public boolean V1;
    public ArrayList<String> W;
    public ArrayList<String> W0;
    public Map<String, Object> W1;

    /* renamed from: X, reason: collision with root package name */
    public ArrayList<String> f5008X;
    public float X0;
    public int X1;

    /* renamed from: Y, reason: collision with root package name */
    public ArrayList<String> f5009Y;
    public int Y0;
    public ArrayList<String> Z;
    public long Z0;
    public String a;
    public ArrayList<String> a0;
    public float a1;
    public int b;
    public ArrayList<String> b0;
    public float b1;
    public int c;
    public ArrayList<Integer> c0;
    public int c1;
    public long d;
    public ArrayList<Integer> d0;
    public int d1;
    public long e;
    public ArrayList<String> e0;
    public int e1;
    public float f;
    public ArrayList f0;
    public float f1;
    public String g;
    public int g0;
    public float g1;
    public String h;
    public long h0;
    public int h1;
    public int i;
    public long i0;
    public int i1;
    public int j;
    public long j0;
    public int j1;
    public int k;
    public long k0;
    public String k1;
    public int l;
    public int l0;
    public int l1;

    /* renamed from: m, reason: collision with root package name */
    public int f5010m;
    public int m0;
    public int m1;
    public int n;
    public int n0;
    public ArrayList<String> n1;
    public int o;
    public int o0;
    public int o1;
    public boolean p;
    public int p0;
    public String p1;
    public long q;
    public float q0;
    public Float q1;
    public long r;
    public float r0;
    public ArrayList<String> r1;
    public final Map<String, Long> s;
    public float s0;
    public String s1;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<Map<String, Object>> f5011t;
    public float t0;
    public Float t1;
    public final Map<String, Long> u;
    public float u0;
    public String u1;
    public final LinkedHashMap<String, String> v;
    public float v0;
    public Map<String, Object> v1;
    public final LinkedHashMap<String, String> w;
    public int w0;
    public int w1;
    public final ArrayList<Float> x;
    public int x0;
    public String x1;
    public final LinkedHashMap<String, String> y;
    public int y0;
    public int y1;
    public final LinkedHashMap<String, Integer> z;
    public int z0;
    public int z1;

    /* JADX WARN: Removed duplicated region for block: B:164:0x1231  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LJFF(X.C2378241HwZ r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 4731
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2378391Hwo.LJFF(X.1HwZ):org.json.JSONObject");
    }

    public C2378391Hwo() {
        Float fValueOf = Float.valueOf(Float.MIN_VALUE);
        this.LJLIIL = Float.MIN_VALUE;
        this.LJLIL = Float.MIN_VALUE;
        this.LJLILLLLZI = -2147483648L;
        this.LJLJI = Integer.MIN_VALUE;
        this.LJLJJI = -2147483648L;
        this.LJLJJL = -2147483648L;
        this.LJLJJLL = -2147483648L;
        this.LJLJL = -2147483648L;
        this.LJLJLJ = -2147483648L;
        this.LJLJLLL = "";
        this.LJLL = "";
        this.LJLLI = Integer.MIN_VALUE;
        this.LJLLILLLL = Integer.MIN_VALUE;
        this.LJLLJ = Integer.MIN_VALUE;
        this.LJLLL = "";
        this.LJLLLL = "";
        this.LJLLLLLL = Integer.MIN_VALUE;
        this.LJLZ = Integer.MIN_VALUE;
        this.LJZ = "";
        this.LJZI = null;
        this.LJZL = Integer.MIN_VALUE;
        this.LL = Integer.MIN_VALUE;
        this.LLD = Integer.MIN_VALUE;
        this.LLF = Integer.MIN_VALUE;
        this.LLFF = Integer.MIN_VALUE;
        this.LLFFF = Integer.MIN_VALUE;
        this.LLFII = Integer.MIN_VALUE;
        this.LLFZ = Integer.MIN_VALUE;
        this.LLI = -2147483648L;
        this.LLIFFJFJJ = -2147483648L;
        this.LLII = Integer.MIN_VALUE;
        this.LLIIII = Integer.MIN_VALUE;
        this.LLIIIILZ = Integer.MIN_VALUE;
        this.LLIIIJ = Integer.MIN_VALUE;
        this.LLIIIL = "";
        this.LLIIIZ = "";
        this.LLIIJI = "";
        this.LLIIJLIL = Integer.MIN_VALUE;
        this.LLIIL = Integer.MIN_VALUE;
        this.LLIILII = Integer.MIN_VALUE;
        this.LLIILZL = Integer.MIN_VALUE;
        this.LLIIZ = Integer.MIN_VALUE;
        this.LLIL = Integer.MIN_VALUE;
        this.LLILII = Integer.MIN_VALUE;
        this.LLILIL = Integer.MIN_VALUE;
        this.LLILLJJLI = Integer.MIN_VALUE;
        this.LLILLL = Integer.MIN_VALUE;
        this.LLILZ = Integer.MIN_VALUE;
        this.LLILZIL = Integer.MIN_VALUE;
        this.LLIZ = Integer.MIN_VALUE;
        this.LLIZLLLIL = "";
        this.LLJ = Integer.MIN_VALUE;
        this.LLJI = Integer.MIN_VALUE;
        this.LLJIJIL = "";
        this.LLJILJIL = "";
        this.LLJILJILJ = "";
        this.LLJILLL = Integer.MIN_VALUE;
        this.LLJJ = Integer.MIN_VALUE;
        this.LLJJI = Integer.MIN_VALUE;
        this.LLJJIII = Integer.MIN_VALUE;
        this.LLJJIJI = -2147483648L;
        this.LLJJIJIIJIL = -2147483648L;
        this.LLJJIJIL = -2147483648L;
        this.LLJJJJ = -1002;
        this.LLJJJJJIL = Integer.MIN_VALUE;
        this.LLJJJJLIIL = Integer.MIN_VALUE;
        this.LLJJL = Integer.MIN_VALUE;
        this.LLJJLIIIJLLLLLLLZ = -2147483648L;
        this.LLJL = -2147483648L;
        this.LLJLIL = -2147483648L;
        this.LLJLILLLLZIIL = -2147483648L;
        this.LLJLL = -2147483648L;
        this.LLJLLIL = -2147483648L;
        this.LLJLLL = Integer.MIN_VALUE;
        this.LLJZ = -2147483648L;
        this.LLJZIJLIL = null;
        this.LLL = Integer.MIN_VALUE;
        this.LLLF = Integer.MIN_VALUE;
        this.LLLFF = Integer.MIN_VALUE;
        this.LLLFFI = Integer.MIN_VALUE;
        this.LLLFZ = -2147483648L;
        this.LLLI = -2147483648L;
        this.LLLII = Integer.MIN_VALUE;
        this.LLLIIII = Integer.MIN_VALUE;
        this.LLLIIIIL = Integer.MIN_VALUE;
        this.LLLIIIL = Integer.MIN_VALUE;
        this.LLLIIL = -2147483648L;
        this.LLLIILIL = -2147483648L;
        this.LLLIL = -2147483648L;
        this.LLLILZ = Integer.MIN_VALUE;
        this.LLLILZJ = 0;
        this.LLLILZLLLI = 0;
        this.LLLIZZ = 0;
        this.LLLJ = 1.401298464324817E-45d;
        this.LLLJIL = 1.401298464324817E-45d;
        this.LLLJL = Integer.MIN_VALUE;
        this.LLLL = Integer.MIN_VALUE;
        this.LLLLII = Integer.MIN_VALUE;
        this.LLLLIIIILLL = "";
        this.LLLLIIL = Integer.MIN_VALUE;
        this.LLLLIILL = Integer.MIN_VALUE;
        this.LLLLIILLL = -2147483648L;
        this.LLLLIL = -2147483648L;
        this.LLLLILI = -2147483648L;
        this.LLLLJ = -2147483648L;
        this.LLLLJI = Integer.MIN_VALUE;
        this.LLLLL = -2147483648L;
        this.LLLLLIL = -2147483648L;
        this.LLLLLILLIL = -2147483648L;
        this.LLLLLJIL = -2147483648L;
        this.LLLLLJLJLL = -2147483648L;
        this.LLLLLL = -2147483648L;
        this.LLLLLLIL = -2147483648L;
        this.LLLLLLJ = -2147483648L;
        this.LLLLLLL = Integer.MIN_VALUE;
        this.LLLLLLLLL = Integer.MIN_VALUE;
        this.LLLLLLLLLL = Integer.MIN_VALUE;
        this.LLLLLLLZIL = Integer.MIN_VALUE;
        this.LLLLLLZ = Integer.MIN_VALUE;
        this.LLLLLLZZ = Integer.MIN_VALUE;
        this.LLLLLZ = Integer.MIN_VALUE;
        this.LLLLLZIL = Integer.MIN_VALUE;
        this.LLLLLZL = Integer.MIN_VALUE;
        this.LLLLZ = Integer.MIN_VALUE;
        this.LLLLZI = Integer.MIN_VALUE;
        this.LLLLZIL = Integer.MIN_VALUE;
        this.LLLLZLL = Integer.MIN_VALUE;
        this.LLLLZLLIL = Integer.MIN_VALUE;
        this.LLLLZLLLI = Integer.MIN_VALUE;
        this.LLLZ = Integer.MIN_VALUE;
        this.LLLZI = Integer.MIN_VALUE;
        this.LLLZIIL = Integer.MIN_VALUE;
        this.LLLZIL = Float.MIN_VALUE;
        this.LLLZL = Integer.MIN_VALUE;
        this.LLLZLL = Float.MIN_VALUE;
        this.LLLZLZ = -2147483648L;
        this.LLLZZ = Integer.MIN_VALUE;
        this.LLLZZIL = false;
        this.LLZ = false;
        this.LLZIL = Integer.MIN_VALUE;
        this.LLZILL = Integer.MIN_VALUE;
        this.LLZL = Integer.MIN_VALUE;
        this.LLZLI = Integer.MIN_VALUE;
        this.LLZLL = Integer.MIN_VALUE;
        this.LLZLLIL = "";
        this.LLZLLLL = "";
        this.LLZZ = "";
        this.LLZZJLIL = "";
        this.LLZZLLIL = "";
        this.LLZZZIL = "";
        this.LLZZZZ = "";
        this.a = "";
        this.b = Integer.MIN_VALUE;
        this.c = Integer.MIN_VALUE;
        this.d = -2147483648L;
        this.e = -2147483648L;
        this.f = Float.MIN_VALUE;
        this.g = "";
        this.h = "";
        this.i = Integer.MIN_VALUE;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.f5010m = 0;
        this.n = 0;
        this.o = 0;
        this.p = false;
        this.q = 0L;
        this.r = 0L;
        this.s = new HashMap();
        this.f5011t = new ArrayList<>();
        this.u = new ConcurrentHashMap();
        this.D = Integer.MIN_VALUE;
        this.E = 0;
        this.F = Integer.MIN_VALUE;
        this.G = 1.401298464324817E-45d;
        this.H = null;
        this.I = -2147483648L;
        this.f5006J = -2147483648L;
        this.K = -2147483648L;
        this.L = -2147483648L;
        this.M = null;
        this.N = null;
        this.f5007O = null;
        this.P = null;
        this.Q = null;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = null;
        this.W = null;
        this.f5008X = null;
        this.f5009Y = null;
        this.Z = null;
        this.a0 = null;
        this.b0 = null;
        this.c0 = null;
        this.d0 = null;
        this.e0 = null;
        this.f0 = null;
        this.g0 = Integer.MIN_VALUE;
        this.h0 = -2147483648L;
        this.i0 = -2147483648L;
        this.j0 = -2147483648L;
        this.k0 = -2147483648L;
        this.l0 = Integer.MIN_VALUE;
        this.m0 = Integer.MIN_VALUE;
        this.n0 = Integer.MIN_VALUE;
        this.o0 = Integer.MIN_VALUE;
        this.p0 = Integer.MIN_VALUE;
        this.q0 = Float.MIN_VALUE;
        this.r0 = Float.MIN_VALUE;
        this.s0 = Float.MIN_VALUE;
        this.t0 = Float.MIN_VALUE;
        this.u0 = Float.MIN_VALUE;
        this.v0 = Float.MIN_VALUE;
        this.w0 = Integer.MIN_VALUE;
        this.x0 = Integer.MIN_VALUE;
        this.y0 = Integer.MIN_VALUE;
        this.z0 = Integer.MIN_VALUE;
        this.A0 = null;
        this.B0 = null;
        this.C0 = null;
        this.D0 = null;
        this.E0 = false;
        this.F0 = Integer.MIN_VALUE;
        this.H0 = Integer.MIN_VALUE;
        this.I0 = 1.401298464324817E-45d;
        this.J0 = 1.401298464324817E-45d;
        this.K0 = 1.401298464324817E-45d;
        this.L0 = 1.401298464324817E-45d;
        this.M0 = Integer.MIN_VALUE;
        this.N0 = Integer.MIN_VALUE;
        this.O0 = Float.MIN_VALUE;
        this.P0 = Integer.MIN_VALUE;
        this.Q0 = Integer.MIN_VALUE;
        this.R0 = -2147483648L;
        this.S0 = -2147483648L;
        this.T0 = Integer.MIN_VALUE;
        this.U0 = Integer.MIN_VALUE;
        this.V0 = Integer.MIN_VALUE;
        this.W0 = null;
        this.X0 = Float.MIN_VALUE;
        this.Y0 = Integer.MIN_VALUE;
        this.Z0 = -2147483648L;
        this.a1 = Float.MIN_VALUE;
        this.b1 = Float.MIN_VALUE;
        this.c1 = Integer.MIN_VALUE;
        this.d1 = Integer.MIN_VALUE;
        this.e1 = Integer.MIN_VALUE;
        this.f1 = Float.MIN_VALUE;
        this.g1 = Float.MIN_VALUE;
        this.h1 = Integer.MIN_VALUE;
        this.i1 = Integer.MIN_VALUE;
        this.j1 = Integer.MIN_VALUE;
        this.k1 = null;
        this.l1 = Integer.MIN_VALUE;
        this.m1 = Integer.MIN_VALUE;
        this.n1 = null;
        this.o1 = Integer.MIN_VALUE;
        this.p1 = "";
        this.q1 = fValueOf;
        this.r1 = null;
        this.s1 = "";
        this.t1 = fValueOf;
        this.u1 = "";
        this.v1 = new HashMap();
        this.w1 = Integer.MIN_VALUE;
        this.x1 = "";
        this.y1 = -1;
        this.z1 = -1;
        this.A1 = -1;
        this.B1 = false;
        this.E1 = null;
        this.F1 = null;
        this.H1 = Integer.MIN_VALUE;
        this.I1 = Integer.MIN_VALUE;
        this.J1 = false;
        this.K1 = Integer.MIN_VALUE;
        this.L1 = Integer.MIN_VALUE;
        this.M1 = Integer.MIN_VALUE;
        this.N1 = Integer.MIN_VALUE;
        this.O1 = Integer.MIN_VALUE;
        this.P1 = Integer.MIN_VALUE;
        this.Q1 = null;
        this.R1 = 0;
        this.S1 = Integer.MIN_VALUE;
        this.T1 = Float.MIN_VALUE;
        this.U1 = Float.MIN_VALUE;
        this.V1 = false;
        this.W1 = null;
        this.X1 = Integer.MIN_VALUE;
        this.z = new LinkedHashMap<>();
        this.y = new LinkedHashMap<>();
        this.A = new ArrayList<>();
        this.B = new ArrayList<>();
        this.x = new ArrayList<>();
        this.v = new LinkedHashMap<>();
        this.w = new LinkedHashMap<>();
        this.H = new HashMap();
        this.M = new HashMap();
        this.C = new ArrayList<>();
        this.N = new ConcurrentHashMap();
        this.f5007O = new HashMap();
        this.LLLZZ = 0;
        this.Q0 = 0;
        this.K1 = 0;
    }

    public static String LIZ(Map map) {
        if (map != null) {
            try {
                if (!map.isEmpty()) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.log.vid115", "ser12matstr", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.e("VideoEventOnePlay", e.toString() + ", :" + map);
                    return null;
                }
                return null;
            }
        }
        return null;
    }

    public static String LIZIZ(ArrayList arrayList) {
        int i;
        JSONArray jSONArray = new JSONArray();
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C0IPL c0ipl = (C0IPL) it.next();
                HashMap map = new HashMap();
                C0IQL.LJIIJJI("sourceId", c0ipl.LIZ, map);
                C0IQL.LJIIJJI("hash", c0ipl.LIZIZ, map);
                C0IQL.LJIIJJI("tag", c0ipl.LIZJ, map);
                C0IQL.LJIIJJI("subTag", c0ipl.LIZLLL, map);
                C0IQL.LJIIJJI("enterFrom", c0ipl.LJ, map);
                C0IQL.LJFF(c0ipl.LJIIIIZZ, "engineState", map);
                C0IQL.LJFF(c0ipl.LJFF, "playbackState", map);
                if (c0ipl.LJIIL) {
                    i = 1;
                } else {
                    i = 0;
                }
                C0IQL.LJFF(i, "isLive", map);
                C0IQL.LJII(c0ipl.LJIILIIL, "timeSinceLastActionS", map);
                jSONArray.put(new JSONObject(map));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.log.vid115", "convertAliveEngineInfoToJsonString", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.e("VideoEventOnePlay", e.getMessage());
        }
        return jSONArray.toString();
    }

    public final Map<String, Object> LIZJ(C2378241HwZ c2378241HwZ) {
        HashMap map = new HashMap();
        C0IQL.LJFF(1, "encrypt_version", map);
        if (c2378241HwZ != null) {
            C0IQL.LJII(C0IQL.LIZ(c2378241HwZ.LJJLIIIJILLIZJL.LJII), "reply_size", map);
            C0IQL.LJII(C0IQL.LIZ(c2378241HwZ.LJJIIZI), "vs", map);
            C0IQL.LJII(C0IQL.LIZ(c2378241HwZ.LJJLIIIJILLIZJL.LJIILIIL), "mdl_speed", map);
            C0IQL.LJIIJJI("codec", C0IQL.LIZIZ(c2378241HwZ.LJJIJ), map);
        }
        C0IQL.LJII(C0IQL.LIZ(this.LJJIJL), "vps", map);
        C0IQL.LJII(C0IQL.LIZ(this.LJJIJLIJ), "vds", map);
        C0IQL.LJII(C0IQL.LIZ(this.LJJIL), "accumulate_vds", map);
        C0IQL.LJII(C0IQL.LIZ(this.LLD), "watch_dur", map);
        C0IQL.LJII(C0IQL.LIZ(this.LLLIIL), "vpls", map);
        C0IQL.LJII(C0IQL.LIZ(this.LJJIJIIJI), "bc", map);
        C0IQL.LJII(C0IQL.LIZ(this.LJJIIJ), "vt", map);
        C0IQL.LJII(C0IQL.LIZ(this.LJJJ), "height", map);
        C0IQL.LJII(C0IQL.LIZ(this.LJJIZ), "width", map);
        C0IQL.LJII(C0IQL.LIZ(this.R0), "mask_download_size", map);
        C0IQL.LJII(C0IQL.LIZ(this.S0), "subtitle_download_size", map);
        float f = this.f;
        if (f != Float.MIN_VALUE && f != Float.NaN) {
            f = -f;
        }
        if (f != Float.MIN_VALUE && f != Float.NaN) {
            map.put("st_net_speed", Float.valueOf(f));
        }
        C0IQL.LJIIJJI("initial_resolution", C0IQL.LIZIZ(this.LJJJZ), map);
        return map;
    }

    public final void LIZLLL(C2378241HwZ c2378241HwZ) {
        if (c2378241HwZ.LJJII.equals("vid") && this.LJJI <= 0) {
            this.LLJJJJ = -1002;
        }
        if (this.LLJJIJIIJIL <= 0 && this.LJJLIL <= 0 && !c2378241HwZ.LJJII.equals("local_url")) {
            this.LLJJJJ = -1004;
            return;
        }
        if (this.LJJIFFI <= 0) {
            this.LLJJJJ = -1003;
            return;
        }
        if (this.LJFF <= 0) {
            this.LLJJJJ = -1006;
            return;
        }
        if (this.LJIIIIZZ <= 0) {
            this.LLJJJJ = -1007;
            return;
        }
        if (this.LJJLIIIJLJLI <= 0) {
            this.LLJJJJ = -1008;
            return;
        }
        if (this.LJJLIIJ <= 0) {
            this.LLJJJJ = -1009;
            return;
        }
        if (this.LJI <= 0) {
            this.LLJJJJ = -1010;
            return;
        }
        if (this.LJII <= 0) {
            this.LLJJJJ = -1011;
            return;
        }
        if (this.LJIIIZ <= 0) {
            this.LLJJJJ = -1012;
            return;
        }
        int i = this.LLLZZ;
        if (i == 0 && this.LJIILLIIL <= 0) {
            this.LLJJJJ = -1014;
            return;
        }
        if (this.LJIILL <= 0) {
            this.LLJJJJ = -1015;
            return;
        }
        if (this.LJIIJ <= 0) {
            this.LLJJJJ = -1013;
            return;
        }
        if (i == 0 && this.LJLJJL <= 0) {
            if (this.LJLJLJ <= 0) {
                this.LLJJJJ = -1025;
                return;
            } else {
                this.LLJJJJ = -1016;
                return;
            }
        }
        if (this.LJLJL <= 0) {
            this.LLJJJJ = -1017;
            return;
        }
        if (i == 0 && this.LJJLL <= 0) {
            this.LLJJJJ = -1018;
            return;
        }
        if (this.LJJZ <= 0) {
            this.LLJJJJ = -1019;
            return;
        }
        if (i == 0 && this.LJJZZI <= 0) {
            this.LLJJJJ = -1020;
            return;
        }
        if (this.LJJZZIII <= 0) {
            this.LLJJJJ = -1021;
            return;
        }
        if (i == 0 && this.LJIIJJI <= 0) {
            this.LLJJJJ = -1022;
        } else if (this.LJIIL <= 0) {
            this.LLJJJJ = -1023;
        } else {
            this.LLJJJJ = -1024;
        }
    }

    public static String LJ(long j, long j2, String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            String[] strArrSplit = str.split(";|=");
            if (strArrSplit != null && strArrSplit.length != 0) {
                for (int i = 0; i < strArrSplit.length - 1; i += 2) {
                    try {
                        map.put(strArrSplit[i], Integer.valueOf(Integer.parseInt(strArrSplit[i + 1])));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.tt.log.vid115", "papregea", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                if (map.isEmpty()) {
                    return null;
                }
                if (j > 0) {
                    C0IQL.LJII(j, "vgt0", map);
                }
                if (j2 > 0) {
                    C0IQL.LJII(j2, "agt0", map);
                }
                return LIZ(map);
            }
        }
        return null;
    }
}
