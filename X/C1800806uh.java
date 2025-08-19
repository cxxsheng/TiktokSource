package X;

import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06uh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1800806uh {
    public static final /* synthetic */ int LIZ = 0;

    public static C078W LIZ(ToolbarButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        return LIZIZ(button, CollectionsKt__CollectionsKt.emptyList());
    }

    public static C078W LIZIZ(ToolbarButton button, List args) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(args, "args");
        Object objProvideToolbarBehavior = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).provideToolbarBehavior(button.ordinal(), args);
        if (objProvideToolbarBehavior instanceof C078W) {
            return (C078W) objProvideToolbarBehavior;
        }
        return null;
    }
}
