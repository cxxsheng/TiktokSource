package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.ReplayCommentPresenter;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuSendWidget;
import com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1727206ip implements InterfaceC1727406ir {
    public final /* synthetic */ ReplayDanmakuSendWidget LIZ;

    public C1727206ip(ReplayDanmakuSendWidget replayDanmakuSendWidget) {
        this.LIZ = replayDanmakuSendWidget;
    }

    @Override // X.InterfaceC1727406ir
    public final void LIZ(C1726806il newAttrs) {
        Intrinsics.checkNotNullParameter(newAttrs, "newAttrs");
        ReplayDanmakuSendWidget replayDanmakuSendWidget = this.LIZ;
        replayDanmakuSendWidget.d.getClass();
        replayDanmakuSendWidget.c = null;
        replayDanmakuSendWidget.d = newAttrs;
        C1724406iN.LJ(replayDanmakuSendWidget.dataCenter);
    }

    @Override // X.InterfaceC1727406ir
    public final void onSendMessage(String str, Map map) {
        ReplayCommentPresenter replayCommentPresenter;
        ReplayDanmakuSendWidget replayDanmakuSendWidget = this.LIZ;
        if (str == null) {
            str = "";
        }
        replayDanmakuSendWidget.getClass();
        if (!C1696306dq.LIZ().isLogin()) {
            C1696306dq.LIZ().LIZLLL(replayDanmakuSendWidget.context, C1621630sBy.LJJIII(R.string.__res_0x7f11ad97), "comment_live", null, null, null, -1).compose(replayDanmakuSendWidget.getAutoUnbindTransformer()).subscribe(new LiveEmptyObserver());
            return;
        }
        if (C1696306dq.LIZ().LJIILIIL() || (replayCommentPresenter = replayDanmakuSendWidget.a) == null) {
            return;
        }
        SendReplayTextEvent.Sender sender = SendReplayTextEvent.Sender.CommentWidget;
        String str2 = replayDanmakuSendWidget.b;
        replayDanmakuSendWidget.d.getClass();
        if (sender == null) {
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("live.intent.extra.ENTER_LIVE_SOURCE", str2);
        if (map != null) {
            Object obj = ((HashMap) map).get("emoji_count");
            if (obj instanceof Integer) {
                map2.put("liveEmojiCountInt", obj);
            }
        }
        map2.put("vs_welcome_comment", Boolean.FALSE);
        SendReplayTextEvent sendReplayTextEvent = new SendReplayTextEvent();
        sendReplayTextEvent.LIZ = str;
        sendReplayTextEvent.LIZIZ = sender;
        sendReplayTextEvent.LIZJ = map2;
        replayCommentPresenter.LJII(sendReplayTextEvent);
    }
}
