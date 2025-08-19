package X;

import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gsT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1186700gsT extends AbstractC1186690gsS {
    public static final /* synthetic */ int i = 0;
    public final SmartImageView f;
    public boolean g;
    public Boolean h;

    @Override // X.AbstractC1186690gsS
    public final boolean LJJIJ() {
        return this.g;
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx, com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    public final void onPutCachedPool() {
        super.onPutCachedPool();
        this.g = false;
        this.h = null;
        C1214150hak.LJII(this.a, 0);
        C1214150hak.LJI(this.a, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new FrameLayout.LayoutParams(-2, -2));
    }

    public final boolean LJJIJL() {
        boolean zAreEqual;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186710gsU layoutFormatSwitch;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1186710gsU layoutFormatSwitch2;
        Boolean bool = this.h;
        if (bool != null) {
            return bool.booleanValue();
        }
        FilterViewModel filterViewModel = this.b;
        String currentFormat = null;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null && (layoutFormatSwitch = interfaceC1186810gse.getLayoutFormatSwitch()) != null && layoutFormatSwitch.getCurrentFormat() != null) {
            FilterViewModel filterViewModel2 = this.b;
            if (filterViewModel2 != null && (interfaceC1186810gse2 = filterViewModel2.p) != null && (layoutFormatSwitch2 = interfaceC1186810gse2.getLayoutFormatSwitch()) != null) {
                currentFormat = layoutFormatSwitch2.getCurrentFormat();
            }
            zAreEqual = Intrinsics.areEqual(currentFormat, "double");
        } else {
            zAreEqual = true;
        }
        this.h = Boolean.valueOf(zAreEqual);
        return zAreEqual;
    }

    public final void LJJIJIIJIL() {
        String format;
        StyleItem styleItem;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186710gsU layoutFormatSwitch;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel == null || (interfaceC1186810gse = filterViewModel.p) == null || (layoutFormatSwitch = interfaceC1186810gse.getLayoutFormatSwitch()) == null || (format = layoutFormatSwitch.getCurrentFormat()) == null) {
            RenderItem renderItemLIZ = LIZ();
            if (renderItemLIZ != null && (styleItem = renderItemLIZ.getStyleItem()) != null) {
                format = styleItem.getFormat();
            } else {
                format = null;
            }
        }
        if ((Intrinsics.areEqual(format, "double") && !LJJIJL()) || (!Intrinsics.areEqual(format, "double") && LJJIJL())) {
            this.h = Boolean.valueOf(!LJJIJL());
            RenderItem renderItemLIZ2 = LIZ();
            if (renderItemLIZ2 != null) {
                LJIIJ(renderItemLIZ2);
            }
        }
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJIJIL(this, view);
        } else {
            OperateMonitor.onClick(view, C1186700gsT.class.getName());
            LJJIJIL(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r5) {
        /*
            r4 = this;
            java.lang.String r0 = "renderItem"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            super.LJIIJ(r5)
            com.bytedance.lighten.loader.SmartImageView r2 = r4.f
            boolean r0 = r4.LJJIJL()
            r3 = 0
            java.lang.String r1 = "double"
            if (r0 == 0) goto L6d
            com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem r0 = r5.getStyleItem()
            if (r0 == 0) goto L6b
            java.lang.String r0 = r0.getFormat()
        L1d:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L60
            com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem r0 = r5.getStyleItem()
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct r0 = r0.getSwitchImage()
        L2d:
            r4.LJJI(r2, r0)
            boolean r0 = r4.LJJIJL()
            if (r0 == 0) goto L4b
            android.view.View r2 = r4.a
            if (r2 == 0) goto L4a
            android.content.Context r1 = r2.getContext()
            if (r1 == 0) goto L47
            r0 = 2131851459(0x7f1178c3, float:1.933651E38)
            java.lang.String r3 = r1.getString(r0)
        L47:
            r2.setContentDescription(r3)
        L4a:
            return
        L4b:
            android.view.View r2 = r4.a
            if (r2 == 0) goto L4a
            android.content.Context r1 = r2.getContext()
            if (r1 == 0) goto L5c
            r0 = 2131851460(0x7f1178c4, float:1.9336511E38)
            java.lang.String r3 = r1.getString(r0)
        L5c:
            r2.setContentDescription(r3)
            return
        L60:
            com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem r0 = r5.getStyleItem()
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct r0 = r0.getSwitchToImage()
            goto L2d
        L6b:
            r0 = r3
            goto L1d
        L6d:
            com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem r0 = r5.getStyleItem()
            if (r0 == 0) goto L88
            java.lang.String r0 = r0.getFormat()
        L77:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L8a
            com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem r0 = r5.getStyleItem()
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct r0 = r0.getSwitchToImage()
            goto L2d
        L88:
            r0 = r3
            goto L77
        L8a:
            com.ss.android.ugc.aweme.discover.model.commodity.select.StyleItem r0 = r5.getStyleItem()
            if (r0 == 0) goto L95
            com.ss.android.ugc.aweme.discover.model.commodity.select.IconStruct r0 = r0.getSwitchImage()
            goto L2d
        L95:
            r0 = r3
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1186700gsT.LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1186700gsT(View itemView, SmartImageView icon) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.f = icon;
    }

    public static void LJJIJIL(C1186700gsT c1186700gsT, View view) {
        RenderItem renderItemLIZ;
        String format;
        StyleItem styleItem;
        String str;
        InterfaceC1186810gse interfaceC1186810gse;
        InterfaceC1186710gsU layoutFormatSwitch;
        InterfaceC1186810gse interfaceC1186810gse2;
        InterfaceC1186710gsU layoutFormatSwitch2;
        c1186700gsT.h = Boolean.valueOf(!c1186700gsT.LJJIJL());
        super.onClick(view);
        FilterViewModel filterViewModel = c1186700gsT.b;
        if (filterViewModel != null) {
            filterViewModel.Zk1(false);
        }
        FilterViewModel filterViewModel2 = c1186700gsT.b;
        String simpleName = null;
        String str2 = "double";
        if ((filterViewModel2 == null || (interfaceC1186810gse2 = filterViewModel2.p) == null || (layoutFormatSwitch2 = interfaceC1186810gse2.getLayoutFormatSwitch()) == null || (format = layoutFormatSwitch2.getCurrentFormat()) == null) && ((renderItemLIZ = c1186700gsT.LIZ()) == null || (styleItem = renderItemLIZ.getStyleItem()) == null || (format = styleItem.getFormat()) == null)) {
            format = "double";
        }
        if (Intrinsics.areEqual(format, "double")) {
            str = "double";
        } else {
            str = "single_column";
        }
        if (Intrinsics.areEqual(format, "double")) {
            str2 = "single_column";
        }
        FilterViewModel filterViewModel3 = c1186700gsT.b;
        if (filterViewModel3 != null && (interfaceC1186810gse = filterViewModel3.p) != null && (layoutFormatSwitch = interfaceC1186810gse.getLayoutFormatSwitch()) != null) {
            layoutFormatSwitch.changeShowFormat(new C1182750gm6(str2, str, c1186700gsT.LJJJIL(), c1186700gsT.a));
        }
        RenderItem renderItemLIZ2 = c1186700gsT.LIZ();
        if (renderItemLIZ2 != null) {
            c1186700gsT.LJIIJ(renderItemLIZ2);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1186700gsT.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.fi.com3.FilterSwitchLayoutView", "com_ss_android_ugc_aweme_search_filter_component_FilterSwitchLayoutView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
