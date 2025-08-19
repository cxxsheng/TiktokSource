package X;

import com.bytedance.android.live.user.api.permission.PermissionChangeType;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07AL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07AL {
    public static final /* synthetic */ int LIZJ = 0;
    public final LiveRoomPermission LIZ;
    public final PermissionChangeType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C07AL)) {
            return false;
        }
        C07AL c07al = (C07AL) obj;
        return Intrinsics.areEqual(this.LIZ, c07al.LIZ) && this.LIZIZ == c07al.LIZIZ;
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PermissionChangeInfo(changePermission=");
        sb.append(this.LIZ.LIZ);
        sb.append(':');
        sb.append(this.LIZ.LIZIZ);
        sb.append(", changeType=");
        sb.append(this.LIZIZ.getType());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C07AL(LiveRoomPermission changePermission, PermissionChangeType changeType) {
        Intrinsics.checkNotNullParameter(changePermission, "changePermission");
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        this.LIZ = changePermission;
        this.LIZIZ = changeType;
    }
}
