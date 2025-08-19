package X;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.monitor.game.FloatWindowTrace;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.broadcast.bgbroadcast.game.window.LiveGamePromoteView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.gamecp.AnchorFloatBallGamePromoteNoticeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452880nnn extends LinearLayout implements InterfaceC1458260nwT {
    public final LiveGamePromoteView a;
    public final CompositeDisposable b;

    @Override // X.InterfaceC1458260nwT
    public final List<View> e1() {
        return null;
    }

    @Override // android.view.View, X.InterfaceC1458260nwT
    public View getRootView() {
        return this;
    }

    @Override // X.InterfaceC1458260nwT
    public RecyclerView.ViewHolder getViewHolder() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public MenuType getType() {
        return MenuType.PROMOTE;
    }

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView LLLLII() {
        return this.a.getRecyclerView();
    }

    @Override // X.InterfaceC1458260nwT
    public final void onHide() {
        this.b.clear();
        FloatWindowDebugLog.LIZIZ("PromotePanelHolder", "onHide");
    }

    @Override // X.InterfaceC1458260nwT
    public final void bind() {
        View childAt = getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.LinearLayout");
        ((ViewGroup) childAt).addView(this.a);
        setVisibility(8);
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
            this.a.LIZIZ(value.getBizMode(), value.getGameId(), value.getGameIcon(), value.getGameName());
        } else {
            FloatWindowDebugLog.LIZIZ("Promote", "requestPromoteList");
            this.a.LJII();
        }
        FloatWindowDebugLog.LIZIZ("PromotePanelHolder", "onShow");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1452880nnn(FragmentActivity context) throws Throwable {
        InterfaceC1162204Zt<Room> room;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3bfc, this, true);
        Room value = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null) {
            value = room.getValue();
        }
        this.a = new LiveGamePromoteView(context, value, true);
        this.b = new CompositeDisposable();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.hol.PromotePanelHolderV3", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_holder_PromotePanelHolderV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
