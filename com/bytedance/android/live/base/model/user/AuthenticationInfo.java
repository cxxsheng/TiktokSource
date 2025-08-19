package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.data.User.AuthenticationInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AuthenticationInfo extends FlexModelBase<IAuthenticationInfo> implements IAuthenticationInfo {

    @SerializedName("account_type_info")
    public AccountTypeInfo accountTypeInfo;

    @SerializedName("authentication_badge")
    public ImageModel authenticationBadge;

    @SerializedName("custom_verify")
    public String customVerify;

    @SerializedName("enterprise_verify_reason")
    public String enterpriseVerifyReason;

    @SerializedName("level_list")
    public List<Integer> levelList;

    @IgnoreProtoFieldCheck
    @SerializedName("verify_content")
    public String verifyContent;

    @Override // com.bytedance.android.live.api.IAuthenticationInfo
    public AccountTypeInfo getAccountTypeInfo() {
        return this.accountTypeInfo;
    }

    @Override // com.bytedance.android.live.api.IAuthenticationInfo
    public ImageModel getAuthenticationBadge() {
        return this.authenticationBadge;
    }

    @Override // com.bytedance.android.live.api.IAuthenticationInfo
    public String getCustomVerify() {
        return this.customVerify;
    }

    @Override // com.bytedance.android.live.api.IAuthenticationInfo
    public String getEnterpriseVerifyReason() {
        return this.enterpriseVerifyReason;
    }

    @Override // com.bytedance.android.live.api.IAuthenticationInfo
    public List<Integer> getLevelList() {
        return this.levelList;
    }

    @Override // com.bytedance.android.live.api.IAuthenticationInfo
    public String getVerifyContent() {
        return this.verifyContent;
    }

    public AuthenticationInfo() {
        super(IAuthenticationInfo.class);
    }

    public void setAccountTypeInfo(AccountTypeInfo accountTypeInfo) {
        this.accountTypeInfo = accountTypeInfo;
    }

    public void setAuthenticationBadge(ImageModel imageModel) {
        this.authenticationBadge = imageModel;
    }

    public void setCustomVerify(String str) {
        this.customVerify = str;
    }

    public void setEnterpriseVerifyReason(String str) {
        this.enterpriseVerifyReason = str;
    }

    public void setVerifyContent(String str) {
        this.verifyContent = str;
    }
}
