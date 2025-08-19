package X;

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
import org.commonmark.node.Node;
import org.commonmark.node.OrderedList;
import org.commonmark.node.Paragraph;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.StrongEmphasis;
import org.commonmark.node.Text;
import org.commonmark.node.ThematicBreak;

/* renamed from: X.1Fya, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2328531Fya implements InterfaceC2328501FyX {
    @Override // X.InterfaceC2328501FyX
    public final void LIZ(BlockQuote blockQuote) {
        LJIILJJIL(blockQuote);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LIZIZ(HtmlBlock htmlBlock) {
        LJIILJJIL(htmlBlock);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LIZJ(Image image) {
        LJIILJJIL(image);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LIZLLL(AbstractC2328581Fyf abstractC2328581Fyf) {
        LJIILJJIL(abstractC2328581Fyf);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJ(FencedCodeBlock fencedCodeBlock) {
        LJIILJJIL(fencedCodeBlock);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJFF(Text text) {
        LJIILJJIL(text);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJII(Code code) {
        LJIILJJIL(code);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIIIIZZ(BulletList bulletList) {
        LJIILJJIL(bulletList);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIIJJI(Link link) {
        LJIILJJIL(link);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIIL(SoftLineBreak softLineBreak) {
        LJIILJJIL(softLineBreak);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIILL(AbstractC2328571Fye abstractC2328571Fye) {
        LJIILJJIL(abstractC2328571Fye);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIJJ(HtmlInline htmlInline) {
        LJIILJJIL(htmlInline);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJIJJLI(StrongEmphasis strongEmphasis) {
        LJIILJJIL(strongEmphasis);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJ(C2328541Fyb c2328541Fyb) {
        LJIILJJIL(c2328541Fyb);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIFFI(C2328181Fy1 c2328181Fy1) {
        LJIILJJIL(c2328181Fy1);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJII(ThematicBreak thematicBreak) {
        LJIILJJIL(thematicBreak);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIII(Heading heading) {
        LJIILJJIL(heading);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIIJ(C2328561Fyd c2328561Fyd) {
        LJIILJJIL(c2328561Fyd);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIIJZLJL(OrderedList orderedList) {
        LJIILJJIL(orderedList);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIJ(Document document) {
        LJIILJJIL(document);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIJIIJI(Paragraph paragraph) {
        LJIILJJIL(paragraph);
    }

    @Override // X.InterfaceC2328501FyX
    public final void LJJIJIIJIL(Emphasis emphasis) {
        LJIILJJIL(emphasis);
    }

    public final void LJIILJJIL(Node node) {
        Node firstChild = node.getFirstChild();
        while (firstChild != null) {
            Node node2 = firstChild.LIZIZ;
            firstChild.LIZ(this);
            firstChild = node2;
        }
    }
}
