package X;

import com.bytedance.express.command.FunctionCommand;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* renamed from: X.02lM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C723702lM {
    /* JADX WARN: Multi-variable type inference failed */
    public static C724902lY LIZ(List<InterfaceC719102kc> list) {
        int i;
        Stack stack = new Stack();
        for (InterfaceC719102kc interfaceC719102kc : list) {
            C724902lY c724902lY = new C724902lY(interfaceC719102kc);
            if (interfaceC719102kc instanceof C719702ki) {
                i = ((C719702ki) interfaceC719102kc).LIZIZ;
            } else if (interfaceC719102kc instanceof FunctionCommand) {
                i = ((FunctionCommand) interfaceC719102kc).LIZIZ;
            } else {
                stack.push(c724902lY);
            }
            for (int i2 = i; i2 > 0; i2--) {
                Object obj = stack.get(stack.size() - i2);
                if (c724902lY.LIZIZ == null) {
                    c724902lY.LIZIZ = new ArrayList<>();
                }
                c724902lY.LIZIZ.add(obj);
            }
            while (i > 0) {
                stack.pop();
                i--;
            }
            stack.push(c724902lY);
        }
        if (stack.size() == 1) {
            return (C724902lY) stack.pop();
        }
        throw new IllegalArgumentException("could not build command tree");
    }
}
