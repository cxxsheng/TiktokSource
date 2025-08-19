package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.api.mall.categorytab.CategoryTabId;
import com.bytedance.android.shopping.api.mall.model.MallCategoryTab;
import com.bytedance.android.shopping.api.mall.model.TabIcon;
import com.bytedance.android.shopping.api.mall.model.TabUIConfig;
import com.bytedance.forest.utils.LoaderUtils;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.view.ViewConfigHelper;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0NPG, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NPG extends RecyclerView.Adapter<MallCategoryTabLayout.ViewHolder> implements C0NPT {
    public final Context a;
    public final boolean b;
    public final Function2<Integer, MallCategoryTab, Unit> c;
    public final Function2<String, Integer, Unit> d;
    public final Function0<Boolean> e;
    public final C0NPS f;
    public final C592990N7m g;
    public final Set<String> h;
    public final Map<String, C593050N7s> i;
    public final Map<String, Boolean> j;
    public boolean k;
    public TabUIConfig l;

    /* renamed from: m, reason: collision with root package name */
    public final List<MallCategoryTab> f1838m;
    public final String n;
    public String o;
    public final Set<Integer> p;
    public final Set<String> q;

    @Override // X.C0NPT
    public final String LJJJZ() {
        return this.o;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.f1838m).size();
    }

    @Override // X.C0NPT
    public final boolean LJJJLL(String str) {
        return Intrinsics.areEqual(str, this.n);
    }

    @Override // X.C0NPT
    public final boolean LJJIII(int i) {
        String tabId;
        MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(this.f1838m, i);
        if (mallCategoryTab != null) {
            tabId = mallCategoryTab.getTabId();
        } else {
            tabId = null;
        }
        return Intrinsics.areEqual(tabId, this.n);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(this.f1838m, i);
        if (mallCategoryTab == null) {
            return super.getItemViewType(i);
        }
        TabIcon iconConf = mallCategoryTab.getIconConf();
        boolean z = this.k;
        if (iconConf != null) {
            if (!z) {
                LoaderUtils loaderUtils = LoaderUtils.INSTANCE;
                if (loaderUtils.isNotNullOrEmpty(iconConf.getLightIcon()) && loaderUtils.isNotNullOrEmpty(iconConf.getSelectedLightIcon())) {
                    return 1;
                }
            } else {
                LoaderUtils loaderUtils2 = LoaderUtils.INSTANCE;
                if (loaderUtils2.isNotNullOrEmpty(iconConf.getDarkIcon()) && loaderUtils2.isNotNullOrEmpty(iconConf.getSelectedDarkIcon())) {
                    return 1;
                }
            }
        }
        if (mallCategoryTab.getAnimation() != null) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int iRoundToInt;
        MallCategoryTabLayout.ViewHolder holder = (MallCategoryTabLayout.ViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MallCategoryTab mallCategoryTab = (MallCategoryTab) CollectionsKt___CollectionsKt.getOrNull(this.f1838m, i);
        if (mallCategoryTab != null) {
            if (this.o == null) {
                this.o = this.n;
            }
            if (mallCategoryTab.getAnimation() != null) {
                this.p.add(Integer.valueOf(i));
            }
            if (this.b) {
                if (i == 0) {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.l.getMarginLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                } else {
                    iRoundToInt = ViewConfigHelper.LIZIZ().LJIILLIIL;
                }
                holder.itemView.setPadding(iRoundToInt, 0, 0, 0);
            }
            String str = this.o;
            if (str != null) {
                boolean z = this.k;
                holder.getClass();
                holder.i2(mallCategoryTab, Intrinsics.areEqual(mallCategoryTab.getTabId(), str), z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS16S0200000_2(holder, mallCategoryTab, 387));
                return;
            }
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final C0NPW c0npw = new C0NPW(this.a);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0npw, new ViewGroup.LayoutParams(-2, -1));
        if (i == 1) {
            final Function2<Integer, MallCategoryTab, Unit> function2 = this.c;
            final Function2<String, Integer, Unit> function22 = this.d;
            final Function0<Boolean> function0 = this.e;
            final C0NPS c0nps = this.f;
            final C592990N7m c592990N7m = this.g;
            final Set<String> set = this.h;
            final Map<String, C593050N7s> map = this.i;
            final Map<String, Boolean> map2 = this.j;
            final Set<String> set2 = this.q;
            return new MallCategoryTabLayout.ViewHolder(c0npw, function2, function22, function0, c0nps, c592990N7m, set, map, map2, set2) { // from class: X.0NPI
                public final C0NPW l;

                @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout.ViewHolder
                public final void i2(MallCategoryTab data, boolean z, boolean z2) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    super.i2(data, z, z2);
                    this.l.setVisibility(0);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0npw, function2, function22, function0, c0nps, c592990N7m, set, map, map2, set2);
                    Intrinsics.checkNotNullParameter(c0npw, "tabItemView");
                    Intrinsics.checkNotNullParameter(function2, "onClickListener");
                    Intrinsics.checkNotNullParameter(function22, "onShowCallback");
                    Intrinsics.checkNotNullParameter(function0, "enableBottomLineShow");
                    Intrinsics.checkNotNullParameter(set2, "realShowLottieTabSet");
                    this.l = c0npw;
                }
            };
        }
        final Function2<Integer, MallCategoryTab, Unit> function23 = this.c;
        final Function2<String, Integer, Unit> function24 = this.d;
        final Function0<Boolean> function02 = this.e;
        final C0NPS c0nps2 = this.f;
        final C592990N7m c592990N7m2 = this.g;
        final Set<String> set3 = this.h;
        final Map<String, C593050N7s> map3 = this.i;
        final Map<String, Boolean> map4 = this.j;
        final Set<String> set4 = this.q;
        return new MallCategoryTabLayout.ViewHolder(c0npw, function23, function24, function02, c0nps2, c592990N7m2, set3, map3, map4, set4) { // from class: X.0NPJ
            public final C0NPW l;

            @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.tablayout.MallCategoryTabLayout.ViewHolder
            public final void i2(MallCategoryTab data, boolean z, boolean z2) {
                Intrinsics.checkNotNullParameter(data, "data");
                super.i2(data, z, z2);
                this.l.setVisibility(0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0npw, function23, function24, function02, c0nps2, c592990N7m2, set3, map3, map4, set4);
                Intrinsics.checkNotNullParameter(c0npw, "tabItemView");
                Intrinsics.checkNotNullParameter(function23, "onClickListener");
                Intrinsics.checkNotNullParameter(function24, "onShowCallback");
                Intrinsics.checkNotNullParameter(function02, "enableBottomLineShow");
                Intrinsics.checkNotNullParameter(set4, "realShowLottieTabSet");
                this.l = c0npw;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0NPG(Context context, boolean z, Function2<? super Integer, ? super MallCategoryTab, Unit> onClickListener, Function2<? super String, ? super Integer, Unit> onShowCallback, Function0<Boolean> enableBottomLineShow, C0NPS c0nps, C592990N7m c592990N7m, Set<String> set, Map<String, C593050N7s> map, Map<String, Boolean> map2, boolean z2, TabUIConfig tabUIConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        Intrinsics.checkNotNullParameter(onShowCallback, "onShowCallback");
        Intrinsics.checkNotNullParameter(enableBottomLineShow, "enableBottomLineShow");
        Intrinsics.checkNotNullParameter(tabUIConfig, "tabUIConfig");
        this.a = context;
        this.b = z;
        this.c = onClickListener;
        this.d = onShowCallback;
        this.e = enableBottomLineShow;
        this.f = c0nps;
        this.g = c592990N7m;
        this.h = set;
        this.i = map;
        this.j = map2;
        this.k = z2;
        this.l = tabUIConfig;
        this.f1838m = new ArrayList();
        CategoryTabId categoryTabId = CategoryTabId.HOME;
        this.n = categoryTabId.getId();
        categoryTabId.getId();
        this.p = new LinkedHashSet();
        this.q = new LinkedHashSet();
    }
}
