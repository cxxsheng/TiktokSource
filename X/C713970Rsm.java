package X;

import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLERichTextDeco;
import com.bytedance.ies.nle.editor_jni.NLERichTextSolidRender;
import com.bytedance.ies.nle.editor_jni.NLERichTextStroke;
import com.bytedance.ies.nle.editor_jni.NLERichTextStyle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rsm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C713970Rsm {
    public static final void LIZ(C713930Rsi c713930Rsi, NLERichTextStyle style, boolean z) {
        String strLJFF;
        Intrinsics.checkNotNullParameter(c713930Rsi, "<this>");
        Intrinsics.checkNotNullParameter(style, "style");
        String str = c713930Rsi.LIZ;
        if (str != null && str.length() != 0) {
            if (C238200pF.LIZ) {
                if (z) {
                    NLEResourceNode nLEResourceNodeLJI = style.LJI();
                    if (nLEResourceNodeLJI == null || (strLJFF = nLEResourceNodeLJI.LJFF()) == null) {
                        strLJFF = "";
                    }
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIILJJIL(c713930Rsi.LIZ);
                    nLEResourceNode.LJIILL(strLJFF);
                    style.LJIIJJI(nLEResourceNode);
                }
            } else {
                NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
                nLEResourceNode2.LJIILJJIL(c713930Rsi.LIZ);
                style.LJIIJJI(nLEResourceNode2);
            }
        }
        Long l = c713930Rsi.LIZJ;
        if (l != null) {
            long jLongValue = l.longValue();
            NLERichTextDeco nLERichTextDeco = new NLERichTextDeco();
            NLERichTextSolidRender nLERichTextSolidRender = new NLERichTextSolidRender();
            nLERichTextSolidRender.LIZJ(jLongValue);
            nLERichTextDeco.LIZJ(nLERichTextSolidRender);
            style.LJIIJ(nLERichTextDeco);
        }
        Integer num = c713930Rsi.LJIILJJIL;
        if (num != null) {
            style.setExtra("text_model", String.valueOf(num.intValue()));
        }
        style.LJIILIIL();
        if (c713930Rsi.LJIILJJIL != null) {
            style.LIZIZ();
        }
        if (c713930Rsi.LJI) {
            Float f = c713930Rsi.LJII;
            Long l2 = c713930Rsi.LJIIIIZZ;
            NLERichTextStroke nLERichTextStroke = new NLERichTextStroke();
            if (f != null) {
                nLERichTextStroke.LJFF(f.floatValue());
            }
            if (l2 != null) {
                l2.longValue();
                NLERichTextSolidRender nLERichTextSolidRender2 = new NLERichTextSolidRender();
                nLERichTextSolidRender2.LIZJ(l2.longValue());
                nLERichTextStroke.LIZJ(nLERichTextSolidRender2);
            }
            style.LIZ(nLERichTextStroke);
        }
    }
}
