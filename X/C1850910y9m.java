package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.preload.sessionlist.SessionListOptimizeHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850910y9m {
    public static View LIZ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewLIZ = C1865870yXu.LIZ((Activity) context, R.layout.__res_0x7f0d1a5a, "IMTopRecommendOnlineUserItemNitaView");
        if (viewLIZ == null) {
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return SessionListOptimizeHelper.LIZIZ(context2, R.layout.__res_0x7f0d1a5a, parent, "online_item_real");
        }
        return viewLIZ;
    }
}
