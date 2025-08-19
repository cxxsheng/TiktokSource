package X;

import android.view.Choreographer;
import android.view.View;
import com.bytedance.android.shopping.anchorv3.compat.UserInteractFrameLayout;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.dto.meta.PageMeta;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cxw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334970Cxw {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final InterfaceC338530D8u LIZ;
    public final C334990Cxy LIZIZ;
    public final C335000Cxz LIZJ;
    public final C331190Crq LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public int LJII;

    public final void LIZ() {
        if (this.LJI) {
            this.LIZIZ.LJIIJ = Long.valueOf(System.currentTimeMillis());
        }
    }

    public final void LIZIZ() {
        if (this.LJI) {
            this.LIZIZ.LJIIJJI = Long.valueOf(System.currentTimeMillis());
        }
    }

    public final void LJII() {
        if (!this.LJFF) {
            this.LJFF = true;
            Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0Cy1
                @Override // android.view.Choreographer.FrameCallback
                public final void doFrame(long j) {
                    C334970Cxw c334970Cxw = this.a;
                    c334970Cxw.LJFF = false;
                    c334970Cxw.LJ = true;
                    if (c334970Cxw.LJII == 2) {
                        c334970Cxw.LIZIZ.LJFF = Long.valueOf(System.currentTimeMillis());
                    }
                }
            });
        }
    }

    public final void LIZLLL(Long l) {
        long jCurrentTimeMillis;
        if (l != null) {
            jCurrentTimeMillis = l.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        this.LIZIZ.LJ = Long.valueOf(jCurrentTimeMillis);
        this.LIZ.LIZJ(jCurrentTimeMillis, "render_start");
    }

    public final void LJI(View view) {
        UserInteractFrameLayout userInteractFrameLayout;
        if ((view instanceof UserInteractFrameLayout) && (userInteractFrameLayout = (UserInteractFrameLayout) view) != null) {
            userInteractFrameLayout.setAfterDrawListener(new InterfaceC334290Cwq() { // from class: X.0Cy0
                @Override // X.InterfaceC334290Cwq
                public final void LIZ() {
                    C334970Cxw c334970Cxw = this.LIZ;
                    if (c334970Cxw.LJ) {
                        c334970Cxw.LJ = false;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        int i = c334970Cxw.LJII;
                        if (i == 0) {
                            c334970Cxw.LIZIZ.LIZLLL = Long.valueOf(jCurrentTimeMillis);
                            if (c334970Cxw.LIZIZ.LJ != null) {
                                c334970Cxw.LIZLLL(Long.valueOf(jCurrentTimeMillis));
                            }
                            if (c334970Cxw.LIZIZ.LJIILJJIL != null) {
                                C334970Cxw.LJ(c334970Cxw, Long.valueOf(jCurrentTimeMillis), false, 2);
                                return;
                            }
                            return;
                        }
                        C334990Cxy c334990Cxy = c334970Cxw.LIZIZ;
                        if (c334990Cxy.LIZLLL == null) {
                            c334990Cxy.LIZLLL = c334990Cxy.LIZJ;
                        }
                        if (i == 1) {
                            c334990Cxy.LJIILL = Long.valueOf(jCurrentTimeMillis);
                        } else {
                            if (i != 2) {
                                return;
                            }
                            c334990Cxy.LJI = Long.valueOf(jCurrentTimeMillis);
                        }
                    }
                }
            });
        }
    }

    public C334970Cxw(InterfaceC338530D8u mainMonitor) {
        Intrinsics.checkNotNullParameter(mainMonitor, "mainMonitor");
        this.LIZ = mainMonitor;
        C334990Cxy c334990Cxy = new C334990Cxy();
        this.LIZIZ = c334990Cxy;
        C335000Cxz c335000Cxz = new C335000Cxz(0);
        this.LIZJ = c335000Cxz;
        this.LIZLLL = new C331190Crq(c334990Cxy, c335000Cxz);
    }

    public final void LIZJ(PackResponseDTO packDTO) {
        Map<String, String> serverMonitorMeta;
        PageMeta pageMeta;
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        C335000Cxz c335000Cxz = this.LIZJ;
        PackParsedDTO parsedDTO = packDTO.getParsedDTO();
        if (parsedDTO != null && (pageMeta = parsedDTO.getPageMeta()) != null) {
            serverMonitorMeta = pageMeta.getServerMonitorMeta();
        } else {
            serverMonitorMeta = null;
        }
        c335000Cxz.LJIIL = serverMonitorMeta;
        this.LIZJ.LIZIZ = packDTO.isChunk();
        this.LIZIZ.LJIJJLI = Long.valueOf(System.currentTimeMillis());
        this.LIZ.LIZ("request_end");
    }

    public static void LJ(C334970Cxw c334970Cxw, Long l, boolean z, int i) {
        if ((i & 1) != 0) {
            l = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        C334990Cxy c334990Cxy = c334970Cxw.LIZIZ;
        if (l == null) {
            l = Long.valueOf(System.currentTimeMillis());
        }
        c334990Cxy.LJIILJJIL = l;
        if (z) {
            c334970Cxw.LIZJ.LJIIIIZZ = true;
        }
    }

    public final void LJFF(String str, String str2, String str3, boolean z, boolean z2, boolean z3, String str4) {
        String str5;
        C335000Cxz c335000Cxz = this.LIZJ;
        if (z) {
            str5 = "full";
        } else if (z2) {
            str5 = UGCMonitor.TYPE_VIDEO;
        } else if (z3) {
            str5 = "live";
        } else {
            str5 = "other";
        }
        c335000Cxz.LJ = str5;
        c335000Cxz.LIZLLL = str;
        c335000Cxz.LJFF = str3;
        c335000Cxz.LJI = str2;
        c335000Cxz.LJII = str4;
        String strValueOf = String.valueOf(C335040Cy3.LIZ);
        c335000Cxz.getClass();
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c335000Cxz.LIZJ = strValueOf;
    }
}
