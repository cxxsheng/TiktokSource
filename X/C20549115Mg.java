package X;

import java.util.ArrayDeque;
import java.util.Deque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20549115Mg {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(char c) {
        if (c == '!') {
            return 1;
        }
        if (c == '&' || c == '|') {
            return 2;
        }
        return (c == '(' || c == ')') ? 0 : -1;
    }

    public static void LIZ(Deque deque, char c) {
        boolean z = true;
        if (c == '!') {
            ArrayDeque arrayDeque = (ArrayDeque) deque;
            Intrinsics.checkNotNullExpressionValue(arrayDeque.pop(), "pop(...)");
            arrayDeque.push(Boolean.valueOf(!((Boolean) r0).booleanValue()));
            return;
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) deque;
        Object objPop = arrayDeque2.pop();
        Intrinsics.checkNotNullExpressionValue(objPop, "pop(...)");
        boolean zBooleanValue = ((Boolean) objPop).booleanValue();
        Boolean bool = (Boolean) arrayDeque2.pop();
        if (c != '&') {
            if (c != '|') {
                return;
            }
            if (!bool.booleanValue() && !zBooleanValue) {
                z = false;
            }
            arrayDeque2.push(Boolean.valueOf(z));
            return;
        }
        if (!bool.booleanValue() || !zBooleanValue) {
            z = false;
        }
        arrayDeque2.push(Boolean.valueOf(z));
    }
}
