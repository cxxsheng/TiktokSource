package X;

import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.livesdkapi.message.Text;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09xW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2582709xW {
    @JvmStatic
    public static final boolean LIZ(Text text) {
        List<ITextPiece> pieces;
        List<ITextPiece> pieces2;
        if (text != null) {
            pieces = text.getPieces();
        } else {
            pieces = null;
        }
        if (pieces != null && !pieces.isEmpty() && text != null && (pieces2 = text.getPieces()) != null) {
            for (ITextPiece iTextPiece : pieces2) {
                Intrinsics.checkNotNullExpressionValue(iTextPiece, "next(...)");
                if (iTextPiece.getType() == PieceType.IMAGE.getPieceType()) {
                    return true;
                }
            }
        }
        return false;
    }
}
