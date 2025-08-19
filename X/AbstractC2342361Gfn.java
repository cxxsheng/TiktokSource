package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gfn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2342361Gfn extends Fragment implements SceneInterface {
    public final int c;

    public AbstractC2342361Gfn() {
        this(0);
    }

    public abstract void AV(int i, boolean z);

    public void BV(C2342541Gg5 c2342541Gg5) {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/locallife/live/goodsshelves/ui/BaseGoodsShelvesListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseGoodsShelvesListFragment";
    }

    public void setCouponMigrationInfo(C1GSS c1gss) {
    }

    public abstract void uV();

    public void vV(LiveGoodsShelvesResponse liveGoodsShelvesResponse, C2342231Gfa c2342231Gfa, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
    }

    public abstract void wV();

    public int xV() {
        return 0;
    }

    public void zV(String str) {
    }

    public int getListTab() {
        return this.c;
    }

    public AbstractC2342361Gfn(int i) {
        this.c = 1;
    }
}
