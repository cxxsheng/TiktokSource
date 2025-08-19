package com.bytedance.android.live.hybrid;

import X.C624402Ox;
import X.InterfaceC1429480nC3;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.hybrid.AnnieHybridComponentDelegate;
import com.bytedance.android.live.hybrid.HybridComponentDelegate;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class AnnieHybridComponentDelegate implements HybridComponentDelegate {
    public final HybridCard LIZIZ;

    @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
    public HybridCard getHybridComponent() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
    public final void release() {
        HybridCard hybridCard = this.LIZIZ;
        if (hybridCard != null) {
            hybridCard.release();
        }
    }

    public final void LJ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        HybridCard hybridCard = this.LIZIZ;
        if (hybridCard != null) {
            hybridCard.sendJsEvent("H5_webcastNotification", data);
        }
    }

    public static String LIZLLL(String str) {
        Object objLIZJ;
        String string;
        if (str != null && (objLIZJ = C624402Ox.LIZJ(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.android.live.browser.debug.mock.HybridMockTool"), "onLynxLoad", Uri.parse(str))) != null && (string = objLIZJ.toString()) != null) {
            return string;
        }
        return str;
    }

    @Override // com.bytedance.android.live.hybrid.HybridComponentDelegate
    public final void loadUrl(String str) {
        if (InterfaceC1429480nC3.LIZ.getValue().booleanValue()) {
            HybridCard hybridCard = this.LIZIZ;
            if (hybridCard != null) {
                hybridCard.load(LIZLLL(str), null);
                return;
            }
            return;
        }
        HybridCard hybridCard2 = this.LIZIZ;
        if (hybridCard2 == null) {
            return;
        }
        hybridCard2.load(str, null);
    }

    public final void LIZJ(String str, Map<String, ? extends Object> map) {
        if (InterfaceC1429480nC3.LIZ.getValue().booleanValue()) {
            HybridCard hybridCard = this.LIZIZ;
            if (hybridCard != null) {
                hybridCard.load(LIZLLL(str), map);
                return;
            }
            return;
        }
        HybridCard hybridCard2 = this.LIZIZ;
        if (hybridCard2 == null) {
            return;
        }
        hybridCard2.load(str, map);
    }

    public AnnieHybridComponentDelegate(Context context, Uri originUri, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        this.LIZIZ = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(context, originUri, i, new CommonLifecycle() { // from class: X.1E6w
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                IHybridComponent.HybridType hybridType;
                int i2;
                super.onLoadSuccess(view);
                AnnieHybridComponentDelegate annieHybridComponentDelegate = this.LIZ;
                HybridCard hybridCard = annieHybridComponentDelegate.LIZIZ;
                if (hybridCard != null) {
                    hybridType = hybridCard.hybridType();
                } else {
                    hybridType = null;
                }
                if (hybridType == IHybridComponent.HybridType.LYNX) {
                    HybridComponentDelegate.LIZ.getClass();
                    i2 = 1;
                } else {
                    HybridComponentDelegate.LIZ.getClass();
                    i2 = 2;
                }
                annieHybridComponentDelegate.LIZIZ(hybridCard, view, i2);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) {
                super.onLoadFail(view, str, str2);
                AnnieHybridComponentDelegate annieHybridComponentDelegate = this.LIZ;
                annieHybridComponentDelegate.LIZ(annieHybridComponentDelegate.LIZIZ, str2);
            }
        });
    }
}
