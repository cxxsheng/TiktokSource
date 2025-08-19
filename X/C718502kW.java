package X;

import com.bytedance.ruler.base.models.ExprException;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* renamed from: X.02kW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C718502kW {
    public static Object LIZ(List list, C027W c027w, C718802kZ c718802kZ) throws ExprException {
        Stack<Object> stack = new Stack<>();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC719102kc) it.next()).LIZ(stack, c027w, c718802kZ);
        }
        if (stack.size() == 1) {
            return stack.pop();
        }
        throw new ExprException(107, "execute end, but stack has more than one element");
    }
}
