package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo;
import com.ss.android.ugc.aweme.search.components.absettings.SearchFilterCostOptExperiment;
import com.ss.android.ugc.aweme.search.components.filter.FilterComponentManager;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0guc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1188030guc implements InterfaceC1188150guo {
    public final Fragment LIZ;
    public final HashMap<String, InterfaceC1187200gtH> LIZIZ;
    public final InterfaceC1186810gse LIZJ;
    public final Integer LIZLLL;
    public final HashMap<String, AbstractViewOnClickListenerC1187620gtx> LJ;
    public final HashMap<String, AbstractViewOnClickListenerC1187620gtx> LJFF;
    public LinearLayout LJI;
    public final FilterViewModel LJII;

    public void LJIIJ(SmartImageView imageIcon, ImageView closeView, TextView titleView) {
        Intrinsics.checkNotNullParameter(imageIcon, "imageIcon");
        Intrinsics.checkNotNullParameter(closeView, "closeView");
        Intrinsics.checkNotNullParameter(titleView, "titleView");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04be  */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.List<com.ss.android.ugc.aweme.discover.model.commodity.select.UpdateRenderInfo>] */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22, types: [com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo] */
    /* JADX WARN: Type inference failed for: r2v76 */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r37v0, types: [kotlin.jvm.functions.Function1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo r41, boolean r42) {
        /*
            Method dump skipped, instructions count: 2173
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1188030guc.LJIIZILJ(com.ss.android.ugc.aweme.discover.model.commodity.select.SelectInfo, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0440 A[PHI: r11
      0x0440: PHI (r11v20 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle) = 
      (r11v23 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
      (r11v27 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
     binds: [B:192:0x043e, B:179:0x0411] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04ab A[PHI: r11
      0x04ab: PHI (r11v21 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle) = 
      (r11v19 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
      (r11v26 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
      (r11v26 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
     binds: [B:215:0x04a7, B:182:0x041f, B:184:0x0425] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x04b0 A[PHI: r10 r11
      0x04b0: PHI (r10v12 java.lang.Float) = (r10v11 java.lang.Float), (r10v14 java.lang.Float), (r10v14 java.lang.Float) binds: [B:218:0x04ac, B:187:0x042f, B:189:0x0435] A[DONT_GENERATE, DONT_INLINE]
      0x04b0: PHI (r11v22 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle) = 
      (r11v21 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
      (r11v25 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
      (r11v25 com.ss.android.ugc.aweme.discover.model.commodity.select.CardTitle)
     binds: [B:218:0x04ac, B:187:0x042f, B:189:0x0435] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v154 */
    /* JADX WARN: Type inference failed for: r0v155, types: [java.lang.Integer, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v184 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.lang.Integer, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v266 */
    /* JADX WARN: Type inference failed for: r0v267, types: [java.lang.Integer, kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r0v296 */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r18v0, types: [X.0guc] */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v14, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r3v16, types: [com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r3v7, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /* JADX WARN: Type inference failed for: r8v28 */
    /* JADX WARN: Type inference failed for: r8v29, types: [android.widget.HorizontalScrollView, com.ss.android.ugc.aweme.search.components.filter.FilterContainerView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine r19) {
        /*
            Method dump skipped, instructions count: 2604
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1188030guc.LJIILIIL(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine):void");
    }

    public final void LJ() {
        this.LJII.getClass();
    }

    public void LJIIJJI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJI);
        this.LJFF.clear();
    }

    public void LJIIL(int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(this.LJI, i);
    }

    public final int LJFF(RenderLine renderLine) {
        if (renderLine.getItemGap() >= 0) {
            return renderLine.getItemGap();
        }
        if (renderLine.getMiniSpace() >= 0) {
            return renderLine.getMiniSpace();
        }
        return 4;
    }

    public final LinearLayout LJIIIIZZ(Context context) {
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-2, -1));
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        return linearLayout;
    }

    public final FilterContainerView LJIIIZ(Context context) {
        FilterContainerView filterContainerView = new FilterContainerView(context, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(filterContainerView, new ViewGroup.LayoutParams(-1, (int) C938603ev.LIZ(45)));
        filterContainerView.setOverScrollMode(2);
        filterContainerView.setHorizontalScrollBarEnabled(false);
        filterContainerView.setVerticalScrollBarEnabled(false);
        filterContainerView.setClipChildren(false);
        filterContainerView.setClipToPadding(false);
        return filterContainerView;
    }

    public final void LJIILJJIL(boolean z) {
        Collection<AbstractViewOnClickListenerC1187620gtx> collectionValues = this.LJFF.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((AbstractViewOnClickListenerC1187620gtx) it.next()).a.setClickable(z);
        }
    }

    public final FilterContainerView LJII(RenderLine renderLine) {
        float fLIZ;
        Context context = this.LIZ.getContext();
        if (context == null) {
            return null;
        }
        FilterContainerView filterContainerViewLJIIIZ = LJIIIZ(context);
        LinearLayout linearLayoutLJIIIIZZ = LJIIIIZZ(context);
        filterContainerViewLJIIIZ.addView(linearLayoutLJIIIIZZ);
        if (renderLine.getItemGap() >= 0) {
            fLIZ = C938603ev.LIZ(renderLine.getItemGap());
        } else if (renderLine.getMiniSpace() >= 0) {
            fLIZ = C938603ev.LIZ(renderLine.getMiniSpace());
        } else {
            fLIZ = C938603ev.LIZ(8);
        }
        int i = (int) fLIZ;
        List<RenderItem> renderItemList = renderLine.getRenderItemList();
        if (renderItemList != null) {
            int i2 = 0;
            int i3 = 0;
            for (Object obj : renderItemList) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem = (RenderItem) obj;
                String componentId = renderItem.getComponentId();
                if (componentId != null) {
                    AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLIZLLL = LIZLLL(linearLayoutLJIIIIZZ, componentId);
                    abstractViewOnClickListenerC1187620gtxLIZLLL.LJIILJJIL(i3);
                    linearLayoutLJIIIIZZ.addView(abstractViewOnClickListenerC1187620gtxLIZLLL.a);
                    i3++;
                    int i5 = i2 - 1;
                    if (i5 >= 0) {
                        C1214150hak.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayoutLJIIIIZZ, i5), i);
                    }
                    renderItem.setRenderLine(renderLine);
                    renderItem.setUiMode(this.LIZLLL);
                    LIZJ(abstractViewOnClickListenerC1187620gtxLIZLLL, renderItem);
                }
                i2 = i4;
            }
        }
        return filterContainerViewLJIIIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x024c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJI(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine r23) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1188030guc.LJI(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine):android.view.View");
    }

    public final void LIZJ(AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx, RenderItem renderItem) {
        abstractViewOnClickListenerC1187620gtx.LJIJI(this.LJII, renderItem);
        String uniqueId = renderItem.getUniqueId();
        if (uniqueId != null) {
            this.LJFF.put(uniqueId, abstractViewOnClickListenerC1187620gtx);
        }
    }

    public void LIZIZ(View view, RenderLine renderLine) {
        Intrinsics.checkNotNullParameter(renderLine, "renderLine");
        FrameLayout frameLayout = new FrameLayout(this.LIZ.requireContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        if (view.getParent() != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        frameLayout.addView(view);
        this.LJI.setClipChildren(true);
        this.LJI.addView(frameLayout);
    }

    public final AbstractViewOnClickListenerC1187620gtx LIZLLL(ViewGroup viewGroup, String str) {
        InterfaceC1187200gtH interfaceC1187200gtH;
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLIZ;
        FilterComponentManager filterComponentManager;
        FilterViewModel filterViewModel;
        FilterComponentManager filterComponentManager2;
        Lazy lazy = SearchFilterCostOptExperiment.LIZ;
        if ((!SearchFilterCostOptExperiment.LIZ(this.LIZJ.fetchLabelName()) || (filterViewModel = this.LJII) == null || (filterComponentManager2 = filterViewModel.f12089m) == null || (abstractViewOnClickListenerC1187620gtxLIZ = filterComponentManager2.LJ(str)) == null) && ((interfaceC1187200gtH = this.LIZIZ.get(str)) == null || (abstractViewOnClickListenerC1187620gtxLIZ = interfaceC1187200gtH.LIZ(viewGroup)) == null)) {
            InterfaceC1187200gtH interfaceC1187200gtH2 = this.LIZIZ.get("Stub");
            Intrinsics.checkNotNull(interfaceC1187200gtH2);
            abstractViewOnClickListenerC1187620gtxLIZ = interfaceC1187200gtH2.LIZ(viewGroup);
        }
        FilterViewModel filterViewModel2 = this.LJII;
        if (filterViewModel2 != null && (filterComponentManager = filterViewModel2.f12089m) != null) {
            filterComponentManager.LIZLLL(str, abstractViewOnClickListenerC1187620gtxLIZ);
        }
        return abstractViewOnClickListenerC1187620gtxLIZ;
    }

    public void LJIILL(View containerView, RenderLine renderLine) {
        int iLIZ;
        int iLIZ2;
        int iLIZ3;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(renderLine, "renderLine");
        if (renderLine.getHeight() != 0) {
            ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
            layoutParams.height = (int) C938603ev.LIZ(renderLine.getHeight());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(containerView, layoutParams);
            int iLIZ4 = 0;
            if (renderLine.getLeftPadding() != 0) {
                iLIZ = (int) C938603ev.LIZ(renderLine.getLeftPadding());
            } else {
                iLIZ = 0;
            }
            if (renderLine.getTopPadding() != 0) {
                iLIZ2 = (int) C938603ev.LIZ(renderLine.getTopPadding());
            } else {
                iLIZ2 = 0;
            }
            if (renderLine.getRightPadding() != 0) {
                iLIZ3 = (int) C938603ev.LIZ(renderLine.getRightPadding());
            } else {
                iLIZ3 = 0;
            }
            if (renderLine.getBottomPadding() != 0) {
                iLIZ4 = (int) C938603ev.LIZ(renderLine.getBottomPadding());
            }
            containerView.setPadding(iLIZ, iLIZ2, iLIZ3, iLIZ4);
        }
    }

    public final void LJIILLIIL(View view, Float f, Float f2) {
        if (view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (f != null) {
                layoutParams.width = (int) C901003Xh.LIZ(f.floatValue());
            }
            if (f2 != null) {
                layoutParams.height = (int) C901003Xh.LIZ(f2.floatValue());
            }
        } else {
            layoutParams = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public C1188030guc(Fragment fragment, HashMap<String, InterfaceC1187200gtH> components, InterfaceC1186810gse filterAbility, Integer num) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(filterAbility, "filterAbility");
        this.LIZ = fragment;
        this.LIZIZ = components;
        this.LIZJ = filterAbility;
        this.LIZLLL = num;
        if (!components.containsKey("Stub")) {
            components.put("Stub", new InterfaceC1187200gtH() { // from class: X.0gun
                @Override // X.InterfaceC1187200gtH
                public final AbstractViewOnClickListenerC1187620gtx LIZ(ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return new C1188430gvG(new LinearLayout(this.LIZ.LIZ.requireContext()));
                }
            });
        }
        FilterViewModel filterViewModelLIZIZ = C1187770guC.LIZIZ(fragment);
        filterViewModelLIZIZ.getClass();
        filterViewModelLIZIZ.p = filterAbility;
        this.LJ = new HashMap<>();
        this.LJFF = new HashMap<>();
        LinearLayout linearLayout = new LinearLayout(fragment.requireContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        try {
            if (num != null) {
                Context context = linearLayout.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                linearLayout.setBackgroundColor(C1184560gp1.LIZIZ(context, R.color.BGPrimary, num.intValue(), false));
            } else {
                linearLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(linearLayout.getContext(), R.color.BGPrimary));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com7.fi.fil38", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.LJI = linearLayout;
        this.LJII = C1187770guC.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC1188150guo
    public final void LIZ(SelectInfo selectInfo, boolean z, Set<RenderLine> set, List<String> list, List<RenderItem> removedRenderItems) {
        Intrinsics.checkNotNullParameter(removedRenderItems, "removedRenderItems");
        if (z) {
            if (selectInfo != null) {
                C1181120gjT.LIZ("FilterPanel", "[updatePanelViewAndKeepStatus]");
                FilterViewModel filterViewModel = this.LJII;
                filterViewModel.a = selectInfo;
                filterViewModel.j = this.LJI;
                filterViewModel.l.LJIJI(selectInfo, set, list);
                Lazy lazy = SearchFilterCostOptExperiment.LIZ;
                if (SearchFilterCostOptExperiment.LIZ(this.LIZJ.fetchLabelName())) {
                    for (RenderItem renderItem : removedRenderItems) {
                        String componentId = renderItem.getComponentId();
                        if (componentId != null) {
                            FilterComponentManager filterComponentManager = this.LJII.f12089m;
                            filterComponentManager.LIZJ(componentId, filterComponentManager.LJFF(renderItem));
                        }
                    }
                }
                List<RenderLine> renderInfo = selectInfo.getRenderInfo();
                if (renderInfo != null) {
                    int i = 0;
                    for (Object obj : renderInfo) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        RenderLine renderLine = (RenderLine) obj;
                        if (!set.isEmpty()) {
                            List<RenderItem> renderItemList = renderLine.getRenderItemList();
                            if (renderItemList != null && !renderItemList.isEmpty()) {
                                if (set.contains(renderLine)) {
                                    LJIIL(i);
                                    LJIILIIL(renderLine);
                                }
                            } else {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LJI, i).setVisibility(8);
                            }
                        }
                        i = i2;
                    }
                    return;
                }
                return;
            }
            return;
        }
        LJIIZILJ(selectInfo, false);
    }
}
