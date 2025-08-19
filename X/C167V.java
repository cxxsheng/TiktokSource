package X;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOption;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchOptionType;
import com.ss.android.ugc.aweme.poi.bean.PoiUgcSearchSortBy;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcPageTab;
import com.ss.android.ugc.aweme.poi.ugc.model.UgcSelectiveBarParams;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.167V, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C167V extends LazyFragmentPagerAdapter {
    public final List<UgcPageTab> a;
    public final PoiBundle b;
    public final UgcSelectiveBarParams c;
    public final long d;
    public PoiUgcSearchOption e;
    public String f;
    public final HashMap<String, String> g;
    public String h;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<UgcPageTab> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public final void LJJ(String str) {
        this.f = str;
        this.e = new PoiUgcSearchOption(PoiUgcSearchOptionType.SORT_BY.getValue(), PoiUgcSearchSortBy.SERVER_DEFAULT.getValue(), 0, 0L);
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
    public final long getItemId(int i) {
        int iHashCode;
        long itemId = super.getItemId(i);
        String str = this.f;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return itemId + iHashCode;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final CharSequence getPageTitle(int i) {
        UgcPageTab ugcPageTab;
        String title;
        List<UgcPageTab> list = this.a;
        if (list != null && (ugcPageTab = list.get(i)) != null && (title = ugcPageTab.getTitle()) != null) {
            return title;
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
    public final Fragment getItem(ViewGroup viewGroup, int i) {
        String moduleType;
        String str;
        String str2;
        Integer type;
        Integer type2;
        UgcPageTab ugcPageTab;
        List<UgcPageTab> list = this.a;
        PoiBundle poiBundleCopy = null;
        if (list != null && (ugcPageTab = list.get(i)) != null) {
            moduleType = ugcPageTab.getModuleType();
        } else {
            moduleType = null;
        }
        StringBuilder sb = new StringBuilder();
        List<UgcPageTab> list2 = this.a;
        if (list2 != null) {
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                UgcPageTab ugcPageTab2 = (UgcPageTab) obj;
                if (i2 == 0) {
                    sb.append(ugcPageTab2.getModuleType());
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(',');
                    sb2.append(ugcPageTab2.getModuleType());
                    sb.append(StringBuilderCache.release(sb2));
                }
                i2 = i3;
            }
        }
        PoiBundle poiBundle = this.b;
        if (poiBundle != null) {
            poiBundleCopy = poiBundle.copy();
        }
        HashMap<String, String> map = new HashMap<>();
        HashMap<String, String> map2 = this.g;
        if (map2 != null) {
            map.putAll(map2);
        }
        String str3 = "";
        if (moduleType == null) {
            str = "";
        } else {
            str = moduleType;
        }
        map.put("module_type", str);
        map.put("first_landing_tab", this.h);
        if (poiBundleCopy != null) {
            poiBundleCopy.ugcMobParams = map;
        }
        long j = this.d;
        UgcSelectiveBarParams ugcSelectiveBarParams = this.c;
        if (ugcSelectiveBarParams != null && (type2 = ugcSelectiveBarParams.getType()) != null && type2.intValue() == 1) {
            str2 = "";
        } else {
            str2 = this.f;
        }
        UgcSelectiveBarParams ugcSelectiveBarParams2 = this.c;
        if (ugcSelectiveBarParams2 != null && (type = ugcSelectiveBarParams2.getType()) != null && type.intValue() == 1) {
            str3 = this.f;
        }
        return C1914490zoK.LIZ(j, poiBundleCopy, str2, str3, moduleType, sb.toString(), this.e, null, 128);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C167V(List<UgcPageTab> list, PoiBundle poiBundle, UgcSelectiveBarParams ugcSelectiveBarParams, long j, PoiUgcSearchOption option, FragmentManager fm) {
        HashMap<String, String> map;
        super(fm);
        Intrinsics.checkNotNullParameter(option, "option");
        Intrinsics.checkNotNullParameter(fm, "fm");
        this.a = list;
        this.b = poiBundle;
        this.c = ugcSelectiveBarParams;
        this.d = j;
        this.e = option;
        this.h = "";
        setShouldRemoveFragment(true);
        if (poiBundle != null) {
            map = poiBundle.ugcMobParams;
        } else {
            map = null;
        }
        this.g = map;
    }
}
