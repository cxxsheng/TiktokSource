package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.utils.LivePanelsOptUtil;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedList;

/* renamed from: X.07Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1891007Mb extends ViewModel {
    public final LinkedList<C06SN> a = new LinkedList<>();
    public final LinkedList<C07MY> b = new LinkedList<>();
    public final LinkedList<C06SP> c = new LinkedList<>();
    public final LinkedList<C1794606th> d = new LinkedList<>();
    public DataCenter e;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
    }

    public final boolean Yk1() {
        C1892107Mm c1892107MmLIZ;
        if (!LivePanelsOptUtil.LIZIZ(this.e) || (c1892107MmLIZ = ((C1892707Ms) LivePanelsOptUtil.LIZJ.getValue()).LIZ()) == null || !c1892107MmLIZ.LIZ() || !c1892107MmLIZ.LIZJ()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Zk1(ViewGroup viewGroup) {
        ViewGroup viewGroup2;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof C06SN) {
                this.a.add(childAt);
                LivePanelsOptUtil.LIZJ("缓存了IMMoreContactLayout");
            } else if (childAt instanceof C07MY) {
                this.b.add(childAt);
                LivePanelsOptUtil.LIZJ("缓存了OptionDescItemLayoutV2");
            } else if (childAt instanceof C06SP) {
                this.c.add(childAt);
                LivePanelsOptUtil.LIZJ("缓存了IMContactLayoutV2");
            } else if (childAt instanceof C1794606th) {
                this.d.add(childAt);
                LivePanelsOptUtil.LIZJ("缓存了RecommendToFriendsLayout");
            }
            if ((childAt instanceof ViewGroup) && (viewGroup2 = (ViewGroup) childAt) != null) {
                Zk1(viewGroup2);
            }
        }
    }
}
