package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKU, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context ctx, String userId, String str) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(userId, "userId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(userId);
        Uri.Builder builderBuildUpon = Uri.parse(StringBuilderCache.release(sb)).buildUpon();
        if (!TextUtils.isEmpty("promote_detail_account_banner")) {
            builderBuildUpon.appendQueryParameter("enter_from", "promote_detail_account_banner");
        }
        if (!TextUtils.isEmpty(str)) {
            builderBuildUpon.appendQueryParameter("mob_report", URLDecoder.decode(str));
        }
        HostProxy.getHostService().getHostAction().handleSchema(ctx, builderBuildUpon.build().toString(), new Bundle());
    }
}
