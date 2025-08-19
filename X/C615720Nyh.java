package X;

import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedItemCard;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nyh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615720Nyh extends AbstractC615770Nym {
    public static final /* synthetic */ int b = 0;
    public final C0NK3 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C615720Nyh(C0NK3 lynxCardView) {
        super(lynxCardView);
        Intrinsics.checkNotNullParameter(lynxCardView, "lynxCardView");
        this.a = lynxCardView;
    }

    @Override // X.AbstractC615770Nym
    public final void h2(C615750Nyk vo, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(vo, "vo");
        C0NK3 c0nk3 = this.a;
        ShopFeedItemCard shopFeedItemCard = vo.LIZIZ;
        String str = vo.LIZJ;
        if (i == i2) {
            z = true;
        } else {
            z = false;
        }
        c0nk3.LIZ(shopFeedItemCard, str, i, z);
    }
}
