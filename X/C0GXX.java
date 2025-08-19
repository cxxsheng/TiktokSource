package X;

import android.text.Spannable;
import androidx.appcompat.widget.AppCompatEditText;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.keywords.span.AIFusionKeywordSpan;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXX implements InterfaceC421310GXe {
    public InterfaceC421310GXe LIZ;

    @Override // X.InterfaceC421310GXe
    public final Spannable LIZ(AIFusionKeywordSpan keyword) {
        Spannable spannableLIZ;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC421310GXe interfaceC421310GXe = this.LIZ;
        if (interfaceC421310GXe != null && (spannableLIZ = interfaceC421310GXe.LIZ(keyword)) != null) {
            return spannableLIZ;
        }
        throw new NullPointerException("method: null");
    }

    @Override // X.InterfaceC421310GXe
    public final void LIZIZ(AppCompatEditText editText, Function1 function1) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        InterfaceC421310GXe interfaceC421310GXe = this.LIZ;
        if (interfaceC421310GXe != null) {
            interfaceC421310GXe.LIZIZ(editText, function1);
        }
    }
}
