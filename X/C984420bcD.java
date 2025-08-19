package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;

/* renamed from: X.0bcD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984420bcD extends NearbyC2CardData {
    public final C962920b3X a;

    public C984420bcD(C962920b3X c962920b3X) {
        this.a = c962920b3X;
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData, com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model
    public final boolean areItemsTheSame(C2Model c2Model, C2Model c2Model2) {
        if (!(c2Model instanceof C984420bcD) || !(c2Model2 instanceof C984420bcD) || c2Model != c2Model2) {
            return false;
        }
        return true;
    }
}
