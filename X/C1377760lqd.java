package X;

import android.content.Context;
import android.os.IBinder;
import com.ss.android.ugc.cut_ui.AbsServiceClient;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377760lqd extends AbsServiceClient<InterfaceC1099230ebO> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1377760lqd(Context context) {
        super(context, "com.ss.android.ugc.cut_ui.CUT_SERVICE", null, new InterfaceC1377800lqh<InterfaceC1099230ebO>() { // from class: X.0lqe
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1377800lqh
            public final InterfaceC1099230ebO LIZ(IBinder iBinder) {
                Intrinsics.checkNotNullParameter(iBinder, "iBinder");
                if (!(iBinder instanceof InterfaceC1099230ebO)) {
                    return null;
                }
                return iBinder;
            }
        });
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
