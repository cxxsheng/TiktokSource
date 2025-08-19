package X;

import X.C0NBR;
import X.C582630MmQ;
import X.C584440MpL;
import X.C615020NxZ;
import X.InterfaceC583580Mnx;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.BackgroundInfo;
import com.bytedance.android.shopping.api.mall.model.BackgroundWrapper;
import com.bytedance.android.shopping.mall.background.DYLiteBackground$onThemeChangeListener$1;
import com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware;
import com.bytedance.android.shopping.mall.settings.MallSettings;
import com.bytedance.android.shopping.mall.utils.ECMallSkinManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C584440MpL extends C584450MpM {
    public final IECNativeHomeHost LJ;
    public final SimpleDraweeView LJFF;
    public final SimpleDraweeView LJI;
    public final RecyclerView LJII;
    public final View LJIIIIZZ;
    public final ECFMiddleware LJIIIZ;
    public final String LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public Boolean LJIILIIL;
    public boolean LJIILJJIL;
    public C584470MpO LJIILL;
    public final String LJIILLIIL;
    public float LJIIZILJ;
    public final float LJIJ;
    public BackgroundWrapper LJIJI;
    public final DYLiteBackground$onThemeChangeListener$1 LJIJJ;
    public String LJIJJLI;

    public boolean LJIIL() {
        return true;
    }

    public String LJIILIIL() {
        return "https://lf3-static.bytednsdoc.com/obj/eden-cn/20eh7uhpanuhf/darkBg.png";
    }

    public String LJIILJJIL() {
        return "https://lf3-static.bytednsdoc.com/obj/eden-cn/20eh7uhpanuhf/lightBg.png";
    }

    @Override // X.C584450MpM
    public final void LIZLLL() {
        LJIIJ(0.0f);
    }

    @Override // X.C584450MpM
    public final boolean LIZIZ() {
        if (this.LJIIIZ.LJIJI() && this.LJIILJJIL) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        return ((Boolean) this.LJIIJJI.getValue()).booleanValue();
    }

    @Override // X.C584450MpM
    public final void LJIIIZ() {
        this.LJ.aN(this.LJIJJ);
        ECFMiddleware eCFMiddleware = this.LJIIIZ;
        DYLiteBackground$onThemeChangeListener$1 listener = this.LJIJJ;
        eCFMiddleware.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ECMallSkinManager eCMallSkinManager = eCFMiddleware.LJJII;
        eCMallSkinManager.getClass();
        if (((ArrayList) eCMallSkinManager.LIZIZ).contains(listener)) {
            ((ArrayList) eCMallSkinManager.LIZIZ).remove(listener);
        }
        SimpleDraweeView simpleDraweeView = this.LJI;
        if (simpleDraweeView != null) {
            simpleDraweeView.setController(null);
        }
        C584470MpO c584470MpO = this.LJIILL;
        if (c584470MpO != null) {
            c584470MpO.LIZ = null;
            c584470MpO.LIZIZ = null;
        }
        this.LJIILL = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0035 A[PHI: r2
      0x0035: PHI (r2v1 float) = (r2v0 float), (r2v2 float) binds: [B:13:0x0026, B:15:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI() {
        /*
            r5 = this;
            java.lang.Boolean r1 = r5.LJIILIIL
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r4 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L18
            boolean r0 = r5.LJIILJJIL
            if (r0 == 0) goto L18
            com.facebook.drawee.view.SimpleDraweeView r0 = r5.LJFF
            if (r0 == 0) goto L17
            r0.setAlpha(r4)
        L17:
            return
        L18:
            float r3 = r5.LJIJ
            r2 = 0
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 <= 0) goto L17
            float r0 = r5.LJIIZILJ
            float r1 = r3 - r0
            float r1 = r1 / r3
            int r0 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r0 < 0) goto L35
            r2 = r1
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 <= 0) goto L35
        L2d:
            com.facebook.drawee.view.SimpleDraweeView r0 = r5.LJFF
            if (r0 == 0) goto L17
            r0.setAlpha(r4)
            return
        L35:
            r4 = r2
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C584440MpL.LJIIJJI():void");
    }

    @Override // X.C584450MpM
    public final void LIZJ() {
        String str;
        if (!LJIILL()) {
            String strLJIILJJIL = LJIILJJIL();
            String strLJIILIIL = LJIILIIL();
            Map<String, Object> mapG9 = this.LJ.G9();
            if (mapG9 != null) {
                if (mapG9.containsKey("bg_url_light")) {
                    Object obj = mapG9.get("bg_url_light");
                    if ((obj instanceof String) && ((CharSequence) obj).length() > 0) {
                        strLJIILJJIL = (String) obj;
                    }
                }
                if (mapG9.containsKey("bg_url_dark")) {
                    Object obj2 = mapG9.get("bg_url_dark");
                    if ((obj2 instanceof String) && ((CharSequence) obj2).length() > 0) {
                        strLJIILIIL = (String) obj2;
                    }
                }
            }
            LJII(new BackgroundWrapper(new BackgroundInfo(this.LJIILLIIL, strLJIILJJIL), new BackgroundInfo(this.LJIILLIIL, strLJIILIIL), null, null, null));
        }
        if (!((Boolean) this.LJIIIZ.LJJIJL.getValue()).booleanValue()) {
            if (this.LJIIIZ.LJIJ()) {
                str = "dark";
            } else {
                str = "light";
            }
            this.LJIJJLI = str;
            this.LJ.MC(this.LJIJJ);
            return;
        }
        this.LJIJJLI = this.LJIIIZ.LJI();
        ECFMiddleware eCFMiddleware = this.LJIIIZ;
        DYLiteBackground$onThemeChangeListener$1 listener = this.LJIJJ;
        eCFMiddleware.getClass();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ECMallSkinManager eCMallSkinManager = eCFMiddleware.LJJII;
        eCMallSkinManager.getClass();
        ((ArrayList) eCMallSkinManager.LIZIZ).add(listener);
    }

    public final void LJIILLIIL() {
        BackgroundWrapper backgroundWrapper;
        BackgroundInfo light;
        String bgUrl;
        C584470MpO c584470MpO;
        BackgroundWrapper backgroundWrapper2;
        BackgroundInfo dark;
        if (LJIIL() && this.LJIIIIZZ != null && this.LJI != null) {
            if (!this.LJIILJJIL ? (backgroundWrapper = this.LJIJI) == null || (light = backgroundWrapper.getLight()) == null || (bgUrl = light.getBgUrl()) == null : (backgroundWrapper2 = this.LJIJI) == null || (dark = backgroundWrapper2.getDark()) == null || (bgUrl = dark.getBgUrl()) == null) {
                bgUrl = "";
            }
            C584470MpO c584470MpO2 = new C584470MpO(this.LJIIIIZZ, this.LJI, this.LJIIJ);
            C1776540wDp c1776540wDp = c584470MpO2.LJ;
            C0N36 c0n36 = c584470MpO2.LIZLLL;
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(bgUrl));
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(c1776540wDp);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c0n36);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LJI.getController());
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNull(abstractDraweeControllerBuild, "null cannot be cast to non-null type com.facebook.drawee.backends.pipeline.PipelineDraweeController");
            this.LJI.setController(abstractDraweeControllerBuild);
            if (MallSettings.LIZ() && (c584470MpO = this.LJIILL) != null) {
                c584470MpO.LIZ = null;
                c584470MpO.LIZIZ = null;
            }
            this.LJIILL = c584470MpO2;
        }
    }

    @Override // X.C584450MpM
    public void LJ(BackgroundWrapper backgroundWrapper) {
        BackgroundWrapper backgroundWrapper2;
        Intrinsics.checkNotNullParameter(backgroundWrapper, "backgroundWrapper");
        if (((Boolean) this.LJIIIZ.LJJIJL.getValue()).booleanValue() && (backgroundWrapper2 = this.LJIJI) != null && backgroundWrapper2.equals(backgroundWrapper)) {
            return;
        }
        LJII(backgroundWrapper);
        this.LJIJI = backgroundWrapper;
        LJIIJ(0.0f);
        LJIILLIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003e  */
    @Override // X.C584450MpM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJFF(int r7) {
        /*
            r6 = this;
            float r4 = r6.LJIIZILJ
            float r0 = (float) r7
            float r4 = r4 + r0
            r5 = 0
            int r0 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r0 >= 0) goto La
            r4 = 0
        La:
            kotlin.Lazy r0 = r6.LJIIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = -1
            if (r0 == 0) goto L33
            androidx.recyclerview.widget.RecyclerView r2 = r6.LJII
            boolean r0 = r2 instanceof com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView
            if (r0 == 0) goto L33
            r0 = r2
            com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView r0 = (com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView) r0
            int r1 = r0.H0
            r0 = 1
            if (r1 > r0) goto L3e
            com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView r2 = (com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView) r2
            boolean r0 = r2.canScrollVertically(r3)
            if (r0 != 0) goto L3e
        L2f:
            r6.LJIIJ(r5)
            return
        L33:
            androidx.recyclerview.widget.RecyclerView r0 = r6.LJII
            if (r0 == 0) goto L3e
            boolean r0 = r0.canScrollVertically(r3)
            if (r0 != 0) goto L3e
            goto L2f
        L3e:
            r5 = r4
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C584440MpL.LJFF(int):void");
    }

    public final void LJIIJ(float f) {
        RecyclerView recyclerView;
        Drawable background;
        Drawable background2;
        this.LJIIZILJ = f;
        LJIIJJI();
        if (LJIILL()) {
            float f2 = this.LJIJ;
            if (f2 > 0.0f) {
                int iMax = Math.max(Math.min((int) ((this.LJIIZILJ * 255.0f) / f2), 255), 0);
                RecyclerView recyclerView2 = this.LJII;
                if ((recyclerView2 == null || (background2 = recyclerView2.getBackground()) == null || background2.getAlpha() != iMax) && (recyclerView = this.LJII) != null && (background = recyclerView.getBackground()) != null) {
                    background.setAlpha(iMax);
                }
            }
        }
        if (!LJIIL()) {
            SimpleDraweeView simpleDraweeView = this.LJI;
            if (simpleDraweeView != null) {
                simpleDraweeView.setVisibility(8);
                return;
            }
            return;
        }
        SimpleDraweeView simpleDraweeView2 = this.LJI;
        if (simpleDraweeView2 == null) {
            return;
        }
        simpleDraweeView2.setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [com.bytedance.android.shopping.mall.background.DYLiteBackground$onThemeChangeListener$1] */
    public C584440MpL(IECNativeHomeHost homeHost, View view, SimpleDraweeView simpleDraweeView, SimpleDraweeView simpleDraweeView2, ECHybridRecyclerView eCHybridRecyclerView, View view2, ECFMiddleware mallMiddleware) {
        super(homeHost, view, simpleDraweeView, mallMiddleware);
        Intrinsics.checkNotNullParameter(homeHost, "homeHost");
        Intrinsics.checkNotNullParameter(mallMiddleware, "mallMiddleware");
        this.LJ = homeHost;
        this.LJFF = simpleDraweeView;
        this.LJI = simpleDraweeView2;
        this.LJII = eCHybridRecyclerView;
        this.LJIIIIZZ = view2;
        this.LJIIIZ = mallMiddleware;
        this.LJIIJ = mallMiddleware.LJIIJ();
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 220));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 219));
        this.LJIILJJIL = mallMiddleware.LJIJ();
        this.LJIILLIIL = "#F5F6F9";
        this.LJIJ = TypedValue.applyDimension(1, 80.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        this.LJIJJ = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.shopping.mall.background.DYLiteBackground$onThemeChangeListener$1
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                String str;
                IHybridHostABService hostAB;
                Object value;
                boolean zBooleanValue = bool.booleanValue();
                C584440MpL c584440MpL = this.this$0;
                c584440MpL.LJIILJJIL = zBooleanValue;
                if (zBooleanValue) {
                    str = "dark";
                } else {
                    str = "light";
                }
                Integer num = 0;
                IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
                if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (value = hostAB.getValue("ec_mall_theme_update_opt", num)) != 0) {
                    num = value;
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                C0NBR c0nbr = C0NBR.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Key : ");
                sb.append("ec_mall_theme_update_opt");
                sb.append(", Value: ");
                sb.append(num);
                ECMallLogUtil.LIZLLL(c0nbr, StringBuilderCache.release(sb));
                if (num.intValue() <= 0 || !Intrinsics.areEqual(c584440MpL.LJIJJLI, str)) {
                    c584440MpL.LJIJJLI = str;
                    C582630MmQ c582630MmQ = c584440MpL.LJIIIZ.LIZIZ;
                    if (c582630MmQ.LIZIZ == null) {
                        c582630MmQ.LIZIZ = (InterfaceC583580Mnx) C615020NxZ.LIZIZ(InterfaceC583580Mnx.class, c582630MmQ.LIZ);
                    }
                    InterfaceC583580Mnx interfaceC583580Mnx = c582630MmQ.LIZIZ;
                    if (interfaceC583580Mnx != null) {
                        interfaceC583580Mnx.Lk(zBooleanValue, false);
                    }
                    BackgroundWrapper backgroundWrapper = c584440MpL.LJIJI;
                    if (backgroundWrapper != null) {
                        c584440MpL.LJII(backgroundWrapper);
                        c584440MpL.LJIIJ(c584440MpL.LJIIZILJ);
                        c584440MpL.LJIILLIIL();
                    }
                    ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), "ec.updateGlobalProps", c584440MpL.LJIIIZ.LJIILLIIL(), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("appTheme", str)), false, false));
                }
                return Unit.INSTANCE;
            }
        };
    }
}
