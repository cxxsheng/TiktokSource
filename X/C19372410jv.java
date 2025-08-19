package X;

import android.content.Context;
import com.ss.android.ugc.aweme.userview.remarkeditview.UserRemarkEditLogic;
import com.ss.android.ugc.aweme.userview.remarkeditview.UserRemarkEditUI;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19372410jv {
    public static final C19372410jv LIZ = new C19372410jv();

    public final C1055603xn LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1055603xn(context);
    }

    public final UserRemarkEditLogic LIZ(C19368510jI context, C19372010jr config, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new UserRemarkEditLogic(context, config, function1);
    }

    public final UserRemarkEditUI LIZIZ(C19368510jI context, InterfaceC19372610jx view, InterfaceC19371910jq logic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
        return new UserRemarkEditUI(context, view, logic);
    }
}
