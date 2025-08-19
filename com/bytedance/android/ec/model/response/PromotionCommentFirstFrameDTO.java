package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PromotionCommentFirstFrameDTO implements Serializable {

    @SerializedName("comment_head_list")
    public PromotionCommentsDTO firstFrameListData;

    @SerializedName("comment_head_page")
    public PromotionCommentTagsDTO firstFramePageData;

    public final PromotionCommentFirstFrameDTO copy(PromotionCommentTagsDTO promotionCommentTagsDTO, PromotionCommentsDTO promotionCommentsDTO) {
        return new PromotionCommentFirstFrameDTO(promotionCommentTagsDTO, promotionCommentsDTO);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionCommentFirstFrameDTO)) {
            return false;
        }
        PromotionCommentFirstFrameDTO promotionCommentFirstFrameDTO = (PromotionCommentFirstFrameDTO) obj;
        return Intrinsics.areEqual(this.firstFramePageData, promotionCommentFirstFrameDTO.firstFramePageData) && Intrinsics.areEqual(this.firstFrameListData, promotionCommentFirstFrameDTO.firstFrameListData);
    }

    public int hashCode() {
        PromotionCommentTagsDTO promotionCommentTagsDTO = this.firstFramePageData;
        int iHashCode = (promotionCommentTagsDTO == null ? 0 : promotionCommentTagsDTO.hashCode()) * 31;
        PromotionCommentsDTO promotionCommentsDTO = this.firstFrameListData;
        return iHashCode + (promotionCommentsDTO != null ? promotionCommentsDTO.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionCommentFirstFrameDTO(firstFramePageData=");
        sb.append(this.firstFramePageData);
        sb.append(", firstFrameListData=");
        sb.append(this.firstFrameListData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PromotionCommentsDTO getFirstFrameListData() {
        return this.firstFrameListData;
    }

    public final PromotionCommentTagsDTO getFirstFramePageData() {
        return this.firstFramePageData;
    }

    public PromotionCommentFirstFrameDTO() {
        this(null, null);
    }

    public final void setFirstFrameListData(PromotionCommentsDTO promotionCommentsDTO) {
        this.firstFrameListData = promotionCommentsDTO;
    }

    public final void setFirstFramePageData(PromotionCommentTagsDTO promotionCommentTagsDTO) {
        this.firstFramePageData = promotionCommentTagsDTO;
    }

    public PromotionCommentFirstFrameDTO(PromotionCommentTagsDTO promotionCommentTagsDTO, PromotionCommentsDTO promotionCommentsDTO) {
        this.firstFramePageData = promotionCommentTagsDTO;
        this.firstFrameListData = promotionCommentsDTO;
    }
}
