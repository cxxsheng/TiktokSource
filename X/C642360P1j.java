package X;

import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.live.MixedStreamVideoType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642360P1j implements InterfaceC641520OzD {
    public C0P34 LIZ;

    public final void LIZJ(C0P34 mixerCallBack) {
        Intrinsics.checkNotNullParameter(mixerCallBack, "mixerCallBack");
        this.LIZ = mixerCallBack;
    }

    @Override // X.InterfaceC641520OzD
    public final boolean LIZ(C641810Ozg audiencePos, C641880Ozn audienceOrientation) {
        Intrinsics.checkNotNullParameter(audiencePos, "audiencePos");
        Intrinsics.checkNotNullParameter(audienceOrientation, "audienceOrientation");
        C0P34 c0p34 = this.LIZ;
        if (c0p34 != null) {
            C642650P2m c642650P2m = new C642650P2m(audiencePos.LIZ, audiencePos.LIZIZ, audiencePos.LIZJ);
            C641800Ozf c641800Ozf = audienceOrientation.LIZ;
            C642530P2a c642530P2a = new C642530P2a(c641800Ozf.LIZ, c641800Ozf.LIZIZ, c641800Ozf.LIZJ);
            C641800Ozf c641800Ozf2 = audienceOrientation.LIZIZ;
            C642530P2a c642530P2a2 = new C642530P2a(c641800Ozf2.LIZ, c641800Ozf2.LIZIZ, c641800Ozf2.LIZJ);
            C641800Ozf c641800Ozf3 = audienceOrientation.LIZJ;
            return c0p34.LIZ(c642650P2m, new C0P2W(c642530P2a, c642530P2a2, new C642530P2a(c641800Ozf3.LIZ, c641800Ozf3.LIZIZ, c641800Ozf3.LIZJ)));
        }
        return false;
    }

    @Override // X.InterfaceC641520OzD
    public final String LIZIZ(int i, int i2, List<C641740OzZ> regions) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(regions, "regions");
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) regions).iterator();
        while (it.hasNext()) {
            C641740OzZ c641740OzZ = (C641740OzZ) it.next();
            C642430P1q c642430P1q = new C642430P1q();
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
            int i3 = c641740OzZ.LJIILIIL;
            int i4 = c641740OzZ.LJIILJJIL;
            int i5 = c641740OzZ.LJIILL;
            c642430P1q.LJIILJJIL = i3;
            c642430P1q.LJIILL = i4;
            c642430P1q.LJIILLIIL = i5;
            c642430P1q.LJIIZILJ = c641740OzZ.LJIILLIIL;
            c642430P1q.LJIJ = c641740OzZ.LJIIZILJ;
            c642430P1q.LJIJI = c641740OzZ.LJIJ;
            String str = c641740OzZ.LJIJI;
            Intrinsics.checkNotNullExpressionValue(str, "region.roomID");
            c642430P1q.LJIJJ = str;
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
            arrayList.add(c642430P1q);
        }
        C0P34 c0p34 = this.LIZ;
        if (c0p34 == null || (strLIZIZ = c0p34.LIZIZ(i, i2, arrayList)) == null) {
            return "";
        }
        return strLIZIZ;
    }
}
