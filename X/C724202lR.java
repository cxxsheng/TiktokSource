package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.02lR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C724202lR {
    public final C724102lQ<String, List<String>> LIZ;
    public final String LIZIZ;

    public C724202lR(String str) {
        this.LIZIZ = str;
        C724102lQ<String, List<String>> c724102lQ = new C724102lQ<>();
        this.LIZ = c724102lQ;
        c724102lQ.LIZ = new InterfaceC724602lV<String, List<? extends String>>() { // from class: X.02lO
            @Override // X.InterfaceC724602lV
            public final void LIZ(String str2, List<? extends String> list) {
                InterfaceC724002lP interfaceC724002lPLIZ;
                String str3 = str2;
                InterfaceC719002kb interfaceC719002kb = C721202kx.LJIIJ;
                if (interfaceC719002kb != null && (interfaceC724002lPLIZ = interfaceC719002kb.LIZ(this.LIZ.LIZIZ)) != null) {
                    interfaceC724002lPLIZ.remove(str3);
                }
                InterfaceC719002kb interfaceC719002kb2 = C721202kx.LJIIJ;
                if (interfaceC719002kb2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LIZ.LIZIZ);
                    sb.append("_data");
                    InterfaceC724002lP interfaceC724002lPLIZ2 = interfaceC719002kb2.LIZ(StringBuilderCache.release(sb));
                    if (interfaceC724002lPLIZ2 != null) {
                        interfaceC724002lPLIZ2.remove(str3);
                    }
                }
            }
        };
    }
}
