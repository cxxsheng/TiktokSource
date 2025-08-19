package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Y6, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08Y6 extends AbstractC2341881Gf1<C08Y5> {
    public C1GS9 LIZIZ;

    @Override // X.AbstractC2341881Gf1
    public final C08Y7 LIZLLL() {
        C08Y5 c08y5 = (C08Y5) this.LIZ;
        if (c08y5 != null) {
            return c08y5.getLiveLifeTopbarShowInfo();
        }
        return null;
    }

    public C08Y6(C1GS9 c1gs9) {
        this.LIZIZ = c1gs9;
    }

    @Override // X.AbstractC2341881Gf1
    public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        if (liveGoodsShelvesResponse.getLive_room_type() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2341881Gf1
    public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        C08Y3 c08y3 = new C08Y3(context);
        c08y3.setCouponMigrationInfo(this.LIZIZ);
        return c08y3;
    }

    @Override // X.AbstractC2341881Gf1
    public final void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment, int i, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C08Y5 c08y5 = (C08Y5) this.LIZ;
        if (c08y5 != null) {
            c08y5.LIZ(liveGoodsShelvesResponse, anchorId, fragment);
        }
    }
}
