package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.C2FeedBaseCard;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Card;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8K, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B8K<CARD extends C2Card> extends C2FeedBaseCard<CARD> implements C0MES {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1B8K(C0ME3 archContext, Function0<? extends CARD> c2CardBuilder, Function1<? super CARD, Unit> cardGenerated) {
        super(archContext, c2CardBuilder, cardGenerated);
        Intrinsics.checkNotNullParameter(archContext, "archContext");
        Intrinsics.checkNotNullParameter(c2CardBuilder, "c2CardBuilder");
        Intrinsics.checkNotNullParameter(cardGenerated, "cardGenerated");
    }
}
