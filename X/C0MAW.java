package X;

import com.bytedance.creativex.mediaimport.repository.api.Aggregation;
import com.bytedance.creativex.mediaimport.repository.api.BinaryOperator;
import com.bytedance.creativex.mediaimport.repository.api.MultivariateOperator;
import com.bytedance.creativex.mediaimport.repository.api.UnaryOperator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MAW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MAW {
    public static final Aggregation LIZ(AbstractC567930M9c abstractC567930M9c, AbstractC567930M9c another) {
        Intrinsics.checkNotNullParameter(abstractC567930M9c, "<this>");
        Intrinsics.checkNotNullParameter(another, "another");
        return new Aggregation(abstractC567930M9c, Aggregation.Operator.OR, another);
    }

    public static final AbstractC567930M9c LIZIZ(String column, InterfaceC568170MAa operator, String... args) {
        Intrinsics.checkNotNullParameter(column, "column");
        Intrinsics.checkNotNullParameter(operator, "operator");
        Intrinsics.checkNotNullParameter(args, "args");
        if (operator instanceof UnaryOperator) {
            if (args.length == 1) {
                return new C0MAY(column, (UnaryOperator) operator, args[0]);
            }
            throw new RuntimeException("Unary operators cannot accept multiple values.");
        }
        if (operator instanceof BinaryOperator) {
            if (args.length == 2) {
                return new C0MAX(column, (BinaryOperator) operator, args[0], args[1]);
            }
            throw new RuntimeException("Binary operators must have two input values.");
        }
        if (operator instanceof MultivariateOperator) {
            MultivariateOperator multivariateOperator = (MultivariateOperator) operator;
            int length = args.length;
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = "";
            }
            ArraysKt.copyInto$default(args, strArr, 0, 0, 0, 14, (Object) null);
            return new C0MAZ(column, multivariateOperator, strArr);
        }
        throw new RuntimeException("Selection method parameter error, please check.");
    }
}
