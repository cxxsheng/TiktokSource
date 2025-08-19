package X;

import android.text.SpannableString;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rXI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1596410rXI {
    public final PieceType LIZ;

    public abstract C1596330rXA LIZ(String str, SpannableString spannableString, ITextFormat iTextFormat, C1587540rIz c1587540rIz, RenderPiece renderPiece, int i, InterfaceC1596510rXS interfaceC1596510rXS);

    public AbstractC1596410rXI(PieceType pieceType) {
        Intrinsics.checkNotNullParameter(pieceType, "pieceType");
        this.LIZ = pieceType;
    }
}
