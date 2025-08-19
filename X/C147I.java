package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.feedliveshare.api.model.Channel;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147I, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C147I {
    public C147I LIZ;
    public C202549147c LIZIZ;
    public C148W LIZJ;

    public abstract Integer LIZ();

    public void LIZJ(C202549147c c202549147c) {
        C147C c147c;
        if (C148D.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrapper:");
            sb.append(c202549147c);
            IMLog.i("MsgLogger", StringBuilderCache.release(sb));
        }
        if (c202549147c != null) {
            InterfaceC202573148a interfaceC202573148a = c202549147c.e;
            if (interfaceC202573148a != null) {
                if (interfaceC202573148a.LIZ()) {
                    AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                    C147D c147d = AnonymousClass1477.h;
                    if (c147d != null) {
                        c147d.LIZJ(c202549147c);
                    }
                }
                if (c202549147c == null) {
                    return;
                }
            }
            Msg msg = c202549147c.c;
            if (msg != null && (c147c = AnonymousClass1477.f) != null) {
                c147c.LIZ(msg);
            }
        }
    }

    public Boolean LJ(C202549147c c202549147c) {
        Integer cmd;
        Msg msg;
        Msg msg2;
        Integer numLIZ = LIZ();
        Integer cmd2 = null;
        if (c202549147c != null && (msg2 = c202549147c.b) != null) {
            cmd = msg2.getCmd();
        } else {
            cmd = null;
        }
        if (!Intrinsics.areEqual(cmd, numLIZ)) {
            C202549147c c202549147c2 = this.LIZIZ;
            if (c202549147c2 != null && (msg = c202549147c2.c) != null) {
                cmd2 = msg.getCmd();
            }
            if (!Intrinsics.areEqual(cmd2, numLIZ)) {
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    public final void LIZIZ(C202549147c c202549147c) {
        Integer num;
        this.LIZIZ = c202549147c;
        if (Intrinsics.areEqual(LJ(c202549147c), Boolean.TRUE)) {
            if (C148D.LIZ()) {
                IMLog.i("MsgLogger", "intercept is true, handle it.");
            }
            if (c202549147c != null) {
                Integer num2 = c202549147c.d;
                if ((num2 != null && num2.intValue() == 1) || ((num = c202549147c.d) != null && num.intValue() == 3)) {
                    LIZLLL(c202549147c);
                    return;
                }
                Integer num3 = c202549147c.d;
                if (num3 == null || num3.intValue() != 2) {
                    return;
                }
                LIZJ(c202549147c);
                return;
            }
            return;
        }
        if (C148D.LIZ()) {
            IMLog.i("MsgLogger", "intercept is false, doNext.");
        }
        C147I c147i = this.LIZ;
        if (c147i != null) {
            c147i.LIZIZ(this.LIZIZ);
        }
    }

    public void LIZLLL(C202549147c c202549147c) {
        Msg msg;
        Integer cmd;
        Msg msg2;
        String json;
        String str;
        if (C148D.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("wrapper:");
            sb.append(c202549147c);
            IMLog.i("MsgLogger", StringBuilderCache.release(sb));
        }
        if (c202549147c != null) {
            Integer num = c202549147c.d;
            if ((num == null || num.intValue() != 3) && (msg = c202549147c.b) != null && (cmd = msg.getCmd()) != null && cmd.intValue() > 0) {
                AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
                C148U c148u = AnonymousClass1477.i;
                Channel channel = null;
                if (c202549147c != null) {
                    msg2 = c202549147c.b;
                } else {
                    msg2 = null;
                }
                if (c148u.a == null) {
                    c148u.a = new GsonBuilder().create();
                }
                Gson gson = c148u.a;
                if (gson != null) {
                    json = GsonProtectorUtils.toJson(gson, msg2);
                } else {
                    json = null;
                }
                if (c202549147c != null && (str = c202549147c.f) != null) {
                    String strLIZLLL = AnonymousClass1477.LIZLLL();
                    Msg msg3 = c202549147c.b;
                    if (msg3 != null) {
                        channel = msg3.getChannel();
                    }
                    if (C148D.LIZ()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("scene:");
                        sb2.append(strLIZLLL);
                        sb2.append(", sessionId:");
                        sb2.append(str);
                        sb2.append(", channel:");
                        sb2.append(channel);
                        sb2.append(", raw: ");
                        sb2.append(json);
                        IMLog.i("MsgLogger", StringBuilderCache.release(sb2));
                    }
                    if (this.LIZJ == null) {
                        this.LIZJ = FeedLiveShareServiceImpl.LJIIL().getMessageService();
                    }
                    C148W c148w = this.LIZJ;
                    if (c148w != null) {
                        c148w.LIZIZ(strLIZLLL, str, channel, json);
                    }
                }
            }
        }
    }
}
