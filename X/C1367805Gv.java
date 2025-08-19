package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Gv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1367805Gv extends RecyclerView {
    public final C1462870o3u a;

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.v.OpenFeatureRecentUsedListRecyclerView", "com_bytedance_android_live_broadcastgame_openplatform_feature_panel_view_OpenFeatureRecentUsedListRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1367805Gv(Context context, C1462870o3u recentUsedAdapter) {
        InterfaceC1162204Zt<Room> room;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(recentUsedAdapter, "recentUsedAdapter");
        this.a = recentUsedAdapter;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        final boolean z = false;
        linearLayoutManager.setOrientation(0);
        setLayoutManager(linearLayoutManager);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new LinearLayout.LayoutParams(-1, -2));
        setAdapter(recentUsedAdapter);
        setOverScrollMode(2);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && room.getValue() != null) {
            z = true;
        }
        addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05R9
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                int iLIZJ;
                int i;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view, parent, state);
                int measuredWidth = parent.getMeasuredWidth();
                if (z) {
                    iLIZJ = C1621630sBy.LIZJ(70.0f);
                } else {
                    iLIZJ = C1621630sBy.LIZJ(68.0f);
                }
                int iLIZJ2 = C1621630sBy.LIZJ(44.0f);
                if (parent.getChildAdapterPosition(view) != 0) {
                    i = (int) ((((measuredWidth - (iLIZJ2 * 5.5d)) - ((iLIZJ - iLIZJ2) / 2)) / 5) - (r6 * 2));
                } else {
                    i = 0;
                }
                outRect.left = i;
            }
        });
    }
}
