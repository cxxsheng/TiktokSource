package X;

import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.ss.android.ugc.aweme.experiment.CoverTextEditorOptimizeExperiment;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.revert.QuantityType;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGT, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGT {
    public final PreviewNleImageRender LIZ;
    public final NewCoverMob LIZIZ;
    public final Map<String, Layer> LIZJ;
    public final Map<String, AbstractC1371610lgi> LIZLLL;
    public final ConcurrentHashMap<String, Layer> LJ;
    public final ConcurrentHashMap<String, AbstractC1371610lgi> LJFF;
    public AbstractC1371610lgi LJI;

    public final void LIZ() {
        AbstractC1371610lgi abstractC1371610lgi = this.LJI;
        if (abstractC1371610lgi != null && this.LJ.containsKey(abstractC1371610lgi.LIZ)) {
            LJI();
        }
        this.LJ.clear();
        this.LJFF.clear();
    }

    public final void LIZIZ() {
        AbstractC1371610lgi abstractC1371610lgi = this.LJI;
        if (abstractC1371610lgi != null && this.LIZJ.containsKey(abstractC1371610lgi.LIZ)) {
            LJI();
        }
        ((LinkedHashMap) this.LIZJ).clear();
        ((LinkedHashMap) this.LIZLLL).clear();
    }

    public final void LJI() {
        AbstractC1371610lgi abstractC1371610lgi = this.LJI;
        if (abstractC1371610lgi != null) {
            this.LJI = null;
            Iterator<C1IGZ> it = this.LIZ.f12453t.iterator();
            while (it.hasNext()) {
                it.next().LJJIJIL(abstractC1371610lgi);
            }
        }
    }

    public final List<String> LIZJ() {
        Collection collectionValues = ((LinkedHashMap) this.LIZJ).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            Layer layer = (Layer) obj;
            if (C1384460m1R.LIZLLL(layer) || C1384460m1R.LJFF(layer)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Layer) it.next()).LIZJ());
        }
        return CollectionsKt___CollectionsKt.toList(arrayList2);
    }

    public static String LJFF(int i) {
        String hexString = Integer.toHexString(i);
        Intrinsics.checkNotNull(hexString);
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String upperCase = hexString.toUpperCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public C1IGT(PreviewNleImageRender render, NewCoverMob newCoverMob) {
        Intrinsics.checkNotNullParameter(render, "render");
        Intrinsics.checkNotNullParameter(newCoverMob, "newCoverMob");
        this.LIZ = render;
        this.LIZIZ = newCoverMob;
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentHashMap<>();
    }

    public final boolean LJ(NLEImage nleImage, String layerID) {
        AbstractC1371610lgi abstractC1371610lgiLJIIJ;
        Intrinsics.checkNotNullParameter(nleImage, "nleImage");
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        Layer layerLIZLLL = nleImage.LIZLLL(layerID);
        String str = null;
        if (layerLIZLLL != null && (abstractC1371610lgiLJIIJ = C1384460m1R.LJIIJ(layerLIZLLL)) != null) {
            AbstractC1371610lgi abstractC1371610lgi = (AbstractC1371610lgi) ((LinkedHashMap) this.LIZLLL).get(layerID);
            if (abstractC1371610lgi != null || (abstractC1371610lgi = this.LJFF.get(layerID)) != null) {
                if (C1384460m1R.LIZJ(abstractC1371610lgiLJIIJ) && C1384460m1R.LIZJ(abstractC1371610lgi)) {
                    ((C1371680lgp) abstractC1371610lgiLJIIJ).LJII = ((C1371680lgp) abstractC1371610lgi).LJII;
                } else if ((abstractC1371610lgiLJIIJ instanceof AbstractC714320RtL) && (abstractC1371610lgi instanceof AbstractC714320RtL)) {
                    AbstractC714320RtL abstractC714320RtL = (AbstractC714320RtL) abstractC1371610lgi;
                    AbstractC714320RtL abstractC714320RtL2 = (AbstractC714320RtL) abstractC1371610lgiLJIIJ;
                    String str2 = abstractC714320RtL.LJIIJ;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    abstractC714320RtL2.LJIIJ = str2;
                    String str3 = abstractC714320RtL.LJII;
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    abstractC714320RtL2.LJII = str3;
                    abstractC714320RtL2.LJIIIIZZ = abstractC714320RtL.LJIIIIZZ;
                    abstractC714320RtL2.LJIIIZ = abstractC714320RtL.LJIIIZ;
                    if ((abstractC1371610lgi instanceof C1371560lgd) && (abstractC1371610lgiLJIIJ instanceof C1371560lgd)) {
                        C1371280lgB c1371280lgB = ((C1371560lgd) abstractC1371610lgi).LJIILJJIL;
                        Intrinsics.checkNotNullParameter(c1371280lgB, "<set-?>");
                        ((C1371560lgd) abstractC1371610lgiLJIIJ).LJIILJJIL = c1371280lgB;
                    }
                }
                abstractC1371610lgiLJIIJ.LIZIZ = abstractC1371610lgi.LIZIZ;
            }
            if (!CoverTextEditorOptimizeExperiment.LIZ()) {
                AbstractC1371610lgi abstractC1371610lgi2 = this.LJI;
                if (abstractC1371610lgi2 != null) {
                    str = abstractC1371610lgi2.LIZ;
                }
                if (Intrinsics.areEqual(str, abstractC1371610lgiLJIIJ.LIZ)) {
                    return true;
                }
            }
            AbstractC1371610lgi abstractC1371610lgi3 = this.LJI;
            this.LJI = abstractC1371610lgiLJIIJ;
            Iterator it = ((ArrayList) this.LIZ.f12453t).iterator();
            while (it.hasNext()) {
                ((C1IGZ) it.next()).LJJIJIIJIL(abstractC1371610lgiLJIIJ, abstractC1371610lgi3);
            }
            return true;
        }
        return false;
    }

    public final void LIZLLL(AbstractC1371610lgi nleBaseLayer, Layer nativeLayer, int i, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(nleBaseLayer, "nleBaseLayer");
        Intrinsics.checkNotNullParameter(nativeLayer, "nativeLayer");
        if (z) {
            this.LJ.put(nleBaseLayer.LIZ, nativeLayer);
            this.LJFF.put(nleBaseLayer.LIZ, nleBaseLayer);
        } else {
            this.LIZJ.put(nleBaseLayer.LIZ, nativeLayer);
            this.LIZLLL.put(nleBaseLayer.LIZ, nleBaseLayer);
        }
        Iterator<C1IGZ> it = this.LIZ.f12453t.iterator();
        while (it.hasNext()) {
            it.next().LLIIL(nleBaseLayer);
        }
        if (!z2) {
            this.LIZ.LJIILLIIL(new C1IGY(QuantityType.ADD, new C1IGX(nleBaseLayer, nativeLayer, false, i)));
        }
    }
}
