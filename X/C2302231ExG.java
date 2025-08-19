package X;

import com.bytedance.expressecom.IEnv;
import com.bytedance.expressecom.util.ExprStack;
import com.bytedance.ruler.baseecom.models.ExprException;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1ExG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2302231ExG {
    public static Object LIZ(List list, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
        ExprStack<Object> exprStack = new ExprStack<>();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((InterfaceC2302191ExC) it.next()).LIZ(exprStack, iEnv, c2302241ExH);
        }
        if (exprStack.size() == 1) {
            return exprStack.pop();
        }
        throw new ExprException(107, "execute end, but stack has more than one element");
    }
}
