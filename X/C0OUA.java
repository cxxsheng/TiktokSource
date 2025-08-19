package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.card.type.FromType;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import com.bytedance.android.ec.model.promotion.Campaign;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprCacheManager;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprContext;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcTemplateLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcDefaultTemplateProvider;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.room.widgets.anim.BottomRightAnimController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.ECLiveSliceHelper;
import com.bytedance.kmp.shopping.live.api.pop_card.model.Card;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OUA, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OUA {
    public static final /* synthetic */ int LJIILL = 0;
    public final InterfaceC624370OUe LIZ;
    public final int LIZIZ;
    public final InterfaceC624660OVh LIZJ;
    public final C0OV6 LIZLLL;
    public final BottomRightAnimController LJ;
    public C0OX1 LJFF;
    public final FromType LJI;
    public final ViewGroup LJII;
    public final C0OSW LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public Card LJIIJJI;
    public final C0OSU LJIIL;
    public final Map<String, SlcTemplateViewInfo> LJIILIIL;
    public final Pair<ISlcTemplateLoader, SlcRenderContext> LJIILJJIL;

    public final ECLivePerformanceMonitor LIZ() {
        C2346411GmK c2346411GmKLJIILLIIL;
        InterfaceC1702306eo<ECLivePerformanceMonitor> interfaceC1702306eoEl1;
        if (!this.LJI.isFromLive() || (c2346411GmKLJIILLIIL = this.LIZLLL.LJIILLIIL()) == null || (interfaceC1702306eoEl1 = c2346411GmKLJIILLIIL.el1()) == null) {
            return null;
        }
        return interfaceC1702306eoEl1.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ() {
        /*
            r3 = this;
            int r0 = r3.LIZIZ
            r2 = 1
            if (r0 != 0) goto L29
            boolean r0 = X.C0OWY.LIZJ()
            if (r0 == 0) goto L13
            com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons r0 = X.C2347221Gnd.LIZLLL
            boolean r0 = X.C0OXY.LJ()
            if (r0 == 0) goto L28
        L13:
            com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ
            r0.getClass()
            com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeConfig r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZIZ()
            java.lang.Integer r1 = r0.getEnableShoppingCardAnimationDegrade()
            java.lang.String r0 = "shopping_card_animation_degrade"
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.ECLiveDegradeHelper.LIZ(r1, r0)
            if (r0 != r2) goto L29
        L28:
            return r2
        L29:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OUA.LIZIZ():boolean");
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0OSW, com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber] */
    public C0OUA(Context context, C624550OUw c624550OUw, InterfaceC624660OVh interfaceC624660OVh, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZ = c624550OUw;
        this.LIZIZ = 0;
        this.LIZJ = interfaceC624660OVh;
        this.LIZLLL = roomContextController;
        this.LJ = new BottomRightAnimController(roomContextController);
        this.LJI = new FromType(0);
        ?? r6 = new IECJsEventSubscriber() { // from class: X.0OSW
            @Override // com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber
            public void onReceiveJsEvent(JSONObject params) {
                InterfaceC624660OVh interfaceC624660OVh2;
                Intrinsics.checkNotNullParameter(params, "params");
                int iOptInt = params.optInt("campaignType", -1);
                C0OUA c0oua = this.LIZ;
                if (iOptInt == Campaign.SHOP_VIP_PRODUCT.getRaw() && (interfaceC624660OVh2 = c0oua.LIZJ) != null) {
                    interfaceC624660OVh2.LIZIZ("close_card", GsonProtectorUtils.toJson(GsonHelper.get(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("card_id", c0oua.LJIIL.e))));
                }
            }
        };
        this.LJIIIIZZ = r6;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 193));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(186));
        this.LJIIJ = lazy;
        this.LJIILIIL = new LinkedHashMap();
        FrameLayout frameLayout = new FrameLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-2, -2));
        frameLayout.setVisibility(4);
        this.LJII = frameLayout;
        boolean z = ECLiveSliceHelper.LIZ;
        ECLiveSliceHelper.LIZ();
        ISlcTemplateLoader pageLoader = SlcGeckoTemplateMgr.INSTANCE.getPageLoader(context, "ec_live");
        SlcExprCacheManager exprCache = pageLoader.getExprCache();
        SlcRenderContext slcRenderContext = new SlcRenderContext(context, "ec_live", new SlcExprContext(exprCache == null ? new SlcExprCacheManager(1000) : exprCache));
        slcRenderContext.setTemplateProvider(new SlcDefaultTemplateProvider(pageLoader));
        pageLoader.preCreateTemplateView(slcRenderContext);
        Pair<ISlcTemplateLoader, SlcRenderContext> pair = TuplesKt.to(pageLoader, slcRenderContext);
        this.LJIILJJIL = pair;
        this.LJIIL = new C0OSU(frameLayout, this, pair.getSecond(), (C624810OVw) lazy.getValue());
        ECLiveHybridUtil.registerJsEventSubscriber("closeExplainCard", r6);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x028c A[Catch: Exception -> 0x0375, TryCatch #3 {Exception -> 0x0375, blocks: (B:60:0x01cf, B:62:0x01d3, B:64:0x01d7, B:66:0x01dd, B:68:0x01e1, B:69:0x01e5, B:71:0x01e9, B:72:0x01eb, B:74:0x01f3, B:75:0x01fc, B:77:0x0200, B:79:0x0204, B:81:0x0208, B:82:0x020c, B:84:0x0214, B:86:0x0218, B:88:0x021c, B:89:0x0220, B:91:0x022c, B:93:0x0230, B:94:0x0234, B:96:0x0238, B:98:0x023c, B:99:0x0245, B:101:0x0249, B:103:0x024f, B:104:0x0253, B:106:0x025b, B:108:0x0265, B:109:0x0269, B:111:0x0275, B:113:0x027f, B:114:0x0283, B:116:0x028c, B:117:0x0294, B:119:0x0298, B:135:0x02c4, B:136:0x02c8, B:139:0x02e3, B:141:0x030b, B:144:0x031b, B:146:0x0326, B:147:0x0328, B:148:0x0351, B:143:0x0315), top: B:176:0x01cf }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02e3 A[Catch: Exception -> 0x0375, TRY_ENTER, TryCatch #3 {Exception -> 0x0375, blocks: (B:60:0x01cf, B:62:0x01d3, B:64:0x01d7, B:66:0x01dd, B:68:0x01e1, B:69:0x01e5, B:71:0x01e9, B:72:0x01eb, B:74:0x01f3, B:75:0x01fc, B:77:0x0200, B:79:0x0204, B:81:0x0208, B:82:0x020c, B:84:0x0214, B:86:0x0218, B:88:0x021c, B:89:0x0220, B:91:0x022c, B:93:0x0230, B:94:0x0234, B:96:0x0238, B:98:0x023c, B:99:0x0245, B:101:0x0249, B:103:0x024f, B:104:0x0253, B:106:0x025b, B:108:0x0265, B:109:0x0269, B:111:0x0275, B:113:0x027f, B:114:0x0283, B:116:0x028c, B:117:0x0294, B:119:0x0298, B:135:0x02c4, B:136:0x02c8, B:139:0x02e3, B:141:0x030b, B:144:0x031b, B:146:0x0326, B:147:0x0328, B:148:0x0351, B:143:0x0315), top: B:176:0x01cf }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x039d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:181:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v30, types: [com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.BottomRightKMPCardManager$showCard$2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r37, java.lang.String r38, java.util.Map<java.lang.String, java.lang.String> r39, boolean r40) {
        /*
            Method dump skipped, instructions count: 993
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OUA.LIZJ(java.lang.String, java.lang.String, java.util.Map, boolean):void");
    }
}
