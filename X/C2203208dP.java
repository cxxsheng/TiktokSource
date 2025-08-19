package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2203208dP {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.08dQ] */
    public static final C2203308dQ LIZJ(final Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new InterfaceC2205808dp() { // from class: X.08dQ
            @Override // X.InterfaceC2205808dp
            public final void w9(C03B7 params) {
                Intrinsics.checkNotNullParameter(params, "params");
                block.invoke(params);
            }
        };
    }

    public static final void LIZ(View view, C2203308dQ c2203308dQ) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.z6m, c2203308dQ);
    }

    public static final void LIZIZ(View view, InterfaceC1067450dm8 interfaceC1067450dm8) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setTag(R.id.z6n, interfaceC1067450dm8);
    }
}
