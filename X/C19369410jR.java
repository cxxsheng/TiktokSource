package X;

import android.content.Context;
import com.ss.android.ugc.aweme.userview.avatar.UserAvatarLogic;
import com.ss.android.ugc.aweme.userview.avatar.UserAvatarUI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10jR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19369410jR {
    public static final C19369410jR LIZ = new C19369410jR();

    public final C043Z LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C043Z(context);
    }

    public final UserAvatarLogic LIZ(C19368510jI context, C19373010k1 config, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new UserAvatarLogic(context, config, function1);
    }

    public final UserAvatarUI LIZIZ(C19368510jI context, InterfaceC19372810jz view, InterfaceC19370910jg logic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
        return new UserAvatarUI(context, view, logic);
    }
}
