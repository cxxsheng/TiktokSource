package X;

import com.bytedance.express.command.CommandType;
import com.bytedance.express.command.Instruction;
import com.bytedance.express.command.Primitive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.ExprException;
import java.util.ArrayList;
import java.util.Stack;

/* renamed from: X.02ki, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C719702ki implements InterfaceC719102kc {
    public final Operator LIZ;
    public final int LIZIZ;

    @Override // X.InterfaceC719102kc
    public final CommandType type() {
        return CommandType.OperateCommand;
    }

    @Override // X.InterfaceC719102kc
    public final Instruction LIZIZ() {
        return new Instruction((CommandType.OperateCommand.getCode() << 14) | (Primitive.STRING.getCode() << 10) | this.LIZIZ, this.LIZ.getSymbol());
    }

    public /* synthetic */ C719702ki(Operator operator) {
        this(operator, operator.getArgsLength());
    }

    public C719702ki(Operator operator, int i) {
        this.LIZ = operator;
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC719102kc
    public final void LIZ(Stack<Object> stack, C027W c027w, C718802kZ c718802kZ) throws ExprException {
        ArrayList arrayList = new ArrayList();
        int i = this.LIZIZ;
        for (int i2 = 0; i2 < i; i2++) {
            if (!stack.empty()) {
                arrayList.add(0, stack.pop());
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("execute error ");
                sb.append(this.LIZ.getSymbol());
                throw new ExprException(105, StringBuilderCache.release(sb));
            }
        }
        stack.push(this.LIZ.execute(arrayList));
    }
}
