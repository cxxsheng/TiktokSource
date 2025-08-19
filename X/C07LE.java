package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.blockword.BlockWordFlowController;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07LE, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07LE extends FrameLayout implements InterfaceC1879207Hn {
    public BlockWordFlowController a;
    public boolean b;

    @Override // X.InterfaceC1879207Hn
    public final void onPageSelected() {
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        BlockWordFlowController blockWordFlowController = this.a;
        if (blockWordFlowController != null) {
            blockWordFlowController.LJIIJ();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        BlockWordFlowController blockWordFlowController = this.a;
        if (blockWordFlowController != null) {
            Intrinsics.checkNotNull(blockWordFlowController, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.roommanage.blockword.BlockWordFlowController");
        } else {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            Intrinsics.checkNotNull(roomContextLIZLLL);
            BlockWordFlowController blockWordFlowController2 = new BlockWordFlowController(this, roomContextLIZLLL.getRoom().getValue(), roomContextLIZLLL.LJJJJZI().getValue().booleanValue(), true);
            this.a = blockWordFlowController2;
            blockWordFlowController2.LJIIIZ();
            blockWordFlowController = this.a;
            Intrinsics.checkNotNull(blockWordFlowController, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.roommanage.blockword.BlockWordFlowController");
        }
        blockWordFlowController.LJIIIZ();
        if (!this.b) {
            blockWordFlowController.LJIIIIZZ();
        }
        BlockWordFlowController blockWordFlowController3 = this.a;
        if (blockWordFlowController3 == null || !blockWordFlowController3.LJIJI) {
            blockWordFlowController.LJIILIIL.LIZJ();
        }
        this.b = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07LE(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4009, this, true);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.man7.blockword.LiveRoomBlockWordView", "com_bytedance_android_livesdk_chatroom_roommanage_manage_blockword_LiveRoomBlockWordView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
