package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.buybutton;

import X.C19629711kK;
import X.C19648511nM;
import X.C19648711nO;
import X.C19648811nP;
import X.C19648911nQ;
import Y.ACListenerS43S0100000_6;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class NewBuyWidget extends BaseGameDetailWidget<C19648511nM> {
    public TextView n;
    public TextView o;
    public View p;
    public boolean q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f5432t;
    public Integer u;
    public Integer v;
    public Integer w;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1396;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PropCompanyType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PropCompanyType[] $VALUES;
        public static final C19648711nO Companion;
        public static final PropCompanyType Normal;
        public static final PropCompanyType WeGame;
        public final String description;
        public final int id;

        public static EnumEntries<PropCompanyType> getEntries() {
            return $ENTRIES;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getId() {
            return this.id;
        }

        public static PropCompanyType[] values() {
            return (PropCompanyType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [X.11nO] */
        static {
            PropCompanyType propCompanyType = new PropCompanyType("Normal", 0, 1, "company");
            Normal = propCompanyType;
            PropCompanyType propCompanyType2 = new PropCompanyType("WeGame", 1, 2, "wegame");
            WeGame = propCompanyType2;
            PropCompanyType[] propCompanyTypeArr = {propCompanyType, propCompanyType2};
            $VALUES = propCompanyTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(propCompanyTypeArr);
            Companion = new Object() { // from class: X.11nO
            };
        }

        public static PropCompanyType valueOf(String str) {
            return (PropCompanyType) Enum.valueOf(PropCompanyType.class, str);
        }

        public PropCompanyType(String str, int i, int i2, String str2) {
            this.id = i2;
            this.description = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PropType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PropType[] $VALUES;
        public static final PropType CDKEY;
        public static final C19648811nP Companion;
        public static final PropType DIRECT;
        public static final PropType DOULINK_BIND;
        public static final PropType PC_PROP;
        public final String description;
        public final int id;

        public static EnumEntries<PropType> getEntries() {
            return $ENTRIES;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getId() {
            return this.id;
        }

        public static PropType[] values() {
            return (PropType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v6, types: [X.11nP] */
        static {
            PropType propType = new PropType("DIRECT", 0, 1, "direct");
            DIRECT = propType;
            PropType propType2 = new PropType("CDKEY", 1, 2, "cdkey");
            CDKEY = propType2;
            PropType propType3 = new PropType("PC_PROP", 2, 3, "pc_prop");
            PC_PROP = propType3;
            PropType propType4 = new PropType("DOULINK_BIND", 3, 4, "bindrole_prop");
            DOULINK_BIND = propType4;
            PropType[] propTypeArr = {propType, propType2, propType3, propType4};
            $VALUES = propTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(propTypeArr);
            Companion = new Object() { // from class: X.11nP
            };
        }

        public static PropType valueOf(String str) {
            return (PropType) Enum.valueOf(PropType.class, str);
        }

        public PropType(String str, int i, int i2, String str2) {
            this.id = i2;
            this.description = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SaleContent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SaleContent[] $VALUES;
        public static final C19648911nQ Companion;
        public static final SaleContent DLC;
        public static final SaleContent PC_GAME;
        public static final SaleContent PROP;
        public final String description;
        public final int id;

        public static EnumEntries<SaleContent> getEntries() {
            return $ENTRIES;
        }

        public final String getDescription() {
            return this.description;
        }

        public final int getId() {
            return this.id;
        }

        public static SaleContent[] values() {
            return (SaleContent[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.11nQ] */
        static {
            SaleContent saleContent = new SaleContent("PROP", 0, 1, "prop");
            PROP = saleContent;
            SaleContent saleContent2 = new SaleContent("PC_GAME", 1, 2, "pc_game");
            PC_GAME = saleContent2;
            SaleContent saleContent3 = new SaleContent("DLC", 2, 3, "pc_dlc");
            DLC = saleContent3;
            SaleContent[] saleContentArr = {saleContent, saleContent2, saleContent3};
            $VALUES = saleContentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(saleContentArr);
            Companion = new Object() { // from class: X.11nQ
            };
        }

        public static SaleContent valueOf(String str) {
            return (SaleContent) Enum.valueOf(SaleContent.class, str);
        }

        public SaleContent(String str, int i, int i2, String str2) {
            this.id = i2;
            this.description = str2;
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ce__res_0x7f0a1412);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cfa);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.root_view);
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 23));
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19648511nM props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.buybutton.NewBuyWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19648511nM) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 117));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.buybutton.NewBuyWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19648511nM) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 45));
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kh(boolean r7) {
        /*
            r6 = this;
            if (r7 == 0) goto L3
            goto L1c
        L3:
            java.util.HashMap r2 = new java.util.HashMap     // Catch: java.lang.Throwable -> L57
            r2.<init>()     // Catch: java.lang.Throwable -> L57
            com.bytedance.android.gamecp.common.track.GamecpTracker r0 = com.bytedance.android.gamecp.common.track.GamecpTracker.LIZ     // Catch: java.lang.Throwable -> L57
            android.view.View r1 = r6.contentView     // Catch: java.lang.Throwable -> L57
            r0 = 2131392899(0x7f0a7983, float:1.8406439E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Throwable -> L57
            com.bytedance.android.gamecp.common.track.GamecpTracker.LJFF(r1, r2)     // Catch: java.lang.Throwable -> L57
            goto L28
        L1c:
            X.11l3 r0 = X.C19634211l3.LIZIZ     // Catch: java.lang.Throwable -> L57
            X.11iX r0 = r6.useConstant(r0)     // Catch: java.lang.Throwable -> L57
            X.11ig r0 = (X.C19619511ig) r0     // Catch: java.lang.Throwable -> L57
            java.util.Map<java.lang.String, java.lang.Object> r2 = r0.LJIIZILJ     // Catch: java.lang.Throwable -> L57
            if (r2 == 0) goto L2e
        L28:
            java.lang.String r1 = X.C1753206n1.LIZ(r2)     // Catch: java.lang.Throwable -> L57
            if (r1 != 0) goto L30
        L2e:
            java.lang.String r1 = "{}"
        L30:
            com.bytedance.android.gamecp.business.props.PropUtils r5 = com.bytedance.android.gamecp.business.props.PropUtils.LIZ     // Catch: java.lang.Throwable -> L57
            android.content.Context r4 = r6.context     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)     // Catch: java.lang.Throwable -> L57
            java.lang.String r3 = r6.s     // Catch: java.lang.Throwable -> L57
            r0 = 1
            kotlin.Pair[] r2 = new kotlin.Pair[r0]     // Catch: java.lang.Throwable -> L57
            java.lang.String r0 = "route_params"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)     // Catch: java.lang.Throwable -> L57
            r0 = 0
            r2[r0] = r1     // Catch: java.lang.Throwable -> L57
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r2)     // Catch: java.lang.Throwable -> L57
            r5.getClass()     // Catch: java.lang.Throwable -> L57
            com.bytedance.android.gamecp.business.props.PropUtils.LIZLLL(r4, r3, r0)     // Catch: java.lang.Throwable -> L57
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L57
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L57
            return
        L57:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.bu.gam2.com3.con31.buy2.NewBuyWidget"
            java.lang.String r2 = "oppur3det"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.buybutton.NewBuyWidget.Kh(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewBuyWidget(C19629711kK itemLayoutStyle, Function1<? super PureWidget<C19648511nM>, Unit> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        this.r = "";
        this.s = "";
        this.f5432t = "";
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps detailPageViewItemProps) {
        C19648511nM data = (C19648511nM) detailPageViewItemProps;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z && Intrinsics.areEqual("open", data.LJIIIIZZ) && !this.q) {
            GameCPLogger.LIZ("NewBuyButtonWidget", "auto open purchase detail");
            Kh(true);
            this.q = true;
        }
    }
}
