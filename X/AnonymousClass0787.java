package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0787, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0787 {
    public static final List<ExtendedToolbarButton> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new ExtendedToolbarButton[]{ToolbarButton.COMMERCE.extended(), ToolbarButton.COMMERCE_LIVE_AD.extended(), ToolbarButton.GROUP_PURCHASE_AUDIENCE.extended(), ToolbarButton.GAME_PROMOTE_AUDIENCE.extended(), ToolbarButton.OPEN_PLATFORM_MINI_APP.extended(), ToolbarButton.WELFARE.extended(), ToolbarButton.OPEN_PLATFORM_MINI_GAME.extended(), ToolbarButton.TICKET_SALE.extended(), ToolbarButton.OPEN_PLATFORM_GAME.extended(), ToolbarButton.EASTER_EGG.extended()});
    public final DataCenter LIZ;
    public final InterfaceC18534077p LIZIZ;

    public final boolean LIZIZ() {
        Boolean bool;
        DataCenter dataCenter = this.LIZ;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_portrait")) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public static boolean LIZ(C078V tbm) {
        Intrinsics.checkNotNullParameter(tbm, "tbm");
        Iterator<T> it = LIZJ.iterator();
        while (it.hasNext()) {
            if (tbm.LJIJJ((ExtendedToolbarButton) it.next())) {
                return true;
            }
        }
        return false;
    }

    public AnonymousClass0787(DataCenter dataCenter, InterfaceC18534077p mutextHelper) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(mutextHelper, "mutextHelper");
        this.LIZ = dataCenter;
        this.LIZIZ = mutextHelper;
    }

    public final void LIZJ(ExtendedToolbarButton buttonRemove, C078V tbm) {
        Intrinsics.checkNotNullParameter(tbm, "tbm");
        Intrinsics.checkNotNullParameter(buttonRemove, "buttonRemove");
        if (LIZJ.contains(buttonRemove) && LIZIZ() && !C1548605v7.LIZ()) {
            if (C1548605v7.LIZJ()) {
                InterfaceC18534077p interfaceC18534077p = this.LIZIZ;
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.FAST_GIFT.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                interfaceC18534077p.LJFF(extendedToolbarButtonExtended, tbm);
                return;
            }
            if (!C1548605v7.LIZIZ()) {
                return;
            }
            InterfaceC18534077p interfaceC18534077p2 = this.LIZIZ;
            ExtendedToolbarButton extendedToolbarButtonExtended2 = ToolbarButton.FAST_GIFT.extended();
            Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended2, "extended(...)");
            interfaceC18534077p2.LJI(tbm, extendedToolbarButtonExtended2);
        }
    }
}
