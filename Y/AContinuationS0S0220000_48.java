package Y;

import X.C1332540kfh;
import android.view.View;
import androidx.fragment.app.Fragment;
import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectTabDynamicCoverComponent;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.component.FavTabDynamicCoverComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabDynamicCoverComponent;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public class AContinuationS0S0220000_48 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;
    public boolean z3;

    @Override // bolts.Continuation
    public final Object then(Task<Void> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS0S0220000_48 aContinuationS0S0220000_48, Task task) {
        View view;
        C1332540kfh c1332540kfh;
        Fragment fragment = ((CollectTabDynamicCoverComponent) aContinuationS0S0220000_48.l0).b;
        if (fragment != null) {
            view = fragment.getView();
        } else {
            view = null;
        }
        if (ViewUtils.LJII(view) && (c1332540kfh = (C1332540kfh) aContinuationS0S0220000_48.l1) != null) {
            c1332540kfh.LIZ(aContinuationS0S0220000_48.z2, aContinuationS0S0220000_48.z3);
        }
        return null;
    }

    public static final Object then$1(AContinuationS0S0220000_48 aContinuationS0S0220000_48, Task task) {
        View view;
        C1332540kfh c1332540kfh;
        Fragment fragment = ((FavTabDynamicCoverComponent) aContinuationS0S0220000_48.l0).b;
        if (fragment != null) {
            view = fragment.getView();
        } else {
            view = null;
        }
        if (ViewUtils.LJII(view) && (c1332540kfh = (C1332540kfh) aContinuationS0S0220000_48.l1) != null) {
            c1332540kfh.LIZ(aContinuationS0S0220000_48.z2, aContinuationS0S0220000_48.z3);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$2(AContinuationS0S0220000_48 aContinuationS0S0220000_48, Task task) {
        View view;
        C1332540kfh c1332540kfh;
        Fragment fragment = ((PostTabDynamicCoverComponent) aContinuationS0S0220000_48.l0).b;
        if (fragment != null) {
            view = fragment.getView();
        } else {
            view = null;
        }
        if (ViewUtils.LJII(view) && (c1332540kfh = (C1332540kfh) ((Ref.ObjectRef) aContinuationS0S0220000_48.l1).element) != null) {
            c1332540kfh.LIZ(aContinuationS0S0220000_48.z2, aContinuationS0S0220000_48.z3);
        }
        return null;
    }

    public AContinuationS0S0220000_48(Object obj, Object obj2, boolean z, boolean z2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
        this.z3 = z2;
    }
}
