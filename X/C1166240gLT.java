package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.EcSearchSliceBffData;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.init.EcomSearchSliceHelper;
import com.ss.android.ugc.aweme.search.common.result.sug.viewholder.slice.settings.EcSearchSliceSugAb;
import com.ss.android.ugc.aweme.settings.newdesgin.SearchNewDesignEraAB;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166240gLT extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<SearchSugEntity> a = new ArrayList();
    public String b;
    public String c;
    public InterfaceC1164620gIr d;
    public final WeakReference<Fragment> e;
    public SlcRenderContext f;
    public ISlcTemplateLoader g;
    public final boolean h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String sliceName;
        SugExtraInfo sugExtraInfoLJ;
        EcSearchSliceBffData ecSearchSliceBffData;
        SugExtraInfo sugExtraInfoLJ2;
        EcSearchSliceBffData ecSearchSliceBffData2;
        SearchSugEntity searchSugEntity;
        SugExtraInfo sugExtraInfoLJ3;
        Integer ecommerceSugType;
        if (i == 0 && !this.h) {
            return 1;
        }
        if (i >= 0 && i < this.a.size() && (searchSugEntity = this.a.get(i)) != null && (sugExtraInfoLJ3 = searchSugEntity.LJ()) != null && (ecommerceSugType = sugExtraInfoLJ3.getEcommerceSugType()) != null && ecommerceSugType.intValue() == 2) {
            return 2;
        }
        if (!this.h || i < 0 || i >= this.a.size()) {
            return 0;
        }
        SearchSugEntity searchSugEntity2 = this.a.get(i);
        if (searchSugEntity2 == null || (sugExtraInfoLJ2 = searchSugEntity2.LJ()) == null || (ecSearchSliceBffData2 = sugExtraInfoLJ2.getEcSearchSliceBffData()) == null || (sliceName = ecSearchSliceBffData2.getSliceName()) == null) {
            sliceName = "";
        }
        if (sliceName.isEmpty() || searchSugEntity2 == null || (sugExtraInfoLJ = searchSugEntity2.LJ()) == null || (ecSearchSliceBffData = sugExtraInfoLJ.getEcSearchSliceBffData()) == null) {
            return 0;
        }
        return ecSearchSliceBffData.getViewHolderType();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof InterfaceC1165160gJj) {
            ((InterfaceC1165160gJj) viewHolder).LLFZ(i, this.a.get(i), this.b, this.c);
        }
    }

    public C1166240gLT(FragmentActivity fragmentActivity, Fragment fragment) {
        boolean zLIZ = EcSearchSliceSugAb.LIZ();
        this.h = zLIZ;
        this.e = new WeakReference<>(fragment);
        if (zLIZ) {
            EcomSearchSliceHelper.LIZJ();
            ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(fragmentActivity, EcomSearchSliceHelper.LIZ());
            String strLIZ = EcomSearchSliceHelper.LIZ();
            SlcExprCacheManager exprCache = pageLoader.getExprCache();
            SlcRenderContext slcRenderContext = new SlcRenderContext(fragmentActivity, strLIZ, new SlcExprContext(exprCache == null ? new SlcExprCacheManager(1000) : exprCache));
            slcRenderContext.setEnableTouchEvent(true);
            slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
            pageLoader.preCreateTemplateView(slcRenderContext);
            Pair pair = TuplesKt.to(slcRenderContext, pageLoader);
            if (pair != null) {
                this.f = (SlcRenderContext) pair.getFirst();
                this.g = (ISlcTemplateLoader) pair.getSecond();
            }
        }
    }

    public final void LLLLIL(RecyclerView recyclerView, final List list) {
        if (this.h && C180600fx.LIZ == 1 && EcSearchSliceSugAb.LIZ()) {
            if (recyclerView != null) {
                recyclerView.scrollToPosition(0);
            }
            if (this.a == null) {
                this.a = new ArrayList();
            }
            if (CollectionUtils.isEmpty(list)) {
                this.a.clear();
                notifyDataSetChanged();
                return;
            } else if (CollectionUtils.isEmpty(this.a)) {
                this.a = list;
                notifyDataSetChanged();
                return;
            } else {
                final List<SearchSugEntity> list2 = this.a;
                this.a = list;
                DiffUtil.calculateDiff(new DiffUtil.Callback(list2, list) { // from class: X.0gLU
                    public final List<SearchSugEntity> a;
                    public final List<SearchSugEntity> b;

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        return false;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return this.b.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        return this.a.size();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(list2, "oldList");
                        Intrinsics.checkNotNullParameter(list, "newList");
                        this.a = list2;
                        this.b = list;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i, int i2) {
                        SearchSugEntity searchSugEntity;
                        String sliceName;
                        EcSearchSliceBffData ecSearchSliceBffData;
                        EcSearchSliceBffData ecSearchSliceBffData2;
                        SearchSugEntity searchSugEntity2 = (SearchSugEntity) CollectionsKt___CollectionsKt.getOrNull(this.a, i);
                        if (searchSugEntity2 == null || (searchSugEntity = (SearchSugEntity) CollectionsKt___CollectionsKt.getOrNull(this.b, i2)) == null) {
                            return false;
                        }
                        SugExtraInfo sugExtraInfoLJ = searchSugEntity2.LJ();
                        String sliceName2 = null;
                        if (sugExtraInfoLJ != null && (ecSearchSliceBffData2 = sugExtraInfoLJ.getEcSearchSliceBffData()) != null) {
                            sliceName = ecSearchSliceBffData2.getSliceName();
                        } else {
                            sliceName = null;
                        }
                        SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
                        if (sugExtraInfoLJ2 != null && (ecSearchSliceBffData = sugExtraInfoLJ2.getEcSearchSliceBffData()) != null) {
                            sliceName2 = ecSearchSliceBffData.getSliceName();
                        }
                        return Intrinsics.areEqual(sliceName, sliceName2);
                    }
                }).dispatchUpdatesTo(this);
                return;
            }
        }
        if (this.a == null) {
            this.a = new ArrayList();
        }
        this.a.clear();
        if (!CollectionUtils.isEmpty(list)) {
            this.a.addAll(list);
        }
        if (!this.h) {
            this.a.add(0, new SearchSugEntity());
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        View viewInflate;
        if (i == 1) {
            int i2 = C1165390gK6.b;
            Intrinsics.checkNotNullParameter(parent, "parent");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3096, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1165390gK6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        Context context = parent.getContext();
        if (i == 2 && context != null) {
            int i3 = C1166870gMU.h;
            InterfaceC1164620gIr interfaceC1164620gIr = this.d;
            Fragment fragment = this.e.get();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0e3a, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C1166870gMU(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, interfaceC1164620gIr, fragment);
        }
        if (this.h) {
            int i4 = C1165340gK1.i;
            InterfaceC1164620gIr interfaceC1164620gIr2 = this.d;
            Fragment fragment2 = this.e.get();
            SlcRenderContext slcRenderContext = this.f;
            FrameLayout frameLayout = new FrameLayout(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, UnitUtils.dp2px(44.0d)));
            return new C1165340gK1(frameLayout, interfaceC1164620gIr2, fragment2, slcRenderContext);
        }
        InterfaceC1164620gIr interfaceC1164620gIr3 = this.d;
        Fragment fragment3 = this.e.get();
        int i5 = C1165300gJx.i;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            viewInflate = iSearchBusinessServiceLIZIZ.LJJJJJ(R.layout.__res_0x7f0d2f70, parent);
        } else {
            viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.__res_0x7f0d2f70, parent);
        }
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dsw);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3cg_res_0x7f0abebc)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
            if (SearchNewDesignEraAB.INSTANCE.enable()) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(0);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(parent.getContext(), android.R.color.white));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.sug1.vie.ecs74", "c", "java/lang/Exception", ProfileManager.VERSION);
        }
        return new C1165300gJx(viewInflate, interfaceC1164620gIr3, fragment3);
    }
}
