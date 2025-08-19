package X;

import Y.ACListenerS15S0201000_26;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.components.filter.mob.SearchFilterShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185850gr6 extends AbstractC880060YXp<RenderItem> {
    public int b;
    public InterfaceC1185820gr3 c;
    public Integer d;
    public FilterViewModel e;
    public int f;
    public String g;
    public RenderItem h;
    public final Map<String, Boolean> i = new LinkedHashMap();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String strW0;
        String dataId;
        SearchResultParam searchResultParamI0;
        String logText;
        String dataId2;
        String componentType;
        String filterOptionRank;
        String searchType;
        String enterFrom;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1188230guw mob2;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse3;
        InterfaceC1188230guw mob3;
        InterfaceC1186810gse interfaceC1186810gse4;
        InterfaceC1188230guw mob4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        FilterViewModel filterViewModel = this.e;
        String keyword = null;
        if (filterViewModel != null && (interfaceC1186810gse4 = filterViewModel.p) != null && (mob4 = interfaceC1186810gse4.getMob()) != null) {
            strW0 = mob4.w0();
        } else {
            strW0 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strW0);
        sb.append('_');
        RenderItem renderItem = this.h;
        if (renderItem != null) {
            dataId = renderItem.getDataId();
        } else {
            dataId = null;
        }
        sb.append(dataId);
        String strRelease = StringBuilderCache.release(sb);
        Object obj = ((LinkedHashMap) this.i).get(strRelease);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            return;
        }
        this.i.put(strRelease, bool);
        if (this.h != null) {
            FilterViewModel filterViewModel2 = this.e;
            if (filterViewModel2 != null && (interfaceC1186810gse3 = filterViewModel2.p) != null && (mob3 = interfaceC1186810gse3.getMob()) != null) {
                searchResultParamI0 = mob3.i0();
            } else {
                searchResultParamI0 = null;
            }
            SearchFilterShowMobEvent searchFilterShowMobEvent = new SearchFilterShowMobEvent();
            RenderItem renderItem2 = this.h;
            if (renderItem2 != null && (businessItem = renderItem2.getBusinessItem()) != null) {
                logText = businessItem.getLogText();
            } else {
                logText = null;
            }
            searchFilterShowMobEvent.LJIJJLI("filter_option", logText);
            Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
            RenderItem renderItem3 = this.h;
            if (renderItem3 != null) {
                dataId2 = renderItem3.getDataId();
            } else {
                dataId2 = null;
            }
            searchFilterShowMobEvent.LJIJJLI("filter_option_id", dataId2);
            Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
            RenderItem renderItem4 = this.h;
            if (renderItem4 != null) {
                componentType = renderItem4.getComponentType();
            } else {
                componentType = null;
            }
            searchFilterShowMobEvent.LJIJJLI("filter_option_type", componentType);
            Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
            RenderItem renderItem5 = this.h;
            if (renderItem5 != null) {
                filterOptionRank = renderItem5.getFilterOptionRank();
            } else {
                filterOptionRank = null;
            }
            searchFilterShowMobEvent.LJJI(filterOptionRank);
            FilterViewModel filterViewModel3 = this.e;
            if (filterViewModel3 != null && (interfaceC1186810gse2 = filterViewModel3.p) != null && (mob2 = interfaceC1186810gse2.getMob()) != null) {
                searchType = mob2.getSearchType();
            } else {
                searchType = null;
            }
            searchFilterShowMobEvent.LJIJJLI("search_type", searchType);
            Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
            FilterViewModel filterViewModel4 = this.e;
            if (filterViewModel4 != null && (interfaceC1186810gse = filterViewModel4.p) != null && (mob = interfaceC1186810gse.getMob()) != null) {
                enterFrom = mob.getEnterFrom();
            } else {
                enterFrom = null;
            }
            searchFilterShowMobEvent.LJJ(enterFrom);
            if (searchResultParamI0 != null) {
                keyword = searchResultParamI0.getKeyword();
            }
            searchFilterShowMobEvent.LJJIIZI(keyword);
            searchFilterShowMobEvent.LJJIIZ(this.g);
            searchFilterShowMobEvent.LJIJJLI("is_sidebar_guide", ProfileManager.VERSION);
            Intrinsics.checkNotNull(searchFilterShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.components.filter.mob.BaseFilterMobEvent");
            searchFilterShowMobEvent.post();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C1185840gr5.i;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2fdb, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1185840gr5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.AbstractC880060YXp
    public final void LLLLIL(Object obj, RecyclerView.ViewHolder holder, int i) {
        C1185840gr5 c1185840gr5;
        RenderItem renderItem = (RenderItem) obj;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (renderItem != null) {
            this.h = renderItem;
            boolean z = holder instanceof C1185840gr5;
            if (z) {
                C1185840gr5 c1185840gr52 = (C1185840gr5) holder;
                if (c1185840gr52 != null) {
                    String text = renderItem.getText();
                    Integer num = this.d;
                    FilterViewModel filterViewModel = this.e;
                    c1185840gr52.e = renderItem;
                    c1185840gr52.f = num;
                    c1185840gr52.g = filterViewModel;
                    c1185840gr52.a.setText(text);
                    List<SelectItemStatus> subSelectStatus = renderItem.getSubSelectStatus();
                    if (subSelectStatus != null && subSelectStatus.size() == 0) {
                        DuxImageView duxImageView = c1185840gr52.d;
                        if (duxImageView != null) {
                            duxImageView.setVisibility(8);
                        }
                    } else {
                        DuxImageView duxImageView2 = c1185840gr52.d;
                        if (duxImageView2 != null) {
                            duxImageView2.setVisibility(0);
                        }
                    }
                }
                if (z) {
                    C1185840gr5 c1185840gr53 = (C1185840gr5) holder;
                    if (c1185840gr53 != null) {
                        InterfaceC1185820gr3 interfaceC1185820gr3 = this.c;
                        c1185840gr53.h = interfaceC1185820gr3;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1185840gr53.itemView, new ACListenerS15S0201000_26(interfaceC1185820gr3, c1185840gr53, i, 2));
                    }
                    if (z && (c1185840gr5 = (C1185840gr5) holder) != null) {
                        int i2 = this.b;
                        int i3 = this.f;
                        Context context = c1185840gr5.itemView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        float fDip2Px = UIUtils.dip2Px(context, 8.0f);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        if (i == i2) {
                            DuxTextView duxTextView = c1185840gr5.a;
                            Context context2 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            duxTextView.setTextColor(C1180830gj0.LIZ(R.color.__res_0x7f061852, context2, c1185840gr5.f));
                            DuxTextView duxTextView2 = c1185840gr5.a;
                            if (duxTextView2 != null) {
                                ViewExtensionFunctionsKt.setBold(duxTextView2, true, false);
                            }
                            c1185840gr5.b.setVisibility(0);
                            gradientDrawable.setCornerRadius(0.0f);
                            Context context3 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            gradientDrawable.setColor(C1180830gj0.LIZ(R.color.__res_0x7f061850, context3, c1185840gr5.f));
                        } else if (i == i2 - 1) {
                            DuxTextView duxTextView3 = c1185840gr5.a;
                            Context context4 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                            duxTextView3.setTextColor(C1180830gj0.LIZ(R.color.__res_0x7f061853, context4, c1185840gr5.f));
                            DuxTextView duxTextView4 = c1185840gr5.a;
                            if (duxTextView4 != null) {
                                ViewExtensionFunctionsKt.setBold(duxTextView4, false, false);
                            }
                            c1185840gr5.b.setVisibility(8);
                            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px, 0.0f, 0.0f});
                            Context context5 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                            gradientDrawable.setColor(C1180830gj0.LIZ(R.color.__res_0x7f061851, context5, c1185840gr5.f));
                        } else if (i == i2 + 1) {
                            DuxTextView duxTextView5 = c1185840gr5.a;
                            Context context6 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                            duxTextView5.setTextColor(C1180830gj0.LIZ(R.color.__res_0x7f061853, context6, c1185840gr5.f));
                            DuxTextView duxTextView6 = c1185840gr5.a;
                            if (duxTextView6 != null) {
                                ViewExtensionFunctionsKt.setBold(duxTextView6, false, false);
                            }
                            c1185840gr5.b.setVisibility(8);
                            gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f});
                            Context context7 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
                            gradientDrawable.setColor(C1180830gj0.LIZ(R.color.__res_0x7f061851, context7, c1185840gr5.f));
                        } else {
                            DuxTextView duxTextView7 = c1185840gr5.a;
                            Context context8 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
                            duxTextView7.setTextColor(C1180830gj0.LIZ(R.color.__res_0x7f061853, context8, c1185840gr5.f));
                            DuxTextView duxTextView8 = c1185840gr5.a;
                            if (duxTextView8 != null) {
                                ViewExtensionFunctionsKt.setBold(duxTextView8, false, false);
                            }
                            c1185840gr5.b.setVisibility(8);
                            gradientDrawable.setCornerRadius(0.0f);
                            Context context9 = c1185840gr5.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context9, "getContext(...)");
                            gradientDrawable.setColor(C1180830gj0.LIZ(R.color.__res_0x7f061851, context9, c1185840gr5.f));
                        }
                        c1185840gr5.c.setBackground(gradientDrawable);
                        if (i2 == i3 - 1) {
                            InterfaceC1185820gr3 interfaceC1185820gr32 = c1185840gr5.h;
                            if (interfaceC1185820gr32 != null) {
                                interfaceC1185820gr32.LIZIZ(true);
                                return;
                            }
                            return;
                        }
                        InterfaceC1185820gr3 interfaceC1185820gr33 = c1185840gr5.h;
                        if (interfaceC1185820gr33 == null) {
                            return;
                        }
                        interfaceC1185820gr33.LIZIZ(false);
                    }
                }
            }
        }
    }
}
