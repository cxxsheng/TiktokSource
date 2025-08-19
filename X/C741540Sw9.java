package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectDataConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C741540Sw9 extends FragmentStatePagerAdapter {
    public List<EffectCategoryResponse> a;
    public final Context b;
    public Fragment c;
    public final List<Effect> d;
    public final InterfaceC741310Svm e;
    public int f;
    public final InterfaceC741440Svz g;
    public boolean h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.a.size();
    }

    public final EffectCategoryResponse LJJ(int i) {
        if (i < this.a.size()) {
            return this.a.get(i);
        }
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        if (i == getCount() - 1) {
            return this.b.getString(R.string.__res_0x7f118797);
        }
        return this.a.get(i).getName();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter
    public final Fragment getItem(int i) {
        if (i == getCount() - 1 && !this.h) {
            return new C1AI1();
        }
        if (C0S20.LIZ(this.a.get(i).getKey())) {
            List<Effect> effects = this.a.get(i).getTotalEffects();
            String category = this.a.get(i).getKey();
            InterfaceC741440Svz effectConfig = this.g;
            int i2 = this.f;
            Intrinsics.checkNotNullParameter(effects, "effects");
            Intrinsics.checkNotNullParameter(category, "category");
            Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
            Bundle bundle = new Bundle();
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) effects);
            Intrinsics.checkNotNull(mutableList, "null cannot be cast to non-null type java.util.ArrayList<out android.os.Parcelable>");
            bundle.putParcelableArrayList("effect_list", (ArrayList) mutableList);
            bundle.putString("effect_category", category);
            C741330Svo c741330Svo = new C741330Svo();
            c741330Svo.setArguments(bundle);
            c741330Svo.g = effectConfig;
            c741330Svo.h = i2;
            c741330Svo.l = this.e;
            return c741330Svo;
        }
        List<Effect> effects2 = this.a.get(i).getTotalEffects();
        String category2 = this.a.get(i).getKey();
        InterfaceC741440Svz effectConfig2 = this.g;
        int i3 = this.f;
        Intrinsics.checkNotNullParameter(effects2, "effects");
        Intrinsics.checkNotNullParameter(category2, "category");
        Intrinsics.checkNotNullParameter(effectConfig2, "effectConfig");
        Bundle bundle2 = new Bundle();
        List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) effects2);
        Intrinsics.checkNotNull(mutableList2, "null cannot be cast to non-null type java.util.ArrayList<out android.os.Parcelable>");
        bundle2.putParcelableArrayList("effect_list", (ArrayList) mutableList2);
        bundle2.putString("effect_category", category2);
        C741380Svt c741380Svt = new C741380Svt();
        c741380Svt.setArguments(bundle2);
        c741380Svt.g = effectConfig2;
        c741380Svt.h = i3;
        c741380Svt.l = this.e;
        return c741380Svt;
    }

    public final void setData(List<EffectCategoryResponse> list) {
        if (list == null) {
            return;
        }
        this.a = list;
        ((ArrayList) this.d).clear();
        ArrayList arrayList = new ArrayList();
        Iterator<EffectCategoryResponse> it = this.a.iterator();
        while (it.hasNext()) {
            List<Effect> totalEffects = it.next().getTotalEffects();
            if (totalEffects != null) {
                arrayList.addAll(totalEffects);
            }
        }
        if (this.f >= 0) {
            for (int i = 0; i < this.f && i < arrayList.size(); i++) {
                Effect effect = (Effect) arrayList.get(i);
                if (this.e.getEffectPlatform() != null && !this.e.getEffectPlatform().LJJIIJZLJL(effect, true, false)) {
                    ((ArrayList) this.d).add(effect);
                }
            }
        } else {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Effect effect2 = (Effect) it2.next();
                if (this.e.getEffectPlatform() != null && !this.e.getEffectPlatform().LJJIIJZLJL(effect2, true, false)) {
                    ((ArrayList) this.d).add(effect2);
                }
            }
        }
        this.e.start(this.d);
        notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.FragmentStatePagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void setPrimaryItem(ViewGroup viewGroup, int i, Object obj) {
        this.c = (Fragment) obj;
        super.setPrimaryItem(viewGroup, i, obj);
    }

    public C741540Sw9(FragmentManager fragmentManager, FragmentActivity fragmentActivity, C1FMM c1fmm, EffectDataConfig effectDataConfig) {
        super(fragmentManager);
        this.a = new ArrayList();
        this.d = new ArrayList();
        this.h = false;
        this.b = fragmentActivity;
        this.e = c1fmm;
        this.g = effectDataConfig;
    }
}
