package X;

import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.Document;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;

/* renamed from: X.1EtA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299691EtA implements InterfaceC2299621Et3 {
    public final MarkwonConfiguration LIZ;
    public final RenderProps LIZIZ;
    public final C2299081EsB LIZJ;
    public final Map<Class<? extends Node>, InterfaceC2299951Eta<? extends Node>> LIZLLL;
    public final InterfaceC2327311Fwc LJ;

    @Override // X.InterfaceC2299621Et3
    public final RenderProps LJJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2299621Et3
    public final MarkwonConfiguration LJJIIZI() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2299621Et3
    public final C2299081EsB builder() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2299621Et3
    public final void LJIILIIL() {
        this.LIZJ.LIZ('\n');
    }

    @Override // X.InterfaceC2299621Et3
    public final int length() {
        return this.LIZJ.length();
    }

    @Override // X.InterfaceC2299621Et3
    public final void LJIJ() {
        if (this.LIZJ.length() > 0) {
            if ('\n' != this.LIZJ.a.charAt(r0.length() - 1)) {
                this.LIZJ.LIZ('\n');
            }
        }
    }

    @Override // X.InterfaceC2328501FyX
    public final void LIZ(BlockQuote blockQuote) {
        LJJIJIL(blockQuote);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LIZIZ(HtmlBlock htmlBlock) {
        LJJIJIL(htmlBlock);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LIZJ(Image image) {
        LJJIJIL(image);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LIZLLL(AbstractC2328581Fyf abstractC2328581Fyf) {
        LJJIJIL(abstractC2328581Fyf);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJ(FencedCodeBlock fencedCodeBlock) {
        LJJIJIL(fencedCodeBlock);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJFF(Text text) {
        LJJIJIL(text);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJII(Code code) {
        LJJIJIL(code);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIIIIZZ(BulletList bulletList) {
        LJJIJIL(bulletList);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIIJ(ListItem listItem) {
        LJJIJIL(listItem);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIIJJI(Link link) {
        LJJIJIL(link);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIIL(SoftLineBreak softLineBreak) {
        LJJIJIL(softLineBreak);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIILL(AbstractC2328571Fye abstractC2328571Fye) {
        LJJIJIL(abstractC2328571Fye);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIJJ(HtmlInline htmlInline) {
        LJJIJIL(htmlInline);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIJJLI(StrongEmphasis strongEmphasis) {
        LJJIJIL(strongEmphasis);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJ(C2328541Fyb c2328541Fyb) {
        LJJIJIL(c2328541Fyb);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIFFI(C2328181Fy1 c2328181Fy1) {
        LJJIJIL(c2328181Fy1);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJII(ThematicBreak thematicBreak) {
        LJJIJIL(thematicBreak);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIII(Heading heading) {
        LJJIJIL(heading);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIIJ(C2328561Fyd c2328561Fyd) {
        LJJIJIL(c2328561Fyd);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIIJZLJL(OrderedList orderedList) {
        LJJIJIL(orderedList);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIJ(Document document) {
        LJJIJIL(document);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIJIIJI(Paragraph paragraph) {
        LJJIJIL(paragraph);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIJIIJIL(Emphasis emphasis) {
        LJJIJIL(emphasis);
    }

    @Override // X.InterfaceC2299621Et3
    public final boolean LJIJI(Node node) {
        if (node.LIZIZ != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2299621Et3
    public final void LJIL(Node node) {
        this.LJ.LIZIZ(node, this);
    }

    @Override // X.InterfaceC2299621Et3
    public final void LJJIIZ(Node node) {
        this.LJ.LIZ(this);
    }

    @Override // X.InterfaceC2299621Et3
    public final InterfaceC2299951Eta<Node> LJIIIZ(Node node) {
        return (InterfaceC2299951Eta) this.LIZLLL.get(node.getClass());
    }

    @Override // X.InterfaceC2299621Et3
    public final void LJIILJJIL(Node node) {
        Node firstChild = node.getFirstChild();
        while (firstChild != null) {
            Node node2 = firstChild.LIZIZ;
            firstChild.LIZ(this);
            firstChild = node2;
        }
    }

    public final void LJJIJIL(Node node) {
        Integer num;
        InterfaceC2299951Eta<Node> interfaceC2299951EtaLJIIIZ = LJIIIZ(node);
        if (interfaceC2299951EtaLJIIIZ != null) {
            interfaceC2299951EtaLJIIIZ.LIZ(node, this);
            Map<Class<? extends Node>, String> map = C2328511FyY.LIZ;
            if ((node instanceof AbstractC2328601Fyh) || Intrinsics.areEqual(node.getClass().getName(), "org.commonmark.ext.gfm.tables.TableBlock")) {
                HashMap map2 = CoreProps.LJIIIZ.get(LJJI());
                Class<?> cls = node.getClass();
                String simpleName = C2328511FyY.LIZ.get(cls);
                if (simpleName == null && (simpleName = C2328511FyY.LIZIZ.get(cls.getName())) == null) {
                    simpleName = cls.getSimpleName();
                    Intrinsics.checkExpressionValueIsNotNull(simpleName, "clazz.simpleName");
                }
                if (map2 == null || (num = (Integer) map2.get(simpleName)) == null) {
                    num = 0;
                }
                int iIntValue = num.intValue() + 1;
                if (map2 != null) {
                    map2.put(simpleName, Integer.valueOf(iIntValue));
                    return;
                }
                return;
            }
            return;
        }
        LJIILJJIL(node);
    }

    @Override // X.InterfaceC2299621Et3
    public final void LJI(int i, Object obj) {
        C2299081EsB c2299081EsB = this.LIZJ;
        C2299081EsB.LJFF(c2299081EsB, obj, i, c2299081EsB.length());
    }

    @Override // X.InterfaceC2299621Et3
    public final <N extends Node> void LJIIZILJ(N n, int i) {
        SpanFactory spanFactoryLIZ = ((C2299831EtO) this.LIZ.LJFF).LIZ(n.getClass());
        if (spanFactoryLIZ != null) {
            LJI(i, spanFactoryLIZ.getSpans(this.LIZ, this.LIZIZ));
        }
    }

    @Override // X.InterfaceC2299621Et3
    public final <N extends Node> void LJIILLIIL(N n, int i) {
        Class<?> cls = n.getClass();
        SpanFactory spanFactoryLIZ = ((C2299831EtO) this.LIZ.LJFF).LIZ(cls);
        if (spanFactoryLIZ != null) {
            LJI(i, spanFactoryLIZ.getSpans(this.LIZ, this.LIZIZ));
            return;
        }
        throw new NullPointerException(cls.getName());
    }

    public C2299691EtA(MarkwonConfiguration markwonConfiguration, C2298241Eqp c2298241Eqp, C2299081EsB c2299081EsB, Map map, InterfaceC2327311Fwc interfaceC2327311Fwc) {
        this.LIZ = markwonConfiguration;
        this.LIZIZ = c2298241Eqp;
        this.LIZJ = c2299081EsB;
        this.LIZLLL = map;
        this.LJ = interfaceC2327311Fwc;
    }
}
