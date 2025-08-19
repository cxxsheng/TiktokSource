package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScopeExt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16028069f implements WidgetManager.IWidgetConfigHandler {
    public final RoomContext LIZ;
    public final LiveRoomScope LIZIZ;
    public final MultiLinkRoomScope LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
    public final void onDestroy(Widget widget) {
        C068P c068p;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if ((widget instanceof C068P) && (c068p = (C068P) widget) != null) {
            c068p.setRoomContext(null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
    public final void onUnload(Widget widget) {
        C068P c068p;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if ((widget instanceof C068P) && (c068p = (C068P) widget) != null) {
            c068p.setRoomContext(null);
        }
    }

    public C16028069f(RoomContext dataContext) {
        InterfaceC1936107bQ revenueInstanceExt;
        InterfaceC1935207bH interfaceC1935207bH;
        RevenueInstanceScopeExt revenueInstanceScopeExtLIZIZ;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZ = dataContext;
        InterfaceC1936107bQ value = dataContext.to1().getValue();
        LiveRoomScope liveRoomScopeLIZLLL = null;
        if (value != null && (revenueInstanceScopeExtLIZIZ = value.LIZIZ()) != null) {
            revenueInstanceExt = revenueInstanceScopeExtLIZIZ.getRevenueInstanceExt();
        } else {
            revenueInstanceExt = null;
        }
        if ((revenueInstanceExt instanceof InterfaceC1935207bH) && (interfaceC1935207bH = (InterfaceC1935207bH) revenueInstanceExt) != null) {
            liveRoomScopeLIZLLL = interfaceC1935207bH.LIZLLL();
        }
        this.LIZIZ = liveRoomScopeLIZLLL;
        if (liveRoomScopeLIZLLL != null) {
            ScopeManager.LIZ.getClass();
            this.LIZJ = (MultiLinkRoomScope) ScopeManager.LIZJ(liveRoomScopeLIZLLL, MultiLinkRoomScope.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.sdk.widgets.WidgetManager.IWidgetConfigHandler
    public final void onLoad(Widget widget) {
        InterfaceC16029069g interfaceC16029069g;
        C068P c068p;
        C068R c068r;
        Intrinsics.checkNotNullParameter(widget, "widget");
        if ((widget instanceof C068R) && (c068r = (C068R) widget) != null) {
            c068r.setRoomContext(this.LIZ);
        }
        if ((widget instanceof C068P) && (c068p = (C068P) widget) != null) {
            c068p.setRoomContext(this.LIZ);
        }
        boolean z = widget instanceof InterfaceC16029069g;
        if (z && (interfaceC16029069g = (InterfaceC16029069g) widget) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("call onLoad, widget = ");
            sb.append(widget);
            sb.append(", \nroomId = ");
            sb.append(this.LIZ.getRoom().getValue().getRoomId());
            sb.append(" \nHasMultiLinkRoomScope = ");
            sb.append(z);
            sb.append(" \nliveRoomScope = ");
            sb.append(this.LIZIZ);
            sb.append(" \nmultiLinkRoomScope = ");
            sb.append(this.LIZJ);
            ALogger.e("RoomContextInjector", StringBuilderCache.release(sb));
            interfaceC16029069g.setMultiLinkRoomScope(this.LIZJ);
        }
    }
}
