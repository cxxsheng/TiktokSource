package X;

import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.focus.FocusTargetNode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0FKB, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FKB {
    public final Map<FocusTargetNode, FocusStateImpl> LIZ = new LinkedHashMap();
    public final C392820FLp<Function0<Unit>> LIZIZ = new C392820FLp<>(new Function0[16]);
    public boolean LIZJ;

    public final void LIZ() {
        C392820FLp<Function0<Unit>> c392820FLp = this.LIZIZ;
        int i = c392820FLp.c;
        if (i > 0) {
            Function0<Unit>[] function0Arr = c392820FLp.a;
            int i2 = 0;
            do {
                function0Arr[i2].invoke();
                i2++;
            } while (i2 < i);
        }
        this.LIZIZ.LJFF();
        ((LinkedHashMap) this.LIZ).clear();
        this.LIZJ = false;
    }

    public final void LIZIZ() {
        for (FocusTargetNode focusTargetNode : ((LinkedHashMap) this.LIZ).keySet()) {
            focusTargetNode.getClass();
            FocusStateImpl focusStateImpl = (FocusStateImpl) ((LinkedHashMap) C0FKL.LIZ(focusTargetNode).LIZ).get(focusTargetNode);
            if (focusStateImpl != null) {
                focusTargetNode.p = focusStateImpl;
            } else {
                "committing a node that was not updated in the current transaction".toString();
                throw new IllegalStateException("committing a node that was not updated in the current transaction");
            }
        }
        ((LinkedHashMap) this.LIZ).clear();
        this.LIZJ = false;
    }
}
