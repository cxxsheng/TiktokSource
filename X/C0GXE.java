package X;

import android.text.Spannable;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXE, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXE implements C0GXG {
    public C0GXG LIZ;

    @Override // X.C0GXG
    public final Spannable LIZ(C421420GXp keyword) {
        Spannable spannableLIZ;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C0GXG c0gxg = this.LIZ;
        if (c0gxg != null && (spannableLIZ = c0gxg.LIZ(keyword)) != null) {
            return spannableLIZ;
        }
        throw new NullPointerException("method: null");
    }

    @Override // X.C0GXG
    public final void LIZIZ(DmtEditText editText, Function1 function1) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        C0GXG c0gxg = this.LIZ;
        if (c0gxg != null) {
            c0gxg.LIZIZ(editText, function1);
        }
    }
}
