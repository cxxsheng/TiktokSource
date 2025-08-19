package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452890nno extends RecyclerView.ViewHolder implements InterfaceC1458260nwT {
    public final View a;
    public final LiveGamePromoteView b;
    public final CompositeDisposable c;

    @Override // X.InterfaceC1458260nwT
    public final List<View> e1() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView.ViewHolder getViewHolder() {
        return this;
    }

    @Override // X.InterfaceC1458260nwT
    public final View getRootView() {
        return this.a;
    }

    @Override // X.InterfaceC1458260nwT
    public final MenuType getType() {
        return MenuType.PROMOTE;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView LLLLII() {
        return this.b.getRecyclerView();
    }

    @Override // X.InterfaceC1458260nwT
    public final void bind() {
        View view = this.a;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        ((ViewGroup) view).addView(this.b);
    }

    @Override // X.InterfaceC1458260nwT
    public final void onHide() {
        this.c.clear();
        FloatWindowDebugLog.LIZIZ("PromotePanelHolder", "onHide");
    }

    @Override // X.InterfaceC1458260nwT
    public final void onShow() {
        boolean zBooleanValue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        InterfaceC1162704Zy<AnchorFloatBallGamePromoteNoticeData> interfaceC1162704ZyVn1;
        AnchorFloatBallGamePromoteNoticeData value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1162704ZyVn1 = roomContextLIZLLL.Vn1()) != null) {
            value = interfaceC1162704ZyVn1.getValue();
        }
        if (roomContextLIZLLL != null && (interfaceC1162204ZtZk1 = roomContextLIZLLL.Zk1()) != null) {
            zBooleanValue = interfaceC1162204ZtZk1.getValue().booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show promote panel ");
        sb.append(value);
        sb.append(' ');
        sb.append(zBooleanValue);
        FloatWindowTrace.LJII(0, "game_float_window_window_game_cp_action", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onShow ");
        sb2.append(value);
        sb2.append(' ');
        sb2.append(zBooleanValue);
        FloatWindowDebugLog.LIZIZ("Promote", StringBuilderCache.release(sb2));
        if (value != null && !zBooleanValue) {
            FloatWindowDebugLog.LIZIZ("Promote", "directlyShowGamePromoteItem");
            this.b.LIZIZ(value.getBizMode(), value.getGameId(), value.getGameIcon(), value.getGameName());
        } else {
            FloatWindowDebugLog.LIZIZ("Promote", "requestPromoteList");
            this.b.LJII();
        }
        FloatWindowDebugLog.LIZIZ("PromotePanelHolder", "onShow");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1452890nno(FragmentActivity context, View view) {
        InterfaceC1162204Zt<Room> room;
        super(view);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        this.b = new LiveGamePromoteView(context, value, true);
        this.c = new CompositeDisposable();
    }
}
