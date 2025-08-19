package X;

import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838580WoH implements InterfaceC838590WoI {
    public final /* synthetic */ View LIZ;

    @Override // X.InterfaceC838590WoI
    public final void fail() {
    }

    public C838580WoH(View view) {
        this.LIZ = view;
    }

    @Override // X.InterfaceC838590WoI
    public final void LIZ(Typeface typeface) {
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        ((TextView) this.LIZ).setTypeface(typeface);
    }
}
