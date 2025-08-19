package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745570vPs {
    public static C1745560vPr LIZ(Message message, C1743790vN0 c1743790vN0, Integer num, C2246011Com c2246011Com, int i, int i2) {
        Integer num2 = num;
        C1743790vN0 c1743790vN02 = c1743790vN0;
        C2246011Com c2246011Com2 = null;
        if ((i2 & 2) != 0) {
            c1743790vN02 = null;
        }
        if ((i2 & 4) != 0) {
            num2 = null;
        }
        if ((i2 & 8) == 0) {
            c2246011Com2 = c2246011Com;
        }
        Intrinsics.checkNotNullParameter(message, "message");
        return new C1745560vPr(message, c1743790vN02, num2, c2246011Com2, i);
    }
}
