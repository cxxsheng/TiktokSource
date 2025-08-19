package X;

import androidx.compose.ui.semantics.SemanticsNode;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0FLn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392800FLn {
    public final SemanticsNode LIZ;
    public final C0FLM LIZIZ;
    public final Set<Integer> LIZJ = new LinkedHashSet();

    public C392800FLn(SemanticsNode semanticsNode, Map<Integer, C393130FMu> map) {
        this.LIZ = semanticsNode;
        this.LIZIZ = semanticsNode.LIZLLL;
        List<SemanticsNode> listLJIIIZ = semanticsNode.LJIIIZ();
        int size = listLJIIIZ.size();
        for (int i = 0; i < size; i++) {
            SemanticsNode semanticsNode2 = listLJIIIZ.get(i);
            if (map.containsKey(Integer.valueOf(semanticsNode2.LJI))) {
                this.LIZJ.add(Integer.valueOf(semanticsNode2.LJI));
            }
        }
    }
}
