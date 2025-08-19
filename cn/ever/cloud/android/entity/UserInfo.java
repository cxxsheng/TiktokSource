package cn.ever.cloud.android.entity;

import cn.ever.cloud.network.auth.UserId;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class UserInfo {
    public final String token;
    public final UserId userId;

    private Object[] getObjects() {
        return new Object[]{this.userId, this.token};
    }

    public final UserInfo copy(UserId userId, String token) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(token, "token");
        return new UserInfo(userId, token);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserInfo) {
            return CheckNpe.checkEqual(((UserInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UserInfo:%s,%s", getObjects());
    }

    public final String getToken() {
        return this.token;
    }

    public final UserId getUserId() {
        return this.userId;
    }

    public UserInfo(UserId userId, String token) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(token, "token");
        this.userId = userId;
        this.token = token;
    }
}
