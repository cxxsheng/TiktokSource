package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.api.event.UpdateUserReason;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07AG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07AG {
    public static final /* synthetic */ C07AG LIZ = new C07AG();
    public static final C07AH LIZIZ;

    static {
        User user = new User();
        UpdateUserReason updateUserReason = UpdateUserReason.USER_CONTEXT_CREATE_DEFAULT;
        Intrinsics.checkNotNullParameter(updateUserReason, "updateUserReason");
        LIZIZ = new C07AH(user, updateUserReason);
    }
}
