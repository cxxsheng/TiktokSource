package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IAccountTypeInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.data.User.AuthenticationInfo.AccountTypeInfo")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AccountTypeInfo extends FlexModelBase<IAccountTypeInfo> implements IAccountTypeInfo {

    @SerializedName("account_type_map")
    public Map<Long, Boolean> typeMap;

    @Override // com.bytedance.android.live.api.IAccountTypeInfo
    public Map<Long, Boolean> getTypeMap() {
        return this.typeMap;
    }

    public AccountTypeInfo() {
        super(IAccountTypeInfo.class);
    }

    @Override // com.bytedance.android.live.api.IAccountTypeInfo
    public void setTypeMap(Map<Long, Boolean> map) {
        this.typeMap = map;
    }
}
