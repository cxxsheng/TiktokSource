package X;

import com.bytedance.express.command.CommandType;
import com.bytedance.express.command.Instruction;
import com.bytedance.express.command.Primitive;
import java.util.Stack;

/* renamed from: X.02kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C719802kj<T> implements InterfaceC719102kc {
    public final T LIZ;
    public final Primitive LIZIZ;

    @Override // X.InterfaceC719102kc
    public final CommandType type() {
        return CommandType.ValueCommand;
    }

    @Override // X.InterfaceC719102kc
    public final Instruction LIZIZ() {
        int code = (CommandType.ValueCommand.getCode() << 14) | (this.LIZIZ.getCode() << 10) | 1;
        Object obj = this.LIZ;
        if (obj == null) {
            obj = "null";
        }
        return new Instruction(code, obj);
    }

    public C719802kj(T t2, Primitive primitive) {
        this.LIZ = t2;
        this.LIZIZ = primitive;
    }

    @Override // X.InterfaceC719102kc
    public final void LIZ(Stack<Object> stack, C027W c027w, C718802kZ c718802kZ) {
        stack.push(this.LIZ);
    }
}
