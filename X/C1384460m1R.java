package X;

import com.bytedance.ies.nleimage.jni.ImageLayer;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.Resource;
import com.bytedance.ies.nleimage.jni.ResourceVector;
import com.bytedance.ies.nleimage.jni.StickerLayer;
import com.bytedance.ies.nleimage.jni.TextLayer;
import com.bytedance.ies.nleimage.jni.TextParam;
import com.bytedance.ies.nleimage.jni.TextTemplateLayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0m1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384460m1R {
    public static final boolean LIZ(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "<this>");
        return Intrinsics.areEqual(layer.LJIIIIZZ(), "image");
    }

    public static final boolean LIZIZ(AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(abstractC1371610lgi, "<this>");
        return Intrinsics.areEqual(abstractC1371610lgi.LIZ(), C1371660lgn.LIZIZ);
    }

    public static final boolean LIZJ(AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(abstractC1371610lgi, "<this>");
        return Intrinsics.areEqual(abstractC1371610lgi.LIZ(), C1371630lgk.LIZIZ);
    }

    public static final boolean LIZLLL(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "<this>");
        return Intrinsics.areEqual(layer.LJIIIIZZ(), "text");
    }

    public static final boolean LJ(AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(abstractC1371610lgi, "<this>");
        return Intrinsics.areEqual(abstractC1371610lgi.LIZ(), C1371570lge.LIZIZ);
    }

    public static final boolean LJFF(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "<this>");
        return Intrinsics.areEqual(layer.LJIIIIZZ(), "text_style");
    }

    public static final boolean LJI(AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(abstractC1371610lgi, "<this>");
        return Intrinsics.areEqual(abstractC1371610lgi.LIZ(), C1371580lgf.LIZIZ);
    }

    public static final C1371550lgc LJIIJJI(TextTemplateLayer textTemplateLayer) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(textTemplateLayer, "<this>");
        C1371550lgc c1371550lgc = new C1371550lgc();
        String strLIZJ2 = textTemplateLayer.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ2, "getId(...)");
        c1371550lgc.LIZJ(strLIZJ2);
        Resource resource = (Resource) CollectionsKt___CollectionsKt.firstOrNull((List) new ResourceVector(NLEImageSwigJNI.Layer_getResources(textTemplateLayer.LIZ, textTemplateLayer)));
        String strLIZIZ = null;
        if (resource != null) {
            strLIZJ = resource.LIZJ();
        } else {
            strLIZJ = null;
        }
        c1371550lgc.LJIILL = strLIZJ;
        Resource resource2 = (Resource) CollectionsKt___CollectionsKt.firstOrNull((List) new ResourceVector(NLEImageSwigJNI.Layer_getResources(textTemplateLayer.LIZ, textTemplateLayer)));
        if (resource2 != null) {
            strLIZIZ = resource2.LIZIZ();
        }
        c1371550lgc.LJIILJJIL = strLIZIZ;
        Iterator<Integer> it = RangesKt___RangesKt.until(0, NLEImageSwigJNI.TextTemplateLayer_getTextCount(textTemplateLayer.LIZJ, textTemplateLayer)).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            List<String> list = c1371550lgc.LJIIL;
            String strTextTemplateLayer_getText = NLEImageSwigJNI.TextTemplateLayer_getText(textTemplateLayer.LIZJ, textTemplateLayer, iNextInt);
            if (strTextTemplateLayer_getText == null) {
                strTextTemplateLayer_getText = "";
            }
            list.add(strTextTemplateLayer_getText);
            long jTextTemplateLayer_getTextParam = NLEImageSwigJNI.TextTemplateLayer_getTextParam(textTemplateLayer.LIZJ, textTemplateLayer, iNextInt);
            if (jTextTemplateLayer_getTextParam != 0) {
                TextParam textParam = new TextParam(jTextTemplateLayer_getTextParam);
                List<C1371280lgB> list2 = c1371550lgc.LJIILIIL;
                C1371280lgB c1371280lgB = new C1371280lgB();
                c1371280lgB.LJII = new Resource(NLEImageSwigJNI.TextParam_getFont(textParam.LIZ, textParam), true);
                c1371280lgB.LJI = new Resource(NLEImageSwigJNI.TextParam_getStyleFont(textParam.LIZ, textParam), true);
                c1371280lgB.LJFF = NLEImageSwigJNI.TextParam_getAlignType(textParam.LIZ, textParam);
                c1371280lgB.LIZ = (int) NLEImageSwigJNI.TextParam_getForegroundColor(textParam.LIZ, textParam);
                c1371280lgB.LIZIZ = (int) NLEImageSwigJNI.TextParam_getBackgroundColor(textParam.LIZ, textParam);
                c1371280lgB.LIZJ = NLEImageSwigJNI.TextParam_getOutline(textParam.LIZ, textParam);
                c1371280lgB.LIZLLL = (int) NLEImageSwigJNI.TextParam_getOutlineColor(textParam.LIZ, textParam);
                c1371280lgB.LJ = NLEImageSwigJNI.TextParam_getOutlineWidth(textParam.LIZ, textParam);
                ((ArrayList) list2).add(c1371280lgB);
            }
        }
        LJIIIIZZ(textTemplateLayer, c1371550lgc);
        return c1371550lgc;
    }

    public static final AbstractC1371610lgi LJIIJ(Layer layer) {
        StickerLayer stickerLayer;
        Intrinsics.checkNotNullParameter(layer, "<this>");
        if (LIZLLL(layer)) {
            TextLayer textLayerLJIILIIL = TextLayer.LJIILIIL(layer);
            Intrinsics.checkNotNullExpressionValue(textLayerLJIILIIL, "dynamicCast(...)");
            C1371560lgd c1371560lgd = new C1371560lgd();
            c1371560lgd.LJIIL = textLayerLJIILIIL.LJIILJJIL();
            c1371560lgd.LJIILIIL = NLEImageSwigJNI.TextLayer_getFontSize(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL);
            c1371560lgd.LJIILJJIL.LIZ = (int) NLEImageSwigJNI.TextLayer_getForegroundColor(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL);
            c1371560lgd.LJIILJJIL.LIZIZ = (int) NLEImageSwigJNI.TextLayer_getBackgroundColor(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL);
            c1371560lgd.LJIILJJIL.LJFF = NLEImageSwigJNI.TextLayer_getAlignType(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL);
            c1371560lgd.LJIILJJIL.LIZJ = NLEImageSwigJNI.TextLayer_getOutline(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL);
            c1371560lgd.LJIILJJIL.LJ = NLEImageSwigJNI.TextLayer_getOutlineWidth(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL);
            c1371560lgd.LJIILJJIL.LIZLLL = (int) NLEImageSwigJNI.TextLayer_getOutlineColor(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL);
            c1371560lgd.LJIILJJIL.LJI = new Resource(NLEImageSwigJNI.TextLayer_getStyleFont(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL), true);
            c1371560lgd.LJIILJJIL.LJII = new Resource(NLEImageSwigJNI.TextLayer_getFont(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL), false);
            LJIIIIZZ(textLayerLJIILIIL, c1371560lgd);
            return c1371560lgd;
        }
        if (LIZ(layer)) {
            ImageLayer imageLayerLJIILIIL = ImageLayer.LJIILIIL(layer);
            Intrinsics.checkNotNullExpressionValue(imageLayerLJIILIIL, "dynamicCast(...)");
            C1371670lgo c1371670lgo = new C1371670lgo();
            c1371670lgo.LJII = NLEImageSwigJNI.ImageLayer_getPath(imageLayerLJIILIIL.LIZJ, imageLayerLJIILIIL);
            c1371670lgo.LJIIIIZZ = NLEImageSwigJNI.ImageLayer_getIsMain(imageLayerLJIILIIL.LIZJ, imageLayerLJIILIIL);
            LJIIIIZZ(imageLayerLJIILIIL, c1371670lgo);
            return c1371670lgo;
        }
        if (LJFF(layer)) {
            TextTemplateLayer textTemplateLayerLJIILIIL = TextTemplateLayer.LJIILIIL(layer);
            Intrinsics.checkNotNullExpressionValue(textTemplateLayerLJIILIIL, "dynamicCast(...)");
            return LJIIJJI(textTemplateLayerLJIILIIL);
        }
        if (Intrinsics.areEqual(layer.LJIIIIZZ(), "sticker")) {
            long jStickerLayer_dynamicCast = NLEImageSwigJNI.StickerLayer_dynamicCast(Layer.LIZIZ(layer), layer);
            if (jStickerLayer_dynamicCast == 0) {
                stickerLayer = null;
            } else {
                stickerLayer = new StickerLayer(jStickerLayer_dynamicCast);
            }
            Intrinsics.checkNotNullExpressionValue(stickerLayer, "dynamicCast(...)");
            C1371680lgp c1371680lgp = new C1371680lgp();
            LJIIIIZZ(stickerLayer, c1371680lgp);
            return c1371680lgp;
        }
        AbstractC1371610lgi abstractC1371610lgi = new AbstractC1371610lgi() { // from class: X.0lgm
            @Override // X.AbstractC1371610lgi
            public final AbstractC1371620lgj LIZ() {
                return new AbstractC1371620lgj() { // from class: X.0lgl
                };
            }
        };
        String strLIZJ = layer.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getId(...)");
        abstractC1371610lgi.LIZJ(strLIZJ);
        return abstractC1371610lgi;
    }

    public static final void LJIIIIZZ(Layer layer, AbstractC1371610lgi nleBaseLayer) {
        Intrinsics.checkNotNullParameter(layer, "<this>");
        Intrinsics.checkNotNullParameter(nleBaseLayer, "nleBaseLayer");
        String strLIZJ = layer.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getId(...)");
        nleBaseLayer.LIZJ(strLIZJ);
        nleBaseLayer.LJ = layer.LIZLLL();
        nleBaseLayer.LJI = layer.LJII();
        nleBaseLayer.LJFF = layer.LJI();
        nleBaseLayer.LIZJ = layer.LJ();
        nleBaseLayer.LIZLLL = layer.LJFF();
    }

    public static final void LJII(Layer nativeLayer, AbstractC1371610lgi abstractC1371610lgi) {
        Intrinsics.checkNotNullParameter(abstractC1371610lgi, "<this>");
        Intrinsics.checkNotNullParameter(nativeLayer, "nativeLayer");
        if (AbstractC1371610lgi.LIZIZ(abstractC1371610lgi.LIZJ)) {
            nativeLayer.LJIIIZ(abstractC1371610lgi.LIZJ);
        }
        if (AbstractC1371610lgi.LIZIZ(abstractC1371610lgi.LIZLLL)) {
            nativeLayer.LJIIJ(abstractC1371610lgi.LIZLLL);
        }
        if (AbstractC1371610lgi.LIZIZ(abstractC1371610lgi.LJ)) {
            NLEImageSwigJNI.Layer_setRotate(nativeLayer.LIZ, nativeLayer, abstractC1371610lgi.LJ);
        }
        if (AbstractC1371610lgi.LIZIZ(abstractC1371610lgi.LJFF)) {
            nativeLayer.LJIIJJI(abstractC1371610lgi.LJFF);
        }
        if (AbstractC1371610lgi.LIZIZ(abstractC1371610lgi.LJI)) {
            nativeLayer.LJIIL(abstractC1371610lgi.LJI);
        }
    }

    public static final void LJIIIZ(C1371550lgc c1371550lgc, TextTemplateLayer nativeTextTemplateLayer) {
        Intrinsics.checkNotNullParameter(c1371550lgc, "<this>");
        Intrinsics.checkNotNullParameter(nativeTextTemplateLayer, "nativeTextTemplateLayer");
        if (c1371550lgc.LJIIL.size() > 0) {
            NLEImageSwigJNI.TextTemplateLayer_setText(nativeTextTemplateLayer.LIZJ, nativeTextTemplateLayer, 0, c1371550lgc.LJIIL.get(0));
            if (((ArrayList) c1371550lgc.LJIILIIL).size() > 0) {
                long jTextTemplateLayer_getTextParam = NLEImageSwigJNI.TextTemplateLayer_getTextParam(nativeTextTemplateLayer.LIZJ, nativeTextTemplateLayer, 0);
                if (jTextTemplateLayer_getTextParam != 0) {
                    TextParam textParam = new TextParam(jTextTemplateLayer_getTextParam);
                    Resource resource = ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LJII;
                    if (!(resource instanceof Resource)) {
                        resource = null;
                    }
                    NLEImageSwigJNI.TextParam_setFont(textParam.LIZ, textParam, Resource.LIZ(resource), resource);
                    NLEImageSwigJNI.TextParam_setForegroundColor(textParam.LIZ, textParam, ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LIZ);
                    NLEImageSwigJNI.TextParam_setBackgroundColor(textParam.LIZ, textParam, ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LIZIZ);
                    NLEImageSwigJNI.TextParam_setOutline(textParam.LIZ, textParam, ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LIZJ);
                    NLEImageSwigJNI.TextParam_setAlignType(textParam.LIZ, textParam, ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LJFF);
                    NLEImageSwigJNI.TextParam_setOutlineColor(textParam.LIZ, textParam, ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LIZLLL);
                    NLEImageSwigJNI.TextParam_setOutlineWidth(textParam.LIZ, textParam, ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LJ);
                    Resource resource2 = ((C1371280lgB) ((ArrayList) c1371550lgc.LJIILIIL).get(0)).LJI;
                    if (!(resource2 instanceof Resource)) {
                        resource2 = null;
                    }
                    NLEImageSwigJNI.TextParam_setStyleFont(textParam.LIZ, textParam, Resource.LIZ(resource2), resource2);
                }
            }
        }
    }
}
