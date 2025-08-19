package X;

import android.content.Context;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.ReplyToAwemeStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666850tMu extends AbstractC946720adP {
    @Override // X.AbstractC946720adP
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.AbstractC946720adP
    public final InterfaceC1665500tKj LIZIZ(Context context) {
        InterfaceC1665500tKj c1667850tOW;
        ReplyToAwemeStruct replyToAwemeStruct;
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        InteractStickerStruct interactStickerStruct = this.LIZ;
        if (interactStickerStruct != null && (replyToAwemeStruct = interactStickerStruct.replyToAweme) != null && (num = replyToAwemeStruct.type) != null && num.intValue() != 0) {
            c1667850tOW = new C1668610tPk(context);
        } else {
            c1667850tOW = new C1667850tOW(context);
        }
        this.LIZJ = c1667850tOW;
        return c1667850tOW;
    }
}
