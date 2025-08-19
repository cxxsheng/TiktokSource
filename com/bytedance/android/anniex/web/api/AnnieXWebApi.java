package com.bytedance.android.anniex.web.api;

import android.content.Context;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AnnieXWebApi {
    public static final AnnieXWebApi INSTANCE = new AnnieXWebApi();

    public final AnnieXWebKit createWebView(Context context, String bid) {
        WebKitService webKitService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bid, "bid");
        BulletSdk.INSTANCE.ensureDefaultBidReady(context);
        if (IConditionCallKt.enableLitePageBidExpand()) {
            IBulletService iBulletService = ServiceCenter.Companion.instance().get(bid, IWebKitService.class);
            if ((iBulletService instanceof WebKitService) && (webKitService = (WebKitService) iBulletService) != null) {
                AnnieXWebKit annieXWebKit = new AnnieXWebKit(webKitService, bid);
                annieXWebKit.createWebView(context);
                return annieXWebKit;
            }
        }
        AnnieXWebKit annieXWebKit2 = new AnnieXWebKit(new WebKitService(null, null), bid);
        annieXWebKit2.createWebView(context);
        return annieXWebKit2;
    }
}
