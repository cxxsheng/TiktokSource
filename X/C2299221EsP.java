package X;

import android.widget.TextView;
import io.noties.markwon.Prop;
import io.noties.markwon.RenderProps;
import io.noties.markwon.core.CoreProps;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.commonmark.node.Image;
import org.commonmark.node.Link;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* renamed from: X.1EsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2299221EsP extends C2299211EsO {
    public static final Prop<String> LIZJ = new Prop<>("link-title");

    @Override // X.C2299211EsO, io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void configureVisitor(InterfaceC2298631ErS builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        super.configureVisitor(builder);
        C2299781EtJ c2299781EtJ = (C2299781EtJ) builder;
        c2299781EtJ.LIZ(Link.class, new InterfaceC2299951Eta() { // from class: X.1Es6
            @Override // X.InterfaceC2299951Eta
            public final void LIZ(Node node, InterfaceC2299621Et3 visitor) {
                String str;
                Text text;
                Link link = (Link) node;
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(link, "link");
                int length = visitor.length();
                visitor.LJIILJJIL(link);
                visitor.LJJI().LIZJ(CoreProps.LJI, link.LIZLLL);
                Prop<String> prop = C2299221EsP.LIZJ;
                RenderProps renderPropsLJJI = visitor.LJJI();
                String str2 = link.LJ;
                if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                    str = link.LJ;
                } else {
                    Node node2 = link.firstChild;
                    if (!(node2 instanceof Text) || (text = (Text) node2) == null || (str = text.LIZLLL) == null) {
                        str = "";
                    }
                }
                prop.getClass();
                renderPropsLJJI.LIZJ(prop, str);
                visitor.LJIIZILJ(link, length);
            }
        });
        c2299781EtJ.LIZ(Image.class, new InterfaceC2299951Eta() { // from class: X.1Et6
            /* JADX WARN: Removed duplicated region for block: B:23:0x010f  */
            @Override // X.InterfaceC2299951Eta
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(org.commonmark.node.Node r16, X.InterfaceC2299621Et3 r17) {
                /*
                    Method dump skipped, instructions count: 318
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2299651Et6.LIZ(org.commonmark.node.Node, X.1Et3):void");
            }
        });
    }

    @Override // X.C2299211EsO, io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterRender(TextView textView, Node node, InterfaceC2299621Et3 visitor) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        afterRender(node, visitor);
    }

    @Override // X.C2299211EsO, io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public final void afterRender(CharSequence charSequence, Node node, InterfaceC2299621Et3 visitor) {
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        afterRender(node, visitor);
    }
}
