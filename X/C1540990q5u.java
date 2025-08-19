package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.initializer.BulletCoreManager;
import com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0q5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540990q5u {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(RifleLoaderBuilder rifleLoaderBuilder, final Function0 function0) {
        if (rifleLoaderBuilder != null && rifleLoaderBuilder.LJJIZ) {
            ThreadUtils.LIZIZ().submit(new Runnable() { // from class: X.0pTo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                    BulletLogger.INSTANCE.onLog("LoadUri Async", LogLevel.D);
                }
            });
        } else {
            function0.invoke();
            BulletLogger.INSTANCE.onLog("LoadUri Sync", LogLevel.D);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r14, com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder r15) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1540990q5u.LIZJ(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory, com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder):void");
    }

    public static Uri LIZLLL(String str, RifleLoaderBuilder rifleLoaderBuilder, Context context) {
        InterfaceC1526680pip webKitUrlHook;
        InterfaceC1526670pio interfaceC1526670pioLIZIZ;
        rifleLoaderBuilder.getClass();
        ArrayList arrayListLIZ = C1537620q0T.LIZ(rifleLoaderBuilder.LJIIIZ);
        Bundle bundle = rifleLoaderBuilder.LIZ;
        if (rifleLoaderBuilder.LJJIJIL && (interfaceC1526670pioLIZIZ = C1515510pQo.LIZIZ()) != null) {
            webKitUrlHook = interfaceC1526670pioLIZIZ.getWebKitUrlHook(context);
        } else {
            webKitUrlHook = null;
        }
        return C1526650pim.LIZIZ(str, arrayListLIZ, bundle, webKitUrlHook);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0q6h] */
    public static C1541480q6h LIZ(final Context context, boolean z, final RifleContainerView rifleContainerView, final RifleLoaderBuilder rifleLoaderBuilder, final InterfaceC1541510q6k interfaceC1541510q6k) {
        Uri uriLIZLLL = LIZLLL(rifleLoaderBuilder.LJJJ, rifleLoaderBuilder, context);
        rifleContainerView.setAutoReleaseWhenDetached(z);
        BulletCoreManager.LIZLLL.getClass();
        rifleContainerView.LJJI(BulletCoreManager.LIZ(), rifleLoaderBuilder);
        rifleContainerView.LJJII(rifleLoaderBuilder, uriLIZLLL);
        return new IRifleContainerViewHandler() { // from class: X.0q6h
            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler
            public final View getRifleView() {
                return rifleContainerView;
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
            public final String getContainerId() {
                return rifleContainerView.getSessionId();
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler
            public final int getViewHashCode() {
                return rifleContainerView.hashCode();
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
            public final void reload() {
                rifleContainerView.reLoadUri();
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler
            public final void onViewDismiss() {
                C1543260q9Z c1543260q9Z = rifleContainerView.a;
                if (c1543260q9Z != null) {
                    c1543260q9Z.LJIJJ();
                }
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler
            public final void onViewShow() {
                C1543260q9Z c1543260q9Z = rifleContainerView.a;
                if (c1543260q9Z != null) {
                    c1543260q9Z.LIZ();
                }
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler
            public final void release() {
                interfaceC1541510q6k.onRelease();
                rifleContainerView.release();
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler
            public final void loadNewUrl(String str) {
                rifleContainerView.LJJII(rifleLoaderBuilder, C1540990q5u.LIZLLL(str, rifleLoaderBuilder, context));
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerViewHandler
            public final void loadWebViewScript(String str) {
                SSWebView webView = rifleContainerView.getWebView();
                if (webView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(webView, str);
                }
            }

            @Override // com.bytedance.ies.android.rifle.loader.IRifleContainerHandler
            public void onEvent(final String str, final Object obj) {
                rifleContainerView.onEvent(new IEvent(str, obj) { // from class: X.0q6j
                    public final String LIZ;
                    public final Object LIZIZ;
                    public final /* synthetic */ Object LIZJ;

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final String getName() {
                        return this.LIZ;
                    }

                    @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                    public final Object getParams() {
                        return this.LIZIZ;
                    }

                    {
                        this.LIZJ = obj;
                        this.LIZ = str;
                        this.LIZIZ = obj;
                    }
                });
            }
        };
    }
}
