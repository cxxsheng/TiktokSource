package X;

import com.bytedance.express.command.CommandType;
import com.bytedance.express.command.FunctionCommand;
import com.bytedance.express.command.IdentifierCommand;
import com.bytedance.express.command.Instruction;
import com.bytedance.express.command.Primitive;
import com.bytedance.express.command.StubFunctionCommand;
import com.bytedance.express.func.FunctionManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.ExprException;
import kotlin.TypeCastException;

/* renamed from: X.02kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C719502kg {
    public static final InterfaceC719102kc LIZ(Instruction instruction, C718602kX c718602kX) throws ExprException {
        int i = (instruction.getI() << 14) >> 28;
        Primitive primitiveLIZ = C1F1J.LIZ((instruction.getI() << 18) >> 28);
        int i2 = instruction.getI() % 1024;
        if (i == CommandType.ValueCommand.getCode()) {
            return new C719802kj(instruction.getV(), primitiveLIZ);
        }
        if (i == CommandType.IdentifierCommand.getCode()) {
            Object v = instruction.getV();
            if (v != null) {
                return new IdentifierCommand((String) v);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        if (i == CommandType.FunctionCommand.getCode()) {
            FunctionManager functionManager = c718602kX.LIZIZ;
            Object v2 = instruction.getV();
            if (v2 != null) {
                Func funcLIZ = functionManager.LIZ((String) v2);
                if (funcLIZ == null) {
                    Object v3 = instruction.getV();
                    if (v3 != null) {
                        return new StubFunctionCommand((String) v3, i2, c718602kX.LIZIZ);
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                }
                return new FunctionCommand(funcLIZ, i2);
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        if (i == CommandType.OperateCommand.getCode()) {
            AnonymousClass0279 anonymousClass0279 = c718602kX.LIZ;
            Object v4 = instruction.getV();
            if (v4 != null) {
                Operator operatorLIZ = anonymousClass0279.LIZ((String) v4);
                if (operatorLIZ != null) {
                    return new C719702ki(operatorLIZ, i2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("operator = ");
                sb.append(instruction.getV());
                throw new ExprException(110, StringBuilderCache.release(sb));
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("commandType = ");
        sb2.append(i);
        throw new ExprException(108, StringBuilderCache.release(sb2));
    }
}
