package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.concurrent.ConcurrentSkipListMap;

/* renamed from: X.147D, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147D implements AnonymousClass1475 {
    public final ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> a = new ConcurrentSkipListMap<>();
    public Integer b;
    public Integer c;
    public int d;

    public final void LIZ(String str) {
        AnonymousClass1471.LIZ(this, null);
    }

    public final void LIZIZ(String str) {
        Msg msg;
        if (C148D.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cmdType:");
            sb.append(-2);
            IMLog.i("MsgLogger", StringBuilderCache.release(sb));
        }
        C147S c147s = AnonymousClass1477.e;
        if (c147s != null && (msg = (Msg) c147s.LIZ(Msg.class)) != null) {
            msg.setCmd(-2);
            msg.getAweIdSortedMap().putAll(this.a);
            msg.setType(this.b);
            msg.setData(str);
            C147C c147c = AnonymousClass1477.f;
            if (c147c != null) {
                c147c.LIZ(msg);
            }
        }
        C147P.LIZJ(this, "notifyChange");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C202549147c r26) {
        /*
            Method dump skipped, instructions count: 559
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C147D.LIZJ(X.147c):void");
    }
}
