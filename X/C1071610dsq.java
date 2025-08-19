package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071610dsq extends C1071600dsp<C1072310dty> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1071610dsq(final ChainLifecycleOwner owner, final C1068860doP pageData, final C1072310dty cardData) {
        new C1071580dsn<CardData>(owner, pageData, cardData) { // from class: X.0dsp
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(owner, pageData, cardData);
                Intrinsics.checkNotNullParameter(owner, "owner");
                Intrinsics.checkNotNullParameter(pageData, "pageData");
                Intrinsics.checkNotNullParameter(cardData, "cardData");
            }
        };
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(cardData, "cardData");
    }
}
