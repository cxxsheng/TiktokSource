package X;

import android.content.Context;
import io.noties.markwon.AbstractMarkwonPlugin;
import java.util.Map;
import org.commonmark.node.Node;

/* renamed from: X.1EtS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public interface InterfaceC2299871EtS {
    Map<Class<? extends Node>, String> getNodeReportMap();

    AbstractMarkwonPlugin getPlugin(Context context, C2298691ErY c2298691ErY);

    void init(Context context);

    void modifyLatexMathBlockContent(Node node, String str);
}
