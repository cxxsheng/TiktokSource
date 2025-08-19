package cn.ever.cloud.network.auth;

import cn.ever.cloud.utils.error.EpError;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UserInconsistentEvent {
    public final EpError error;
    public final UserId newUser;
    public final UserId oldUser;

    private Object[] getObjects() {
        return new Object[]{this.newUser, this.oldUser, this.error};
    }

    public final UserInconsistentEvent copy(UserId newUser, UserId oldUser, EpError epError) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        return new UserInconsistentEvent(newUser, oldUser, epError);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserInconsistentEvent) {
            return CheckNpe.checkEqual(((UserInconsistentEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UserInconsistentEvent:%s,%s,%s", getObjects());
    }

    public final EpError getError() {
        return this.error;
    }

    public final UserId getNewUser() {
        return this.newUser;
    }

    public final UserId getOldUser() {
        return this.oldUser;
    }

    public UserInconsistentEvent(UserId newUser, UserId oldUser, EpError epError) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        this.newUser = newUser;
        this.oldUser = oldUser;
        this.error = epError;
    }
}
