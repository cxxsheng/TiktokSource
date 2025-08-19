package com.bytedance.android.ec.store.common.headlive;

import X.C1886380z4z;
import X.C600850Nai;
import X.C600870Nak;
import X.C600890Nam;
import com.bytedance.android.ec.model.ECUrlModel;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.Serializable;
import kotlin.Pair;

/* loaded from: classes7.dex */
public final class StoreV3LiveRoomVO implements Serializable {
    public static final C600890Nam Companion = new Object() { // from class: X.0Nam
    };
    public transient Pair<? extends C1886380z4z, ImageRequest[]> a;
    public String anchorId;
    public transient Long b;
    public ECUrlModel cover;
    public String enterUrl;
    public boolean hasLiveTab;
    public C600870Nak liveGift;
    public C600850Nai liveProduct;
    public Integer liveType;
    public String popUrl;
    public String roomId;
    public String streamData;
    public String title;

    public final String getAnchorId() {
        return this.anchorId;
    }

    public final ECUrlModel getCover() {
        return this.cover;
    }

    public final Pair<C1886380z4z, ImageRequest[]> getCoverImageRequest() {
        return this.a;
    }

    public final String getEnterUrl() {
        return this.enterUrl;
    }

    public final boolean getHasLiveTab() {
        return this.hasLiveTab;
    }

    public final C600870Nak getLiveGift() {
        return this.liveGift;
    }

    public final C600850Nai getLiveProduct() {
        return this.liveProduct;
    }

    public final Integer getLiveType() {
        return this.liveType;
    }

    public final Long getPerfMonitorId() {
        return this.b;
    }

    public final String getPopUrl() {
        return this.popUrl;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getStreamData() {
        return this.streamData;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAnchorId(String str) {
        this.anchorId = str;
    }

    public final void setCover(ECUrlModel eCUrlModel) {
        this.cover = eCUrlModel;
    }

    public final void setCoverImageRequest(Pair<? extends C1886380z4z, ImageRequest[]> pair) {
        this.a = pair;
    }

    public final void setEnterUrl(String str) {
        this.enterUrl = str;
    }

    public final void setHasLiveTab(boolean z) {
        this.hasLiveTab = z;
    }

    public final void setLiveGift(C600870Nak c600870Nak) {
        this.liveGift = c600870Nak;
    }

    public final void setLiveProduct(C600850Nai c600850Nai) {
        this.liveProduct = c600850Nai;
    }

    public final void setLiveType(Integer num) {
        this.liveType = num;
    }

    public final void setPerfMonitorId(Long l) {
        this.b = l;
    }

    public final void setPopUrl(String str) {
        this.popUrl = str;
    }

    public final void setRoomId(String str) {
        this.roomId = str;
    }

    public final void setStreamData(String str) {
        this.streamData = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
