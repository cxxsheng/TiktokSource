package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307621FEf {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public C19911112oc LJIIIIZZ;
    public C20305914Qs LJIIIZ;
    public C2307651FEi LJIIJ;
    public C11HD LJIIJJI;
    public List<String> LJIIL;

    public final C2307681FEl LIZ() {
        String str;
        String str2 = this.LIZ;
        String str3 = this.LIZIZ;
        String str4 = this.LIZJ;
        String str5 = this.LIZLLL;
        String str6 = this.LJ;
        String str7 = this.LJFF;
        String str8 = this.LJI;
        C19911112oc c19911112oc = this.LJIIIIZZ;
        C20305914Qs c20305914Qs = this.LJIIIZ;
        C2307651FEi c2307651FEiLIZLLL = this.LJIIJ;
        if (c2307651FEiLIZLLL == null) {
            C1BXN c1bxn = C1BXN.LIZIZ;
            if (str2 == null) {
                str = "";
            } else {
                str = str2;
            }
            c2307651FEiLIZLLL = c1bxn.LIZLLL(str);
        }
        return new C2307681FEl(str2, str3, str4, str5, str6, str7, str8, c19911112oc, c20305914Qs, c2307651FEiLIZLLL, this.LJIIJJI, this.LJII, this.LJIIL);
    }

    public C2307621FEf(String tabId, String componentId, String str, String str2, String str3, String str4, String str5, int i) {
        String str6;
        if ((i & 2) != 0) {
            str6 = tabId;
        } else {
            str6 = null;
        }
        componentId = (i & 4) != 0 ? "" : componentId;
        str3 = (i & 32) != 0 ? null : str3;
        str4 = (i & 64) != 0 ? null : str4;
        str5 = (i & 128) != 0 ? "new" : str5;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.LIZ = tabId;
        this.LIZIZ = str6;
        this.LIZJ = componentId;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
    }
}
