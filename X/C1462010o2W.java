package X;

import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o2W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462010o2W extends AbstractC1465370o7w {
    public final List<C1462050o2a> a;
    public final C078V b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462010o2W(OpenPlatformContext gameContext) {
        super(gameContext);
        Intrinsics.checkNotNullParameter(gameContext, "gameContext");
        this.a = CollectionsKt__CollectionsKt.listOf((Object[]) new C1462050o2a[]{new C1462050o2a(ToolbarButton.PK), new C1462050o2a(ToolbarButton.INTERACTION), new C1462050o2a(ToolbarButton.INTERACTION_ROOM)});
        C078V c078vLJFF = C1673506aA.LJFF();
        Intrinsics.checkNotNullExpressionValue(c078vLJFF, "unfolded(...)");
        this.b = c078vLJFF;
    }

    public final void LJI(boolean z) {
        for (C1462050o2a c1462050o2a : this.a) {
            if (z) {
                this.b.LJIIIZ(c1462050o2a.LIZ.extended(), "游戏开启时，暂不支持该功能");
            } else {
                this.b.LJI(c1462050o2a.LIZ.extended());
            }
        }
    }
}
