package X;

import android.content.Context;
import com.ss.android.ugc.aweme.userview.mate.AddMateLogic;
import com.ss.android.ugc.aweme.userview.mate.AddMateUI;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10jQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19369310jQ {
    public static final C19369310jQ LIZ = new C19369310jQ();

    public final C283490Ax6 LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C283490Ax6(context);
    }

    public final AddMateLogic LIZ(C19368510jI context, C19345910fe config, C19367810jB logicInitializer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(logicInitializer, "logicInitializer");
        return new AddMateLogic(context, config, logicInitializer);
    }

    public final AddMateUI LIZIZ(C19368510jI context, InterfaceC19367210j5 view, InterfaceC19370110jY listener, InterfaceC19371010jh logic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(logic, "logic");
        return new AddMateUI(context, view, listener, logic);
    }
}
