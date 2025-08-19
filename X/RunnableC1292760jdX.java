package X;

import X.C0I2W;
import X.C0NFS;
import X.C592530N5s;
import android.graphics.Typeface;
import com.bytedance.android.ec.hybrid.ECMallConfigs;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridConfigDTO;
import com.bytedance.android.ec.hybrid.data.entity.NativeTemplateItem;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.shopping.api.mall.IECNativeDataEngine;
import com.bytedance.android.shopping.mall.homepage.card.flexible.LayoutFactory;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.ss.android.ugc.aweme.commerce.sdk.hybrid.util.ECHybridCookieManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.mall.service.MallNotPreloadSceneConfig;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.font.FontLoadHelper;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallBootService;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS190S1100000_14;

/* renamed from: X.0jdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1292760jdX implements Runnable {
    public static boolean b;
    public CallbackRunnable _d_p;
    public final boolean a;

    @Override // java.lang.Runnable
    public final void run() {
        final String str;
        C1251100iYL c1251100iYL;
        MallNotPreloadSceneConfig mallNotPreloadSceneConfig;
        List<String> notPreloadScene;
        if (b) {
            return;
        }
        b = true;
        ECHybridCookieManager.INSTANCE.init();
        C0WAQ c0waq = IECMallBootService.LIZ;
        System.currentTimeMillis();
        c0waq.getClass();
        C1251120iYN c1251120iYNLJJIJIL = RouteMonitor.LJJJJLL().LJJIJIL();
        if (c1251120iYNLJJIJIL != null && (c1251100iYL = c1251120iYNLJJIJIL.LIZ) != null && (mallNotPreloadSceneConfig = C01JZ.LIZ) != null && (notPreloadScene = mallNotPreloadSceneConfig.getNotPreloadScene()) != null && (!notPreloadScene.isEmpty()) && notPreloadScene.contains(c1251100iYL.LIZ)) {
            return;
        }
        if (C0OEE.LIZ()) {
            str = "homepage_bottom_tab.ecom_shopping_icon";
        } else {
            str = "homepage_top_tab.ecom_shopping_icon";
        }
        if (this.a) {
            MixedMallPreloadUtil.LJIIJ(MixedMallPreloadUtil.LIZ, true, true, true, str, 16);
        } else {
            MixedMallPreloadUtil.LIZ.getClass();
            if (!MixedMallPreloadUtil.LJIJ) {
                MixedMallPreloadUtil.LJIJ = true;
                MixedMallPreloadUtil.LIZLLL().submit(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil$preloadConfigAsync$runnable$1
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean b = true;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final IECNativeDataEngine iECNativeDataEngineLJII = MixedMallPreloadUtil.LIZ.LJII(str, null);
                        if (iECNativeDataEngineLJII != null) {
                            final boolean z = this.b;
                            final String str2 = str;
                            iECNativeDataEngineLJII.LJIILIIL(System.currentTimeMillis());
                            iECNativeDataEngineLJII.LJIILLIIL(MixedMallPreloadUtil.LJ(), new Function5<Boolean, Throwable, String, Long, ECHybridConfigDTO, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil$preloadConfigAsync$runnable$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(5);
                                }

                                @Override // kotlin.jvm.functions.Function5
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th, String str3, Long l, ECHybridConfigDTO eCHybridConfigDTO) {
                                    List<NativeTemplateItem> nativeTemplates;
                                    boolean zBooleanValue = bool.booleanValue();
                                    String str4 = str3;
                                    Long l2 = l;
                                    ECHybridConfigDTO eCHybridConfigDTO2 = eCHybridConfigDTO;
                                    Lazy lazy = ECMallLogUtil.LIZ;
                                    C0NFS c0nfs = C0NFS.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("check version in feed, is valid: ");
                                    sb.append(zBooleanValue);
                                    sb.append(", from: ");
                                    sb.append(str4);
                                    sb.append(", version: ");
                                    sb.append(l2);
                                    ECMallLogUtil.LIZLLL(c0nfs, StringBuilderCache.release(sb));
                                    iECNativeDataEngineLJII.LJIILJJIL(System.currentTimeMillis(), str4, zBooleanValue);
                                    if (zBooleanValue) {
                                        MixedMallPreloadUtil mixedMallPreloadUtil = MixedMallPreloadUtil.LIZ;
                                        MixedMallPreloadUtil.LJIIJJI = l2;
                                        if (str4 != null) {
                                            MixedMallPreloadUtil.LJIIJ = str4;
                                        }
                                        boolean z2 = true;
                                        MixedMallPreloadUtil.LJII = true;
                                        if (eCHybridConfigDTO2 != null) {
                                            MixedMallPreloadUtil.LJFF.onNext(eCHybridConfigDTO2);
                                        }
                                        if (z && (!AppContextManager.INSTANCE.isLegou() || ECMallConfigs.INSTANCE.getLegouPrefetchFlowOptEnable())) {
                                            C0I2W.a.LIZIZ(new ALambdaS190S1100000_14(str2, iECNativeDataEngineLJII, 36));
                                        } else {
                                            z2 = false;
                                        }
                                        MixedMallPreloadUtil mixedMallPreloadUtil2 = MixedMallPreloadUtil.LIZ;
                                        String str5 = str2;
                                        mixedMallPreloadUtil2.getClass();
                                        MixedMallPreloadUtil.LJIIZILJ(str5, z2);
                                        if (eCHybridConfigDTO2 != null && (nativeTemplates = eCHybridConfigDTO2.getNativeTemplates()) != null) {
                                            IECNativeDataEngine iECNativeDataEngine = iECNativeDataEngineLJII;
                                            ECMallLogUtil.LIZLLL(c0nfs, "start preload native template");
                                            LayoutFactory.LIZIZ(iECNativeDataEngine, nativeTemplates);
                                        }
                                        MixedMallPreloadUtil.LJIILIIL("before_mall");
                                        MixedMallPreloadUtil.LJIILJJIL(MixedMallPreloadUtil.LJIILL, "xtab_homepage", "homepage_cache", false, true, MixedMallPreloadUtil.LJFF(), CollectionsKt__CollectionsJVMKt.listOf(C592530N5s.LIZ));
                                    }
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }
                });
            }
        }
        TypefaceCache.addLazyProvider(new TypefaceCache.LazyProvider() { // from class: X.0gzC
            @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
            public final Typeface getTypeface(String str2, int i) {
                if (str2 != null) {
                    int iHashCode = str2.hashCode();
                    if (iHashCode != -1461481587) {
                        if (iHashCode != -981614931) {
                            if (iHashCode == 1866312093 && str2.equals("DouyinNumberABC-Medium")) {
                                return FontLoadHelper.LIZ(400, false);
                            }
                            return null;
                        }
                        if (str2.equals("DouyinNumberABC-Bold")) {
                            return FontLoadHelper.LIZ(LivePhotoEditExperiments.DEFAULT, false);
                        }
                        return null;
                    }
                    if (str2.equals("DouyinNumberABC-ExtraBold")) {
                        return FontLoadHelper.LIZ(600, false);
                    }
                    return null;
                }
                return null;
            }
        });
    }

    public RunnableC1292760jdX(boolean z) {
        this.a = z;
    }
}
