package X;

import android.widget.TextView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C498040JYh implements InterfaceC498060JYj {
    public final Function0<Integer> LIZ;

    @Override // X.InterfaceC498060JYj
    public final TextView getTextView() {
        return null;
    }

    @Override // X.InterfaceC498060JYj
    public final InterfaceC2297551Epi LIZ() {
        return new InterfaceC2297551Epi() { // from class: X.0JYi
            @Override // X.InterfaceC2297551Epi
            public final int LIZ() {
                return this.LIZ.LIZ.invoke().intValue();
            }
        };
    }

    @Override // X.InterfaceC498060JYj
    public final InterfaceC498000JYd LIZIZ() {
        return new C497990JYc();
    }

    public C498040JYh(Function0<Integer> getViewWidth) {
        Intrinsics.checkNotNullParameter(getViewWidth, "getViewWidth");
        this.LIZ = getViewWidth;
    }
}
