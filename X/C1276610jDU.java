package X;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276610jDU extends AbstractC1268480j0N implements InterfaceC1276650jDY {
    public final String a = "CommentScenario";

    @Override // X.InterfaceC1268310j06
    public final String name() {
        return this.a;
    }

    @Override // X.InterfaceC1276650jDY
    public final void LIZLLL(Context context, String action) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.areEqual(action, "click")) {
            LJJJIL().LJ("on_comment_click", null);
        } else if (Intrinsics.areEqual(action, "hide")) {
            LJJJIL().LJ("on_comment_hide", null);
        }
        onEvent(this.a, 0, action, null);
    }
}
