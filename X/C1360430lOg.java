package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewCoverTextRootScene;
import com.ss.android.ugc.aweme.tools.infini.cover.newtext.NewHistoryTextAdapter;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1360430lOg extends PagerAdapter {
    public final FragmentActivity a;
    public final InterfaceC1360450lOi b;
    public final MutableLiveData<Pair<Integer, Integer>> c;
    public final HashMap<Integer, RecyclerView> d;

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
        InterfaceC1360450lOi interfaceC1360450lOi = this.b;
        if (interfaceC1360450lOi != null) {
            return interfaceC1360450lOi.getCount();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lOh] */
    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) throws Throwable {
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        ViewGroup viewGroup;
        NewHistoryTextAdapter newHistoryTextAdapter;
        List<Effect> list;
        Intrinsics.checkNotNullParameter(container, "container");
        if (this.d.get(Integer.valueOf(i)) != null) {
            RecyclerView recyclerView2 = this.d.get(Integer.valueOf(i));
            Intrinsics.checkNotNull(recyclerView2);
            recyclerView = recyclerView2;
        } else {
            recyclerView = new RecyclerView(container.getContext());
            recyclerView.setLayoutManager(new LinearLayoutManager(container.getContext(), 0, false));
            recyclerView.setAdapter(new NewHistoryTextAdapter(i, this.c, new InterfaceC2220308gA() { // from class: X.0lOh
                @Override // X.InterfaceC2220308gA
                public final void LIZIZ(int i2, int i3) {
                    Pair<Integer, Integer> value = this.LIZ.c.getValue();
                    if (value == null || value.getSecond().intValue() != i3) {
                        this.LIZ.c.postValue(new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3)));
                    }
                    InterfaceC1360450lOi interfaceC1360450lOi = this.LIZ.b;
                    if (interfaceC1360450lOi != null) {
                        interfaceC1360450lOi.LLIZ();
                    }
                }

                @Override // X.InterfaceC2220308gA
                public final void LIZ(int i2, int i3, Effect effect) {
                    Intrinsics.checkNotNullParameter(effect, "effect");
                    Pair<Integer, Integer> value = this.LIZ.c.getValue();
                    if (value == null || value.getSecond().intValue() != i3) {
                        this.LIZ.c.postValue(new Pair<>(Integer.valueOf(i2), Integer.valueOf(i3)));
                    }
                    InterfaceC1360450lOi interfaceC1360450lOi = this.LIZ.b;
                    if (interfaceC1360450lOi != null) {
                        interfaceC1360450lOi.LJJIL(effect);
                    }
                }
            }));
            recyclerView.setItemViewCacheSize(5);
            recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
            recyclerView.setHasFixedSize(true);
            this.d.put(Integer.valueOf(i), recyclerView);
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if ((adapter instanceof NewHistoryTextAdapter) && (newHistoryTextAdapter = (NewHistoryTextAdapter) adapter) != null && (list = newHistoryTextAdapter.d) != null && list.isEmpty()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), R.layout.__res_0x7f0d0ab4, container, false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hpa)).setText(this.a.getString(R.string.__res_0x7f117180));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = recyclerView;
        }
        ViewParent parent = recyclerView.getParent();
        if (parent != null && (parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, recyclerView);
        }
        container.addView(recyclerView);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object object) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(object, "object");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, (View) object);
    }

    public C1360430lOg(FragmentActivity activity, NewCoverTextRootScene newCoverTextRootScene, MutableLiveData textTemplateSelectPosition) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(textTemplateSelectPosition, "textTemplateSelectPosition");
        this.a = activity;
        this.b = newCoverTextRootScene;
        this.c = textTemplateSelectPosition;
        this.d = new HashMap<>();
    }
}
