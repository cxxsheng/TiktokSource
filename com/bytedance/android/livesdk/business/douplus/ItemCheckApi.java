package com.bytedance.android.livesdk.business.douplus;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import kotlin.coroutines.Continuation;

/* loaded from: classes54.dex */
public interface ItemCheckApi {
    @GET("https://aweme.snssdk.com/aweme/ecp/douplus/item/check/")
    Object getDouShopEntryUrl(@Query("item_type") int i, @Query("screen_type") int i2, @Query("sec_anchor_id") String str, Continuation<? super DouShopEntryResponse> continuation);

    /* renamed from: com.bytedance.android.livesdk.business.douplus.ItemCheckApi$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ Object getDouShopEntryUrl$default(ItemCheckApi itemCheckApi, int i, int i2, String str, Continuation continuation, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 1) != 0) {
                    i = 2;
                }
                if ((i3 & 2) != 0) {
                    i2 = 2;
                }
                if ((i3 & 4) != 0) {
                    str = "";
                }
                return itemCheckApi.getDouShopEntryUrl(i, i2, str, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDouShopEntryUrl");
        }
    }
}
