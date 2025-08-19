package X;

import android.view.View;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostABService;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.shopping.api.mall.IECNativeHomeHost;
import com.bytedance.android.shopping.api.mall.model.BackgroundWrapper;
import com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MpM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C584450MpM {
    public final IECNativeHomeHost LIZ;
    public final View LIZIZ;
    public final SimpleDraweeView LIZJ;
    public final ECFMiddleware LIZLLL;

    public boolean LIZIZ() {
        return false;
    }

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public void LJFF(int i) {
    }

    public void LJIIIZ() {
    }

    public void LJ(BackgroundWrapper backgroundWrapper) {
        Intrinsics.checkNotNullParameter(backgroundWrapper, "backgroundWrapper");
        LJII(backgroundWrapper);
    }

    public final void LJI(BackgroundWrapper backgroundWrapper) {
        Intrinsics.checkNotNullParameter(backgroundWrapper, "backgroundWrapper");
        Pair<String, BaseControllerListener<ImageInfo>> pairLJIIIIZZ = LJIIIIZZ(backgroundWrapper);
        pairLJIIIIZZ.getFirst();
        LIZ(pairLJIIIIZZ.getSecond(), pairLJIIIIZZ.getFirst());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003e A[PHI: r0 r1
      0x003e: PHI (r0v10 java.lang.String) = (r0v4 java.lang.String), (r0v13 java.lang.String) binds: [B:22:0x003b, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r1v7 java.lang.String) = (r1v1 java.lang.String), (r1v9 java.lang.String) binds: [B:22:0x003b, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.String, com.facebook.drawee.controller.BaseControllerListener<com.facebook.imagepipeline.image.ImageInfo>> LJIIIIZZ(com.bytedance.android.shopping.api.mall.model.BackgroundWrapper r7) {
        /*
            r6 = this;
            com.bytedance.android.shopping.mall.homepage.component.ECFMiddleware r0 = r6.LIZLLL
            boolean r0 = r0.LJIJ()
            java.lang.String r5 = ""
            if (r0 == 0) goto L24
            com.bytedance.android.shopping.api.mall.model.BackgroundInfo r0 = r7.getDark()
            if (r0 == 0) goto L16
            java.lang.String r1 = r0.getBgColor()
            if (r1 != 0) goto L17
        L16:
            r1 = r5
        L17:
            com.bytedance.android.shopping.api.mall.model.BackgroundInfo r0 = r7.getDark()
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getBgUrl()
            if (r0 != 0) goto L3e
            goto L3f
        L24:
            com.bytedance.android.shopping.api.mall.model.BackgroundInfo r0 = r7.getLight()
            if (r0 == 0) goto L30
            java.lang.String r1 = r0.getBgColor()
            if (r1 != 0) goto L31
        L30:
            r1 = r5
        L31:
            com.bytedance.android.shopping.api.mall.model.BackgroundInfo r0 = r7.getLight()
            if (r0 == 0) goto L3f
            java.lang.String r0 = r0.getBgUrl()
            if (r0 != 0) goto L3e
            goto L3f
        L3e:
            r5 = r0
        L3f:
            int r0 = r1.length()     // Catch: java.lang.Exception -> L56
            if (r0 <= 0) goto L62
            int r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.Exception -> L56
            com.bytedance.android.shopping.api.mall.IECNativeHomeHost r0 = r6.LIZ     // Catch: java.lang.Exception -> L56
            r0.Zv(r1)     // Catch: java.lang.Exception -> L56
            android.view.View r0 = r6.LIZIZ     // Catch: java.lang.Exception -> L56
            if (r0 == 0) goto L62
            r0.setBackgroundColor(r1)     // Catch: java.lang.Exception -> L56
            goto L62
        L56:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.ma.bac2.bac27"
            java.lang.String r0 = "refbgpre41ta"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L62:
            X.0N37 r1 = new X.0N37
            r1.<init>()
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r5, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C584450MpM.LJIIIIZZ(com.bytedance.android.shopping.api.mall.model.BackgroundWrapper):kotlin.Pair");
    }

    public final void LJII(BackgroundWrapper backgroundWrapper) {
        InterfaceC589740Mxt iHybridHostFrescoService;
        Boolean boolValueOf;
        IHybridHostABService hostAB;
        C584300Mp7 c584300Mp7LJIIJJI;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(backgroundWrapper, "backgroundWrapper");
        if (this.LIZJ == null) {
            return;
        }
        Pair<String, BaseControllerListener<ImageInfo>> pairLJIIIIZZ = LJIIIIZZ(backgroundWrapper);
        if (LIZIZ()) {
            return;
        }
        pairLJIIIIZZ.getFirst();
        HashMap<String, Object> map = new HashMap<>();
        ECHybrid eCHybrid = ECHybrid.INSTANCE;
        IHybridHostService iHybridHostServiceObtainECHostService = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (hostAB = iHybridHostServiceObtainECHostService.getHostAB()) != null && (c584300Mp7LJIIJJI = hostAB.LJIIJJI()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            boolean z = c584300Mp7LJIIJJI.LIZ;
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            if (!c584300Mp7LJIIJJI.LIZIZ) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            sb2.append(str2);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            sb3.append(c584300Mp7LJIIJJI.LIZ());
            String strRelease3 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease3);
            if (!c584300Mp7LJIIJJI.LJ) {
                str3 = "0";
            }
            sb4.append(str3);
            map.put("ec_na_mall_preload_image_opt", StringBuilderCache.release(sb4));
        }
        IHybridHostService iHybridHostServiceObtainECHostService2 = eCHybrid.obtainECHostService();
        if (iHybridHostServiceObtainECHostService2 == null || (iHybridHostFrescoService = iHybridHostServiceObtainECHostService2.getIHybridHostFrescoService()) == null || (boolValueOf = Boolean.valueOf(iHybridHostFrescoService.LIZLLL(this.LIZJ, pairLJIIIIZZ.getSecond(), pairLJIIIIZZ.getFirst(), "ec_na_mall", "ec_na_mall_background", map, null, null))) == null || Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
            LIZ(pairLJIIIIZZ.getSecond(), pairLJIIIIZZ.getFirst());
        }
    }

    public final void LIZ(BaseControllerListener baseControllerListener, String str) {
        if (LIZIZ()) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
        Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
        SimpleDraweeView simpleDraweeView = this.LIZJ;
        if (simpleDraweeView != null) {
            simpleDraweeView.setController(abstractDraweeControllerBuild);
        }
    }

    public C584450MpM(IECNativeHomeHost homeHost, View view, SimpleDraweeView simpleDraweeView, ECFMiddleware mallMiddleware) {
        Intrinsics.checkNotNullParameter(homeHost, "homeHost");
        Intrinsics.checkNotNullParameter(mallMiddleware, "mallMiddleware");
        this.LIZ = homeHost;
        this.LIZIZ = view;
        this.LIZJ = simpleDraweeView;
        this.LIZLLL = mallMiddleware;
    }
}
