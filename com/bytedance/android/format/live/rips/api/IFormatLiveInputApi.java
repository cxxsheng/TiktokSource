package com.bytedance.android.format.live.rips.api;

import X.C0P9F;
import X.C1E1A;
import com.ss.android.ugc.aweme.rips.ExposeApi;

/* loaded from: classes46.dex */
public interface IFormatLiveInputApi extends ExposeApi {
    int[] getPromotionCardAnchorLocation();

    void onMessageSendSuccess(C1E1A c1e1a);

    void sendMessage(String str, C0P9F c0p9f);

    void setPromotionCardAnchorLocation(int[] iArr);
}
