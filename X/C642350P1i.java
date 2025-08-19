package X;

import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.live.MixedStreamVideoType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642350P1i implements C0P34 {
    public InterfaceC641520OzD LIZ;

    @Override // X.C0P34
    public final boolean LIZ(C642650P2m audiencePos, C0P2W audienceOrientation) {
        Intrinsics.checkNotNullParameter(audiencePos, "audiencePos");
        Intrinsics.checkNotNullParameter(audienceOrientation, "audienceOrientation");
        InterfaceC641520OzD interfaceC641520OzD = this.LIZ;
        if (interfaceC641520OzD != null) {
            C641810Ozg c641810Ozg = new C641810Ozg(audiencePos.LIZ, audiencePos.LIZIZ, audiencePos.LIZJ);
            C642530P2a c642530P2a = audienceOrientation.LIZ;
            C641800Ozf c641800Ozf = new C641800Ozf(c642530P2a.LIZ, c642530P2a.LIZIZ, c642530P2a.LIZJ);
            C642530P2a c642530P2a2 = audienceOrientation.LIZIZ;
            C641800Ozf c641800Ozf2 = new C641800Ozf(c642530P2a2.LIZ, c642530P2a2.LIZIZ, c642530P2a2.LIZJ);
            C642530P2a c642530P2a3 = audienceOrientation.LIZJ;
            return interfaceC641520OzD.LIZ(c641810Ozg, new C641880Ozn(c641800Ozf, c641800Ozf2, new C641800Ozf(c642530P2a3.LIZ, c642530P2a3.LIZIZ, c642530P2a3.LIZJ)));
        }
        return false;
    }

    public static void LIZJ(C642430P1q c642430P1q, C641740OzZ c641740OzZ) {
        c642430P1q.LIZ = c641740OzZ.LIZ;
        c642430P1q.LIZIZ = c641740OzZ.LIZIZ;
        c642430P1q.LIZJ = c641740OzZ.LIZJ;
        double d = c641740OzZ.LIZLLL;
        double d2 = c641740OzZ.LJ;
        c642430P1q.LIZLLL = d;
        c642430P1q.LJ = d2;
        double d3 = c641740OzZ.LJFF;
        double d4 = c641740OzZ.LJI;
        c642430P1q.LJFF = d3;
        c642430P1q.LJI = d4;
        c642430P1q.LJIIIIZZ = c641740OzZ.LJII;
        c642430P1q.LJIIIZ = c641740OzZ.LJIIIIZZ;
        c642430P1q.LJIIJ = c641740OzZ.LJIIIZ;
        c642430P1q.LJIIJJI = c641740OzZ.LJIIJ;
        c642430P1q.LJIIL = c641740OzZ.LJIIJJI;
        c642430P1q.LJIILIIL = c641740OzZ.LJIIL;
        int i = c641740OzZ.LJIILIIL;
        int i2 = c641740OzZ.LJIILJJIL;
        int i3 = c641740OzZ.LJIILL;
        c642430P1q.LJIILJJIL = i;
        c642430P1q.LJIILL = i2;
        c642430P1q.LJIILLIIL = i3;
        c642430P1q.LJIIZILJ = c641740OzZ.LJIILLIIL;
        c642430P1q.LJIJ = c641740OzZ.LJIIZILJ;
        c642430P1q.LJIJI = c641740OzZ.LJIJ;
        String str = c641740OzZ.LJIJI;
        Intrinsics.checkNotNullExpressionValue(str, "region.roomID");
        c642430P1q.LJIJJ = str;
        c642430P1q.LJII = c641740OzZ.LJIJJ;
        C641730OzY c641730OzY = c641740OzZ.LJIJJLI;
        double d5 = c641730OzY.LIZ;
        double d6 = c641730OzY.LIZIZ;
        double d7 = c641730OzY.LIZJ;
        double d8 = c641730OzY.LIZLLL;
        C642620P2j c642620P2j = c642430P1q.LJIJJLI;
        c642620P2j.LIZ = d5;
        c642620P2j.LIZIZ = d6;
        c642620P2j.LIZJ = d7;
        c642620P2j.LIZLLL = d8;
        MixedStreamVideoType mixedStreamVideoType = c641740OzZ.LJIL;
        Intrinsics.checkNotNullExpressionValue(mixedStreamVideoType, "region.streamType");
        c642430P1q.LJIL = mixedStreamVideoType;
        c642430P1q.LJJ = c641740OzZ.LJJ;
        c642430P1q.LJJI = c641740OzZ.LJJI;
        c642430P1q.LJJIFFI = c641740OzZ.LJJIFFI;
        VideoSuperResolutionMode videoSuperResolutionMode = c641740OzZ.LJJII;
        Intrinsics.checkNotNullExpressionValue(videoSuperResolutionMode, "region.superResolutionMode");
        c642430P1q.LJJII = videoSuperResolutionMode;
    }

    @Override // X.C0P34
    public final String LIZIZ(int i, int i2, List<C642430P1q> mixRegions) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(mixRegions, "mixRegions");
        ArrayList arrayList = new ArrayList();
        for (C642430P1q c642430P1q : mixRegions) {
            C641740OzZ c641740OzZ = new C641740OzZ();
            c641740OzZ.LIZ = c642430P1q.LIZ;
            c641740OzZ.LIZIZ = c642430P1q.LIZIZ;
            c641740OzZ.LIZJ = c642430P1q.LIZJ;
            double d = c642430P1q.LIZLLL;
            double d2 = c642430P1q.LJ;
            c641740OzZ.LIZLLL = d;
            c641740OzZ.LJ = d2;
            double d3 = c642430P1q.LJFF;
            double d4 = c642430P1q.LJI;
            c641740OzZ.LJFF = d3;
            c641740OzZ.LJI = d4;
            c641740OzZ.LJII = c642430P1q.LJIIIIZZ;
            c641740OzZ.LJIIIIZZ = c642430P1q.LJIIIZ;
            c641740OzZ.LJIIIZ = c642430P1q.LJIIJ;
            c641740OzZ.LJIIJ = c642430P1q.LJIIJJI;
            c641740OzZ.LJIIJJI = c642430P1q.LJIIL;
            c641740OzZ.LJIIL = c642430P1q.LJIILIIL;
            c641740OzZ.LIZIZ(c642430P1q.LJIILJJIL, c642430P1q.LJIILL, c642430P1q.LJIILLIIL);
            c641740OzZ.LJIILLIIL = c642430P1q.LJIIZILJ;
            c641740OzZ.LIZ(Boolean.valueOf(c642430P1q.LJIJ));
            c641740OzZ.LJIJ = c642430P1q.LJIJI;
            c641740OzZ.LJIJI = c642430P1q.LJIJJ;
            c641740OzZ.LJIJJ = c642430P1q.LJII;
            C642620P2j c642620P2j = c642430P1q.LJIJJLI;
            double d5 = c642620P2j.LIZ;
            double d6 = c642620P2j.LIZIZ;
            double d7 = c642620P2j.LIZJ;
            double d8 = c642620P2j.LIZLLL;
            C641730OzY c641730OzY = c641740OzZ.LJIJJLI;
            c641730OzY.LIZ = d5;
            c641730OzY.LIZIZ = d6;
            c641730OzY.LIZJ = d7;
            c641730OzY.LIZLLL = d8;
            c641740OzZ.LJIL = c642430P1q.LJIL;
            c641740OzZ.LJJ = c642430P1q.LJJ;
            c641740OzZ.LJJI = c642430P1q.LJJI;
            c641740OzZ.LJJIFFI = c642430P1q.LJJIFFI;
            VideoSuperResolutionMode videoSuperResolutionMode = c642430P1q.LJJII;
            if (videoSuperResolutionMode != null) {
                c641740OzZ.LJJII = videoSuperResolutionMode;
            }
            arrayList.add(c641740OzZ);
        }
        InterfaceC641520OzD interfaceC641520OzD = this.LIZ;
        if (interfaceC641520OzD == null || (strLIZIZ = interfaceC641520OzD.LIZIZ(i, i2, arrayList)) == null) {
            strLIZIZ = "";
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C641740OzZ c641740OzZ2 = (C641740OzZ) it.next();
            boolean z = false;
            for (C642430P1q c642430P1q2 : mixRegions) {
                if (Intrinsics.areEqual(c641740OzZ2.LIZIZ, c642430P1q2.LIZIZ) && Intrinsics.areEqual(c641740OzZ2.LJIJI, c642430P1q2.LJIJJ)) {
                    LIZJ(c642430P1q2, c641740OzZ2);
                    z = true;
                }
            }
            if (!z) {
                C642430P1q c642430P1q3 = new C642430P1q();
                LIZJ(c642430P1q3, c641740OzZ2);
                mixRegions.add(c642430P1q3);
            }
        }
        return strLIZIZ;
    }
}
