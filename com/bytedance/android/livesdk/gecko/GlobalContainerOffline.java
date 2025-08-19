package com.bytedance.android.livesdk.gecko;

import X.C1540570q5E;
import X.C1554810qSC;
import X.C2083407zB;
import X.C442650HHg;
import X.InterfaceC1429040nBL;
import android.app.Application;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.gecko.offline.OfflineResourceClient;
import com.bytedance.android.livesdk.gecko.offline.ResourceLoaderHelper;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class GlobalContainerOffline {
    public static final C1554810qSC LIZ;
    public static final GlobalContainerOffline INSTANCE = new GlobalContainerOffline();
    public static final File LIZIZ = new File(LiveGeckoConfig.getGeckoSaveDir());

    static {
        List<? extends String> value;
        OfflineResourceClient offlineResourceClient = OfflineResourceClient.INSTANCE;
        Application applicationLIZ = C442650HHg.LIZ();
        Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
        offlineResourceClient.init(applicationLIZ);
        String geckoAccessKey = LiveGeckoConfig.getGeckoAccessKey();
        LiveGeckoConfig.LIZ.getClass();
        ArrayList arrayList = new ArrayList();
        C2083407zB c2083407zB = new SettingKey<List<? extends String>>() { // from class: X.07zB
            {
                new ArrayList();
                new ArrayList();
            }
        };
        if (c2083407zB != null && (value = c2083407zB.getValue()) != null) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next());
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                arrayList.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
            }
        }
        C1540570q5E c1540570q5E = new C1540570q5E(C442650HHg.LIZ());
        c1540570q5E.LIZIZ = geckoAccessKey;
        c1540570q5E.LJI = arrayList;
        c1540570q5E.LJII = CollectionsKt__CollectionsKt.mutableListOf(Uri.fromFile(LIZIZ));
        c1540570q5E.LJIIIZ = "gecko.zijieapi.com";
        String serverDeviceId = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId();
        if (serverDeviceId == null || StringsKt__StringsKt.isBlank(serverDeviceId)) {
            serverDeviceId = "test";
        }
        c1540570q5E.LJIIIIZZ = serverDeviceId;
        c1540570q5E.LJIIJ = "CN";
        LIZ = new C1554810qSC(c1540570q5E.LIZ());
        ALogger.i("GlobalContainerOffline", "GlobalContainerOffline->init");
    }

    public final WebResourceResponse interceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponse;
        WebResourceResponse webResourceResponseLIZ = null;
        if (ResourceLoaderHelper.INSTANCE.isNeedUseXResource(str)) {
            if (str != null) {
                ResourceInfo resourceInfoLoadSyncOnlyGecko = OfflineResourceClient.INSTANCE.loadSyncOnlyGecko(str);
                if (resourceInfoLoadSyncOnlyGecko != null && (webResourceResponse = resourceInfoLoadSyncOnlyGecko.getWebResourceResponse()) != null) {
                    webResourceResponseLIZ = webResourceResponse;
                } else {
                    INSTANCE.getClass();
                    C1554810qSC c1554810qSC = LIZ;
                    if (c1554810qSC != null) {
                        webResourceResponseLIZ = c1554810qSC.LIZ(webView, str);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GlobalContainerOffline->XResource interceptRequest, url=");
                sb.append(str);
                sb.append(", response = ");
                sb.append(webResourceResponseLIZ);
                ALogger.i("GlobalContainerOffline", StringBuilderCache.release(sb));
            }
            return ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LJLIIL(str);
        }
        C1554810qSC c1554810qSC2 = LIZ;
        if (c1554810qSC2 != null) {
            webResourceResponseLIZ = c1554810qSC2.LIZ(webView, str);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("GlobalContainerOffline->Falcon interceptRequest, url=");
        sb2.append(str);
        sb2.append(", response = ");
        sb2.append(webResourceResponseLIZ);
        ALogger.i("GlobalContainerOffline", StringBuilderCache.release(sb2));
        if (webResourceResponseLIZ != null) {
            return webResourceResponseLIZ;
        }
        return ((InterfaceC1429040nBL) ServiceManager.LJIIJ(InterfaceC1429040nBL.class)).LJLIIL(str);
    }
}
