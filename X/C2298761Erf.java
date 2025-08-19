package X;

import android.graphics.Typeface;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.spans.MarkBackgroundSpan;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Node;
import org.commonmark.node.SoftLineBreak;
import org.commonmark.node.Text;

/* renamed from: X.1Erf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2298761Erf extends AbstractMarkwonPlugin {
    public final int LIZ;
    public final boolean LIZIZ;

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureSpansFactory(MarkwonSpansFactory.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.setFactory(C2328431FyQ.class, new SpanFactory() { // from class: X.1EqE
            @Override // io.noties.markwon.SpanFactory
            public final Object getSpans(MarkwonConfiguration markwonConfiguration, RenderProps renderProps) {
                Typeface typefaceDefaultFromStyle;
                Intrinsics.checkNotNullParameter(markwonConfiguration, "<unused var>");
                Intrinsics.checkNotNullParameter(renderProps, "<unused var>");
                Float fValueOf = Float.valueOf(C862050Xl2.LIZIZ(this.LIZ.LIZ));
                if (Build.VERSION.SDK_INT >= 28) {
                    typefaceDefaultFromStyle = Typeface.create(null, LivePhotoEditExperiments.DEFAULT, false);
                } else {
                    typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                }
                Intrinsics.checkNotNull(typefaceDefaultFromStyle);
                return new MarkBackgroundSpan(fValueOf, typefaceDefaultFromStyle, Boolean.valueOf(this.LIZ.LIZIZ));
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureVisitor(InterfaceC2298631ErS builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        ((C2299781EtJ) builder).LIZ(C2328431FyQ.class, new InterfaceC2299951Eta() { // from class: X.1Erk
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 visitor) {
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(node, "node");
                visitor.LJJIIZ(node);
                int length = visitor.length();
                visitor.LJIILJJIL(node);
                visitor.LJIIZILJ(node, length);
                visitor.LJIL(node);
            }
        });
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configure(InterfaceC2221811Bqq registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        InterfaceC2299501Esr interfaceC2299501Esr = ((C2300021Eth) ((C2221791Bqo) registry).LIZJ(C2300021Eth.class)).LIZ;
        ((ArrayList) ((C2300011Etg) interfaceC2299501Esr).LIZIZ).add(new InterfaceC2328361FyJ() { // from class: X.1FyE
            @Override // X.InterfaceC2328361FyJ
            public final char LIZJ() {
                return '{';
            }

            @Override // X.InterfaceC2328361FyJ
            public final int LIZLLL() {
                return 2;
            }

            @Override // X.InterfaceC2328361FyJ
            public final char LJ() {
                return '}';
            }

            @Override // X.InterfaceC2328361FyJ
            public final int LIZ(C2328291FyC opener, C2328291FyC closer) {
                Intrinsics.checkNotNullParameter(opener, "opener");
                Intrinsics.checkNotNullParameter(closer, "closer");
                if (opener.LJI >= 2 && closer.LJI >= 2) {
                    return 2;
                }
                return 0;
            }

            @Override // X.InterfaceC2328361FyJ
            public final void LIZIZ(Text opener, Text closer, int i) {
                Intrinsics.checkNotNullParameter(opener, "opener");
                Intrinsics.checkNotNullParameter(closer, "closer");
                StringBuilder sb = StringBuilderCache.get();
                sb.append('{');
                sb.append('{');
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append('}');
                sb2.append('}');
                AbstractC2328581Fyf abstractC2328581Fyf = new AbstractC2328581Fyf(strRelease, StringBuilderCache.release(sb2)) { // from class: X.1FyQ
                    {
                        Intrinsics.checkNotNullParameter(strRelease, "openingDelimiter");
                        Intrinsics.checkNotNullParameter(closingDelimiter, "closingDelimiter");
                    }
                };
                Node node = opener.LIZIZ;
                while (node != null && node != closer) {
                    Node node2 = node.LIZIZ;
                    abstractC2328581Fyf.appendChild(node);
                    node = node2;
                }
                opener.LIZJ(abstractC2328581Fyf);
                Node node3 = closer.LIZIZ;
                if (node3 instanceof SoftLineBreak) {
                    node3.LJFF();
                }
            }
        });
    }

    public C2298761Erf(int i, boolean z) {
        this.LIZ = i;
        this.LIZIZ = z;
    }
}
