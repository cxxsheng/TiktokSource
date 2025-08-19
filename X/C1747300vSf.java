package X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.0vSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1747300vSf extends ClickableSpan {
    public final int a;
    public final LifecycleOwner b;
    public final double c;
    public final String d;
    public final String e;

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.a);
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
        if (C1373505Ja.LIZIZ(view, 500L)) {
            return;
        }
        C1754270vdu.LJII().LIZLLL(view.getContext(), this.b, this.c, this.e, this.d);
    }

    public C1747300vSf(int i, Fragment fragment, Double d, String str, String str2) {
        this.d = "";
        this.e = "";
        this.a = i;
        this.b = fragment;
        this.c = d.doubleValue();
        this.d = str2;
        this.e = str;
    }
}
