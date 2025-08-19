package X;

import android.content.Context;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidCodeMarkdownView;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.FencedCodeBlock;
import org.commonmark.node.Node;

/* renamed from: X.1Eu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2300301Eu9 {
    public static final List<InterfaceC2300101Etp> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC2300101Etp() { // from class: X.1EtN
        public C2299571Esy LIZ;
        public Node LIZIZ;

        @Override // X.InterfaceC2300101Etp
        public final boolean LIZIZ(Context context, Node node, boolean z) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(node, "node");
            if (!z && (this.LIZIZ instanceof FencedCodeBlock) && !(node instanceof FencedCodeBlock)) {
                C2299571Esy c2299571Esy = this.LIZ;
                if (c2299571Esy != null && !c2299571Esy.d) {
                    c2299571Esy.d = true;
                    MermaidCodeMarkdownView mermaidCodeMarkdownView = c2299571Esy.e;
                    if (mermaidCodeMarkdownView != null) {
                        mermaidCodeMarkdownView.LIZLLL();
                    }
                }
                this.LIZ = null;
            }
            return node instanceof FencedCodeBlock;
        }

        @Override // X.InterfaceC2300101Etp
        public final C2299571Esy LIZ(C1IMM config, Context context, Node currentNode, Node node, Boolean bool, C2299811EtM c2299811EtM, Map map) {
            Intrinsics.checkNotNullParameter(config, "config");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(currentNode, "currentNode");
            C2299571Esy c2299571Esy = new C2299571Esy(context, config.LIZ.LIZLLL(context, currentNode, node, c2299811EtM), map, config);
            this.LIZIZ = currentNode;
            this.LIZ = c2299571Esy;
            return c2299571Esy;
        }
    });
}
