package X;

import android.text.SpannableString;
import androidx.fragment.app.DialogFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1464905hc {
    public final String LIZ;
    public CharSequence LIZIZ;
    public SpannableString LIZJ;
    public int LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Function1<? super C0W1G, Unit> LJI;
    public Function1<? super DialogFragment, Unit> LJII;
    public Function1<? super DialogFragment, Unit> LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;

    public final C0W1G LIZ() {
        return AnonymousClass1164.LIZIZ.LJIIJJI().LJIILIIL(this);
    }

    public final void LIZIZ(int i) {
        this.LJFF = Integer.valueOf(i);
    }

    public final void LIZJ(int i) {
        this.LJ = Integer.valueOf(i);
    }

    public final void LIZLLL(String switchContentText) {
        Intrinsics.checkNotNullParameter(switchContentText, "switchContentText");
        this.LJIIJJI = switchContentText;
    }

    public C1464905hc(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        this.LJIIJJI = "";
    }
}
