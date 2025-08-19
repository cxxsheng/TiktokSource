package com.bytedance.android.ec.model.playback;

import X.C620710OGc;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExplainPlaybackRequest implements Serializable {
    public static final C620710OGc Companion = new Object() { // from class: X.0OGc
    };
    public static final long serialVersionUID = 1;
    public final String authorId;
    public final String carrierSource;
    public final Integer enableMultiCard;
    public final String enterScene;
    public final String entranceInfo;
    public final Integer isFirstPage;
    public final Integer modelType;
    public final boolean needAdaptAddr;
    public final String originFragmentId;
    public final Integer pageSize;
    public final List<String> promotionIDs;
    public final String promotionId;
    public final String roomId;
    public final String secAuthorId;
    public final String sourcePage;

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCarrierSource() {
        return this.carrierSource;
    }

    public final Integer getEnableMultiCard() {
        return this.enableMultiCard;
    }

    public final String getEnterScene() {
        return this.enterScene;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final Integer getModelType() {
        return this.modelType;
    }

    public final boolean getNeedAdaptAddr() {
        return this.needAdaptAddr;
    }

    public final String getOriginFragmentId() {
        return this.originFragmentId;
    }

    public final Integer getPageSize() {
        return this.pageSize;
    }

    public final List<String> getPromotionIDs() {
        return this.promotionIDs;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final Integer isFirstPage() {
        return this.isFirstPage;
    }

    public ExplainPlaybackRequest(String promotionId, String roomId, String authorId, String secAuthorId, String str, String str2, boolean z, String str3, Integer num, String str4, String str5, Integer num2, Integer num3, Integer num4, List<String> list) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        this.promotionId = promotionId;
        this.roomId = roomId;
        this.authorId = authorId;
        this.secAuthorId = secAuthorId;
        this.sourcePage = str;
        this.entranceInfo = str2;
        this.needAdaptAddr = z;
        this.carrierSource = str3;
        this.modelType = num;
        this.enterScene = str4;
        this.originFragmentId = str5;
        this.enableMultiCard = num2;
        this.pageSize = num3;
        this.isFirstPage = num4;
        this.promotionIDs = list;
    }
}
