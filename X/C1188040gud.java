package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.BusinessItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectStatusHelper;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.UpdateRenderInfo;
import com.ss.android.ugc.aweme.discover.model.commodity.select.UpdateSelect;
import com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gud, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1188040gud extends EcomSearchFilterPanel {
    public final ViewGroup LJIJI;
    public final LinearLayout LJIJJ;

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
    public final void LJIL() {
        this.LJIIZILJ.setVisibility(4);
        this.LJIJJ.setVisibility(4);
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
    public final void LJJ() {
        this.LJIIZILJ.setVisibility(0);
        this.LJIJJ.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
    public final void LJJII() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIJJ);
        super.LJJII();
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
    public final void LJJIJL() {
        String updateStrategy;
        SelectStatusHelper selectStatusHelper;
        UpdateSelect updateSelectLJIIJ;
        List<UpdateRenderInfo> updateRenderInfos;
        SelectStatusHelper selectStatusHelper2;
        UpdateSelect updateSelectLJIIJ2;
        List mutableList;
        UpdateRenderInfo updateRenderInfo;
        RenderItem component;
        String dataId;
        String styleId;
        List<Integer> path;
        Integer num;
        int size;
        List<RenderLine> renderInfo;
        RenderLine renderLine;
        List<RenderItem> renderItemList;
        List<RenderLine> renderInfo2;
        RenderLine renderLine2;
        List<RenderItem> renderItemList2;
        RenderLine renderLine3;
        Map<String, StyleItem> styleInfo;
        Map<String, BusinessItem> mapLIZJ;
        BusinessItem businessItem;
        Map<String, BusinessItem> businessInfo;
        BusinessItem businessItem2;
        StyleItem styleItem;
        BusinessItem businessItem3;
        Map<String, BusinessItem> mapLIZJ2;
        Map<String, BusinessItem> mapLIZJ3;
        List<RenderLine> renderInfo3;
        RenderLine renderLine4;
        List<RenderItem> mutableList2;
        RenderLine renderLine5;
        List<RenderItem> renderItemList3;
        Map<String, BusinessItem> mapLIZJ4;
        RenderLine renderLine6;
        List<RenderItem> mutableList3;
        RenderLine renderLine7;
        List<RenderItem> renderItemList4;
        List<RenderLine> renderInfo4;
        UpdateSelect updateSelectLJIIJ3 = this.LJIJ.l.LJIIJ();
        StyleItem styleItem2 = null;
        if (updateSelectLJIIJ3 != null) {
            updateStrategy = updateSelectLJIIJ3.getUpdateStrategy();
        } else {
            updateStrategy = null;
        }
        if (C1181590gkE.LIZ && (Intrinsics.areEqual(updateStrategy, "delete_insert_policy_end_of_selection") || Intrinsics.areEqual(updateStrategy, "update_with_animation"))) {
            C1188020gub c1188020gubLIZ = C1182650glw.LIZ(this.LIZ);
            if (c1188020gubLIZ != null) {
                c1188020gubLIZ.Yk1(this.LJIJJ, this.LJIJ, this);
                return;
            }
            return;
        }
        C1188460gvJ c1188460gvJ = new C1188460gvJ();
        FilterViewModel filterViewModel = this.LJIJ;
        if (filterViewModel != null && (selectStatusHelper = filterViewModel.l) != null && (updateSelectLJIIJ = selectStatusHelper.LJIIJ()) != null && (updateRenderInfos = updateSelectLJIIJ.getUpdateRenderInfos()) != null && !updateRenderInfos.isEmpty() && filterViewModel != null && (selectStatusHelper2 = filterViewModel.l) != null && (updateSelectLJIIJ2 = selectStatusHelper2.LJIIJ()) != null) {
            List<UpdateRenderInfo> updateRenderInfos2 = updateSelectLJIIJ2.getUpdateRenderInfos();
            if (updateRenderInfos2 != null) {
                mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) updateRenderInfos2);
            } else {
                mutableList = null;
            }
            Map<String, BusinessItem> businessInfo2 = updateSelectLJIIJ2.getBusinessInfo();
            Map<String, StyleItem> styleInfo2 = updateSelectLJIIJ2.getStyleInfo();
            if (mutableList != null && mutableList.size() == 1) {
                if (mutableList != null) {
                    updateRenderInfo = (UpdateRenderInfo) CollectionsKt___CollectionsKt.getOrNull(mutableList, 0);
                } else {
                    updateRenderInfo = null;
                }
                SelectInfo selectInfo = filterViewModel.a;
                if (updateRenderInfo != null && (component = updateRenderInfo.getComponent()) != null && (dataId = component.getDataId()) != null && (styleId = component.getStyleId()) != null && (path = updateRenderInfo.getPath()) != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(path, 0)) != null) {
                    int iIntValue = num.intValue();
                    if (selectInfo != null && (renderInfo4 = selectInfo.getRenderInfo()) != null) {
                        size = renderInfo4.size();
                    } else {
                        size = 0;
                    }
                    if (iIntValue < size && ((businessInfo2 == null || businessInfo2.containsKey(dataId)) && ((styleInfo2 == null || styleInfo2.containsKey(styleId)) && selectInfo != null && (renderInfo = selectInfo.getRenderInfo()) != null && (renderLine = renderInfo.get(iIntValue)) != null && (renderItemList = renderLine.getRenderItemList()) != null && !renderItemList.isEmpty() && (renderInfo2 = selectInfo.getRenderInfo()) != null && (renderLine2 = renderInfo2.get(iIntValue)) != null && (renderItemList2 = renderLine2.getRenderItemList()) != null))) {
                        int i = 0;
                        for (Object obj : renderItemList2) {
                            int i2 = i + 1;
                            if (i < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            if (Intrinsics.areEqual(((RenderItem) obj).getDataId(), dataId)) {
                                c1188460gvJ.LIZ = Integer.valueOf(i);
                                List<RenderLine> renderInfo5 = selectInfo.getRenderInfo();
                                if (renderInfo5 != null) {
                                    renderLine3 = renderInfo5.get(iIntValue);
                                } else {
                                    renderLine3 = null;
                                }
                                component.setRenderLine(renderLine3);
                                if (selectInfo != null) {
                                    List<RenderLine> renderInfo6 = selectInfo.getRenderInfo();
                                    if (renderInfo6 != null && (renderLine6 = renderInfo6.get(iIntValue)) != null) {
                                        List<RenderLine> renderInfo7 = selectInfo.getRenderInfo();
                                        if (renderInfo7 != null && (renderLine7 = renderInfo7.get(iIntValue)) != null && (renderItemList4 = renderLine7.getRenderItemList()) != null) {
                                            mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) renderItemList4);
                                            if (mutableList3 != null) {
                                                Integer num2 = c1188460gvJ.LIZ;
                                                Intrinsics.checkNotNull(num2);
                                                mutableList3.remove(num2.intValue());
                                            }
                                        } else {
                                            mutableList3 = null;
                                        }
                                        renderLine6.setRenderItemList(mutableList3);
                                    }
                                    Map<String, BusinessItem> businessInfo3 = selectInfo.getBusinessInfo();
                                    if (businessInfo3 != null) {
                                        businessInfo3.remove(dataId);
                                    }
                                    Map<String, StyleItem> styleInfo3 = selectInfo.getStyleInfo();
                                    if (styleInfo3 != null) {
                                        styleInfo3.remove(styleId);
                                    }
                                }
                                SelectStatusHelper selectStatusHelper3 = filterViewModel.l;
                                if (selectStatusHelper3 != null && (mapLIZJ4 = selectStatusHelper3.LIZJ()) != null) {
                                    mapLIZJ4.remove(dataId);
                                }
                                if (selectInfo != null && (renderInfo3 = selectInfo.getRenderInfo()) != null && (renderLine4 = renderInfo3.get(iIntValue)) != null) {
                                    List<RenderLine> renderInfo8 = selectInfo.getRenderInfo();
                                    if (renderInfo8 != null && (renderLine5 = renderInfo8.get(iIntValue)) != null && (renderItemList3 = renderLine5.getRenderItemList()) != null) {
                                        mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) renderItemList3);
                                        if (mutableList2 != null) {
                                            Integer num3 = c1188460gvJ.LIZ;
                                            Intrinsics.checkNotNull(num3);
                                            mutableList2.add(num3.intValue(), component);
                                        }
                                    } else {
                                        mutableList2 = null;
                                    }
                                    renderLine4.setRenderItemList(mutableList2);
                                }
                                Log.INSTANCE.d("ec_slide_filter", " 更新筛选项 子节点信息 ");
                                List<RenderItem> childrenComponent = component.getChildrenComponent();
                                if (childrenComponent != null) {
                                    for (RenderItem renderItem : childrenComponent) {
                                        String dataId2 = renderItem.getDataId();
                                        if (dataId2 != null && businessInfo2 != null && (businessItem3 = businessInfo2.get(dataId2)) != null) {
                                            SelectStatusHelper selectStatusHelper4 = filterViewModel.l;
                                            if (selectStatusHelper4 != null && (mapLIZJ3 = selectStatusHelper4.LIZJ()) != null) {
                                                mapLIZJ3.remove(dataId2);
                                            }
                                            SelectStatusHelper selectStatusHelper5 = filterViewModel.l;
                                            if (selectStatusHelper5 != null && (mapLIZJ2 = selectStatusHelper5.LIZJ()) != null) {
                                                mapLIZJ2.put(dataId2, businessItem3);
                                            }
                                            if (selectInfo != null) {
                                                Map<String, BusinessItem> businessInfo4 = selectInfo.getBusinessInfo();
                                                if (businessInfo4 != null) {
                                                    businessInfo4.remove(dataId2);
                                                }
                                                Map<String, BusinessItem> businessInfo5 = selectInfo.getBusinessInfo();
                                                if (businessInfo5 != null) {
                                                    businessInfo5.put(dataId2, businessItem3);
                                                }
                                            }
                                        }
                                        String styleId2 = renderItem.getStyleId();
                                        if (styleId2 != null && styleInfo2 != null && (styleItem = styleInfo2.get(styleId2)) != null && selectInfo != null) {
                                            Map<String, StyleItem> styleInfo4 = selectInfo.getStyleInfo();
                                            if (styleInfo4 != null) {
                                                styleInfo4.remove(styleId2);
                                            }
                                            Map<String, StyleItem> styleInfo5 = selectInfo.getStyleInfo();
                                            if (styleInfo5 != null) {
                                                styleInfo5.put(styleId2, styleItem);
                                            }
                                        }
                                    }
                                }
                                if (selectInfo != null && (businessInfo = selectInfo.getBusinessInfo()) != null) {
                                    if (businessInfo2 != null) {
                                        businessItem2 = businessInfo2.get(dataId);
                                    } else {
                                        businessItem2 = null;
                                    }
                                    Intrinsics.checkNotNull(businessItem2);
                                    businessInfo.put(dataId, businessItem2);
                                }
                                SelectStatusHelper selectStatusHelper6 = filterViewModel.l;
                                if (selectStatusHelper6 != null && (mapLIZJ = selectStatusHelper6.LIZJ()) != null) {
                                    if (businessInfo2 != null) {
                                        businessItem = businessInfo2.get(dataId);
                                    } else {
                                        businessItem = null;
                                    }
                                    Intrinsics.checkNotNull(businessItem);
                                    mapLIZJ.put(dataId, businessItem);
                                }
                                if (selectInfo != null && (styleInfo = selectInfo.getStyleInfo()) != null) {
                                    if (styleInfo2 != null) {
                                        styleItem2 = styleInfo2.get(styleId);
                                    }
                                    Intrinsics.checkNotNull(styleItem2);
                                    styleInfo.put(styleId, styleItem2);
                                }
                                Integer num4 = c1188460gvJ.LIZ;
                                Intrinsics.checkNotNull(num4);
                                LJJIJLIJ(selectInfo, component, num4.intValue());
                                return;
                            }
                            i = i2;
                        }
                    }
                }
            }
        }
        super.LJJIJL();
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
    public final void LJJIII(int i) {
        if (i < this.LJIIZILJ.getChildCount()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LJIIZILJ, i);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LJIJJ, i - this.LJIIZILJ.getChildCount());
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
    public final void LJIJJLI(int i) {
        if (i < this.LJIIZILJ.getChildCount()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJIIZILJ, i).setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJIJJ, i - this.LJIIZILJ.getChildCount()).setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel, X.InterfaceC1188440gvH
    public final void LIZIZ(RenderLine renderLine, RenderItem renderItem) {
        ViewGroup viewGroup;
        String componentId = renderItem.getComponentId();
        if (componentId == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJIJJ, R.id.w83);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            String dataId = renderItem.getDataId();
            AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(viewGroup, componentId, dataId);
            abstractViewOnClickListenerC1187620gtxLJFF.a.setTag(dataId);
            renderItem.setUiMode(this.LIZLLL);
            LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem);
        }
    }

    public final void LJJIJLIJ(SelectInfo selectInfo, RenderItem renderItem, int i) {
        String componentId;
        View viewFindViewWithTag;
        int minimumWidth;
        ViewGroup.LayoutParams layoutParams;
        int i2;
        ViewGroup.LayoutParams layoutParams2;
        int i3;
        ViewGroup.LayoutParams layoutParams3;
        Integer numValueOf;
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        ViewGroup.MarginLayoutParams marginLayoutParams3;
        SelectStatusHelper selectStatusHelper;
        if (selectInfo == null) {
            return;
        }
        FilterViewModel filterViewModel = this.LJIJ;
        filterViewModel.a = selectInfo;
        filterViewModel.j = this.LJIIZILJ;
        String dataId = renderItem.getDataId();
        if (dataId == null || (componentId = renderItem.getComponentId()) == null) {
            return;
        }
        FilterViewModel filterViewModel2 = this.LJIJ;
        if (filterViewModel2 != null && (selectStatusHelper = filterViewModel2.l) != null) {
            selectStatusHelper.LJIILIIL(selectInfo, renderItem, dataId);
        }
        LinearLayout linearLayout = this.LJIJJ;
        ViewGroup.MarginLayoutParams marginLayoutParams4 = null;
        if (linearLayout == null || (viewFindViewWithTag = linearLayout.findViewWithTag(dataId)) == null) {
            LinearLayout linearLayout2 = this.LJIIZILJ;
            if (linearLayout2 != null) {
                viewFindViewWithTag = linearLayout2.findViewWithTag(dataId);
            } else {
                viewFindViewWithTag = null;
            }
        }
        int i4 = 0;
        if (viewFindViewWithTag != null) {
            minimumWidth = viewFindViewWithTag.getMinimumWidth();
            layoutParams = viewFindViewWithTag.getLayoutParams();
        } else {
            minimumWidth = 0;
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            i2 = marginLayoutParams3.width;
        } else {
            i2 = -2;
        }
        if (viewFindViewWithTag != null) {
            layoutParams2 = viewFindViewWithTag.getLayoutParams();
        } else {
            layoutParams2 = null;
        }
        if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            i3 = marginLayoutParams2.leftMargin;
        } else {
            i3 = 0;
        }
        if (viewFindViewWithTag != null) {
            layoutParams3 = viewFindViewWithTag.getLayoutParams();
        } else {
            layoutParams3 = null;
        }
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            i4 = marginLayoutParams.rightMargin;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("优化更新成功 replaceDataId ");
        sb.append(dataId);
        sb.append(" replaceComponenId ");
        sb.append(componentId);
        sb.append(" oldView ");
        if (viewFindViewWithTag != null) {
            numValueOf = Integer.valueOf(viewFindViewWithTag.getId());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" oldLeftMargin ");
        sb.append(i3);
        sb.append(" oldRightMargin ");
        sb.append(i4);
        sb.append(" oldViewWidth ");
        sb.append(i2);
        sb.append(" minimumWidth ");
        sb.append(minimumWidth);
        Logger.d("ec_slide_filter", StringBuilderCache.release(sb));
        if (viewFindViewWithTag != null) {
            ViewParent parent = viewFindViewWithTag.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                int iIndexOfChild = viewGroup.indexOfChild(viewFindViewWithTag);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewFindViewWithTag);
                AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLJFF = LJFF(viewGroup, componentId, dataId);
                abstractViewOnClickListenerC1187620gtxLJFF.a.setTag(dataId);
                abstractViewOnClickListenerC1187620gtxLJFF.LJIILJJIL(i);
                View view = abstractViewOnClickListenerC1187620gtxLJFF.a;
                ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
                if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
                    marginLayoutParams4.leftMargin = i3;
                    marginLayoutParams4.rightMargin = i4;
                    marginLayoutParams4.width = i2;
                }
                if (minimumWidth >= 0) {
                    view.setMinimumWidth(minimumWidth);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams4);
                renderItem.setUiMode(this.LIZLLL);
                viewGroup.addView(view, iIndexOfChild);
                LIZLLL(abstractViewOnClickListenerC1187620gtxLJFF, renderItem);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.search.components.filter.EcomSearchFilterPanel
    public final void LIZJ(int i, int i2, View view, RenderLine renderLine) {
        Intrinsics.checkNotNullParameter(renderLine, "renderLine");
        FrameLayout frameLayout = new FrameLayout(this.LIZ.requireContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        if (view.getParent() != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        frameLayout.addView(view);
        if (i == 0) {
            this.LJIIZILJ.setClipChildren(true);
            this.LJIIZILJ.addView(frameLayout);
            ViewGroup.LayoutParams layoutParams = this.LJIJI.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
            if (i2 == 1) {
                layoutParams2.setScrollFlags(4);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIJI, layoutParams2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIJJ);
                return;
            } else {
                layoutParams2.setScrollFlags(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LJIJI, layoutParams2);
                return;
            }
        }
        this.LJIJJ.setClipChildren(true);
        this.LJIJJ.addView(frameLayout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0050 A[Catch: all -> 0x0064, TryCatch #0 {all -> 0x0064, blocks: (B:4:0x0039, B:6:0x0041, B:8:0x005e, B:7:0x0050), top: B:13:0x0039 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1188040gud(android.view.ViewGroup r7, androidx.fragment.app.Fragment r8, java.util.HashMap<java.lang.String, X.InterfaceC1187200gtH> r9, X.InterfaceC1186810gse r10, java.lang.Integer r11) {
        /*
            r6 = this;
            java.lang.String r0 = "parent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "components"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "filterAbility"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r6.<init>(r8, r9, r10, r11)
            r6.LJIJI = r7
            android.widget.LinearLayout r5 = new android.widget.LinearLayout
            android.content.Context r0 = r8.requireContext()
            r5.<init>(r0)
            android.widget.LinearLayout$LayoutParams r2 = new android.widget.LinearLayout$LayoutParams
            r1 = -1
            r0 = -2
            r2.<init>(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r2)
            r0 = 1
            r5.setOrientation(r0)
            r0 = 0
            r5.setClipChildren(r0)
            r5.setClipToPadding(r0)
            if (r11 == 0) goto L50
            int r1 = r11.intValue()     // Catch: java.lang.Throwable -> L64
            r0 = 16
            if (r1 != r0) goto L50
            android.content.Context r1 = r5.getContext()     // Catch: java.lang.Throwable -> L64
            r0 = 2131105704(0x7f0617a8, float:1.7823938E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)     // Catch: java.lang.Throwable -> L64
            r5.setBackgroundColor(r0)     // Catch: java.lang.Throwable -> L64
            goto L5e
        L50:
            android.content.Context r1 = r5.getContext()     // Catch: java.lang.Throwable -> L64
            r0 = 2131099720(0x7f060048, float:1.7811801E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)     // Catch: java.lang.Throwable -> L64
            r5.setBackgroundColor(r0)     // Catch: java.lang.Throwable -> L64
        L5e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L64
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L64
            goto L77
        L64:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.com7.fi.ECSearchTopSectionFilterPanel"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L77:
            r6.LJIJJ = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1188040gud.<init>(android.view.ViewGroup, androidx.fragment.app.Fragment, java.util.HashMap, X.0gse, java.lang.Integer):void");
    }
}
