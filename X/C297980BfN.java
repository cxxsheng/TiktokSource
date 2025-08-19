package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C297980BfN {
    public final Context LIZ;
    public Dialog LIZIZ;

    public void LIZ() {
        throw null;
    }

    public void LIZLLL() {
        throw null;
    }

    public void LJ() {
        throw null;
    }

    public final Dialog LIZJ() {
        Dialog dialog = this.LIZIZ;
        if (dialog != null) {
            return dialog;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialog");
        return null;
    }

    public C297980BfN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final <T extends View> T LIZIZ(int i) {
        return (T) LIZJ().findViewById(i);
    }
}
