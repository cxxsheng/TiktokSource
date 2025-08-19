package X;

import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.TextLayer;
import com.bytedance.ies.nleimage.jni.TextTemplateLayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770860U5p {
    public static final String LIZ(Layer layer) {
        TextTemplateLayer textTemplateLayerLJIILIIL;
        String strLJIILJJIL;
        Intrinsics.checkNotNullParameter(layer, "<this>");
        String strLJIIIIZZ = layer.LJIIIIZZ();
        if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextLayer_typeName_get())) {
            TextLayer textLayerLJIILIIL = TextLayer.LJIILIIL(layer);
            if (textLayerLJIILIIL != null && (strLJIILJJIL = textLayerLJIILIIL.LJIILJJIL()) != null) {
                return strLJIILJJIL;
            }
        } else if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextTemplateLayer_typeName_get()) && (textTemplateLayerLJIILIIL = TextTemplateLayer.LJIILIIL(layer)) != null && NLEImageSwigJNI.TextTemplateLayer_getTextCount(textTemplateLayerLJIILIIL.LIZJ, textTemplateLayerLJIILIIL) > 0) {
            String strTextTemplateLayer_getText = NLEImageSwigJNI.TextTemplateLayer_getText(textTemplateLayerLJIILIIL.LIZJ, textTemplateLayerLJIILIIL, 0);
            Intrinsics.checkNotNullExpressionValue(strTextTemplateLayer_getText, "getText(...)");
            return strTextTemplateLayer_getText;
        }
        return "";
    }
}
