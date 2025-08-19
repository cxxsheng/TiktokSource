package X;

import android.view.View;
import android.widget.TextView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C498020JYf implements InterfaceC498060JYj {
    public final Function3<View, String, Map<String, String>, Unit> LIZ;
    public final TextView LIZIZ;

    @Override // X.InterfaceC498060JYj
    public final InterfaceC2297551Epi LIZ() {
        return null;
    }

    @Override // X.InterfaceC498060JYj
    public final TextView getTextView() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC498060JYj
    public final InterfaceC498000JYd LIZIZ() {
        return new InterfaceC498000JYd() { // from class: X.0JYe
            @Override // X.InterfaceC498000JYd
            public final void LIZ(View view, String link, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(link, "link");
                Intrinsics.checkNotNullParameter(extra, "extra");
                this.LIZ.LIZ.invoke(view, link, extra);
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C498020JYf(Function3<? super View, ? super String, ? super Map<String, String>, Unit> onClickLink, TextView textView) {
        Intrinsics.checkNotNullParameter(onClickLink, "onClickLink");
        this.LIZ = onClickLink;
        this.LIZIZ = textView;
    }
}
