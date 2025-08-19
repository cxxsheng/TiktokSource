package X;

import android.content.Context;
import android.webkit.WebView;
import com.bytedance.ies.bullet.service.base.impl.BaseBulletService;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebPreCreateService;
import com.bytedance.ies.bullet.service.base.web.WebPreCreateServiceConfig;
import com.bytedance.webx.precreate.PreCreateWebViewManager;
import com.bytedance.webx.precreate.api.IWebViewFactory;
import com.bytedance.webx.precreate.model.PreCreateInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0phQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1525810phQ extends BaseBulletService implements IWebPreCreateService {
    @Override // com.bytedance.ies.bullet.service.base.web.IWebPreCreateService
    public final void LJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IWebKitService iWebKitService = (IWebKitService) getService(IWebKitService.class);
        if (iWebKitService != null) {
            IWebKitService.DefaultImpls.init$default(iWebKitService, context, null, 2, null);
        }
        PreCreateWebViewManager.INSTANCE.preCreate("webx_bullet");
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebPreCreateService
    public final void submitPreCreateWebView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IWebKitService iWebKitService = (IWebKitService) getService(IWebKitService.class);
        if (iWebKitService != null) {
            IWebKitService.DefaultImpls.init$default(iWebKitService, context, null, 2, null);
        }
        PreCreateWebViewManager.INSTANCE.resize("webx_bullet", 1);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebPreCreateService
    public final WebView provideWebView(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        IWebKitService iWebKitService = (IWebKitService) getService(IWebKitService.class);
        if (iWebKitService != null) {
            IWebKitService.DefaultImpls.init$default(iWebKitService, context, null, 2, null);
        }
        PreCreateWebViewManager preCreateWebViewManager = PreCreateWebViewManager.INSTANCE;
        if (str == null) {
            str = "webx_bullet";
        }
        return preCreateWebViewManager.get(context, str);
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebPreCreateService
    public final void init(Context application, final WebPreCreateServiceConfig config) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(config, "config");
        if (config.getWebViewFactory() == null) {
            return;
        }
        PreCreateWebViewManager preCreateWebViewManager = PreCreateWebViewManager.INSTANCE;
        preCreateWebViewManager.init(application);
        String type = config.getType();
        if (type == null) {
            type = "webx_bullet";
        }
        PreCreateInfo.Builder builder = new PreCreateInfo.Builder();
        builder.setWebViewFactory(new IWebViewFactory() { // from class: X.0phP
            @Override // com.bytedance.webx.precreate.api.IWebViewFactory
            public final WebView create(Context context, boolean z) {
                WebPreCreateServiceConfig.IWebViewFactory webViewFactory = config.getWebViewFactory();
                if (webViewFactory != null) {
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    return webViewFactory.create(context);
                }
                return null;
            }
        });
        builder.setSize(config.getSize());
        builder.preCreateWebViewWhenRegister(config.getPreCreateWebViewWhenRegister());
        preCreateWebViewManager.registerWebView(type, builder.build());
    }
}
