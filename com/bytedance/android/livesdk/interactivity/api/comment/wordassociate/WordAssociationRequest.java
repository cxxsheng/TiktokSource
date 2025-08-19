package com.bytedance.android.livesdk.interactivity.api.comment.wordassociate;

import X.C12M5;
import X.C1582990rBe;
import com.bytedance.android.live.network.LiveClient;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import java.util.HashMap;

/* loaded from: classes27.dex */
public final class WordAssociationRequest {

    @SerializedName("room_id")
    public long LIZ;

    @SerializedName("content_encode")
    public String LIZIZ;

    @SerializedName("spelling_content_encode")
    public String LIZJ = "";

    public final Observable<C12M5<C1582990rBe>> LIZ() {
        String str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.interactivity.api.comment.wordassociate.WordAssociationRequest.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).second;
        if (str == null) {
            str = "";
        }
        WordAssociationApi wordAssociationApi = (WordAssociationApi) LiveClient.get().getService(WordAssociationApi.class);
        HashMap map = new HashMap();
        map.put("room_id", String.valueOf(this.LIZ));
        map.put("content_encode", this.LIZIZ);
        return wordAssociationApi.association(map, str);
    }
}
