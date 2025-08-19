package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0JYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C498080JYl implements Function3<Integer, Integer, String, Unit> {
    public int a;

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(Integer num, Integer num2, String str) {
        int iIntValue = num.intValue();
        int iIntValue2 = num2.intValue();
        if (iIntValue == 1042) {
            this.a = iIntValue2;
        }
        return Unit.INSTANCE;
    }
}
