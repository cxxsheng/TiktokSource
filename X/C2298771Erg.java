package X;

import com.bytedance.im.core.model.Message;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.core.CoreProps;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Link;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1Erg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298771Erg extends AbstractMarkwonPlugin {
    public static final Prop<String> LIZIZ = new Prop<>("link-msg-id");
    public static final Prop<Map<String, String>> LIZJ = new Prop<>("link-mob-extra");
    public final Message LIZ;

    public C2298771Erg(Message message) {
        this.LIZ = message;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setFactory(Link.class, new C2298321Eqx() { // from class: X.1Er0
            /* JADX WARN: Removed duplicated region for block: B:21:0x0077  */
            @Override // X.C2298321Eqx, io.noties.markwon.SpanFactory
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object getSpans(io.noties.markwon.MarkwonConfiguration r12, io.noties.markwon.RenderProps r13) {
                /*
                    r11 = this;
                    java.lang.String r5 = "1"
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "gspa8"
                    java.lang.String r1 = "c.s.a.u.aw.i.bu.cha.msgcell.vh.ai.mar4.IMLinkSpanFactory"
                    java.lang.String r0 = "configuration"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "props"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    io.noties.markwon.Prop<java.lang.String> r0 = io.noties.markwon.core.CoreProps.LJI
                    java.lang.Object r8 = r0.require(r13)
                    java.lang.String r0 = "require(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
                    java.lang.String r8 = (java.lang.String) r8
                    r10 = 0
                    io.noties.markwon.Prop<java.lang.String> r0 = X.C2299221EsP.LIZJ     // Catch: java.lang.Exception -> L29
                    java.lang.Object r7 = r0.require(r13)     // Catch: java.lang.Exception -> L29
                    java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Exception -> L29
                    goto L2e
                L29:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r3, r5)
                    r7 = r10
                L2e:
                    io.noties.markwon.Prop<java.lang.String> r0 = X.C2298771Erg.LIZIZ     // Catch: java.lang.Exception -> L37
                    java.lang.Object r0 = r0.require(r13)     // Catch: java.lang.Exception -> L37
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Exception -> L37
                    goto L3d
                L37:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r3, r5)
                    java.lang.String r0 = ""
                L3d:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    io.noties.markwon.Prop<java.util.Map<java.lang.String, java.lang.String>> r0 = X.C2298771Erg.LIZJ     // Catch: java.lang.Exception -> L49
                    java.lang.Object r4 = r0.require(r13)     // Catch: java.lang.Exception -> L49
                    java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Exception -> L49
                    goto L4e
                L49:
                    r0 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r2, r3, r5)
                    r4 = r10
                L4e:
                    r5 = 0
                    if (r7 == 0) goto L77
                    kotlin.text.Regex r1 = new kotlin.text.Regex
                    java.lang.String r0 = "^\\[\\d{1,2}\\]$"
                    r1.<init>(r0)
                    boolean r1 = r1.matches(r7)
                    r0 = 1
                    if (r1 != r0) goto L77
                L5f:
                    java.lang.String r3 = "linkResolver(...)"
                    java.lang.String r2 = "theme(...)"
                    if (r0 == 0) goto L79
                    io.noties.markwon.core.spans.CustomCitationSpan r5 = new io.noties.markwon.core.spans.CustomCitationSpan
                    io.noties.markwon.core.MarkwonTheme r6 = r12.theme()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r2)
                    X.1Eqe r9 = r12.LIZJ
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r3)
                    r5.<init>(r6, r7, r8, r9, r10)
                    return r5
                L77:
                    r0 = 0
                    goto L5f
                L79:
                    java.lang.String r1 = "mention://"
                    r0 = 2
                    boolean r0 = kotlin.text.StringsKt.startsWith$default(r8, r1, r5, r0, r10)
                    if (r0 == 0) goto L88
                    io.noties.markwon.core.spans.CustomMentionSpan r5 = new io.noties.markwon.core.spans.CustomMentionSpan
                    r5.<init>()
                    return r5
                L88:
                    io.noties.markwon.core.spans.CustomLinkSpan r5 = new io.noties.markwon.core.spans.CustomLinkSpan
                    io.noties.markwon.core.MarkwonTheme r1 = r12.theme()
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                    X.1Eqe r0 = r12.LIZJ
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
                    r5.<init>(r1, r8, r0)
                    Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
                    r0 = 2432(0x980, float:3.408E-42)
                    r1.<init>(r4, r0)
                    r5.e = r1
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2298351Er0.getSpans(io.noties.markwon.MarkwonConfiguration, io.noties.markwon.RenderProps):java.lang.Object");
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureVisitor(InterfaceC2298631ErS builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        super.configureVisitor(builder);
        ((C2299781EtJ) builder).LIZ(Link.class, new InterfaceC2299951Eta() { // from class: X.1Es5
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 visitor) {
                String string;
                Text text;
                Link link = (Link) node;
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(link, "link");
                int length = visitor.length();
                visitor.LJIILJJIL(link);
                visitor.LJJI().LIZJ(CoreProps.LJI, link.LIZLLL);
                Prop<String> prop = C2299221EsP.LIZJ;
                RenderProps renderPropsLJJI = visitor.LJJI();
                String str = link.LJ;
                String str2 = "";
                if (str == null) {
                    Node node2 = link.firstChild;
                    if (!(node2 instanceof Text) || (text = (Text) node2) == null || (str = text.LIZLLL) == null) {
                        str = "";
                    }
                }
                prop.getClass();
                renderPropsLJJI.LIZJ(prop, str);
                Prop<String> prop2 = C2298771Erg.LIZIZ;
                RenderProps renderPropsLJJI2 = visitor.LJJI();
                Message message = this.LIZ.LIZ;
                if (message != null && (string = Long.valueOf(message.getMsgId()).toString()) != null) {
                    str2 = string;
                }
                prop2.getClass();
                renderPropsLJJI2.LIZJ(prop2, str2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Message message2 = this.LIZ.LIZ;
                if (message2 != null) {
                    Set<String> set = C1706630uP4.LIZ;
                    String conversationId = message2.getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    C1706630uP4.LIZ(conversationId, linkedHashMap, message2.isSelf(), String.valueOf(message2.getMsgId()), null);
                }
                Prop<Map<String, String>> prop3 = C2298771Erg.LIZJ;
                RenderProps renderPropsLJJI3 = visitor.LJJI();
                prop3.getClass();
                renderPropsLJJI3.LIZJ(prop3, linkedHashMap);
                visitor.LJIIZILJ(link, length);
            }
        });
    }
}
