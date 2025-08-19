package com.bytedance.android.live.base.model.user;

import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes34.dex */
public class UserAttr extends FlexModelBase<IUserAttr> implements IUserAttr {

    @SerializedName("admin_privileges")
    public List<Integer> adminPrivileges;

    @SerializedName("is_admin")
    public boolean isAdmin;

    @SerializedName("is_muted")
    public boolean isMuted;

    @Override // com.bytedance.android.live.api.IUserAttr
    public List<Integer> getAdminPrivileges() {
        return this.adminPrivileges;
    }

    @Override // com.bytedance.android.live.api.IUserAttr
    public boolean isAdmin() {
        return this.isAdmin;
    }

    @Override // com.bytedance.android.live.api.IUserAttr
    public boolean isMuted() {
        return this.isMuted;
    }

    public UserAttr() {
        super(IUserAttr.class);
    }

    public int hashCode() {
        return ((this.isMuted ? 1 : 0) * 31) + (this.isAdmin ? 1 : 0);
    }

    @Override // com.bytedance.android.live.api.IUserAttr
    public void setAdmin(boolean z) {
        this.isAdmin = z;
    }

    @Override // com.bytedance.android.live.api.IUserAttr
    public void setAdminPrivileges(List<Integer> list) {
        this.adminPrivileges = list;
    }

    @Override // com.bytedance.android.live.api.IUserAttr
    public void setMuted(boolean z) {
        this.isMuted = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        UserAttr userAttr = (UserAttr) obj;
        if (this.isMuted == userAttr.isMuted && this.isAdmin == userAttr.isAdmin) {
            return true;
        }
        return false;
    }
}
