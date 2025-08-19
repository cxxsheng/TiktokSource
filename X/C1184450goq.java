package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchExperienceFilterBarStruct;
import com.ss.android.ugc.aweme.discover.model.SearchExperienceFilterStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0goq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184450goq extends SearchCommonCard<SearchExperienceFilterStruct> implements InterfaceC1184530goy, InterfaceC891320Yr9 {
    public C1184460gor A;
    public C1184460gor B;
    public final InterfaceC1178310gew C;
    public final View D;
    public final RecyclerView E;
    public final RecyclerView F;
    public final ViewGroup z;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        return this.D;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        super.onAttachedToWindow();
        if (this.z.getPaddingTop() > 0) {
            ViewGroup viewGroup = this.z;
            viewGroup.setPadding(viewGroup.getPaddingLeft(), 0, this.z.getPaddingRight(), this.z.getPaddingBottom());
        }
        ViewGroup.LayoutParams layoutParams2 = getView().getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            layoutParams.setFullSpan(true);
        }
    }

    @Override // X.InterfaceC891320Yr9
    public final void LJJIIZ() {
        PoiClassFilterOptionStruct poiClassFilterOptionStruct;
        List<PoiOptionStruct> list;
        List<PoiOptionStruct> list2;
        PoiOptionStruct poiOptionStruct;
        C1184460gor c1184460gor;
        if (!C1183620gnV.LIZ()) {
            return;
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) C1183620gnV.LIZ;
        PoiClassFilterOptionStruct poiClassFilterOptionStruct2 = (PoiClassFilterOptionStruct) linkedHashMap.get(C1183620gnV.LIZJ);
        if (poiClassFilterOptionStruct2 != null && (list2 = poiClassFilterOptionStruct2.optionStructList) != null && (poiOptionStruct = list2.get(poiClassFilterOptionStruct2.defaultIndex)) != null && (c1184460gor = this.A) != null) {
            c1184460gor.LLLLJI(poiOptionStruct);
        }
        if (linkedHashMap.get(C1183620gnV.LIZLLL) != null) {
            C1184460gor c1184460gor2 = this.B;
            if (c1184460gor2 != null && (poiClassFilterOptionStruct = c1184460gor2.a) != null && (list = poiClassFilterOptionStruct.optionStructList) != null) {
                int i = 0;
                for (Object obj : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((PoiOptionStruct) obj).isSelected = false;
                    i = i2;
                }
            }
            C1184460gor c1184460gor3 = this.B;
            if (c1184460gor3 != null) {
                c1184460gor3.notifyDataSetChanged();
            }
        }
    }

    @Override // X.InterfaceC891320Yr9
    public final void LJJJJLL(Map<String, ? extends Object> map) {
        Set<Map.Entry<String, ? extends Object>> setEntrySet;
        List<PoiOptionStruct> list;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                String string = entry.getValue().toString();
                Map<String, PoiClassFilterOptionStruct> map2 = C1183620gnV.LIZ;
                PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) ((LinkedHashMap) C1183620gnV.LIZ).get(str);
                if (poiClassFilterOptionStruct != null && (list = poiClassFilterOptionStruct.optionStructList) != null) {
                    PoiOptionStruct poiOptionStruct = null;
                    for (PoiOptionStruct poiOptionStruct2 : list) {
                        String str2 = poiOptionStruct2.value;
                        if (str2 == null) {
                            str2 = null;
                        }
                        if (Intrinsics.areEqual(str2, string)) {
                            poiOptionStruct = poiOptionStruct2;
                        }
                    }
                    if (poiOptionStruct != null) {
                        LJLJJL(str, poiOptionStruct);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1184530goy
    public final void LJJIIZI(String filterName, PoiOptionStruct struct) {
        Intrinsics.checkNotNullParameter(filterName, "filterName");
        Intrinsics.checkNotNullParameter(struct, "struct");
        LJLJJL(filterName, struct);
        InterfaceC1178310gew interfaceC1178310gew = this.C;
        if (interfaceC1178310gew != null) {
            interfaceC1178310gew.LIZ(C1183620gnV.LIZIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184450goq(ViewGroup parent, CachalotContext context) throws Throwable {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = parent;
        this.C = (InterfaceC1178310gew) context.LIZLLL(InterfaceC1178310gew.class);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2fce, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.D = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.E = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wp1);
        this.F = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wp2);
    }

    public final void LJLJJL(String str, PoiOptionStruct poiOptionStruct) {
        PoiClassFilterOptionStruct poiClassFilterOptionStruct;
        PoiClassFilterOptionStruct poiClassFilterOptionStruct2;
        if (!C1183620gnV.LIZ()) {
            return;
        }
        if (Intrinsics.areEqual(str, C1183620gnV.LIZJ)) {
            if (poiOptionStruct.isSelected) {
                return;
            }
            C1184460gor c1184460gor = this.A;
            if (c1184460gor != null) {
                c1184460gor.LLLLJI(poiOptionStruct);
            }
            C1184460gor c1184460gor2 = this.A;
            if (c1184460gor2 != null && (poiClassFilterOptionStruct2 = c1184460gor2.a) != null) {
                C1183620gnV.LJFF(str, poiClassFilterOptionStruct2.optionStructList);
            }
        } else if (Intrinsics.areEqual(str, C1183620gnV.LIZLLL)) {
            if (poiOptionStruct.isSelected) {
                C1183620gnV.LJFF = false;
                C1184460gor c1184460gor3 = this.B;
                if (c1184460gor3 != null) {
                    c1184460gor3.LLLLIL(poiOptionStruct);
                }
            } else {
                C1183620gnV.LJFF = true;
                C1184460gor c1184460gor4 = this.B;
                if (c1184460gor4 != null) {
                    c1184460gor4.LLLLJI(poiOptionStruct);
                }
            }
            C1184460gor c1184460gor5 = this.B;
            if (c1184460gor5 != null && (poiClassFilterOptionStruct = c1184460gor5.a) != null) {
                C1183620gnV.LJFF(str, poiClassFilterOptionStruct.optionStructList);
            }
        }
        C1183620gnV.LIZJ();
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        SearchExperienceFilterBarStruct filterBar;
        List<PoiClassFilterOptionStruct> filterSettings;
        List<PoiOptionStruct> listReversed;
        String str;
        PoiOptionStruct poiOptionStruct;
        C1184460gor c1184460gor;
        C1184460gor c1184460gor2;
        SearchExperienceFilterBarStruct filterBar2;
        List<PoiClassFilterOptionStruct> filterSettings2;
        String str2;
        SearchExperienceFilterStruct searchExperienceFilterStruct = (SearchExperienceFilterStruct) obj;
        if (searchExperienceFilterStruct != null && (filterBar2 = searchExperienceFilterStruct.getFilterBar()) != null && (filterSettings2 = filterBar2.getFilterSettings()) != null && (!filterSettings2.isEmpty())) {
            String str3 = filterSettings2.get(0).name;
            if (str3 != null) {
                Map<String, PoiClassFilterOptionStruct> map = C1183620gnV.LIZ;
                C1183620gnV.LIZJ = str3;
            }
            if (filterSettings2.size() >= 2 && (str2 = filterSettings2.get(1).name) != null) {
                Map<String, PoiClassFilterOptionStruct> map2 = C1183620gnV.LIZ;
                C1183620gnV.LIZLLL = str2;
            }
        }
        if (C1183620gnV.LIZ()) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) C1183620gnV.LIZ;
            PoiClassFilterOptionStruct poiClassFilterOptionStruct = (PoiClassFilterOptionStruct) linkedHashMap.get(C1183620gnV.LIZJ);
            if (poiClassFilterOptionStruct != null && (c1184460gor2 = this.A) != null) {
                c1184460gor2.a = poiClassFilterOptionStruct;
                c1184460gor2.notifyDataSetChanged();
            }
            PoiClassFilterOptionStruct poiClassFilterOptionStruct2 = (PoiClassFilterOptionStruct) linkedHashMap.get(C1183620gnV.LIZLLL);
            if (poiClassFilterOptionStruct2 != null && (c1184460gor = this.B) != null) {
                c1184460gor.a = poiClassFilterOptionStruct2;
                c1184460gor.notifyDataSetChanged();
            }
            C1183620gnV.LJ();
            if (C1183620gnV.LIZ()) {
                LJJJJLL(C1183620gnV.LJ);
                C1183620gnV.LJ = null;
                return;
            }
            return;
        }
        RecyclerView recyclerView = this.E;
        final Context context = this.z.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(context) { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.SearchExperienceFilterCardV1$onBindData$3
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        });
        RecyclerView recyclerView2 = this.F;
        final Context context2 = this.z.getContext();
        recyclerView2.setLayoutManager(new LinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.experience.SearchExperienceFilterCardV1$onBindData$4
            @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
            public final boolean canScrollHorizontally() {
                return false;
            }
        });
        RecyclerView.ItemAnimator itemAnimator = this.E.getItemAnimator();
        if (itemAnimator != null) {
            itemAnimator.setChangeDuration(0L);
        }
        RecyclerView.ItemAnimator itemAnimator2 = this.F.getItemAnimator();
        if (itemAnimator2 != null) {
            itemAnimator2.setChangeDuration(0L);
        }
        if (searchExperienceFilterStruct == null || (filterBar = searchExperienceFilterStruct.getFilterBar()) == null || (filterSettings = filterBar.getFilterSettings()) == null) {
            return;
        }
        Iterator<T> it = filterSettings.iterator();
        while (it.hasNext()) {
            List<PoiOptionStruct> list = ((PoiClassFilterOptionStruct) it.next()).optionStructList;
            if (list != null) {
                for (PoiOptionStruct poiOptionStruct2 : list) {
                    String imgSelectedUrl = poiOptionStruct2.imgSelectedUrl;
                    Intrinsics.checkNotNullExpressionValue(imgSelectedUrl, "imgSelectedUrl");
                    if (imgSelectedUrl.length() > 0) {
                        Lighten.load(poiOptionStruct2.imgSelectedUrl).loadBitmap();
                    }
                    String imgUnselectedUrl = poiOptionStruct2.imgUnselectedUrl;
                    Intrinsics.checkNotNullExpressionValue(imgUnselectedUrl, "imgUnselectedUrl");
                    if (imgUnselectedUrl.length() > 0) {
                        Lighten.load(poiOptionStruct2.imgUnselectedUrl).loadBitmap();
                    }
                    String imgDarkUnselectedUrl = poiOptionStruct2.imgDarkUnselectedUrl;
                    Intrinsics.checkNotNullExpressionValue(imgDarkUnselectedUrl, "imgDarkUnselectedUrl");
                    if (imgDarkUnselectedUrl.length() > 0) {
                        Lighten.load(poiOptionStruct2.imgDarkUnselectedUrl).loadBitmap();
                    }
                }
            }
        }
        int i = filterSettings.get(0).defaultIndex;
        List<PoiOptionStruct> list2 = filterSettings.get(0).optionStructList;
        if (list2 != null) {
            for (PoiOptionStruct poiOptionStruct3 : list2) {
                String str4 = poiOptionStruct3.value;
                List<PoiOptionStruct> list3 = filterSettings.get(0).optionStructList;
                if (list3 != null && (poiOptionStruct = list3.get(i)) != null) {
                    str = poiOptionStruct.value;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str4, str)) {
                    poiOptionStruct3.isSelected = true;
                }
            }
        }
        this.A = new C1184460gor(filterSettings.get(0), this, false);
        if (filterSettings.size() >= 2) {
            PoiClassFilterOptionStruct poiClassFilterOptionStruct3 = filterSettings.get(1);
            List<PoiOptionStruct> list4 = filterSettings.get(1).optionStructList;
            if (list4 != null) {
                listReversed = CollectionsKt___CollectionsKt.reversed(list4);
            } else {
                listReversed = null;
            }
            poiClassFilterOptionStruct3.optionStructList = listReversed;
            this.B = new C1184460gor(filterSettings.get(1), this, true);
        }
        C1183620gnV.LIZLLL(filterSettings);
        this.E.setAdapter(this.A);
        this.F.setAdapter(this.B);
        if (!C1183620gnV.LIZ()) {
            return;
        }
        LJJJJLL(C1183620gnV.LJ);
        C1183620gnV.LJ = null;
    }
}
