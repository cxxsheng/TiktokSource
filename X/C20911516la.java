package X;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PKBizType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16la, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20911516la {
    public static final PKBizType LIZ(C20912516lk c20912516lk) {
        PKBizType pKBizTypeLIZIZ;
        Intrinsics.checkNotNullParameter(c20912516lk, "<this>");
        InterfaceC20910516lQ interfaceC20910516lQ = c20912516lk.LIZ;
        if (interfaceC20910516lQ == null || (pKBizTypeLIZIZ = LIZIZ(interfaceC20910516lQ)) == null) {
            return PKBizType.ClassicDouble;
        }
        return pKBizTypeLIZIZ;
    }

    public static final PKBizType LIZIZ(InterfaceC20910516lQ interfaceC20910516lQ) {
        Intrinsics.checkNotNullParameter(interfaceC20910516lQ, "<this>");
        int battleType = interfaceC20910516lQ.getBattleType();
        PKBizType pKBizType = PKBizType.ClassicMulti;
        if (battleType != pKBizType.ordinal()) {
            return PKBizType.ClassicDouble;
        }
        return pKBizType;
    }
}
