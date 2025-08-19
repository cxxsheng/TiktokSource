package X;

import android.app.Dialog;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04pv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1261604pv {
    public final CharSequence LIZ;
    public final Function2<Dialog, View, Unit> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1261604pv(CharSequence itemText, Function2<? super Dialog, ? super View, Unit> function2) {
        Intrinsics.checkNotNullParameter(itemText, "itemText");
        this.LIZ = itemText;
        this.LIZIZ = function2;
    }
}
