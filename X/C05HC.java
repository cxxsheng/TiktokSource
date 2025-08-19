package X;

import android.content.Context;
import android.net.Uri;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05HC, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05HC {
    public static final /* synthetic */ int LIZ = 0;

    public static HybridCard LIZ(ViewGroup container, String schema) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(schema, "schema");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(container);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Uri uri = Uri.parse(schema);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        HybridCard hybridCard = null;
        if (iBaseBrowserService != null && (hybridCard = iBaseBrowserService.getHybridCard(context, uri, null)) != null) {
            hybridCard.setTag("COVER_CARD_HYBRID_CARD_TAG");
            container.addView(hybridCard);
        }
        return hybridCard;
    }
}
