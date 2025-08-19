package X;

import androidx.cardview.widget.CardView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.business.chat.foundation.topbar.TopBarApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709280uTL {
    public static void LIZ(TopBarApi topBarApi, C1709270uTK params) {
        Intrinsics.checkNotNullParameter(params, "params");
        CardView cardView = topBarApi.getCardView();
        if (cardView == null) {
            IMLog2.LIZJ(IMModuleTag.CHAT_ROOM, "parent view is not cardView");
            return;
        }
        IMExtKt.setLeftMargin(cardView, params.LIZIZ);
        IMExtKt.LJIILJJIL(cardView, params.LIZJ);
        IMExtKt.LJIILL(cardView, params.LIZ);
        cardView.setCardElevation(params.LJ);
        cardView.setRadius(params.LIZLLL);
    }
}
