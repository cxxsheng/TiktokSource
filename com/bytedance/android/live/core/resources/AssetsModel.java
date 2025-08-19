package com.bytedance.android.live.core.resources;

import X.C0AKR;
import X.C17P7;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.reflect.KProperty;

@ProtoMessage("webcast.data.AssetStruct")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AssetsModel extends FlexModelBase<IAssetsModel> implements IAssetsModel {

    @SerializedName("anchor_guide")
    public AnchorGuide anchorGuide;

    @SerializedName("clean_strategy")
    public AssetCleanStrategy cleanStrategy;

    @SerializedName("describe")
    public String describe;

    @SerializedName("download_type")
    public int downloadType;

    @SerializedName("format_265_resource")
    public ResourceH265Model h265ResourceModel;

    @SerializedName("format_265_super_resource")
    public ResourceH265SuperModel h265SuperResourceModel;

    @SerializedName("id")
    public long id;

    @SerializedName("face_resource_repel_high_sticker")
    public boolean isHighCostAsset;

    @IgnoreProtoFieldCheck
    @SerializedName("is_test")
    public Boolean isTest;

    @SerializedName("loki_extra")
    public String lokiExtra;

    @Expose(deserialize = false, serialize = false)
    public C0AKR lokiExtraEntity;

    @SerializedName("lynx_schema")
    public String lynxSchema;

    @SerializedName("md5")
    public String md5;

    @SerializedName("min_play_duration")
    public long minPlayTime;

    @SerializedName("model_requirements")
    public List<String> modelRequirements;

    @SerializedName("modify_version")
    public long modifyVersion;

    @SerializedName("name")
    public String name;

    @SerializedName("play_channel")
    public long playChannel;

    @SerializedName("resource_url")
    public ResourceModel resourceModel;

    @SerializedName("resource_type")
    public int resourceType;

    @SerializedName("resource_uri")
    public String resourceUri;

    @SerializedName("size")
    public long size;

    public AnchorGuide getAnchorGuide() {
        return this.anchorGuide;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public AssetCleanStrategy getCleanStrategy() {
        return this.cleanStrategy;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public String getDescribe() {
        return this.describe;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public int getDownloadType() {
        return this.downloadType;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public ResourceH265Model getH265ResourceModel() {
        return this.h265ResourceModel;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public ResourceH265SuperModel getH265SuperResourceModel() {
        return this.h265SuperResourceModel;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public long getId() {
        return this.id;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public String getLokiExtra() {
        return this.lokiExtra;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public String getLynxSchema() {
        return this.lynxSchema;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public String getMD5() {
        return this.md5;
    }

    public long getMinPlayTime() {
        return this.minPlayTime;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public List<String> getModelRequirements() {
        return this.modelRequirements;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public long getModifyVersion() {
        return this.modifyVersion;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public String getName() {
        return this.name;
    }

    public long getPlayChannel() {
        return this.playChannel;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public ResourceModel getResourceModel() {
        return this.resourceModel;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public int getResourceType() {
        return this.resourceType;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public String getResourceUri() {
        return this.resourceUri;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public long getSize() {
        return this.size;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public boolean isHighCostAsset() {
        return this.isHighCostAsset;
    }

    public AssetsModel() {
        super(IAssetsModel.class);
        this.isTest = Boolean.FALSE;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public C0AKR getLokiExtraModel() {
        C0AKR c0akr = this.lokiExtraEntity;
        if (c0akr != null) {
            return c0akr;
        }
        if (!TextUtils.isEmpty(this.lokiExtra)) {
            this.lokiExtraEntity = (C0AKR) GsonProtectorUtils.fromJson(GsonHelper.get(), this.lokiExtra, C0AKR.class);
        }
        return this.lokiExtraEntity;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.name;
        int iHashCode7 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (i + iHashCode) * 31;
        String str2 = this.describe;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i3 = (i2 + iHashCode2) * 31;
        String str3 = this.md5;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (((i3 + iHashCode3) * 31) + this.resourceType) * 31;
        String str4 = this.resourceUri;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        ResourceModel resourceModel = this.resourceModel;
        if (resourceModel != null) {
            iHashCode5 = resourceModel.hashCode();
        } else {
            iHashCode5 = 0;
        }
        long j2 = this.size;
        int i6 = (((((i5 + iHashCode5) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.downloadType) * 31;
        ResourceH265Model resourceH265Model = this.h265ResourceModel;
        if (resourceH265Model != null) {
            iHashCode6 = resourceH265Model.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i7 = (i6 + iHashCode6) * 31;
        ResourceH265SuperModel resourceH265SuperModel = this.h265SuperResourceModel;
        if (resourceH265SuperModel != null) {
            iHashCode7 = resourceH265SuperModel.hashCode();
        }
        return i7 + iHashCode7;
    }

    public void setAnchorGuide(AnchorGuide anchorGuide) {
        this.anchorGuide = anchorGuide;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("describe")
    public void setDescribe(String str) {
        this.describe = str;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("download_type")
    public void setDownloadType(int i) {
        this.downloadType = i;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("format_265_resource")
    public void setH265ResourceModel(ResourceH265Model resourceH265Model) {
        this.h265ResourceModel = resourceH265Model;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("format_265_super_resource")
    public void setH265SuperResourceModel(ResourceH265SuperModel resourceH265SuperModel) {
        this.h265SuperResourceModel = resourceH265SuperModel;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("id")
    public void setId(long j) {
        this.id = j;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("loki_extra")
    public void setLokiExtra(String str) {
        this.lokiExtra = str;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public void setLokiExtraModel(C0AKR c0akr) {
        this.lokiExtraEntity = c0akr;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public void setLynxSchema(String str) {
        this.lynxSchema = str;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("md5")
    public void setMD5(String str) {
        this.md5 = str;
    }

    public void setMinPlayTime(long j) {
        this.minPlayTime = j;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("modify_version")
    public void setModifyVersion(long j) {
        this.modifyVersion = j;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("name")
    public void setName(String str) {
        this.name = str;
    }

    public void setPlayChannel(long j) {
        this.playChannel = j;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("resource_url")
    public void setResourceModel(ResourceModel resourceModel) {
        this.resourceModel = resourceModel;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("resource_type")
    public void setResourceType(int i) {
        this.resourceType = i;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("resource_uri")
    public void setResourceUri(String str) {
        this.resourceUri = str;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    @SerializedName("size")
    public void setSize(long j) {
        this.size = j;
    }

    @Override // com.bytedance.android.live.core.resources.IAssetsModel
    public void setCdnDomainOpt(boolean z) {
        ResourceModel resourceModel = this.resourceModel;
        if (resourceModel != null) {
            KProperty<Object>[] kPropertyArr = C17P7.LIZ;
            C17P7.LIZIZ(resourceModel, Boolean.valueOf(z));
        }
        ResourceH265Model resourceH265Model = this.h265ResourceModel;
        if (resourceH265Model != null) {
            KProperty<Object>[] kPropertyArr2 = C17P7.LIZ;
            C17P7.LIZIZ(resourceH265Model.getResourceModel(), Boolean.valueOf(z));
        }
        ResourceH265SuperModel resourceH265SuperModel = this.h265SuperResourceModel;
        if (resourceH265SuperModel != null) {
            KProperty<Object>[] kPropertyArr3 = C17P7.LIZ;
            C17P7.LIZIZ(resourceH265SuperModel.getResourceModel(), Boolean.valueOf(z));
        }
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof AssetsModel)) {
            return false;
        }
        AssetsModel assetsModel = (AssetsModel) obj;
        if (this.id != assetsModel.id || !this.md5.equals(assetsModel.getMD5())) {
            return false;
        }
        ResourceH265Model resourceH265Model = this.h265ResourceModel;
        if (resourceH265Model != null && assetsModel.h265ResourceModel != null && !TextUtils.equals(resourceH265Model.getMd5(), assetsModel.h265ResourceModel.getMd5())) {
            return false;
        }
        ResourceH265SuperModel resourceH265SuperModel = this.h265SuperResourceModel;
        if (resourceH265SuperModel != null && assetsModel.h265SuperResourceModel != null && !TextUtils.equals(resourceH265SuperModel.getMd5(), assetsModel.h265SuperResourceModel.getMd5())) {
            return false;
        }
        return true;
    }
}
