package X;

import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.core.event.EventLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.0iNM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244290iNM {
    public static C1244290iNM LJIIJ;
    public static int LJIIJJI;
    public CertContext LIZ;
    public int LIZJ;
    public String LIZLLL;
    public Throwable LJI;
    public Map<String, Object> LJII;
    public C1244290iNM LJIIIIZZ;
    public static final C1244300iNN LJIIL = new C1244300iNN();
    public static final Object LJIIIZ = new Object();
    public String LIZIZ = "unknown";
    public C1244310iNO LJ = new C1244310iNO();
    public EventLevel LJFF = EventLevel.INFO;

    public final void LIZIZ() {
        this.LIZ = null;
        this.LIZIZ = "unknown";
        this.LIZJ = 0;
        this.LIZLLL = null;
        this.LJFF = EventLevel.INFO;
        this.LJI = null;
        this.LJII = null;
        synchronized (LJIIIZ) {
            int i = LJIIJJI;
            if (i < 50) {
                this.LJIIIIZZ = LJIIJ;
                LJIIJ = this;
                LJIIJJI = i + 1;
            }
        }
    }

    public final C1244290iNM LIZ() {
        C1244290iNM c1244290iNM = new C1244290iNM();
        c1244290iNM.LIZ = this.LIZ;
        c1244290iNM.LIZIZ = this.LIZIZ;
        c1244290iNM.LIZJ = this.LIZJ;
        c1244290iNM.LIZLLL = this.LIZLLL;
        C1244310iNO c1244310iNO = this.LJ;
        c1244310iNO.getClass();
        C1244310iNO c1244310iNO2 = new C1244310iNO();
        C1244320iNP c1244320iNP = c1244310iNO2.LIZIZ;
        C1244320iNP c1244320iNP2 = c1244310iNO.LIZIZ;
        c1244320iNP.LIZ = c1244320iNP2.LIZ;
        c1244320iNP.LIZIZ = c1244320iNP2.LIZIZ;
        C1244320iNP c1244320iNP3 = c1244310iNO2.LIZ;
        C1244320iNP c1244320iNP4 = c1244310iNO.LIZ;
        c1244320iNP3.LIZ = c1244320iNP4.LIZ;
        c1244320iNP3.LIZIZ = c1244320iNP4.LIZIZ;
        C1244320iNP c1244320iNP5 = c1244310iNO2.LIZJ;
        C1244320iNP c1244320iNP6 = c1244310iNO.LIZJ;
        c1244320iNP5.LIZ = c1244320iNP6.LIZ;
        c1244320iNP5.LIZIZ = c1244320iNP6.LIZIZ;
        c1244290iNM.LJ = c1244310iNO2;
        c1244290iNM.LJFF = this.LJFF;
        c1244290iNM.LJI = this.LJI;
        c1244290iNM.LJII = this.LJII;
        return c1244290iNM;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event(context=");
        sb.append(this.LIZ);
        sb.append(", eventType='");
        sb.append(this.LIZIZ);
        sb.append("', status=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(", timeAnchor=");
        C1244320iNP c1244320iNP = this.LJ.LIZIZ;
        sb.append((c1244320iNP.LIZIZ - c1244320iNP.LIZ) / 1000000.0f);
        sb.append(", eventLevel=");
        sb.append(this.LJFF);
        sb.append(", stack=");
        sb.append(this.LJI);
        sb.append(", extraMap=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
