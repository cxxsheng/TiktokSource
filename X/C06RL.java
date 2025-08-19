package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06RL, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06RL implements Function1<ExtendedToolbarButton, C078W> {
    public final Class<? extends C078W> a;

    public C06RL(Class<? extends C078W> instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.a = instance;
    }

    @Override // kotlin.jvm.functions.Function1
    public final C078W invoke(ExtendedToolbarButton p1) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(p1, "p1");
        C078W c078wNewInstance = this.a.newInstance();
        Intrinsics.checkNotNullExpressionValue(c078wNewInstance, "newInstance(...)");
        return c078wNewInstance;
    }
}
