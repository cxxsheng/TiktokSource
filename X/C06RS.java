package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.Panel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RS, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C06RS {
    public final ToolbarButton a;
    public final Function1<ExtendedToolbarButton, C078W> b;
    public final boolean c;
    public C078W d;

    public C06RS() {
        throw null;
    }

    public abstract Panel LIZIZ();

    public void LIZJ() {
    }

    public abstract boolean LIZLLL();

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final C078W LIZ() {
        C078W c078w = this.d;
        if (c078w != null) {
            return c078w;
        }
        Function1<ExtendedToolbarButton, C078W> function1 = this.b;
        ExtendedToolbarButton extendedToolbarButtonExtended = this.a.extended();
        Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
        C078W c078wInvoke = function1.invoke(extendedToolbarButtonExtended);
        if (this.c) {
            this.d = c078wInvoke;
        }
        return c078wInvoke;
    }

    public final boolean equals(Object obj) {
        C06RS c06rs;
        ToolbarButton toolbarButton = null;
        if ((obj instanceof C06RS) && (c06rs = (C06RS) obj) != null) {
            toolbarButton = c06rs.a;
        }
        if (toolbarButton == this.a) {
            return true;
        }
        return false;
    }

    public C06RS(ToolbarButton button, C06RL behaviorFactory) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(behaviorFactory, "behaviorFactory");
        this.a = button;
        this.b = behaviorFactory;
        this.c = true;
    }
}
