package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WAi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C823050WAi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Uri uri) {
        if (Intrinsics.areEqual(uri.getQueryParameter("enable_lucky_load_gecko"), ProfileManager.VERSION)) {
            String queryParameter = uri.getQueryParameter("luckycat_download_gecko_position_id");
            if (!TextUtils.isEmpty(queryParameter)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadLuckyGeckoResource positionIdStr = ");
                sb.append(queryParameter);
                C1160410gC4.LIZJ("LuckyCatBulletImpl", StringBuilderCache.release(sb));
                LuckyCatConfigManager.getInstance().downloadLuckyGeckoResource(queryParameter);
                return;
            }
            C1160410gC4.LIZJ("LuckyCatBulletImpl", "downloadLuckyGeckoResource positionIdStr is empty");
        }
    }
}
