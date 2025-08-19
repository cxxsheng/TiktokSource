package X;

import com.bytedance.android.shopping.searchsimilar.model.SortRuleInfo;
import com.bytedance.android.shopping.searchsimilar.viewmodel.SimilarProductVM;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0DO3, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DO3 {
    public TabLayout LIZJ;
    public SimilarProductVM LIZLLL;
    public boolean LIZ = true;
    public List<SortRuleInfo> LIZIZ = new ArrayList();
    public int LJ = -1;
    public int LJFF = 1;

    public final List<Integer> LIZ(int i) {
        SortRuleInfo sortRuleInfo = (SortRuleInfo) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ, i);
        if (sortRuleInfo != null) {
            return sortRuleInfo.getSubSortType();
        }
        return null;
    }
}
