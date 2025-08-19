package com.bytedance.android.ad.sheo.impl;

import X.InterfaceC19807012Uv;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.SHEngine;
import com.bytedance.android.ad.sheo.SHEngineBuilder;
import com.bytedance.android.ad.sheo.api.ISHEngine;
import com.bytedance.android.ad.sheo.api.SheoInitService;
import com.bytedance.android.ad.sheo.spi.BDSheoServiceManager;
import com.bytedance.librarian.Librarian;

/* loaded from: classes40.dex */
public final class SheoInitServiceImpl implements SheoInitService {
    @Override // com.bytedance.android.ad.sheo.api.SheoInitService
    public void init() {
        BDSheoServiceManager.INSTANCE.registerServiceFactory(ISHEngine.class, new InterfaceC19807012Uv<ISHEngine>() { // from class: com.bytedance.android.ad.sheo.impl.SheoInitServiceImpl.init.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // X.InterfaceC19807012Uv
            public ISHEngine create(Object obj) {
                if (obj instanceof SHEngineBuilder) {
                    SHEngineBuilder sHEngineBuilder = (SHEngineBuilder) obj;
                    return new SHEngine.Builder(sHEngineBuilder.getContext(), sHEngineBuilder).build();
                }
                return null;
            }
        });
        Librarian.LIZLLL("sheo");
        preloadClass();
    }

    private final void preloadClass() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SHEngine");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.native.SheoNative");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.SHImageComponent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.SHTextComponent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.SHFrameLayoutComponent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.progressbar.SHProgressBar");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.progressbar.SHProgressButtonComponent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.progressbar.BusinessHelper");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.swiper.SHSwiperComponent");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.swiper.SHSwiperViewPagerAdapter");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.components.swiper.SwiperCommonHolder");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SHLogger");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SHMonitor");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SHRootLayout");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.ComponentFactory");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.utils.SHUtils");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.animation.SHAnimationUtil");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.utils.VersionUtil");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.utils.TextMeasureTool");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.api.ISHEngine");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.spi.BDSheoServiceManager");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SHComponentType");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SHEngineBuilder");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SHCreateDSLViewCallback");
        GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.ad.sheo.SheoLifecycle");
    }
}
