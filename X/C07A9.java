package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07A9, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07A9 extends C07AB {
    public final User LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserUpdateSuccessEvent(reason=");
        sb.append(this.LIZ);
        sb.append(", isUpdateSuccess=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07A9(User user, UpdateUserReason updateReason) {
        super(updateReason, true);
        Intrinsics.checkNotNullParameter(updateReason, "updateReason");
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZLLL = user;
    }
}
