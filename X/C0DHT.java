package X;

import Y.ACListenerS44S0100000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DHT, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DHT extends FrameLayout {
    public static final /* synthetic */ int s = 0;
    public C0DCO a;
    public PanelViewWrapper b;
    public PanelViewWrapper c;
    public PanelViewWrapper d;
    public PanelViewWrapper e;
    public C0DE8 f;
    public final ViewGroup g;
    public final View h;
    public final TextView i;
    public final ECDraweeView j;
    public Disposable k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f1486m;
    public final ImageView n;
    public boolean o;
    public Function0<Unit> p;
    public InterfaceC341010DIi q;
    public Integer r;

    public final InterfaceC341010DIi getOnPanelClickListener() {
        return this.q;
    }

    public final Integer getPanelLayoutMode() {
        return this.r;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZIZ();
    }

    public final void LIZIZ() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.n.clearAnimation();
        this.n.setImageResource(R.drawable.__res_0x7f081248);
    }

    public final String getBtmIdForProduct() {
        String productBtm = getProductBtm();
        if (productBtm != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(productBtm, Boolean.FALSE);
            btmItemBuilder.withView(this);
            return btmSDK.createBtmId(btmItemBuilder.build());
        }
        return null;
    }

    public final String getProductBtm() {
        C0DHV c0dhvLJIIIIZZ;
        Integer numValueOf;
        C0DE8 c0de8 = this.f;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (numValueOf = Integer.valueOf(c0dhvLJIIIIZZ.LJIIZILJ())) != null) {
            if (numValueOf.intValue() == 1) {
                return "a1.b7365.c87897.d116400";
            }
            if (numValueOf.intValue() != 7 && numValueOf.intValue() != 9) {
                if (numValueOf.intValue() == 12) {
                    return "a1.b7365.c870003.d993139";
                }
            } else {
                return "a1.b7365.c2695.d3104";
            }
        }
        return null;
    }

    public final void setOnPanelClickListener(InterfaceC341010DIi interfaceC341010DIi) {
        Intrinsics.checkNotNullParameter(interfaceC341010DIi, "<set-?>");
        this.q = interfaceC341010DIi;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.res8.v.PanelsNodeView", "com_bytedance_android_shopping_feed_resourcecard_view_PanelsNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DHT(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.q = new InterfaceC341010DIi() { // from class: X.0DHS
            /* JADX WARN: Removed duplicated region for block: B:91:0x0270  */
            @Override // X.InterfaceC341010DIi
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r19, int r20) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 634
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0DHS.LIZ(com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper, int):void");
            }
        };
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d6f, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s3m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.g = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s3s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s3v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.n = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s3o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.j = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s3p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s3t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f1486m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "null cannot be cast to non-null type android.view.ViewGroup");
            iEShoppingHostService.setViewGroupNoZoom((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS44S0100000_7(this, 31));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.s3q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.i = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
    }

    private final void setBackGroundMargin(C0DHV c0dhv) {
        C0DHV c0dhvLJIIIIZZ;
        C0DKC c0dkcLJII;
        Integer numValueOf;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (c0dhv == null) {
            return;
        }
        C0DCO c0dcoLJIIJJI = c0dhv.LJIIJJI();
        ECUrlModel eCUrlModelLIZJ = null;
        if (c0dcoLJIIJJI != null) {
            eCUrlModelLIZJ = c0dcoLJIIJJI.LIZJ();
        }
        if (eCUrlModelLIZJ != null) {
            if (c0dhv.LJIIZILJ() == 6) {
                this.g.setPadding(C357840Dtj.LIZIZ(Double.valueOf(16.5d)), 0, C357840Dtj.LIZIZ(Double.valueOf(16.5d)), C357840Dtj.LIZIZ(8));
            } else {
                ECDraweeView eCDraweeView = this.j;
                ViewGroup.LayoutParams layoutParams = eCDraweeView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.setMargins(C357840Dtj.LIZIZ(Double.valueOf(1.8d)), 0, C357840Dtj.LIZIZ(Double.valueOf(1.8d)), 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, marginLayoutParams);
                }
                this.g.setPadding(C357840Dtj.LIZIZ(10), C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(10), C357840Dtj.LIZIZ(8));
            }
        } else {
            this.g.setPadding(C357840Dtj.LIZIZ(12), 0, C357840Dtj.LIZIZ(12), 0);
        }
        C0DE8 c0de8 = this.f;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && (c0dkcLJII = c0dhvLJIIIIZZ.LJII()) != null && (numValueOf = Integer.valueOf(c0dkcLJII.LIZIZ())) != null) {
            if (numValueOf.intValue() == 6 || numValueOf.intValue() == 7) {
                C0DU9.LJ(this.g, false, 0, C357840Dtj.LIZIZ(11), 0, 0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPanelLayoutMode(java.lang.Integer r7) {
        /*
            r6 = this;
            java.lang.Integer r0 = r6.r
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L9
            return
        L9:
            android.view.ViewGroup r0 = r6.g
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            r2 = 3
            r4 = 1
            if (r7 == 0) goto Ldd
            int r0 = r7.intValue()
            if (r0 == 0) goto Ldd
            int r1 = r7.intValue()
            r0 = 2
            if (r1 != r0) goto Lc0
            r5 = 2131562013(0x7f0d0e1d, float:1.8749443E38)
        L22:
            boolean r0 = X.C337190D3q.LIZ()
            if (r0 == 0) goto Lb5
            com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater$Companion r3 = com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater.Companion
            android.content.Context r1 = r6.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater r1 = r3.get(r1)
            android.view.ViewGroup r0 = r6.g
            r1.getView(r5, r0, r4)
        L3c:
            r0 = 2131393930(0x7f0a7d8a, float:1.840853E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r0 = (com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper) r0
            r6.b = r0
            r0 = 2131393931(0x7f0a7d8b, float:1.8408532E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r0 = (com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper) r0
            r6.c = r0
            r0 = 2131393932(0x7f0a7d8c, float:1.8408534E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r0 = (com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper) r0
            r6.d = r0
            r0 = 2131393933(0x7f0a7d8d, float:1.8408536E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r0 = (com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper) r0
            r6.e = r0
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r1 = r6.b
            if (r1 == 0) goto L74
            X.0DI7 r0 = new X.0DI7
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L74:
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r1 = r6.c
            if (r1 == 0) goto L80
            X.0DI8 r0 = new X.0DI8
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L80:
            if (r7 == 0) goto Lac
            int r0 = r7.intValue()
            if (r0 != r2) goto Lac
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r1 = r6.d
            if (r1 == 0) goto L91
            r0 = 8
            r1.setVisibility(r0)
        L91:
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r1 = r6.d
            if (r1 == 0) goto L9d
            X.0DI9 r0 = new X.0DI9
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        L9d:
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r1 = r6.e
            if (r1 == 0) goto La9
            X.0DIA r0 = new X.0DIA
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r1, r0)
        La9:
            r6.r = r7
            return
        Lac:
            com.bytedance.android.shopping.feed.resourcecard.view.PanelViewWrapper r1 = r6.d
            if (r1 == 0) goto L91
            r0 = 0
            r1.setVisibility(r0)
            goto L91
        Lb5:
            android.content.Context r1 = r6.getContext()
            android.view.ViewGroup r0 = r6.g
            android.view.View.inflate(r1, r5, r0)
            goto L3c
        Lc0:
            int r0 = r7.intValue()
            if (r0 != r4) goto Lcb
            r5 = 2131562012(0x7f0d0e1c, float:1.874944E38)
            goto L22
        Lcb:
            int r1 = r7.intValue()
            r0 = 4
            if (r1 == r0) goto Ld8
            int r0 = r7.intValue()
            if (r0 != r2) goto Ldd
        Ld8:
            r5 = 2131562011(0x7f0d0e1b, float:1.8749439E38)
            goto L22
        Ldd:
            r5 = 2131562014(0x7f0d0e1e, float:1.8749445E38)
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DHT.setPanelLayoutMode(java.lang.Integer):void");
    }

    public final void LIZ(C0DE8 anchorInflowFeedItem, Function0<Unit> function0) throws Exception {
        C0DCO c0dcoLJIIJJI;
        ECUrlModel eCUrlModelLIZJ;
        String strLIZ;
        Integer numLJFF;
        Integer numValueOf;
        boolean z;
        C0DHV c0dhvLJIIIIZZ;
        C0DHV c0dhvLJIIIIZZ2;
        C0DCN c0dcnLJ;
        C0DCO c0dcoLJIIJJI2;
        C0DCN c0dcnLJ2;
        Intrinsics.checkNotNullParameter(anchorInflowFeedItem, "anchorInflowFeedItem");
        this.p = function0;
        this.f = anchorInflowFeedItem;
        C0DHV c0dhvLJIIIIZZ3 = anchorInflowFeedItem.LJIIIIZZ();
        String strLIZ2 = null;
        if (c0dhvLJIIIIZZ3 != null) {
            c0dcoLJIIJJI = c0dhvLJIIIIZZ3.LJIIJJI();
        } else {
            c0dcoLJIIJJI = null;
        }
        this.a = c0dcoLJIIJJI;
        ECDraweeView eCDraweeView = this.j;
        if (c0dcoLJIIJJI != null) {
            eCUrlModelLIZJ = c0dcoLJIIJJI.LIZJ();
        } else {
            eCUrlModelLIZJ = null;
        }
        ECFrescoHelper.bindImage(eCDraweeView, eCUrlModelLIZJ);
        TextView textView = this.i;
        C0DCO c0dco = this.a;
        if (c0dco != null && (c0dcnLJ2 = c0dco.LJ()) != null) {
            strLIZ = c0dcnLJ2.LIZ();
        } else {
            strLIZ = null;
        }
        textView.setText(strLIZ);
        C0DCO c0dco2 = this.a;
        if (c0dco2 != null) {
            numLJFF = c0dco2.LJFF();
        } else {
            numLJFF = null;
        }
        setPanelLayoutMode(numLJFF);
        PanelViewWrapper panelViewWrapper = this.b;
        if (panelViewWrapper != null) {
            panelViewWrapper.LIZ(anchorInflowFeedItem, 0);
        }
        PanelViewWrapper panelViewWrapper2 = this.c;
        if (panelViewWrapper2 != null) {
            panelViewWrapper2.LIZ(anchorInflowFeedItem, 1);
        }
        PanelViewWrapper panelViewWrapper3 = this.d;
        if (panelViewWrapper3 != null) {
            panelViewWrapper3.LIZ(anchorInflowFeedItem, 2);
        }
        PanelViewWrapper panelViewWrapper4 = this.e;
        if (panelViewWrapper4 != null) {
            panelViewWrapper4.LIZ(anchorInflowFeedItem, 3);
        }
        C0DHV c0dhvLJIIIIZZ4 = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ4 != null && (c0dcoLJIIJJI2 = c0dhvLJIIIIZZ4.LJIIJJI()) != null) {
            numValueOf = Integer.valueOf(c0dcoLJIIJJI2.LIZIZ());
        } else {
            numValueOf = null;
        }
        C0DHV c0dhvLJIIIIZZ5 = anchorInflowFeedItem.LJIIIIZZ();
        if (c0dhvLJIIIIZZ5 != null && c0dhvLJIIIIZZ5.LJIIZILJ() == 6) {
            z = true;
        } else {
            z = false;
        }
        if (z && (numValueOf == null || (numValueOf.intValue() != 6 && numValueOf.intValue() != 7 && numValueOf.intValue() != 4 && numValueOf.intValue() != 5))) {
            this.f1486m.setVisibility(0);
            this.l.setVisibility(0);
            TextView textView2 = this.i;
            C0DCO c0dco3 = this.a;
            if (c0dco3 != null && (c0dcnLJ = c0dco3.LJ()) != null) {
                strLIZ2 = c0dcnLJ.LIZ();
            }
            textView2.setText(strLIZ2);
        } else {
            this.f1486m.setVisibility(8);
            this.l.setVisibility(8);
        }
        setBackGroundMargin(anchorInflowFeedItem.LJIIIIZZ());
        C0DE8 c0de8 = this.f;
        if (c0de8 != null && (c0dhvLJIIIIZZ = c0de8.LJIIIIZZ()) != null && c0dhvLJIIIIZZ.LJIIZILJ() == 12) {
            C0DE8 c0de82 = this.f;
            if (c0de82 != null && (c0dhvLJIIIIZZ2 = c0de82.LJIIIIZZ()) != null && c0dhvLJIIIIZZ2.LIZLLL() != null) {
                setBackgroundResource(R.drawable.__res_0x7f0810ff);
            } else {
                setBackgroundResource(R.drawable.__res_0x7f081100);
            }
            this.j.setVisibility(8);
        }
    }
}
