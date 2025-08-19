package X;

import android.text.SpannableString;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.livesdkapi.message.Text;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07SC, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SC {
    public static final void LIZ(Text it, final Function2 cb) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(cb, "cb");
        List<ITextPiece> pieces = it.getPieces();
        Intrinsics.checkNotNullExpressionValue(pieces, "<get-pieces>(...)");
        for (ITextPiece iTextPiece : pieces) {
            ITextPieceImage imageValue = iTextPiece.getImageValue();
            if (imageValue != null) {
                imageValue.setWidth(C1621630sBy.LIZJ(10.0f));
            }
            ITextPieceImage imageValue2 = iTextPiece.getImageValue();
            if (imageValue2 != null) {
                imageValue2.setHeight(C1621630sBy.LIZJ(10.0f));
            }
        }
        AnonymousClass0671.LIZ.getClass();
        C1596210rWy.LIZIZ.LJ(it, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.069N
            @Override // X.InterfaceC1596470rXO
            public final void LIZ(IImageModel model) {
                Intrinsics.checkNotNullParameter(model, "model");
                cb.invoke(Boolean.FALSE, null);
            }

            @Override // X.InterfaceC1596470rXO
            public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                Intrinsics.checkNotNullParameter(spannable, "spannable");
                Intrinsics.checkNotNullParameter(info, "info");
                cb.invoke(Boolean.TRUE, spannable);
            }
        });
    }
}
