package com.bytedance.android.ec.window.base.common.headlive;

import X.C1886380z4z;
import X.C601060Nb3;
import X.C601070Nb4;
import X.C601080Nb5;
import com.bytedance.android.ec.model.ECUrlModel;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.Serializable;
import kotlin.Pair;

/* loaded from: classes7.dex */
public final class WindowV3LiveRoomVO implements Serializable {
    public static final C601060Nb3 Companion = new C601060Nb3();
    public transient Pair<? extends C1886380z4z, ImageRequest[]> a;
    public String anchorId;
    public ECUrlModel cover;
    public String enterUrl;
    public boolean hasLiveTab;
    public C601080Nb5 liveGift;
    public C601070Nb4 liveProduct;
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

    public final C601080Nb5 getLiveGift() {
        return this.liveGift;
    }

    public final C601070Nb4 getLiveProduct() {
        return this.liveProduct;
    }

    public final Integer getLiveType() {
        return this.liveType;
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

    public final void setLiveGift(C601080Nb5 c601080Nb5) {
        this.liveGift = c601080Nb5;
    }

    public final void setLiveProduct(C601070Nb4 c601070Nb4) {
        this.liveProduct = c601070Nb4;
    }

    public final void setLiveType(Integer num) {
        this.liveType = num;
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
