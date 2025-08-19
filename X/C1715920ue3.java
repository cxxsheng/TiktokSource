package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.emoji.experiment.ABImAnimationSmallEmojiSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ue3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1715920ue3 extends ViewModel {
    public static final /* synthetic */ int f = 0;
    public long a;
    public long b;
    public long c;
    public long d;
    public long e;

    public final boolean Yk1(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        long lastMessageOrderIndex = 0;
        if (((Boolean) ABImAnimationSmallEmojiSettings.LIZLLL.getValue()).booleanValue()) {
            if (msg.getIndex() <= this.b) {
                return false;
            }
            if (msg.getIndex() <= this.c) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.d < PageSessionHandleDelay.DEFAULT) {
                    long j = this.e;
                    if (j == 0 || jCurrentTimeMillis - j < PageSessionHandleDelay.DEFAULT) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            if (msg.getOrderIndex() < this.a) {
                return false;
            }
            this.a = msg.getOrderIndex();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("更新newest Index: msgId=");
            sb.append(msg.getMsgId());
            sb.append(", index=");
            sb.append(msg.getIndex());
            IMLog.i(StringBuilderCache.release(sb));
            return true;
        }
        if (msg.getIndex() <= this.b) {
            return false;
        }
        if (msg.getIndex() <= this.c) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(msg.getConversationId());
            if (conversationLJII != null) {
                lastMessageOrderIndex = conversationLJII.getLastMessageOrderIndex();
            }
            if (msg.getOrderIndex() < this.a || msg.getOrderIndex() < lastMessageOrderIndex) {
                return false;
            }
            this.a = msg.getOrderIndex();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("更新newest Index: msgId=");
            sb2.append(msg.getMsgId());
            sb2.append(", index=");
            sb2.append(msg.getIndex());
            IMLog.i(StringBuilderCache.release(sb2));
            return true;
        }
        if (msg.getOrderIndex() < this.a) {
            return false;
        }
        this.a = msg.getOrderIndex();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("更新newest Index: msgId=");
        sb3.append(msg.getMsgId());
        sb3.append(", index=");
        sb3.append(msg.getIndex());
        IMLog.i(StringBuilderCache.release(sb3));
        return true;
    }

    public final int Zk1(AnimatedDrawable2 animation, Message msg) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.isSelf() || msg.getIndex() > this.c) {
            return 0;
        }
        if (msg.getIndex() <= this.b) {
            return -1;
        }
        try {
            int frameCount = animation.getFrameCount();
            long loopDurationMs = animation.getLoopDurationMs();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - this.e;
            if (j >= loopDurationMs) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("超时，不播放动画， ");
                sb.append(jCurrentTimeMillis - this.e);
                sb.append(", duration = ");
                sb.append(loopDurationMs);
                IMLog.i(StringBuilderCache.release(sb));
                return -1;
            }
            if (frameCount > 0) {
                long j2 = loopDurationMs / frameCount;
                if (j2 > 0) {
                    long j3 = j / j2;
                    if (j3 >= frameCount) {
                        return -1;
                    }
                    if (j3 <= 0) {
                        return 0;
                    }
                    return ((int) j3) - 1;
                }
            }
            return -1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.tex7.ani5", "gcufra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return -1;
        }
    }
}
