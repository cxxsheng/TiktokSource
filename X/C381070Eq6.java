package X;

import com.tencent.wcdb.winq.Column;
import com.tencent.wcdb.winq.Expression;
import java.util.Arrays;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eq6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C381070Eq6 {
    public static Object LIZ(InterfaceC376690Ej2 condition) {
        Expression expressionLIZIZ;
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (condition instanceof C378340Elh) {
            expressionLIZIZ = LIZJ((C378340Elh) condition);
        } else {
            if (condition instanceof AbstractC381060Eq5) {
                expressionLIZIZ = LIZIZ((AbstractC381060Eq5) condition);
            }
            Object objCreateFailure = ResultKt.createFailure(new RuntimeException("parse failed"));
            Result.m1866constructorimpl(objCreateFailure);
            return objCreateFailure;
        }
        if (expressionLIZIZ != null) {
            Result.m1866constructorimpl(expressionLIZIZ);
            return expressionLIZIZ;
        }
        Object objCreateFailure2 = ResultKt.createFailure(new RuntimeException("parse failed"));
        Result.m1866constructorimpl(objCreateFailure2);
        return objCreateFailure2;
    }

    public static Expression LIZJ(C378340Elh c378340Elh) {
        Expression expressionLIZJ;
        Expression expressionLIZJ2;
        InterfaceC376690Ej2 interfaceC376690Ej2 = c378340Elh.LIZ;
        InterfaceC376690Ej2 interfaceC376690Ej22 = c378340Elh.LIZIZ;
        if (interfaceC376690Ej2 instanceof AbstractC381060Eq5) {
            expressionLIZJ = LIZIZ((AbstractC381060Eq5) interfaceC376690Ej2);
        } else {
            if (interfaceC376690Ej2 instanceof C378340Elh) {
                expressionLIZJ = LIZJ((C378340Elh) interfaceC376690Ej2);
            }
            return null;
        }
        if (expressionLIZJ != null) {
            if (interfaceC376690Ej22 instanceof AbstractC381060Eq5) {
                expressionLIZJ2 = LIZIZ((AbstractC381060Eq5) interfaceC376690Ej22);
            } else {
                if (interfaceC376690Ej22 instanceof C378340Elh) {
                    expressionLIZJ2 = LIZJ((C378340Elh) interfaceC376690Ej22);
                }
                return null;
            }
            if (expressionLIZJ2 != null) {
                int i = C378350Eli.LIZ[c378340Elh.LIZJ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        return expressionLIZJ.or(expressionLIZJ2);
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return expressionLIZJ.and(expressionLIZJ2);
            }
            return null;
        }
        return null;
    }

    public static Expression LIZIZ(AbstractC381060Eq5 abstractC381060Eq5) {
        Column column = new Column(abstractC381060Eq5.LIZ);
        if ((abstractC381060Eq5 instanceof C381200EqJ) || (abstractC381060Eq5 instanceof C381210EqK) || (abstractC381060Eq5 instanceof C381180EqH) || (abstractC381060Eq5 instanceof C381190EqI)) {
            return null;
        }
        if (abstractC381060Eq5 instanceof C378290Elc) {
            Number number = ((C378290Elc) abstractC381060Eq5).LIZIZ;
            if (number instanceof Integer) {
                return column.eq(number.intValue());
            }
            if (number instanceof Long) {
                return column.eq(number.longValue());
            }
            if (number instanceof Float) {
                return column.eq(number.floatValue());
            }
            if (!(number instanceof Double)) {
                return null;
            }
            return column.eq(number.doubleValue());
        }
        if (abstractC381060Eq5 instanceof C378300Eld) {
            Number number2 = ((C378300Eld) abstractC381060Eq5).LIZIZ;
            if (number2 instanceof Integer) {
                return column.notEq(number2.intValue());
            }
            if (number2 instanceof Long) {
                return column.notEq(number2.longValue());
            }
            if (number2 instanceof Float) {
                return column.notEq(number2.floatValue());
            }
            if (!(number2 instanceof Double)) {
                return null;
            }
            return column.notEq(number2.doubleValue());
        }
        if (abstractC381060Eq5 instanceof C378310Ele) {
            return column.eq(((C378310Ele) abstractC381060Eq5).LIZIZ);
        }
        if (abstractC381060Eq5 instanceof C381220EqL) {
            return column.notEq((String) null);
        }
        if (abstractC381060Eq5 instanceof C378280Elb) {
            String[] strArr = (String[]) ((C378280Elb) abstractC381060Eq5).LIZIZ.toArray(new String[0]);
            return column.in((String[]) Arrays.copyOf(strArr, strArr.length));
        }
        if (abstractC381060Eq5 instanceof C379060Emr) {
            String[] strArr2 = (String[]) ((C379060Emr) abstractC381060Eq5).LIZIZ.toArray(new String[0]);
            return column.notIn((String[]) Arrays.copyOf(strArr2, strArr2.length));
        }
        if (abstractC381060Eq5 instanceof C381050Eq4) {
            return column.like(((C381050Eq4) abstractC381060Eq5).LIZIZ);
        }
        if (abstractC381060Eq5 instanceof C378270Ela) {
            return column.isNull();
        }
        throw new NoWhenBranchMatchedException();
    }
}
