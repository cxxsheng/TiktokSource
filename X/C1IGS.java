package X;

import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.nle.PreviewNleImageRender;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.creative.CoverClipParams;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IGS, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IGS implements C0U1U {
    public final /* synthetic */ PreviewNleImageRender LIZ;

    @Override // X.C0U1U
    public final AbstractC1371610lgi LIZIZ() {
        return this.LIZ.s.LJI;
    }

    @Override // X.C0U1U
    public final void LJI() {
        this.LIZ.s.LJI();
    }

    @Override // X.C0U1U
    public final String LJIIL() {
        return this.LIZ.g;
    }

    @Override // X.C0U1U
    public final List<C1IGX> LJ() {
        int iNLEImage_getLayerIndexInGroup;
        C1IGT c1igt = this.LIZ.s;
        c1igt.getClass();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, AbstractC1371610lgi> entry : c1igt.LJFF.entrySet()) {
            Layer layer = c1igt.LJ.get(entry.getKey());
            if (layer != null) {
                C1IGS c1igs = c1igt.LIZ.q;
                String layerID = entry.getKey();
                c1igs.getClass();
                Intrinsics.checkNotNullParameter(layerID, "layerID");
                NLEImage nLEImage = c1igs.LIZ.o;
                if (nLEImage != null) {
                    iNLEImage_getLayerIndexInGroup = NLEImageSwigJNI.NLEImage_getLayerIndexInGroup(nLEImage.LIZ, nLEImage, layerID);
                } else {
                    iNLEImage_getLayerIndexInGroup = -1;
                }
                arrayList.add(new C1IGX(entry.getValue(), layer, true, iNLEImage_getLayerIndexInGroup));
            }
        }
        return arrayList;
    }

    @Override // X.C0U1U
    public final boolean LJFF() {
        if (!this.LIZ.s.LIZJ().isEmpty()) {
            return true;
        }
        Collection<Layer> collectionValues = this.LIZ.s.LJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            Layer layer = (Layer) obj;
            Intrinsics.checkNotNull(layer);
            if (C1384460m1R.LIZLLL(layer) || C1384460m1R.LJFF(layer)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Layer) it.next()).LIZJ());
        }
        if (!CollectionsKt___CollectionsKt.toList(arrayList2).isEmpty()) {
            return true;
        }
        return false;
    }

    public C1IGS(PreviewNleImageRender previewNleImageRender) {
        this.LIZ = previewNleImageRender;
    }

    @Override // X.C0U1U
    public final void LIZ(C0U1B modify) {
        Intrinsics.checkNotNullParameter(modify, "modify");
        this.LIZ.h.LJIIZILJ(17, modify);
    }

    @Override // X.C0U1U
    public final void LJIIJ(CoverClipParams coverClipParams) {
        this.LIZ.h.LJIIZILJ(4, coverClipParams);
    }

    @Override // X.C0U1U
    public final void LJIIJJI(EffectTextManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.LIZ.f12453t).remove(listener);
    }

    @Override // X.C0U1U
    public final void LJIIIZ(C1IGZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.LIZ.f12453t).contains(listener)) {
            ((ArrayList) this.LIZ.f12453t).add(listener);
        }
    }

    @Override // X.C0U1U
    public final void LJIILIIL(AbstractC714320RtL nleBaseLayer) {
        Intrinsics.checkNotNullParameter(nleBaseLayer, "nleBaseLayer");
        this.LIZ.h.LJIIZILJ(5, TuplesKt.to(nleBaseLayer, Boolean.TRUE));
    }

    @Override // X.C0U1U
    public final boolean LJIILL(String layerID) {
        PreviewNleImageRender previewNleImageRender;
        NLEImage nLEImage;
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        if (!this.LIZ.LJIL() || (nLEImage = (previewNleImageRender = this.LIZ).o) == null) {
            return false;
        }
        return previewNleImageRender.s.LJ(nLEImage, layerID);
    }

    @Override // X.C0U1U
    public final boolean LJIIZILJ(String layerID) {
        NLEImage nLEImage;
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        if (!this.LIZ.LJIL() || (nLEImage = this.LIZ.o) == null || nLEImage.LIZLLL(layerID) == null) {
            return false;
        }
        return true;
    }

    @Override // X.C0U1U
    public final boolean LIZLLL(float[] floatArray) {
        Intrinsics.checkNotNullParameter(floatArray, "floatArray");
        NLEImage nLEImage = this.LIZ.o;
        if (nLEImage == null) {
            return false;
        }
        if (floatArray.length >= 2) {
            return C1IGF.LJI(Integer.valueOf(NLEImageSwigJNI.NLEImage_convertToSurfacePoint(nLEImage.LIZ, nLEImage, floatArray)));
        }
        throw new IllegalArgumentException("floatArray size must >= 2");
    }

    @Override // X.C0U1U
    public final AbstractC1371610lgi LJIIIIZZ(String layerID) {
        PreviewNleImageRender previewNleImageRender;
        NLEImage nLEImage;
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        if (!this.LIZ.LJIL() || (nLEImage = (previewNleImageRender = this.LIZ).o) == null) {
            return null;
        }
        previewNleImageRender.s.getClass();
        Layer layerLIZLLL = nLEImage.LIZLLL(layerID);
        if (layerLIZLLL == null) {
            return null;
        }
        return C1384460m1R.LJIIJ(layerLIZLLL);
    }

    @Override // X.C0U1U
    public final void LJII(AbstractC1371610lgi nleBaseLayer, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(nleBaseLayer, "nleBaseLayer");
        PreviewNleImageRender.RenderHandler renderHandler = this.LIZ.h;
        if (z) {
            i = 15;
        } else {
            i = 5;
        }
        renderHandler.LJIIZILJ(i, TuplesKt.to(nleBaseLayer, Boolean.FALSE));
    }

    @Override // X.C0U1U
    public final void LJIILLIIL(String layerID, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        PreviewNleImageRender.RenderHandler renderHandler = this.LIZ.h;
        if (z) {
            i = 14;
        } else {
            i = 6;
        }
        renderHandler.LJIIZILJ(i, layerID);
    }

    @Override // X.C0U1U
    public final boolean LIZJ(String layerID, float[] floatArray) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        Intrinsics.checkNotNullParameter(floatArray, "floatArray");
        NLEImage nLEImage = this.LIZ.o;
        if (nLEImage == null) {
            return false;
        }
        if (floatArray.length >= 8) {
            return C2018407oh.LIZIZ(nLEImage.LJ(layerID, floatArray), null);
        }
        throw new IllegalArgumentException("floatArray size must >= 8");
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0176  */
    @Override // X.C0U1U
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1371610lgi LJIILJJIL(float r12, float r13) {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1IGS.LJIILJJIL(float, float):X.0lgi");
    }

    @Override // X.C0U1U
    public final float[] LJIJ(float f, float f2, float f3, float f4) {
        C1IGH c1ighLIZIZ;
        PreviewNleImageRender previewNleImageRender = this.LIZ;
        NLEImage nLEImage = previewNleImageRender.o;
        if (nLEImage != null && previewNleImageRender.LJIL() && (c1ighLIZIZ = C1IGG.LIZIZ(nLEImage, f, f2)) != null) {
            float f5 = c1ighLIZIZ.LIZ;
            float f6 = c1ighLIZIZ.LIZIZ;
            C1IGH c1ighLIZIZ2 = C1IGG.LIZIZ(nLEImage, f3, f4);
            if (c1ighLIZIZ2 != null) {
                float[] fArr = C2384531IGa.LIZ;
                fArr[0] = c1ighLIZIZ2.LIZ - f5;
                fArr[1] = c1ighLIZIZ2.LIZIZ - f6;
                return fArr;
            }
        }
        return null;
    }

    @Override // X.C0U1U
    public final void LJIJI(final String layerID, final float f, final float f2, final float f3, final float f4, final float f5, final boolean z) {
        Intrinsics.checkNotNullParameter(layerID, "layerID");
        final PreviewNleImageRender previewNleImageRender = this.LIZ;
        previewNleImageRender.h.post(new Runnable() { // from class: X.1IGU
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:66:0x0109  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 269
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1IGU.run():void");
            }
        });
    }
}
