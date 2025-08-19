package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.sync.msg.bean.Msg;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.concurrent.ConcurrentSkipListMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147B, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C147B {
    public InterfaceC202552147f LIZ;
    public BizMsgSynchronizer LIZIZ;
    public C147C LIZJ;

    public void LIZ() {
    }

    public void LIZIZ() {
    }

    public Msg LIZJ(boolean z, C202558147l c202558147l) {
        return null;
    }

    public final void LJI(C202558147l c202558147l) {
        LJFF(true, c202558147l);
        LIZ();
    }

    public final Pair<Integer, String> LIZLLL(Integer num) {
        Aweme awemeLIZ;
        if (num == null) {
            return null;
        }
        num.intValue();
        InterfaceC202552147f interfaceC202552147f = this.LIZ;
        if (interfaceC202552147f != null && (awemeLIZ = interfaceC202552147f.LIZ(num)) != null) {
            int awemeType = awemeLIZ.getAwemeType();
            String aid = awemeLIZ.getAid();
            if (aid == null) {
                aid = "";
            }
            return new Pair<>(Integer.valueOf(awemeType), aid);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAweIdByIndex() curAweme is null, index=");
        sb.append(num);
        sb.append(' ');
        C147P.LIZJ(this, StringBuilderCache.release(sb));
        return null;
    }

    public static Integer LJ(Integer num, String str) {
        C147D c147d;
        ConcurrentSkipListMap<Integer, FeedShareAwemeSimpleInfo> concurrentSkipListMap;
        String string;
        Long aweme_id;
        if (AnonymousClass1477.a.LJII() && (c147d = AnonymousClass1477.h) != null && (concurrentSkipListMap = c147d.a) != null) {
            Iterator it = ((NavigableSet) concurrentSkipListMap.keySet()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Integer num2 = (Integer) it.next();
                FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo = concurrentSkipListMap.get(num2);
                if (feedShareAwemeSimpleInfo != null && (aweme_id = feedShareAwemeSimpleInfo.getAweme_id()) != null) {
                    string = aweme_id.toString();
                } else {
                    string = null;
                }
                if (Intrinsics.areEqual(string, str)) {
                    return num2;
                }
            }
        }
        return num;
    }

    public final void LJFF(boolean z, C202558147l c202558147l) {
        boolean zLJI;
        Boolean bool;
        Msg msgLIZJ = LIZJ(z, c202558147l);
        if (msgLIZJ != null) {
            Boolean bool2 = null;
            if (C147Q.LIZJ != null && !C147Q.LIZIZ) {
                if (c202558147l != null && (bool = c202558147l.LIZIZ) != null) {
                    if (bool.booleanValue()) {
                        msgLIZJ.setVideoUpdateTs(Long.valueOf(C147Q.LIZIZ()));
                    }
                    msgLIZJ.setOperateTs(Long.valueOf(C147Q.LIZIZ()));
                }
                Msg msg = new Msg();
                msg.update(C147Q.LIZJ);
                C147Q.LIZJ = null;
                if (this.LIZIZ != null && BizMsgSynchronizer.LIZLLL(msg)) {
                    if (C147Q.LJI(msgLIZJ)) {
                        zLJI = C147Q.LJI(msg);
                    } else {
                        zLJI = false;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("abort LocalMsg ? = ");
                    sb.append(zLJI);
                    C147P.LIZLLL(StringBuilderCache.release(sb));
                    if (zLJI) {
                        BizMsgSynchronizer bizMsgSynchronizer = this.LIZIZ;
                        if (bizMsgSynchronizer != null && bizMsgSynchronizer.LJI()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("mark no operate because stashed net Msg = ");
                            sb2.append(msg);
                            sb2.append(" local msg = ");
                            sb2.append(msgLIZJ);
                            C147P.LIZLLL(StringBuilderCache.release(sb2));
                        }
                        if (C148D.LIZ()) {
                            IMLog.i("MsgLogger", "");
                        }
                        BizMsgSynchronizer bizMsgSynchronizer2 = this.LIZIZ;
                        if (bizMsgSynchronizer2 != null) {
                            bizMsgSynchronizer2.LJIIIZ(msg);
                            return;
                        }
                        return;
                    }
                }
                if (c202558147l != null) {
                    bool2 = c202558147l.LIZIZ;
                }
                LJII(bool2, msgLIZJ, z);
                return;
            }
            if (c202558147l != null) {
                bool2 = c202558147l.LIZIZ;
            }
            LJII(bool2, msgLIZJ, z);
        }
    }

    public C147B(BizMsgSynchronizer bizMsgSynchronizer, InterfaceC202552147f interfaceC202552147f, C147C c147c) {
        this.LIZ = interfaceC202552147f;
        this.LIZJ = c147c;
        this.LIZIZ = bizMsgSynchronizer;
    }

    public final void LJII(Boolean bool, Msg msg, boolean z) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C147Q.LJ(C147Q.LIZIZ());
        }
        if (z) {
            C147Q.LJFF(C147Q.LIZIZ());
        }
        C147C c147c = this.LIZJ;
        if (c147c != null) {
            c147c.LIZLLL(msg);
        }
    }
}
