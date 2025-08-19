package X;

import Y.AObjectS33S0000000_25;
import Y.AObjectS46S0000000_43;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedSimpleArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import com.bytedance.android.livesdk.link.model.IPkSubTab;
import com.bytedance.android.livesdk.link.model.IPkSubTabKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1776, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1776 extends FragmentPagerAdapter {
    public final FragmentManager a;
    public final C177Y b;
    public final Lazy c;
    public final Lazy d;
    public final RenamedArrayMap<String, Integer> e;

    public final List<AbstractC210193177c> LJJ() {
        return (List) this.c.getValue();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        if (LJJ().isEmpty()) {
            return 0;
        }
        return LJJ().size();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final Fragment getItem(int i) {
        return LJJ().get(i);
    }

    public final Fragment getFragment(int i) {
        if (i >= 0 && i < LJJ().size()) {
            return LJJ().get(i);
        }
        return null;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter
    public final long getItemId(int i) {
        return LJJ().get(i).uV().hashCode();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        Fragment fragment = (Fragment) obj;
        Bundle arguments = fragment.getArguments();
        if (arguments != null && arguments.containsKey("_uuid")) {
            Integer num = this.e.get(arguments.getString("_uuid"));
            if (num != null) {
                if (num.intValue() == CollectionsKt___CollectionsKt.indexOf((List<? extends Fragment>) LJJ(), fragment)) {
                    return -1;
                }
                return -2;
            }
            return -2;
        }
        return super.getItemPosition(obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJI(List<? extends IPkSubTab> list) {
        int i;
        Long lValueOf;
        int i2 = 0;
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            int size2 = LJJ().size();
            for (Object obj : list) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                IPkSubTab iPkSubTab = (IPkSubTab) obj;
                IPkSubTabKey key = iPkSubTab.getKey();
                String name = iPkSubTab.getName();
                if (name == null) {
                    name = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadType-");
                sb.append(AnonymousClass1775.LIZ(key));
                sb.append("-actId-");
                if (key != null) {
                    lValueOf = Long.valueOf(key.getFlexActivityId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append('-');
                sb.append(name);
                String strRelease = StringBuilderCache.release(sb);
                Object objZe = ((RenamedSimpleArrayMap) this.d.getValue()).get(strRelease);
                if (objZe == null) {
                    objZe = this.b.Ze(iPkSubTab);
                    ((RenamedSimpleArrayMap) this.d.getValue()).put(strRelease, objZe);
                }
                if (i2 >= size2) {
                    LJJ().add(objZe);
                } else {
                    LJJ().set(i2, objZe);
                }
                i2 = i3;
            }
            if (size < size2 && size <= (i = size2 - 1)) {
                while (true) {
                    LJJ().remove(i);
                    if (i == size) {
                        break;
                    } else {
                        i--;
                    }
                }
            }
            notifyDataSetChanged();
            return;
        }
        LJJ().clear();
        ((RenamedSimpleArrayMap) this.d.getValue()).clear();
        notifyDataSetChanged();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1776(FragmentManager fragmentManager, C176P generateCallback) {
        super(fragmentManager);
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(generateCallback, "generateCallback");
        this.a = fragmentManager;
        this.b = generateCallback;
        this.c = LazyKt__LazyJVMKt.lazy(new AObjectS33S0000000_25(2));
        this.d = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(175));
        this.e = new RenamedArrayMap<>();
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final Object instantiateItem(ViewGroup container, int i) {
        Intrinsics.checkNotNullParameter(container, "container");
        Object objInstantiateItem = super.instantiateItem(container, i);
        Intrinsics.checkNotNull(objInstantiateItem, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.pk.dialog.fragment.BaseSubFragment");
        AbstractC210193177c abstractC210193177c = (AbstractC210193177c) objInstantiateItem;
        String strUV = abstractC210193177c.uV();
        Bundle arguments = abstractC210193177c.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putString("_uuid", strUV);
        if (!abstractC210193177c.isStateSaved()) {
            abstractC210193177c.setArguments(arguments);
        }
        this.e.put(strUV, Integer.valueOf(i));
        return abstractC210193177c;
    }

    @Override // androidx.fragment.app.FragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        super.destroyItem(container, i, obj);
    }
}
