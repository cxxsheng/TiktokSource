package X;

import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.HotSpotInfo;

/* renamed from: X.0U4F, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U4F {
    public AVChallenge LIZ;
    public int LIZIZ;
    public HotSpotInfo LIZJ;
    public int LIZLLL;
    public int LJ;
    public boolean LJFF;
    public C0U4J LJI;
    public String LJII;
    public boolean LJIIIIZZ;

    public static C0U4F LIZ(C0U4G c0u4g, boolean z) {
        int tag;
        C0U4F c0u4f = new C0U4F();
        c0u4f.LJII = "search";
        c0u4f.LIZJ = c0u4g.LIZJ;
        if (z) {
            c0u4f.LIZIZ = 3;
        } else {
            c0u4f.LIZIZ = 2;
        }
        c0u4f.LIZ = c0u4g.LIZ();
        c0u4f.LJIIIIZZ = false;
        AVChallenge aVChallengeLIZ = c0u4g.LIZ();
        if (aVChallengeLIZ != null && (tag = C702220RZp.LIZJ(aVChallengeLIZ).getTag()) > 0) {
            c0u4f.LIZLLL |= tag;
        }
        return c0u4f;
    }
}
