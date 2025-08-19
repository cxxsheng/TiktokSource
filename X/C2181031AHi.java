package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.viewpager2.adapter.FragmentStateAdapter;
import com.bytedance.ies.ugc.aweme.learning.feed.card.fragment.LearningVideoFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181031AHi extends FragmentStateAdapter {
    public final InterfaceC882380Ycj a;
    public final C1AIX b;
    public final List<LearningVideoFragment> c;
    public List<C414000G5b> d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        Aweme awemeLIZIZ = this.d.get(i).LIZIZ();
        if (awemeLIZIZ != null) {
            i = awemeLIZIZ.hashCode();
        }
        return i;
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final boolean containsItem(long j) {
        Long lValueOf;
        List<C414000G5b> list = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (((C414000G5b) it.next()).LIZIZ() != null) {
                lValueOf = Long.valueOf(r0.hashCode());
            } else {
                lValueOf = null;
            }
            arrayList.add(lValueOf);
        }
        return arrayList.contains(Long.valueOf(j));
    }

    @Override // androidx.viewpager2.adapter.FragmentStateAdapter
    public final Fragment createFragment(int i) {
        if (i < ((ArrayList) this.c).size()) {
            Object obj = ((ArrayList) this.c).get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            return (Fragment) obj;
        }
        LearningVideoFragment learningVideoFragment = new LearningVideoFragment();
        Bundle bundle = new Bundle();
        bundle.putInt("position", i);
        learningVideoFragment.setArguments(bundle);
        InterfaceC882380Ycj interfaceC882380Ycj = this.a;
        Intrinsics.checkNotNullParameter(interfaceC882380Ycj, "<set-?>");
        learningVideoFragment.g = interfaceC882380Ycj;
        C1AIX c1aix = this.b;
        Intrinsics.checkNotNullParameter(c1aix, "<set-?>");
        learningVideoFragment.h = c1aix;
        ((ArrayList) this.c).add(learningVideoFragment);
        return learningVideoFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181031AHi(FragmentManager fragmentManager, Lifecycle lifecycle, InterfaceC882380Ycj scrollPlayPage, C1AIX mVhContext) {
        super(fragmentManager, lifecycle);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(scrollPlayPage, "scrollPlayPage");
        Intrinsics.checkNotNullParameter(mVhContext, "mVhContext");
        this.a = scrollPlayPage;
        this.b = mVhContext;
        this.c = new ArrayList();
        this.d = new ArrayList();
    }
}
