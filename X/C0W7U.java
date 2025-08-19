package X;

import android.content.Context;
import android.widget.PopupWindow;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.ReplayMessageHandlePopup;

/* renamed from: X.0W7U, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0W7U extends PopupWindow {
    public final /* synthetic */ ReplayMessageHandlePopup LIZ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        this.LIZ.LIZ();
    }

    public static void LIZ(C0W7U c0w7u) {
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0W7U(ReplayMessageHandlePopup replayMessageHandlePopup, Context context) {
        super(context);
        this.LIZ = replayMessageHandlePopup;
    }
}
