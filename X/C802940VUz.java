package X;

import Y.AObjectS28S0000000_19;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VUz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802940VUz {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS28S0000000_19(11));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new AObjectS28S0000000_19(12));

    public final StringBuilder LIZLLL() {
        return (StringBuilder) this.LIZIZ.getValue();
    }

    public final Spannable LIZJ() {
        Object spannableString;
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(LIZLLL());
        for (InterfaceC802930VUy interfaceC802930VUy : (List) this.LIZ.getValue()) {
            int iIndexOf = LIZLLL().indexOf(interfaceC802930VUy.getText().toString());
            int length = interfaceC802930VUy.getText().length() + iIndexOf;
            if (interfaceC802930VUy instanceof C0VV0) {
                C0VV0 c0vv0 = (C0VV0) interfaceC802930VUy;
                if (c0vv0.b != null) {
                    Integer num = c0vv0.b;
                    Intrinsics.checkNotNull(num);
                    spannableString = new ForegroundColorSpan(num.intValue());
                } else {
                    spannableString = new SpannableString(c0vv0.a);
                }
                spannableNewSpannable.setSpan(spannableString, iIndexOf, length, 33);
            } else if (interfaceC802930VUy instanceof C802920VUx) {
                spannableNewSpannable.setSpan(interfaceC802930VUy, iIndexOf, length, 33);
            }
        }
        Intrinsics.checkNotNull(spannableNewSpannable);
        return spannableNewSpannable;
    }

    public final void LIZIZ(CharSequence charSequence, Integer num, boolean z) {
        if (charSequence != null) {
            if (z) {
                LIZLLL().append(" ");
            }
            LIZLLL().append(charSequence);
            ((List) this.LIZ.getValue()).add(new C0VV0(charSequence, num));
        }
    }

    public final void LIZ(int i, CharSequence charSequence, String url, Function1 function1, boolean z) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (charSequence != null) {
            if (z) {
                LIZLLL().append(" ");
            }
            LIZLLL().append(charSequence);
            ((List) this.LIZ.getValue()).add(new C802920VUx(charSequence, i, url, function1));
        }
    }
}
