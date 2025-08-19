package X;

import Y.AObjectS180S0100000_43;
import android.content.res.Resources;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.ui.NoSwipeViewPager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17C1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17C1 extends RecyclerView.ViewHolder {
    public final C17C2 a;
    public final AObjectS180S0100000_43 b;
    public final NoSwipeViewPager c;
    public MutableLiveData<Integer> d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17C1(View itemView, FragmentManager fm, List<C210171176g> tabFragmentCache, InterfaceC293720BWl typePool) throws Resources.NotFoundException {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(tabFragmentCache, "tabFragmentCache");
        Intrinsics.checkNotNullParameter(typePool, "typePool");
        this.b = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 109);
        NoSwipeViewPager noSwipeViewPager = (NoSwipeViewPager) itemView;
        this.c = noSwipeViewPager;
        C17C2 c17c2 = new C17C2(fm, tabFragmentCache, typePool);
        this.a = c17c2;
        noSwipeViewPager.setAdapter(c17c2);
        noSwipeViewPager.addOnPageChangeListener(new ViewPager.SimpleOnPageChangeListener() { // from class: X.17CW
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                MutableLiveData<Integer> mutableLiveData = this.a.d;
                if (mutableLiveData != null) {
                    mutableLiveData.setValue(Integer.valueOf(i));
                }
            }
        });
    }
}
