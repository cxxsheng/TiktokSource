package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.common.tab.ECTabFeedManager;
import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174820gZJ<T extends Fragment> extends AbstractC1174810gZI<T> {
    public T g;
    public final C1174840gZL h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.h.LIZ();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object frag) {
        if (this.h != null) {
            Intrinsics.checkNotNullParameter(frag, "frag");
            return -2;
        }
        return super.getItemPosition(frag);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        ECTabFeedManager eCTabFeedManager;
        TabFeedModel tabFeedModelYk1;
        C1174840gZL c1174840gZL = this.h;
        if (c1174840gZL == null || (eCTabFeedManager = c1174840gZL.LIZ) == null || (tabFeedModelYk1 = eCTabFeedManager.Yk1(i)) == null) {
            return null;
        }
        return tabFeedModelYk1.tabName;
    }

    @Override // X.AbstractC1175200gZv
    public final long getItemId(int i) {
        ECTabFeedManager eCTabFeedManager;
        TabFeedModel tabFeedModelYk1;
        String str;
        Integer numValueOf;
        C1174840gZL c1174840gZL = this.h;
        if (c1174840gZL != null && (eCTabFeedManager = c1174840gZL.LIZ) != null && (tabFeedModelYk1 = eCTabFeedManager.Yk1(i)) != null && (str = tabFeedModelYk1.tabType) != null && (numValueOf = Integer.valueOf(str.hashCode())) != null) {
            long jIntValue = numValueOf.intValue();
            if (jIntValue != -1) {
                return jIntValue;
            }
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1174820gZJ(FragmentManager fragmentManager, InterfaceC1174850gZM interfaceC1174850gZM) {
        super(fragmentManager);
        C1174840gZL c1174840gZL = (C1174840gZL) interfaceC1174850gZM;
        c1174840gZL.LIZ();
        this.h = c1174840gZL;
    }

    @Override // X.AbstractC1175200gZv, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.g = (T) obj;
        super.setPrimaryItem(viewGroup, i, obj);
    }

    @Override // X.AbstractC1175200gZv, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        TabFeedModel tabFeedModelYk1;
        ECTabFeedManager eCTabFeedManager;
        super.destroyItem(container, i, obj);
        C1174840gZL c1174840gZL = this.h;
        if (c1174840gZL != null && (obj instanceof Fragment)) {
            Fragment fragment = (Fragment) obj;
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ECTabFeedManager eCTabFeedManager2 = c1174840gZL.LIZ;
            if (eCTabFeedManager2 != null && (tabFeedModelYk1 = eCTabFeedManager2.Yk1(i)) != null && (eCTabFeedManager = c1174840gZL.LIZ) != null) {
                C1174230gYM c1174230gYM = (C1174230gYM) eCTabFeedManager.b.getValue();
                c1174230gYM.getClass();
                Integer num = tabFeedModelYk1.feedType;
                if (num != null) {
                    int iIntValue = num.intValue();
                    Deque linkedList = (Deque) ((ConcurrentHashMap) c1174230gYM.LIZ.LIZ).remove(Integer.valueOf(iIntValue));
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        ((ConcurrentHashMap) c1174230gYM.LIZ.LIZ).put(Integer.valueOf(iIntValue), linkedList);
                    }
                    linkedList.add(fragment);
                }
            }
        }
    }
}
