package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08YC, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08YC extends AbstractC2341871Gf0<C08YB> {
    public C1GSS LIZIZ;

    @Override // X.AbstractC2341871Gf0
    public final C08YD LIZLLL() {
        C08YB c08yb = (C08YB) this.LIZ;
        if (c08yb != null) {
            return c08yb.getLiveLifeTopbarShowInfo();
        }
        return null;
    }

    public C08YC(C1GSS c1gss) {
        this.LIZIZ = c1gss;
    }

    @Override // X.AbstractC2341871Gf0
    public final boolean LIZIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        if (liveGoodsShelvesResponse.getLive_room_type() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2341871Gf0
    public final View LIZJ(Context context, LiveGoodsShelvesResponse liveGoodsShelvesResponse) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        C08YA c08ya = new C08YA(context);
        c08ya.setCouponMigrationInfo(this.LIZIZ);
        return c08ya;
    }

    @Override // X.AbstractC2341871Gf0
    public final void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment, int i, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C08YB c08yb = (C08YB) this.LIZ;
        if (c08yb != null) {
            c08yb.LIZ(liveGoodsShelvesResponse, anchorId, fragment);
        }
    }
}
