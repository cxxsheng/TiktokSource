package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* renamed from: X.0lyO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382570lyO {
    public static void LIZ(String str) {
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Write -----> Action : ");
        sb.append(str);
        sb.append(" , Msg :  ");
        sb.append("");
        interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
    }

    public static final Object LIZIZ(C1383060lzB c1383060lzB, C409801bp c409801bp, Continuation continuation) {
        LIZ("receive_draft_end");
        Object objLIZJ = C1382580lyP.LIZJ(c1383060lzB, new C1382660lyX("receive_draft_end", c409801bp), continuation);
        if (objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLIZJ;
        }
        return Unit.INSTANCE;
    }
}
