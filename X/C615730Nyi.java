package X;

import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615730Nyi extends AbstractC615770Nym {
    public static final /* synthetic */ int b = 0;
    public final C0NK1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C615730Nyi(C0NK1 lynxCardView) {
        super(lynxCardView);
        Intrinsics.checkNotNullParameter(lynxCardView, "lynxCardView");
        this.a = lynxCardView;
    }

    @Override // X.AbstractC615770Nym
    public final void h2(C615750Nyk vo, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(vo, "vo");
        C0NK1 c0nk1 = this.a;
        ShopFeedItemCard shopFeedItemCard = vo.LIZIZ;
        String str = vo.LIZJ;
        if (i == i2) {
            z = true;
        } else {
            z = false;
        }
        c0nk1.LIZ(shopFeedItemCard, str, i, z);
    }
}
