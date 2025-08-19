package X;

import com.bytedance.android.live.base.model.user.NewProfileUser;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0arG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955310arG implements Function0<Boolean> {
    public final NewProfileUser a;

    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        return Boolean.valueOf(!this.a.isFromOtherIntercomRoom());
    }

    public C955310arG(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.a = user;
    }
}
