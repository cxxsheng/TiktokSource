package X;

import android.text.Spannable;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.MetricAffectingSpan;
import android.widget.TextView;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import io.noties.markwon.image.ImageProps;
import io.noties.markwon.image.ImageSize;
import io.noties.markwon.utils.ColorUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.BulletList;
import org.commonmark.node.Code;
import org.commonmark.node.Emphasis;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Heading;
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

/* renamed from: X.1EsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2299211EsO extends AbstractMarkwonPlugin {
    public final List<InterfaceC2299401Esh> LIZ = new ArrayList(0);
    public boolean LIZIZ;

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterSetText(TextView textView) {
        if (!this.LIZIZ && textView.getMovementMethod() == null) {
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
        SpanFactory spanFactory = new SpanFactory() { // from class: X.1EqA
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                return new C2297581Epl(markwonConfiguration.theme());
            }
        };
        builder.setFactory(StrongEmphasis.class, new SpanFactory() { // from class: X.1EqC
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                return new C2295881En1();
            }
        });
        builder.setFactory(Emphasis.class, new SpanFactory() { // from class: X.1Esf
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                return new C1878700ysb();
            }
        });
        builder.setFactory(BlockQuote.class, new C2297821Eq9(0, 0));
        builder.setFactory(Code.class, new SpanFactory() { // from class: X.1Ese
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                return new MetricAffectingSpan(markwonConfiguration.theme()) { // from class: X.1CSZ
                    public final MarkwonTheme a;

                    {
                        this.a = markwonTheme;
                    }

                    @Override // android.text.style.MetricAffectingSpan
                    public final void updateMeasureState(TextPaint textPaint) {
                        this.a.LIZIZ(textPaint);
                    }

                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        this.a.LIZIZ(textPaint);
                        int iApplyAlpha = this.a.LJIILJJIL;
                        if (iApplyAlpha == 0) {
                            iApplyAlpha = ColorUtils.applyAlpha(textPaint.getColor(), 25);
                        }
                        textPaint.bgColor = iApplyAlpha;
                    }
                };
            }
        });
        builder.setFactory(FencedCodeBlock.class, spanFactory);
        builder.setFactory(C2328561Fyd.class, spanFactory);
        builder.setFactory(ListItem.class, new C2298161Eqh());
        builder.setFactory(Heading.class, new SpanFactory() { // from class: X.1EqI
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                return new C2297611Epo(markwonConfiguration.theme(), CoreProps.LJFF.require(renderProps).intValue());
            }
        });
        builder.setFactory(Link.class, new C2298321Eqx());
        builder.setFactory(ThematicBreak.class, new SpanFactory() { // from class: X.1EqB
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                return new C2297621Epp(markwonConfiguration.theme());
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
        C2299781EtJ c2299781EtJ = (C2299781EtJ) interfaceC2298631ErS;
        c2299781EtJ.LIZ(Text.class, new InterfaceC2299951Eta<Text>() { // from class: X.1EsQ
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                String str = ((Text) node).LIZLLL;
                interfaceC2299621Et3.builder().LIZJ(str);
                if (!((ArrayList) this.LIZ.LIZ).isEmpty()) {
                    int length = interfaceC2299621Et3.length() - str.length();
                    Iterator it = ((ArrayList) this.LIZ.LIZ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC2299401Esh) it.next()).LIZ(interfaceC2299621Et3, str, length);
                    }
                }
            }
        });
        c2299781EtJ.LIZ(StrongEmphasis.class, new InterfaceC2299951Eta<StrongEmphasis>() { // from class: X.1EsZ
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(node);
                interfaceC2299621Et3.LJIIZILJ(node, length);
            }
        });
        c2299781EtJ.LIZ(Emphasis.class, new InterfaceC2299951Eta<Emphasis>() { // from class: X.1Esa
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(node);
                interfaceC2299621Et3.LJIIZILJ(node, length);
            }
        });
        c2299781EtJ.LIZ(BlockQuote.class, new InterfaceC2299951Eta<BlockQuote>() { // from class: X.1EsX
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.LJJIIZ(node);
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(node);
                interfaceC2299621Et3.LJIIZILJ(node, length);
                interfaceC2299621Et3.LJIL(node);
            }
        });
        c2299781EtJ.LIZ(Code.class, new InterfaceC2299951Eta<Code>() { // from class: X.1EsS
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                Code code = (Code) node;
                int length = interfaceC2299621Et3.length();
                C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                c2299081EsBBuilder.a.append((char) 160);
                c2299081EsBBuilder.a.append(code.LIZLLL);
                c2299081EsBBuilder.LIZ((char) 160);
                interfaceC2299621Et3.LJIIZILJ(code, length);
            }
        });
        c2299781EtJ.LIZ(FencedCodeBlock.class, new InterfaceC2299951Eta<FencedCodeBlock>() { // from class: X.1Esb
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                FencedCodeBlock fencedCodeBlock = (FencedCodeBlock) node;
                C2299211EsO.LIZ(interfaceC2299621Et3, fencedCodeBlock.LJI, fencedCodeBlock.LJII, fencedCodeBlock);
            }
        });
        c2299781EtJ.LIZ(C2328561Fyd.class, new InterfaceC2299951Eta<C2328561Fyd>() { // from class: X.1Esc
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                C2328561Fyd c2328561Fyd = (C2328561Fyd) node;
                C2299211EsO.LIZ(interfaceC2299621Et3, null, c2328561Fyd.LIZLLL, c2328561Fyd);
            }
        });
        c2299781EtJ.LIZ(Image.class, new InterfaceC2299951Eta<Image>() { // from class: X.1Et8
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                Image image = (Image) node;
                SpanFactory spanFactoryLIZ = ((C2299831EtO) interfaceC2299621Et3.LJJIIZI().LJFF).LIZ(Image.class);
                if (spanFactoryLIZ == null) {
                    interfaceC2299621Et3.LJIILJJIL(image);
                    return;
                }
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(image);
                if (length == interfaceC2299621Et3.length()) {
                    interfaceC2299621Et3.builder().LIZ((char) 65532);
                }
                MarkwonConfiguration markwonConfigurationLJJIIZI = interfaceC2299621Et3.LJJIIZI();
                boolean z = image.LIZ instanceof Link;
                C1GA6 c1ga6 = markwonConfigurationLJJIIZI.LIZLLL;
                String str = image.LIZLLL;
                c1ga6.getClass();
                RenderProps renderPropsLJJI = interfaceC2299621Et3.LJJI();
                Prop<String> prop = ImageProps.DESTINATION;
                prop.getClass();
                renderPropsLJJI.LIZJ(prop, str);
                Prop<Boolean> prop2 = ImageProps.REPLACEMENT_TEXT_IS_LINK;
                Boolean boolValueOf = Boolean.valueOf(z);
                prop2.getClass();
                renderPropsLJJI.LIZJ(prop2, boolValueOf);
                Prop<ImageSize> prop3 = ImageProps.IMAGE_SIZE;
                prop3.getClass();
                renderPropsLJJI.LIZJ(prop3, null);
                interfaceC2299621Et3.LJI(length, spanFactoryLIZ.getSpans(markwonConfigurationLJJIIZI, renderPropsLJJI));
            }
        });
        c2299781EtJ.LIZ(BulletList.class, new InterfaceC2299951Eta<Node>() { // from class: X.1EsW
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.LJJIIZ(node);
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(node);
                interfaceC2299621Et3.LJIIZILJ(node, length);
                interfaceC2299621Et3.LJIL(node);
            }
        });
        c2299781EtJ.LIZ(OrderedList.class, new InterfaceC2299951Eta<Node>() { // from class: X.1EsW
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.LJJIIZ(node);
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(node);
                interfaceC2299621Et3.LJIIZILJ(node, length);
                interfaceC2299621Et3.LJIL(node);
            }
        });
        c2299781EtJ.LIZ(ListItem.class, new InterfaceC2299951Eta<ListItem>() { // from class: X.1EsH
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                boolean z;
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(node);
                AbstractC2328551Fyc abstractC2328551Fyc = (AbstractC2328551Fyc) node.LIZ;
                int i = 0;
                if (((HashMap) node.LIZJ).get("start_self") == null) {
                    z = true;
                } else {
                    z = false;
                }
                interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LJ, Boolean.valueOf(z));
                if (abstractC2328551Fyc instanceof OrderedList) {
                    OrderedList orderedList = (OrderedList) abstractC2328551Fyc;
                    int startNumber = orderedList.getStartNumber();
                    interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LIZ, CoreProps.ListItemType.ORDERED);
                    interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LIZLLL, Integer.valueOf(startNumber));
                    orderedList.setStartNumber(orderedList.getStartNumber() + 1);
                } else {
                    interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LIZ, CoreProps.ListItemType.BULLET);
                    Prop<Integer> prop = CoreProps.LIZIZ;
                    RenderProps renderPropsLJJI = interfaceC2299621Et3.LJJI();
                    for (Node nodeLIZIZ = node.LIZIZ(); nodeLIZIZ != null; nodeLIZIZ = nodeLIZIZ.LIZIZ()) {
                        if (nodeLIZIZ instanceof ListItem) {
                            i++;
                        }
                    }
                    renderPropsLJJI.LIZJ(prop, Integer.valueOf(i));
                }
                interfaceC2299621Et3.LJIIZILJ(node, length);
                if (interfaceC2299621Et3.LJIJI(node)) {
                    interfaceC2299621Et3.LJIJ();
                }
            }
        });
        c2299781EtJ.LIZ(ThematicBreak.class, new InterfaceC2299951Eta<ThematicBreak>() { // from class: X.1EsT
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.LJJIIZ(node);
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.builder().LIZ((char) 160);
                interfaceC2299621Et3.LJIIZILJ(node, length);
                interfaceC2299621Et3.LJIL(node);
            }
        });
        c2299781EtJ.LIZ(Heading.class, new InterfaceC2299951Eta<Heading>() { // from class: X.1EsA
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                Heading heading = (Heading) node;
                interfaceC2299621Et3.LJJIIZ(heading);
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(heading);
                interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LJFF, Integer.valueOf(heading.LIZLLL));
                interfaceC2299621Et3.LJIIZILJ(heading, length);
                interfaceC2299621Et3.LJIL(heading);
            }
        });
        c2299781EtJ.LIZ(SoftLineBreak.class, new InterfaceC2299951Eta<SoftLineBreak>() { // from class: X.1EsY
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.builder().LIZ(' ');
            }
        });
        c2299781EtJ.LIZ(C2328181Fy1.class, new InterfaceC2299951Eta<C2328181Fy1>() { // from class: X.1Esd
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                interfaceC2299621Et3.LJIJ();
            }
        });
        c2299781EtJ.LIZ(Paragraph.class, new InterfaceC2299951Eta<Paragraph>() { // from class: X.1EsN
            /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0055 A[PHI: r4
              0x0055: PHI (r4v1 boolean) = (r4v0 boolean), (r4v3 boolean) binds: [B:20:0x0052, B:8:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.InterfaceC2299951Eta
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(org.commonmark.node.Node r7, X.InterfaceC2299621Et3 r8) {
                /*
                    r6 = this;
                    org.commonmark.node.Node r2 = r7.LIZ
                    r5 = 0
                    if (r2 == 0) goto L51
                    org.commonmark.node.Node r1 = r2.LIZ
                    X.1Fyc r1 = (X.AbstractC2328551Fyc) r1
                    boolean r0 = r1 instanceof X.AbstractC2328601Fyh
                    if (r0 == 0) goto L51
                    X.1Fyh r1 = (X.AbstractC2328601Fyh) r1
                    boolean r4 = r1.LIZLLL
                L11:
                    org.commonmark.node.Node r1 = r2.LIZ
                    X.1Fyc r1 = (X.AbstractC2328551Fyc) r1
                    boolean r0 = r1 instanceof X.AbstractC2328601Fyh
                    if (r0 == 0) goto L55
                    X.1Fyh r1 = (X.AbstractC2328601Fyh) r1
                    boolean r0 = r1.LIZLLL
                    r0 = r0 ^ 1
                L1f:
                    if (r4 != 0) goto L2f
                    if (r0 == 0) goto L4c
                    io.noties.markwon.MarkwonConfiguration r0 = r8.LJJIIZI()
                    io.noties.markwon.core.MarkwonTheme r0 = r0.theme()
                    boolean r0 = r0.LJJII
                    if (r0 == 0) goto L4c
                L2f:
                    int r3 = r8.length()
                    r8.LJIILJJIL(r7)
                    io.noties.markwon.Prop<java.lang.Boolean> r2 = io.noties.markwon.core.CoreProps.LJIIIIZZ
                    io.noties.markwon.RenderProps r1 = r8.LJJI()
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                    r1.LIZJ(r2, r0)
                    r8.LJIIZILJ(r7, r3)
                    if (r5 == 0) goto L4b
                    r8.LJIL(r7)
                L4b:
                    return
                L4c:
                    r5 = 1
                    r8.LJJIIZ(r7)
                    goto L2f
                L51:
                    r4 = 0
                    if (r2 == 0) goto L55
                    goto L11
                L55:
                    r0 = 0
                    goto L1f
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2299201EsN.LIZ(org.commonmark.node.Node, X.1Et3):void");
            }
        });
        c2299781EtJ.LIZ(Link.class, new InterfaceC2299951Eta<Link>() { // from class: X.1Es7
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                Link link = (Link) node;
                int length = interfaceC2299621Et3.length();
                interfaceC2299621Et3.LJIILJJIL(link);
                String str = link.LIZLLL;
                interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LJI, str);
                interfaceC2299621Et3.LJIIZILJ(link, length);
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void beforeSetText(TextView textView, Spanned spanned) {
        C2297741Eq1[] c2297741Eq1Arr;
        if ((spanned instanceof Spanned) && (c2297741Eq1Arr = (C2297741Eq1[]) spanned.getSpans(0, spanned.length(), C2297741Eq1.class)) != null) {
            TextPaint paint = textView.getPaint();
            for (C2297741Eq1 c2297741Eq1 : c2297741Eq1Arr) {
                c2297741Eq1.d = (int) (paint.measureText(c2297741Eq1.b) + 0.5f);
            }
        }
        if (spanned instanceof Spannable) {
            Spannable spannable = (Spannable) spanned;
            C2295871En0[] c2295871En0Arr = (C2295871En0[]) spannable.getSpans(0, spannable.length(), C2295871En0.class);
            if (c2295871En0Arr != null) {
                for (C2295871En0 c2295871En0 : c2295871En0Arr) {
                    spannable.removeSpan(c2295871En0);
                }
            }
            spannable.setSpan(new C2295871En0(textView), 0, spannable.length(), 18);
        }
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void afterRender(TextView textView, Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
        MarkwonTheme markwonThemeTheme = interfaceC2299621Et3.LJJIIZI().theme();
        float f = markwonThemeTheme.LJIIIIZZ;
        if (f != 1.0f || markwonThemeTheme.LJIIIZ != 1.0f) {
            interfaceC2299621Et3.LJI(0, new C0XJF(f, markwonThemeTheme.LJIIIZ));
        }
        super.afterRender(textView, node, interfaceC2299621Et3);
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
        MarkwonTheme markwonThemeTheme = interfaceC2299621Et3.LJJIIZI().theme();
        float f = markwonThemeTheme.LJIIIIZZ;
        if (f != 1.0f || markwonThemeTheme.LJIIIZ != 1.0f) {
            interfaceC2299621Et3.LJI(0, new C0XJF(f, markwonThemeTheme.LJIIIZ));
        }
        super.afterRender(charSequence, node, interfaceC2299621Et3);
    }

    public static void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, String str, String str2, Node node) {
        interfaceC2299621Et3.LJJIIZ(node);
        int length = interfaceC2299621Et3.length();
        C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
        c2299081EsBBuilder.a.append((char) 160);
        c2299081EsBBuilder.a.append('\n');
        c2299081EsBBuilder.LIZIZ(interfaceC2299621Et3.LJJIIZI().LIZIZ.LIZ(str, str2));
        interfaceC2299621Et3.LJIJ();
        interfaceC2299621Et3.builder().LIZ((char) 160);
        interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LJIIJ, str);
        interfaceC2299621Et3.LJIIZILJ(node, length);
        interfaceC2299621Et3.LJIL(node);
    }
}
