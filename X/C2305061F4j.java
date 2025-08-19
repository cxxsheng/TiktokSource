package X;

import com.larus.business.markdown.impl.markwon.JumpAnalyzer;
import kotlin.jvm.internal.Intrinsics;
import org.commonmark.node.Node;

/* renamed from: X.1F4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305061F4j {
    public static String LIZ(Node node) {
        Intrinsics.checkNotNullParameter(node, "<this>");
        String str = JumpAnalyzer.LIZLLL.get(node.getClass());
        if (str == null) {
            String simpleName = node.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "this::class.java.simpleName");
            String lowerCase = simpleName.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "(this as java.lang.String).toLowerCase()");
            return lowerCase;
        }
        return str;
    }
}
