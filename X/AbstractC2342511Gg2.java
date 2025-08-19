package X;

import androidx.fragment.app.Fragment;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;

/* renamed from: X.1Gg2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2342511Gg2 extends Fragment implements SceneInterface {
    public final int c;

    public AbstractC2342511Gg2() {
        this(0);
    }

    public void AV(C2342551Gg6 c2342551Gg6) {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/live/goodsshelves/ui/BaseGoodsShelvesListFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseGoodsShelvesListFragment";
    }

    public void setCouponMigrationInfo(C1GS9 c1gs9) {
    }

    public abstract void uV();

    public abstract void vV();

    public int wV() {
        return 0;
    }

    public void xV(String str) {
    }

    public abstract void zV(int i, boolean z);

    public int getListTab() {
        return this.c;
    }

    public AbstractC2342511Gg2(int i) {
        this.c = 1;
    }
}
