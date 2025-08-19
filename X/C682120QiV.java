package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682120QiV implements C0RDL {
    public final View a;
    public final TextView b;
    public final ViewGroup c;

    @Override // X.C0RDL
    public final boolean LLLLJ() {
        return true;
    }

    @Override // X.C0RDL
    public final View LLJLLL() {
        return this.c;
    }

    @Override // X.C0RDL
    public final View getIconView() {
        return this.a;
    }

    @Override // X.C0RDL
    public final void LLLJIL(int i) {
        this.b.setVisibility(i);
    }

    @Override // X.C0RDL
    public final void q1(float f) {
        this.b.setAlpha(f);
    }

    public C682120QiV(ViewGroup viewContainer, TextView iconText) {
        Intrinsics.checkNotNullParameter(iconText, "iconText");
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        this.a = null;
        this.b = iconText;
        this.c = viewContainer;
    }
}
