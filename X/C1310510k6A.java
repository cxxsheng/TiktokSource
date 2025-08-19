package X;

import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310510k6A {
    public InterfaceC1310500k69 LIZ = new InterfaceC1310500k69() { // from class: X.0k6B
        @Override // X.InterfaceC1310500k69
        public final InterfaceC1310030k5O LIZ(final GeneralCard card) {
            Intrinsics.checkNotNullParameter(card, "card");
            return new InterfaceC1310030k5O() { // from class: X.0k6C
                @Override // X.InterfaceC1310030k5O
                public final int getViewType() {
                    return 0;
                }

                @Override // X.InterfaceC1310030k5O
                public final GeneralCard getData() {
                    return card;
                }
            };
        }
    };
}
