package X;

import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.ShopGuideApi;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06st, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1789606st {
    public static Single LIZ(long j, String userId, String str, String str2, String str3, String str4, String str5, String str6) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        C1713006gX.LIZLLL().getClass();
        ShopGuideApi shopGuideApi = (ShopGuideApi) LiveClient.get().getService(ShopGuideApi.class);
        if (shopGuideApi != null) {
            return shopGuideApi.queryShopGuideId(j, userId, str, str2, str3, str4, str5, str6);
        }
        return null;
    }
}
