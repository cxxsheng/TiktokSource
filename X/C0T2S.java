package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tools.infini.text.InfiniEditTextPanelBottomAreaScene;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T2S, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0T2S extends PagerAdapter {
    public final LifecycleOwner a;
    public final InterfaceC2165008Tl b;
    public final MutableLiveData<Pair<Integer, Integer>> c;
    public final Function1<Effect, Unit> d;
    public final Function1<String, Unit> e;
    public final HashMap<Integer, RecyclerView> f;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object object) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(object, "object");
        return view == object;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<C740630Sug> tabList;
        InterfaceC2165008Tl interfaceC2165008Tl = this.b;
        if (interfaceC2165008Tl != null && (tabList = interfaceC2165008Tl.getTabList()) != null) {
            return tabList.size();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009e  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object instantiateItem(android.view.ViewGroup r14, int r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0T2S.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    public C0T2S(FragmentActivity activity, LifecycleOwner lifecycleOwner, InfiniEditTextPanelBottomAreaScene infiniEditTextPanelBottomAreaScene, MutableLiveData selectPosition, Function1 mobFunc, Function1 retryFunc) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(selectPosition, "selectPosition");
        Intrinsics.checkNotNullParameter(mobFunc, "mobFunc");
        Intrinsics.checkNotNullParameter(retryFunc, "retryFunc");
        this.a = lifecycleOwner;
        this.b = infiniEditTextPanelBottomAreaScene;
        this.c = selectPosition;
        this.d = mobFunc;
        this.e = retryFunc;
        this.f = new HashMap<>();
    }
}
