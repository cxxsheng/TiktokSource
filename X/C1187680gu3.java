package X;

import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView;
import com.ss.android.ugc.aweme.search.filter.component.panel.HeadLineFilterMultiSelectPanel;
import com.ss.android.ugc.aweme.search.mob.ClickSearchFilterMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0gu3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187680gu3 extends BaseFilterSubBoardView {
    public static final /* synthetic */ int v = 0;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1188420gvF f3026t;
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJIZL() {
        InterfaceC1188420gvF interfaceC1188420gvF = this.f3026t;
        if (interfaceC1188420gvF != null) {
            interfaceC1188420gvF.LIZIZ();
        }
    }

    public final HeadLineFilterMultiSelectPanel LJJJJLI() {
        return (HeadLineFilterMultiSelectPanel) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final View LJJJ() {
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            HeadLineFilterMultiSelectPanel headLineFilterMultiSelectPanelLJJJJLI = LJJJJLI();
            List<Float> list = HeadLineFilterMultiSelectPanel.LJIIL;
            headLineFilterMultiSelectPanelLJJJJLI.LJ(0, renderItemLIZ);
        }
        return LJJJJLI().LIZJ;
    }

    public final void onHideBoardEvent() {
        InterfaceC1188230guw mob;
        String type;
        String searchType;
        String strW0;
        String strW02;
        SearchResultParam searchResultParamI0;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1188230guw mob2;
        List<RenderItem> childrenComponent;
        RenderItem renderItem;
        BusinessItem businessItem;
        InterfaceC1186810gse interfaceC1186810gse2;
        FilterViewModel filterViewModel = this.b;
        String keyword = null;
        if (filterViewModel != null && (interfaceC1186810gse2 = filterViewModel.p) != null) {
            mob = interfaceC1186810gse2.getMob();
        } else {
            mob = null;
        }
        ClickSearchFilterMobEvent clickSearchFilterMobEvent = new ClickSearchFilterMobEvent();
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (childrenComponent = renderItemLIZ.getChildrenComponent()) != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(childrenComponent, 0)) != null && (businessItem = renderItem.getBusinessItem()) != null) {
            type = businessItem.getType();
        } else {
            type = null;
        }
        clickSearchFilterMobEvent.LJJI("filter_type", type);
        clickSearchFilterMobEvent.LJJI("button_type", "close_filter");
        FilterViewModel filterViewModel2 = this.b;
        if (filterViewModel2 != null && (interfaceC1186810gse = filterViewModel2.p) != null && (mob2 = interfaceC1186810gse.getMob()) != null) {
            searchType = mob2.getSearchType();
        } else {
            searchType = null;
        }
        clickSearchFilterMobEvent.LJLIIIL(searchType);
        if (mob != null) {
            strW0 = mob.w0();
        } else {
            strW0 = null;
        }
        clickSearchFilterMobEvent.LJJLL(strW0);
        clickSearchFilterMobEvent.LJJI("is_hidden", ProfileManager.VERSION);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (mob != null) {
            strW02 = mob.w0();
        } else {
            strW02 = null;
        }
        clickSearchFilterMobEvent.LJJLIIIJL(c882420Ycn.LJFF(strW02));
        if (mob != null && (searchResultParamI0 = mob.i0()) != null) {
            keyword = searchResultParamI0.getKeyword();
        }
        clickSearchFilterMobEvent.LJJZ(keyword);
        clickSearchFilterMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJI() {
        Object obj;
        final RecyclerView recyclerView;
        RenderItem renderItem;
        C1187690gu4 c1187690gu4;
        C1187950guU c1187950guU;
        HeadLineFilterMultiSelectPanel.FilterMultiSelectAdapter filterMultiSelectAdapter;
        HeadLineFilterMultiSelectPanel.FilterMultiSelectAdapter filterMultiSelectAdapter2;
        LinearLayout linearLayout;
        RenderItem renderItem2;
        C1187690gu4 c1187690gu42;
        LinearLayout linearLayout2;
        HeadLineFilterMultiSelectPanel headLineFilterMultiSelectPanelLJJJJLI = LJJJJLI();
        headLineFilterMultiSelectPanelLJJJJLI.getClass();
        int size = headLineFilterMultiSelectPanelLJJJJLI.LJII.size();
        for (int i = 0; i < size; i++) {
            C1187950guU c1187950guU2 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i);
            if (c1187950guU2 != null && (linearLayout2 = c1187950guU2.LIZIZ) != null) {
                linearLayout2.setVisibility(8);
            }
            Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LJI, i);
            if (num != null) {
                int iIntValue = num.intValue();
                List<RenderItem> list = headLineFilterMultiSelectPanelLJJJJLI.LJII.get(i);
                if (list != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(list, iIntValue)) != null) {
                    if (renderItem2.getRenderView() != null) {
                        BaseSelectItemView renderView = renderItem2.getRenderView();
                        if ((renderView instanceof C1187690gu4) && (c1187690gu42 = (C1187690gu4) renderView) != null) {
                            c1187690gu42.LJJJJIZL();
                        }
                    } else {
                        headLineFilterMultiSelectPanelLJJJJLI.LIZ.l.LJIL(renderItem2.getStatusPath(), null, false);
                    }
                }
            }
        }
        int size2 = ((ArrayList) headLineFilterMultiSelectPanelLJJJJLI.LJFF).size();
        for (int i2 = 0; i2 < size2; i2++) {
            List list2 = (List) ((ArrayList) headLineFilterMultiSelectPanelLJJJJLI.LJFF).get(i2);
            if (list2 != null) {
                C1187950guU c1187950guU3 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i2);
                if (c1187950guU3 != null && (linearLayout = c1187950guU3.LIZIZ) != null) {
                    linearLayout.setVisibility(0);
                }
                C1187950guU c1187950guU4 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i2);
                if (c1187950guU4 != null && (filterMultiSelectAdapter2 = c1187950guU4.LIZJ) != null) {
                    obj = filterMultiSelectAdapter2.a;
                } else {
                    obj = null;
                }
                if (!Intrinsics.areEqual(list2, obj) && (c1187950guU = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i2)) != null && (filterMultiSelectAdapter = c1187950guU.LIZJ) != null) {
                    filterMultiSelectAdapter.setData(list2);
                }
                Integer num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LJ, i2);
                if (num2 != null) {
                    final int iIntValue2 = num2.intValue();
                    List list3 = (List) ((ArrayList) headLineFilterMultiSelectPanelLJJJJLI.LJFF).get(i2);
                    if (list3 != null && (renderItem = (RenderItem) CollectionsKt___CollectionsKt.getOrNull(list3, iIntValue2)) != null) {
                        if (renderItem.getRenderView() != null) {
                            BaseSelectItemView renderView2 = renderItem.getRenderView();
                            if ((renderView2 instanceof C1187690gu4) && (c1187690gu4 = (C1187690gu4) renderView2) != null) {
                                c1187690gu4.LJJJI();
                            }
                        } else {
                            headLineFilterMultiSelectPanelLJJJJLI.LIZ.l.LJIL(renderItem.getStatusPath(), headLineFilterMultiSelectPanelLJJJJLI.LIZ.l.LIZ(renderItem), false);
                        }
                    }
                    C1187950guU c1187950guU5 = (C1187950guU) CollectionsKt___CollectionsKt.getOrNull(headLineFilterMultiSelectPanelLJJJJLI.LIZLLL, i2);
                    if (c1187950guU5 != null && (recyclerView = c1187950guU5.LIZ) != null) {
                        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0QMM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                                if (layoutManager != null) {
                                    layoutManager.scrollToPosition(iIntValue2);
                                }
                            }
                        });
                    }
                }
            }
        }
        headLineFilterMultiSelectPanelLJJJJLI.LJI = CollectionsKt___CollectionsKt.toMutableList((Collection) headLineFilterMultiSelectPanelLJJJJLI.LJ);
        headLineFilterMultiSelectPanelLJJJJLI.LJII = CollectionsKt___CollectionsKt.toMutableList((Collection) headLineFilterMultiSelectPanelLJJJJLI.LJFF);
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null) {
            LJIIJ(renderItemLIZ);
        }
        onHideBoardEvent();
        InterfaceC1188420gvF interfaceC1188420gvF = this.f3026t;
        if (interfaceC1188420gvF != null) {
            interfaceC1188420gvF.LIZ();
        }
    }

    public final RenderItem LJJJJLL(List<RenderItem> list) {
        if (list != null) {
            for (RenderItem renderItem : list) {
                if (renderItem.getText() != null && renderItem.getCurrentStatus() != null) {
                    RenderItem renderItemLJJJJLL = LJJJJLL(renderItem.getChildrenComponent());
                    if (renderItemLJJJJLL != null) {
                        return renderItemLJJJJLL;
                    }
                    return renderItem;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.C1187580gtt, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        boolean z;
        String text;
        RenderItem renderItem2;
        String text2;
        RenderItem renderItem3;
        IconStruct defaultHeadIcon;
        String defaultTextColor;
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        Boolean boolIsDefaultSelect = Boolean.FALSE;
        RenderItem renderItemLJJJJLL = LJJJJLL(renderItem.getChildrenComponent());
        IconStruct defaultTailIcon = null;
        if (renderItemLJJJJLL != null && renderItemLJJJJLL.getText() != null && renderItemLJJJJLL.getCurrentStatus() != null) {
            text = renderItemLJJJJLL.getText();
            boolIsDefaultSelect = renderItemLJJJJLL.isDefaultSelect();
            z = true;
        } else {
            z = false;
            text = null;
        }
        LJIILIIL(z);
        super.LJIIJ(renderItem);
        if (z) {
            TextView textView = this.k;
            if (textView != null) {
                LJJIII(textView, text);
            }
        } else {
            TextView textView2 = this.k;
            if (textView2 != null) {
                List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
                if (childrenComponent != null && (renderItem3 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent)) != null) {
                    text2 = renderItem3.getText();
                } else {
                    text2 = null;
                }
                LJJIII(textView2, text2);
            }
            List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
            if (childrenComponent2 != null && (renderItem2 = (RenderItem) CollectionsKt___CollectionsKt.firstOrNull((List) childrenComponent2)) != null) {
                boolIsDefaultSelect = renderItem2.isDefaultSelect();
            } else {
                boolIsDefaultSelect = null;
            }
        }
        HeadLineFilterMultiSelectPanel headLineFilterMultiSelectPanelLJJJJLI = LJJJJLI();
        List<Float> list = HeadLineFilterMultiSelectPanel.LJIIL;
        headLineFilterMultiSelectPanelLJJJJLI.LJ(0, renderItem);
        LJJJJJ(renderItem);
        if (!this.s && Intrinsics.areEqual(boolIsDefaultSelect, Boolean.TRUE) && LIZIZ()) {
            TextView textView3 = this.k;
            if (textView3 != null) {
                StyleItem styleItem = renderItem.getStyleItem();
                if (styleItem != null) {
                    defaultTextColor = styleItem.getDefaultTextColor();
                } else {
                    defaultTextColor = null;
                }
                AbstractViewOnClickListenerC1187620gtx.LJJIIJ(this, textView3, defaultTextColor);
            }
            SmartImageView smartImageView = this.h;
            if (smartImageView != null) {
                StyleItem styleItem2 = renderItem.getStyleItem();
                if (styleItem2 != null) {
                    defaultHeadIcon = styleItem2.getDefaultHeadIcon();
                } else {
                    defaultHeadIcon = null;
                }
                LJJI(smartImageView, defaultHeadIcon);
            }
            SmartImageView smartImageView2 = this.i;
            if (smartImageView2 != null) {
                StyleItem styleItem3 = renderItem.getStyleItem();
                if (styleItem3 != null) {
                    defaultTailIcon = styleItem3.getDefaultTailIcon();
                }
                LJJI(smartImageView2, defaultTailIcon);
            }
            TextView textView4 = this.k;
            if (textView4 != null) {
                textView4.setTypeface(Typeface.DEFAULT);
            }
        }
        Float width = renderItem.getWidth();
        if (width != null) {
            float fFloatValue = width.floatValue();
            TextView textView5 = this.k;
            if (textView5 != null) {
                textView5.setMaxWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.filter.component.BaseFilterSubBoardView
    public final void LJJJJL(View view, boolean z) {
        super.LJJJJL(view, z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187680gu3(View root, SmartImageView smartImageView, TextView textView) {
        super(root, null, smartImageView, null, textView, 64);
        Intrinsics.checkNotNullParameter(root, "root");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 894));
    }
}
