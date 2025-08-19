package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.StyleTemplate;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21505918zG {
    public Context LIZ;
    public AdData LIZIZ;
    public String LIZJ;
    public StyleTemplate LIZLLL;
    public String LJ;
    public Map<String, ? extends ViewGroup> LJFF;
    public InterfaceC21508618zh LJI;
    public C21510218zx LJII;
    public Map<String, Object> LJIIIIZZ;
    public C1565490qjQ LJIIIZ;
    public C190L LJIIJ;
    public Map<String, Map<String, Object>> LJIIJJI;
    public final boolean LJIIL;
    public Map<String, ? extends InterfaceC21504618z3> LJIILIIL;
    public final boolean LJIILJJIL;
    public final C21503318yq LJIILL;
    public final InterfaceC21506018zH LJIILLIIL;
    public final Map<String, List<String>> LJIIZILJ;
    public final boolean LJIJ;

    public C21505918zG(Context context, AdData adData, String str, StyleTemplate styleTemplate, String str2, Map map, InterfaceC21508618zh interfaceC21508618zh, C21510218zx c21510218zx, Map map2, C1565490qjQ c1565490qjQ, C190L c190l, Map map3, Map map4, InterfaceC21506018zH interfaceC21506018zH, Map map5, boolean z, int i) {
        boolean z2;
        C21503318yq mannorAdShowEventConfig;
        C1565490qjQ c1565490qjQ2 = c1565490qjQ;
        Map map6 = map2;
        C21510218zx c21510218zx2 = c21510218zx;
        boolean z3 = z;
        InterfaceC21506018zH interfaceC21506018zH2 = interfaceC21506018zH;
        Map map7 = map4;
        Map map8 = map3;
        C190L c190l2 = c190l;
        InterfaceC21508618zh interfaceC21508618zh2 = (i & 64) != 0 ? null : interfaceC21508618zh;
        c21510218zx2 = (i & 128) != 0 ? null : c21510218zx2;
        map6 = (i & 256) != 0 ? null : map6;
        c1565490qjQ2 = (i & 512) != 0 ? null : c1565490qjQ2;
        c190l2 = (i & 1024) != 0 ? null : c190l2;
        map8 = (i & 2048) != 0 ? null : map8;
        if ((i & 4096) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        map7 = (i & 16384) != 0 ? null : map7;
        if ((65536 & i) != 0) {
            mannorAdShowEventConfig = C21503318yq.LJI;
        } else {
            mannorAdShowEventConfig = null;
        }
        interfaceC21506018zH2 = (131072 & i) != 0 ? null : interfaceC21506018zH2;
        Map map9 = (524288 & i) == 0 ? map5 : null;
        z3 = (i & 1048576) != 0 ? false : z3;
        Intrinsics.checkNotNullParameter(mannorAdShowEventConfig, "mannorAdShowEventConfig");
        this.LIZ = context;
        this.LIZIZ = adData;
        this.LIZJ = str;
        this.LIZLLL = styleTemplate;
        this.LJ = str2;
        this.LJFF = map;
        this.LJI = interfaceC21508618zh2;
        this.LJII = c21510218zx2;
        this.LJIIIIZZ = map6;
        this.LJIIIZ = c1565490qjQ2;
        this.LJIIJ = c190l2;
        this.LJIIJJI = map8;
        this.LJIIL = z2;
        this.LJIILIIL = map7;
        this.LJIILJJIL = false;
        this.LJIILL = mannorAdShowEventConfig;
        this.LJIILLIIL = interfaceC21506018zH2;
        this.LJIIZILJ = map9;
        this.LJIJ = z3;
    }
}
