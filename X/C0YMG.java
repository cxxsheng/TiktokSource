package X;

import android.view.ViewGroup;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.CommodityContentRecommendListener;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YMG, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YMG extends C0YK5 {
    public final Integer LIZLLL;
    public int LJ;
    public Float LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YMG(ViewGroup recommendContainer, CommodityContentRecommendListener listener, Integer num) {
        super(recommendContainer, listener);
        Intrinsics.checkNotNullParameter(recommendContainer, "recommendContainer");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL = num;
        this.LJ = -1;
    }

    @Override // X.C0YK5
    public final void LIZ(ProductRecommendInfo productRecommendInfo, ItemMobParam itemMobParam, int i) {
        if (this.LJ != i) {
            ((ArrayList) this.LIZJ).clear();
            this.LJ = i;
        }
        if (((ArrayList) this.LIZJ).isEmpty()) {
            if (i < 3) {
                ((ArrayList) this.LIZJ).add(new C877110YMg(this.LIZ));
                ((ArrayList) this.LIZJ).add(new C0YNQ(this.LIZ, null));
                ((ArrayList) this.LIZJ).add(new C290210BIy(this.LIZ, this.LIZIZ, null));
                ((ArrayList) this.LIZJ).add(new C877070YMc(this.LIZ, this.LIZIZ, false));
            } else {
                ((ArrayList) this.LIZJ).add(new C0YNO(this.LIZ, this.LIZIZ, true, this.LIZLLL));
                ((ArrayList) this.LIZJ).add(new C877090YMe(this.LIZ, this.LIZIZ, this.LIZLLL, this.LJFF));
            }
        }
        super.LIZ(productRecommendInfo, itemMobParam, i);
    }
}
