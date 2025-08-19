package X;

import com.bytedance.android.livesdk.dynamicstrategy.impl.express.exception.SimpleExpressException;
import com.bytedance.android.livesdk.dynamicstrategy.impl.express.parse.ExpressNodeType;
import java.util.Deque;
import java.util.LinkedList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2213511BdS {
    public static final C2213541BdV LIZIZ = new C2213541BdV(ExpressNodeType.LEFT_BRACKET, "(");
    public final Deque<C2213541BdV> LIZ = new LinkedList();

    public final void LIZ() {
        int i = 0;
        while (i < ((LinkedList) this.LIZ).size() - 1) {
            C2213541BdV c2213541BdV = (C2213541BdV) CollectionsKt___CollectionsKt.elementAt(this.LIZ, i);
            i++;
            C2213541BdV c2213541BdV2 = (C2213541BdV) CollectionsKt___CollectionsKt.elementAt(this.LIZ, i);
            if (!Intrinsics.areEqual(c2213541BdV2, LIZIZ) && c2213541BdV.LIZ() && !c2213541BdV2.LIZ()) {
                c2213541BdV2.LIZLLL = (C2213541BdV) ((LinkedList) this.LIZ).pop();
            } else {
                return;
            }
        }
    }

    public final void LIZIZ(C2213541BdV node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (!this.LIZ.isEmpty()) {
            Object objPop = ((LinkedList) this.LIZ).pop();
            Intrinsics.checkNotNullExpressionValue(objPop, "pop(...)");
            C2213541BdV c2213541BdV = (C2213541BdV) objPop;
            if (c2213541BdV.LIZ()) {
                node.LIZJ = c2213541BdV;
                ((LinkedList) this.LIZ).push(node);
                return;
            }
            throw new SimpleExpressException("express parse failed, retire not full node", null);
        }
        throw new SimpleExpressException("express parse failed, retire null node", null);
    }
}
