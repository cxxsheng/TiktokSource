package com.bytedance.android.live.base.model.user;

import X.C957720av9;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes49.dex */
public class BaseProfileInfo extends FlexModelBase<IBaseProfileInfo> implements IBaseProfileInfo {

    @SerializedName("age")
    public int age;

    @SerializedName("avatar_large")
    public IImageModel avatarLarge;

    @SerializedName("avatar_medium")
    public IImageModel avatarMedium;

    @SerializedName("avatar_thumb")
    public IImageModel avatarThumb;

    @SerializedName("city")
    public String city;

    @SerializedName("display_id")
    public String displayId;

    @SerializedName("gender")
    public int gender;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("location_city")
    public String locationCity;

    @IgnoreProtoFieldCheck
    @SerializedName("mystery_man")
    public int mysteryMan;

    @IgnoreProtoFieldCheck
    @SerializedName("mystery_man_version")
    public int mysteryManVersion;

    @SerializedName("nickname")
    public String nickName;

    @SerializedName("poi_info")
    public ProfilePoiInfo poiInfo;

    @IgnoreProtoFieldCheck
    @SerializedName("remark_name")
    public String remarkName;

    @SerializedName("saas_base_info")
    public C957720av9 saasBaseInfo;

    @SerializedName("school")
    public String school;

    @SerializedName("sec_uid")
    public String secUid;

    @SerializedName("secret")
    public int secret;

    @SerializedName("signature")
    public String signature;

    @Override // com.bytedance.android.live.base.model.user.IBaseProfileInfo
    public String getNickname() {
        return this.nickName;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseProfileInfo
    public String getSecUid() {
        return this.secUid;
    }

    public BaseProfileInfo() {
        super(IBaseProfileInfo.class);
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseProfileInfo
    public String getIdStr() {
        if (TextUtils.isEmpty(this.idStr)) {
            return "";
        }
        return this.idStr;
    }

    public boolean isMysteryMan() {
        if (this.mysteryMan == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseProfileInfo
    public void setIdStr(String str) {
        this.idStr = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseProfileInfo
    public void setNickname(String str) {
        this.nickName = str;
    }

    @Override // com.bytedance.android.live.base.model.user.IBaseProfileInfo
    public void setSecUid(String str) {
        this.secUid = str;
    }
}
