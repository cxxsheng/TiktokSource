package X;

import Y.ACListenerS15S0201000_26;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.filter.component.board.BaseBoardTextView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0gtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1187220gtJ extends AbstractC1186690gsS {
    public final DmtTextView f;
    public final LinearLayout g;
    public final DmtTextView h;
    public final ImageView i;
    public final ViewGroup j;
    public boolean k;
    public boolean l;

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.k = false;
        this.l = false;
    }

    public final void LJJIJL() {
        if (this.k) {
            this.h.setText(R.string.__res_0x7f1178b5);
            WeakReference<Context> weakReference = C879860YWv.LIZ;
            ImageView imageView = this.i;
            Intrinsics.checkNotNullParameter(imageView, "imageView");
            imageView.setImageResource(R.drawable.__res_0x7f0854f8);
            return;
        }
        this.h.setText(R.string.__res_0x7f1178b4);
        WeakReference<Context> weakReference2 = C879860YWv.LIZ;
        ImageView imageView2 = this.i;
        Intrinsics.checkNotNullParameter(imageView2, "imageView");
        imageView2.setImageResource(R.drawable.__res_0x7f0854f5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187220gtJ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gki);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.i = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.gkd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void LJIIJ(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIIJ(renderItem);
        try {
            DmtTextView dmtTextView = this.f;
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextPrimary));
            DmtTextView dmtTextView2 = this.h;
            dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.TextSecondary));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.boa.com224", "renuiv", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.f.setText(renderItem.getText());
        LJJIJL();
        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
        if (childrenComponent != null) {
            Iterator<T> it = childrenComponent.iterator();
            while (it.hasNext()) {
                ((RenderItem) it.next()).getRenderView();
            }
        }
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
        int iIntValue;
        int size;
        int iIntValue2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJI(viewModel, renderItem);
        DmtTextView dmtTextView = this.f;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextPrimary));
        DmtTextView dmtTextView2 = this.h;
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView2.getContext(), R.color.TextSecondary));
        this.g.setVisibility(8);
        Integer columnCount = renderItem.getColumnCount();
        if (columnCount != null) {
            iIntValue = columnCount.intValue();
        } else {
            iIntValue = 3;
        }
        List<RenderItem> childrenComponent = renderItem.getChildrenComponent();
        if (childrenComponent != null) {
            size = childrenComponent.size();
        } else {
            size = 0;
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Integer defaultShowCount = renderItem.getDefaultShowCount();
        if (defaultShowCount != null) {
            iIntValue2 = defaultShowCount.intValue();
        } else {
            iIntValue2 = size;
        }
        intRef.element = iIntValue2;
        if (iIntValue2 > size) {
            intRef.element = size;
        }
        if (size > intRef.element) {
            this.g.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS15S0201000_26(this, intRef, iIntValue, 4));
        }
        LJJIJIIJIL(intRef.element, iIntValue, this.k);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(int r13, int r14, boolean r15) {
        /*
            r12 = this;
            android.view.ViewGroup r0 = r12.j
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            r11 = 0
            r1 = 0
            if (r15 == 0) goto Lc5
            com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r0 = r12.LIZ()
            if (r0 == 0) goto Ld7
            java.util.List r10 = r0.getChildrenComponent()
        L13:
            android.view.ViewGroup r4 = r12.j
            if (r10 == 0) goto Lde
            int r0 = r10.size()
            if (r0 <= 0) goto Lde
            r4.setVisibility(r1)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r2 = 1
            if (r10 == 0) goto Lda
            java.util.Iterator r9 = r10.iterator()
            r6 = 0
        L2d:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto Lda
            java.lang.Object r7 = r9.next()
            int r8 = r6 + 1
            if (r6 >= 0) goto L3e
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L3e:
            com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r7 = (com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem) r7
            com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView r5 = r7.getRenderView()
            boolean r0 = r5 instanceof X.AbstractViewOnClickListenerC1187620gtx
            if (r0 == 0) goto L4a
            if (r5 != 0) goto L9a
        L4a:
            r0 = r12
            X.0gsZ r0 = (X.C1186760gsZ) r0
            java.util.Map<java.lang.String, X.0gtH> r1 = r0.f3015m
            if (r1 == 0) goto Lb4
            java.lang.String r0 = r7.getComponentId()
            java.lang.Object r0 = r1.get(r0)
            X.0gtH r0 = (X.InterfaceC1187200gtH) r0
            if (r0 == 0) goto Lb4
            X.0gtx r5 = r0.LIZ(r4)
            if (r5 == 0) goto Lb4
            com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem$FilterLogParams r1 = r7.getFilterLogParams()
            java.lang.String r0 = r7.getText()
            r1.LJIIJJI(r0)
            java.lang.String r0 = r7.getDataId()
            r1.LJIIL(r0)
            java.lang.String r0 = r7.getComponentType()
            r1.setFilterOptionType(r0)
            java.lang.String r0 = java.lang.String.valueOf(r6)
            r1.LJIJ(r0)
            r1.LJIILL()
            com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r0 = r7.getParentRenderItem()
            if (r0 == 0) goto Lc3
            java.lang.Integer r0 = r0.getUiMode()
        L90:
            r7.setUiMode(r0)
            com.ss.android.ugc.aweme.search.components.filter.FilterViewModel r0 = r12.b
            if (r0 == 0) goto L9a
            r5.LJIJI(r0, r7)
        L9a:
            r5.LJII()
            int r0 = kotlin.collections.CollectionsKt.getLastIndex(r10)
            if (r6 != r0) goto Lc1
            r1 = 1
        La4:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.search.filter.component.board.CommonSingleLineTextComponent
            if (r0 == 0) goto Lb7
            r3.add(r5)
            int r0 = r3.size()
            if (r0 < r14) goto Lb4
            r12.LJJIJIL(r4, r3, r1, r14)
        Lb4:
            r6 = r8
            goto L2d
        Lb7:
            r12.LJJIJIL(r4, r3, r1, r14)
            r3.add(r5)
            r12.LJJIJIL(r4, r3, r1, r14)
            goto Lb4
        Lc1:
            r1 = 0
            goto La4
        Lc3:
            r0 = r11
            goto L90
        Lc5:
            com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r0 = r12.LIZ()
            if (r0 == 0) goto Ld7
            java.util.List r0 = r0.getChildrenComponent()
            if (r0 == 0) goto Ld7
            java.util.List r10 = r0.subList(r1, r13)
            goto L13
        Ld7:
            r10 = r11
            goto L13
        Lda:
            r12.LJJIJIL(r4, r3, r2, r14)
            return
        Lde:
            r0 = 8
            r4.setVisibility(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1187220gtJ.LJJIJIIJIL(int, int, boolean):void");
    }

    public final void LJJIJIL(ViewGroup parent, List<AbstractViewOnClickListenerC1187620gtx> lineList, boolean z, int i) {
        int iDp2px;
        ViewGroup viewGroup;
        int iDp2px2;
        int iDp2px3;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(lineList, "lineList");
        if (lineList.size() <= 0) {
            return;
        }
        LinearLayout linearLayout = new LinearLayout(parent.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        int i2 = 0;
        for (AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx : lineList) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtx2 = abstractViewOnClickListenerC1187620gtx;
            View view = abstractViewOnClickListenerC1187620gtx2.a;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (view instanceof BaseBoardTextView) {
                if (i2 == i - 1) {
                    iDp2px2 = 0;
                } else {
                    iDp2px2 = DuxUnitExtensionKt.dp2px(8);
                }
                if (z) {
                    iDp2px3 = DuxUnitExtensionKt.dp2px(4);
                } else {
                    iDp2px3 = DuxUnitExtensionKt.dp2px(8);
                }
                marginLayoutParams.setMargins(0, 0, iDp2px2, iDp2px3);
            } else if (abstractViewOnClickListenerC1187620gtx2 instanceof C1187590gtu) {
                if (z) {
                    iDp2px = DuxUnitExtensionKt.dp2px(4);
                } else {
                    iDp2px = DuxUnitExtensionKt.dp2px(12);
                }
                marginLayoutParams.setMargins(0, 0, 0, iDp2px);
            }
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            linearLayout.addView(view);
            i2 = i3;
        }
        parent.addView(linearLayout);
        ((ArrayList) lineList).clear();
    }
}
