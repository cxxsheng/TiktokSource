package X;

import android.content.Context;
import com.ss.android.ugc.aweme.userview.name.UserNameLogic;
import com.ss.android.ugc.aweme.userview.name.UserNameUI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19369510jS {
    public static final C19369510jS LIZ = new C19369510jS();

    public final C1061703ym LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1061703ym(context);
    }

    public final UserNameLogic LIZ(C19368510jI context, C19370010jX config, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new UserNameLogic(context, config, function1);
    }

    public final UserNameUI LIZIZ(C19368510jI context, InterfaceC19371510jm view, InterfaceC19370810jf logic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
        return new UserNameUI(context, view, logic);
    }
}
