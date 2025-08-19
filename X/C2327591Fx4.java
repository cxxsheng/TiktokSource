package X;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.text.style.StrikethroughSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.commonmark.ext.gfm.strikethrough.Strikethrough;
import org.commonmark.node.BlockQuote;
import org.commonmark.node.Emphasis;
import org.commonmark.node.Heading;
import org.commonmark.node.HtmlBlock;
import org.commonmark.node.HtmlInline;
import org.commonmark.node.ListItem;
import org.commonmark.node.Node;
import org.commonmark.node.StrongEmphasis;

/* renamed from: X.1Fx4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327591Fx4 extends AbstractMarkwonPlugin {
    public C2327601Fx5 LIZJ;
    public AbstractC2327761FxL LIZLLL;
    public final C2327521Fwx LJ = new C2327521Fwx();
    public final C2327741FxJ LIZ = new C2327741FxJ();
    public final C2327201FwR LIZIZ = new C2327201FwR();

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(InterfaceC2298631ErS interfaceC2298631ErS) {
        C2299781EtJ c2299781EtJ = (C2299781EtJ) interfaceC2298631ErS;
        c2299781EtJ.LIZ(HtmlBlock.class, new InterfaceC2299951Eta<HtmlBlock>() { // from class: X.1Fwm
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                this.LIZ.LIZIZ(interfaceC2299621Et3, ((HtmlBlock) node).getLiteral());
            }
        });
        c2299781EtJ.LIZ(HtmlInline.class, new InterfaceC2299951Eta<HtmlInline>() { // from class: X.1Fwn
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
                this.LIZ.LIZIZ(interfaceC2299621Et3, ((HtmlInline) node).LIZLLL);
            }
        });
    }

    public final void LIZ(AbstractC2327651FxA abstractC2327651FxA) {
        C2327201FwR c2327201FwR = this.LIZIZ;
        if (!c2327201FwR.LIZLLL) {
            Iterator<String> it = abstractC2327651FxA.LIZJ().iterator();
            while (it.hasNext()) {
                ((HashMap) c2327201FwR.LIZ).put(it.next(), abstractC2327651FxA);
            }
            return;
        }
        throw new IllegalStateException("Builder has been already built");
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1Fwu] */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.1FxM] */
    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureConfiguration(MarkwonConfiguration.Builder builder) {
        AbstractC2327761FxL c2327621Fx7;
        C2327741FxJ c2327741FxJ = this.LIZ;
        this.LIZIZ.getClass();
        C2327201FwR c2327201FwR = this.LIZIZ;
        final C2327481Fwt c2327481Fwt = new C2327481Fwt(new AbstractC2327501Fwv() { // from class: X.1Fwu
        });
        c2327201FwR.LIZ(new AbstractC2327581Fx3(c2327481Fwt) { // from class: X.1Fwr
            public final InterfaceC2327511Fww LIZ;

            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Collections.singleton("img");
            }

            {
                this.LIZ = c2327481Fwt;
            }

            /* JADX WARN: Code restructure failed: missing block: B:30:0x00d3, code lost:
            
                if (r1 != null) goto L23;
             */
            @Override // X.AbstractC2327581Fx3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LJ(io.noties.markwon.MarkwonConfiguration r13, io.noties.markwon.RenderProps r14, X.InterfaceC2327701FxF r15) throws java.lang.NumberFormatException {
                /*
                    r12 = this;
                    java.util.Map r1 = r15.LIZLLL()
                    java.lang.String r0 = "src"
                    java.lang.Object r6 = r1.get(r0)
                    java.lang.String r6 = (java.lang.String) r6
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    r5 = 0
                    if (r0 == 0) goto L1c
                    io.noties.markwon.core.MarkwonTheme r0 = r13.theme()
                    boolean r0 = r0.LJJIFFI
                    if (r0 != 0) goto L1c
                    return r5
                L1c:
                    io.noties.markwon.MarkwonSpansFactory r1 = r13.LJFF
                    java.lang.Class<org.commonmark.node.Image> r0 = org.commonmark.node.Image.class
                    X.1EtO r1 = (X.C2299831EtO) r1
                    io.noties.markwon.SpanFactory r2 = r1.LIZ(r0)
                    if (r2 != 0) goto L29
                    return r5
                L29:
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 != 0) goto Lf8
                    X.1GA6 r0 = r13.LIZLLL
                    r0.getClass()
                L34:
                    X.1Fww r3 = r12.LIZ
                    java.util.Map r8 = r15.LIZLLL()
                    X.1Fwt r3 = (X.C2327481Fwt) r3
                    r3.getClass()
                    java.lang.String r0 = "style"
                    java.lang.Object r1 = r8.get(r0)
                    java.lang.String r1 = (java.lang.String) r1
                    boolean r0 = android.text.TextUtils.isEmpty(r1)
                    java.lang.String r7 = "height"
                    java.lang.String r9 = "width"
                    if (r0 != 0) goto Ld6
                    X.1Fwv r0 = r3.LIZ
                    r0.getClass()
                    X.1FwW r0 = new X.1FwW
                    r0.<init>(r1)
                    X.1FwV r4 = new X.1FwV
                    r4.<init>(r0)
                    r3 = r5
                    r1 = r5
                L62:
                    boolean r0 = r4.hasNext()
                    if (r0 == 0) goto Ld1
                    java.lang.Object r11 = r4.next()
                    X.1FwU r11 = (X.C2327231FwU) r11
                    java.lang.String r10 = r11.LIZ
                    boolean r0 = r9.equals(r10)
                    if (r0 == 0) goto Lc4
                    java.lang.String r0 = r11.LIZIZ
                    io.noties.markwon.image.ImageSize$Dimension r3 = X.C2327481Fwt.LIZ(r0)
                L7c:
                    if (r3 == 0) goto L62
                    if (r1 == 0) goto L62
                L80:
                    io.noties.markwon.image.ImageSize r5 = new io.noties.markwon.image.ImageSize
                    r5.<init>(r3, r1)
                L85:
                    io.noties.markwon.Prop<java.lang.String> r0 = io.noties.markwon.image.ImageProps.DESTINATION
                    r0.getClass()
                    r14.LIZJ(r0, r6)
                    io.noties.markwon.Prop<io.noties.markwon.image.ImageSize> r0 = io.noties.markwon.image.ImageProps.IMAGE_SIZE
                    r0.getClass()
                    r14.LIZJ(r0, r5)
                    io.noties.markwon.Prop<java.lang.Boolean> r1 = io.noties.markwon.image.ImageProps.REPLACEMENT_TEXT_IS_LINK
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r1.getClass()
                    r14.LIZJ(r1, r0)
                    io.noties.markwon.Prop<java.lang.Integer> r1 = io.noties.markwon.image.ImageProps.IMAGE_START_INDEX
                    int r0 = r15.start()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r1.getClass()
                    r14.LIZJ(r1, r0)
                    io.noties.markwon.Prop<java.lang.Integer> r1 = io.noties.markwon.image.ImageProps.IMAGE_END_INDEX
                    int r0 = r15.end()
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    r1.getClass()
                    r14.LIZJ(r1, r0)
                    java.lang.Object r0 = r2.getSpans(r13, r14)
                    return r0
                Lc4:
                    boolean r0 = r7.equals(r10)
                    if (r0 == 0) goto L7c
                    java.lang.String r0 = r11.LIZIZ
                    io.noties.markwon.image.ImageSize$Dimension r1 = X.C2327481Fwt.LIZ(r0)
                    goto L7c
                Ld1:
                    if (r3 == 0) goto Ld7
                    if (r1 == 0) goto Le3
                    goto L80
                Ld6:
                    r1 = r5
                Ld7:
                    java.lang.Object r0 = r8.get(r9)
                    java.lang.String r0 = (java.lang.String) r0
                    io.noties.markwon.image.ImageSize$Dimension r3 = X.C2327481Fwt.LIZ(r0)
                    if (r1 != 0) goto Led
                Le3:
                    java.lang.Object r0 = r8.get(r7)
                    java.lang.String r0 = (java.lang.String) r0
                    io.noties.markwon.image.ImageSize$Dimension r1 = X.C2327481Fwt.LIZ(r0)
                Led:
                    if (r3 != 0) goto Lf2
                    if (r1 != 0) goto Lf2
                    goto L85
                Lf2:
                    io.noties.markwon.image.ImageSize r5 = new io.noties.markwon.image.ImageSize
                    r5.<init>(r3, r1)
                    goto L85
                Lf8:
                    java.lang.String r6 = ""
                    goto L34
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2327461Fwr.LJ(io.noties.markwon.MarkwonConfiguration, io.noties.markwon.RenderProps, X.1FxF):java.lang.Object");
            }
        });
        this.LIZIZ.LIZ(new C2327471Fws());
        this.LIZIZ.LIZ(new AbstractC2327651FxA() { // from class: X.1Fx1
            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Collections.singleton("blockquote");
            }

            @Override // X.AbstractC2327651FxA
            public final void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, C2327621Fx7 c2327621Fx72, InterfaceC2327701FxF interfaceC2327701FxF) {
                if (interfaceC2327701FxF.LIZ()) {
                    AbstractC2327651FxA.LIZLLL(interfaceC2299621Et3, c2327621Fx72, interfaceC2327701FxF.LIZJ());
                }
                MarkwonConfiguration markwonConfigurationLJJIIZI = interfaceC2299621Et3.LJJIIZI();
                SpanFactory spanFactoryLIZ = ((C2299831EtO) markwonConfigurationLJJIIZI.LJFF).LIZ(BlockQuote.class);
                if (spanFactoryLIZ != null) {
                    C2299081EsB.LJFF(interfaceC2299621Et3.builder(), spanFactoryLIZ.getSpans(markwonConfigurationLJJIIZI, interfaceC2299621Et3.LJJI()), interfaceC2327701FxF.start(), interfaceC2327701FxF.end());
                }
            }
        });
        this.LIZIZ.LIZ(new AbstractC2327581Fx3() { // from class: X.1FxH
            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Collections.singleton("sub");
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, InterfaceC2327701FxF interfaceC2327701FxF) {
                return new MetricAffectingSpan() { // from class: X.0FWb
                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        textPaint.setTextSize(textPaint.getTextSize() * 0.75f);
                        textPaint.baselineShift -= (int) (textPaint.ascent() / 2.0f);
                    }

                    @Override // android.text.style.MetricAffectingSpan
                    public final void updateMeasureState(TextPaint textPaint) {
                        textPaint.setTextSize(textPaint.getTextSize() * 0.75f);
                        textPaint.baselineShift -= (int) (textPaint.ascent() / 2.0f);
                    }
                };
            }
        });
        this.LIZIZ.LIZ(new AbstractC2327581Fx3() { // from class: X.1FxI
            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Collections.singleton("sup");
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, InterfaceC2327701FxF interfaceC2327701FxF) {
                return new MetricAffectingSpan() { // from class: X.0FWc
                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint textPaint) {
                        textPaint.setTextSize(textPaint.getTextSize() * 0.75f);
                        textPaint.baselineShift += (int) (textPaint.ascent() / 2.0f);
                    }

                    @Override // android.text.style.MetricAffectingSpan
                    public final void updateMeasureState(TextPaint textPaint) {
                        textPaint.setTextSize(textPaint.getTextSize() * 0.75f);
                        textPaint.baselineShift += (int) (textPaint.ascent() / 2.0f);
                    }
                };
            }
        });
        this.LIZIZ.LIZ(new AbstractC2327581Fx3() { // from class: X.1FxB
            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Arrays.asList("b", "strong");
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, InterfaceC2327701FxF interfaceC2327701FxF) {
                SpanFactory spanFactoryLIZ = ((C2299831EtO) markwonConfiguration.LJFF).LIZ(StrongEmphasis.class);
                if (spanFactoryLIZ == null) {
                    return null;
                }
                return spanFactoryLIZ.getSpans(markwonConfiguration, renderProps);
            }
        });
        this.LIZIZ.LIZ(new AbstractC2327651FxA() { // from class: X.1Fwz
            public static final boolean LIZ;

            static {
                boolean z;
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("org.commonmark.ext.gfm.strikethrough.Strikethrough");
                    z = true;
                } catch (Throwable unused) {
                    z = false;
                }
                LIZ = z;
            }

            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Arrays.asList("s", "del");
            }

            @Override // X.AbstractC2327651FxA
            public final void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, C2327621Fx7 c2327621Fx72, InterfaceC2327701FxF interfaceC2327701FxF) {
                Object strikethroughSpan;
                if (interfaceC2327701FxF.LIZ()) {
                    AbstractC2327651FxA.LIZLLL(interfaceC2299621Et3, c2327621Fx72, interfaceC2327701FxF.LIZJ());
                }
                C2299081EsB c2299081EsBBuilder = interfaceC2299621Et3.builder();
                if (LIZ) {
                    MarkwonConfiguration markwonConfigurationLJJIIZI = interfaceC2299621Et3.LJJIIZI();
                    SpanFactory spanFactoryLIZ = ((C2299831EtO) markwonConfigurationLJJIIZI.LJFF).LIZ(Strikethrough.class);
                    if (spanFactoryLIZ == null) {
                        strikethroughSpan = null;
                    } else {
                        strikethroughSpan = spanFactoryLIZ.getSpans(markwonConfigurationLJJIIZI, interfaceC2299621Et3.LJJI());
                    }
                } else {
                    strikethroughSpan = new StrikethroughSpan();
                }
                C2299081EsB.LJFF(c2299081EsBBuilder, strikethroughSpan, interfaceC2327701FxF.start(), interfaceC2327701FxF.end());
            }
        });
        this.LIZIZ.LIZ(new C2327531Fwy());
        this.LIZIZ.LIZ(new AbstractC2327651FxA() { // from class: X.1Fx0
            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Arrays.asList("ol", "ul");
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2327651FxA
            public final void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, C2327621Fx7 c2327621Fx72, InterfaceC2327701FxF interfaceC2327701FxF) {
                if (!interfaceC2327701FxF.LIZ()) {
                    return;
                }
                InterfaceC2327751FxK interfaceC2327751FxKLIZJ = interfaceC2327701FxF.LIZJ();
                boolean zEquals = "ol".equals(interfaceC2327751FxKLIZJ.name());
                boolean zEquals2 = "ul".equals(interfaceC2327751FxKLIZJ.name());
                if (!zEquals && !zEquals2) {
                    return;
                }
                MarkwonConfiguration markwonConfigurationLJJIIZI = interfaceC2299621Et3.LJJIIZI();
                RenderProps renderPropsLJJI = interfaceC2299621Et3.LJJI();
                SpanFactory spanFactoryLIZ = ((C2299831EtO) markwonConfigurationLJJIIZI.LJFF).LIZ(ListItem.class);
                int i = 0;
                C2327611Fx6 c2327611Fx6Parent = interfaceC2327751FxKLIZJ;
                while (true) {
                    c2327611Fx6Parent = c2327611Fx6Parent.parent();
                    if (c2327611Fx6Parent == 0) {
                        break;
                    } else if ("ul".equals(c2327611Fx6Parent.LIZ) || "ol".equals(c2327611Fx6Parent.LIZ)) {
                        i++;
                    }
                }
                int i2 = 1;
                for (InterfaceC2327751FxK interfaceC2327751FxK : interfaceC2327751FxKLIZJ.children()) {
                    AbstractC2327651FxA.LIZLLL(interfaceC2299621Et3, c2327621Fx72, interfaceC2327751FxK);
                    if (spanFactoryLIZ != null && "li".equals(interfaceC2327751FxK.name())) {
                        interfaceC2299621Et3.LJJI().LIZJ(CoreProps.LJ, Boolean.TRUE);
                        if (zEquals) {
                            renderPropsLJJI.LIZJ(CoreProps.LIZ, CoreProps.ListItemType.ORDERED);
                            renderPropsLJJI.LIZJ(CoreProps.LIZLLL, Integer.valueOf(i2));
                            renderPropsLJJI.LIZJ(CoreProps.LIZIZ, Integer.valueOf(i));
                            i2++;
                        } else {
                            renderPropsLJJI.LIZJ(CoreProps.LIZ, CoreProps.ListItemType.BULLET);
                            renderPropsLJJI.LIZJ(CoreProps.LIZIZ, Integer.valueOf(i));
                        }
                        C2299081EsB.LJFF(interfaceC2299621Et3.builder(), spanFactoryLIZ.getSpans(markwonConfigurationLJJIIZI, renderPropsLJJI), interfaceC2327751FxK.start(), interfaceC2327751FxK.end());
                    }
                }
            }
        });
        this.LIZIZ.LIZ(new AbstractC2327581Fx3() { // from class: X.1Fx8
            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Arrays.asList("i", "em", "cite", "dfn");
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, InterfaceC2327701FxF interfaceC2327701FxF) {
                SpanFactory spanFactoryLIZ = ((C2299831EtO) markwonConfiguration.LJFF).LIZ(Emphasis.class);
                if (spanFactoryLIZ == null) {
                    return null;
                }
                return spanFactoryLIZ.getSpans(markwonConfiguration, renderProps);
            }
        });
        this.LIZIZ.LIZ(new AbstractC2327581Fx3() { // from class: X.1Fx2
            @Override // X.AbstractC2327651FxA
            public final Collection<String> LIZJ() {
                return Arrays.asList("h1", "h2", "h3", "h4", "h5", "h6");
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration markwonConfiguration, RenderProps renderProps, InterfaceC2327701FxF interfaceC2327701FxF) throws NumberFormatException {
                int i;
                SpanFactory spanFactoryLIZ = ((C2299831EtO) markwonConfiguration.LJFF).LIZ(Heading.class);
                if (spanFactoryLIZ == null) {
                    return null;
                }
                try {
                    i = Integer.parseInt(interfaceC2327701FxF.name().substring(1));
                } catch (NumberFormatException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    i = 0;
                }
                if (i < 1 || i > 6) {
                    return null;
                }
                renderProps.LIZJ(CoreProps.LJFF, Integer.valueOf(i));
                return spanFactoryLIZ.getSpans(markwonConfiguration, renderProps);
            }
        });
        C2327201FwR c2327201FwR2 = this.LIZIZ;
        if (!c2327201FwR2.LIZLLL) {
            c2327201FwR2.LIZLLL = true;
            Map<String, AbstractC2327651FxA> mapUnmodifiableMap = Collections.unmodifiableMap(c2327201FwR2.LIZ);
            C2327521Fwx c2327521Fwx = this.LJ;
            C2327201FwR c2327201FwR3 = this.LIZIZ;
            this.LIZJ = new C2327601Fx5(c2327521Fwx, mapUnmodifiableMap, new AbstractC2327781FxN() { // from class: X.1FxM
            }, c2327201FwR3.LIZIZ, c2327201FwR3.LIZJ);
            if (!c2327741FxJ.LIZIZ) {
                c2327741FxJ.LIZ = mapUnmodifiableMap;
                c2327741FxJ.LIZIZ = true;
                if (mapUnmodifiableMap.size() > 0) {
                    c2327621Fx7 = new C2327621Fx7(c2327741FxJ.LIZ);
                } else {
                    c2327621Fx7 = new AbstractC2327761FxL() { // from class: X.1FxG
                        @Override // X.AbstractC2327761FxL
                        public final void LIZ(InterfaceC2299621Et3 interfaceC2299621Et3, C2327601Fx5 c2327601Fx5) {
                            ((ArrayList) c2327601Fx5.LJFF).clear();
                            c2327601Fx5.LJI = new C2327611Fx6("", 0, Collections.emptyMap(), null);
                        }
                    };
                }
                this.LIZLLL = c2327621Fx7;
                return;
            }
            throw new IllegalStateException("Builder has been already built");
        }
        throw new IllegalStateException("Builder has been already built");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZIZ(X.InterfaceC2299621Et3 r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2327591Fx4.LIZIZ(X.1Et3, java.lang.String):void");
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterRender(TextView textView, Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
        AbstractC2327761FxL abstractC2327761FxL = this.LIZLLL;
        if (abstractC2327761FxL != null) {
            abstractC2327761FxL.LIZ(interfaceC2299621Et3, this.LIZJ);
            return;
        }
        throw new IllegalStateException("Unexpected state, html-renderer is not defined");
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 interfaceC2299621Et3) {
        AbstractC2327761FxL abstractC2327761FxL = this.LIZLLL;
        if (abstractC2327761FxL != null) {
            abstractC2327761FxL.LIZ(interfaceC2299621Et3, this.LIZJ);
            return;
        }
        throw new IllegalStateException("Unexpected state, html-renderer is not defined");
    }
}
