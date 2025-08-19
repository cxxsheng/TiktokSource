package Y;

import X.C0Y4L;
import X.C941620aVB;
import X.C943040aXT;
import X.C943070aXW;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.vs.VsVideoDurationWindowCardMobEvent;
import com.ss.android.ugc.aweme.xsearch.livereplay.LiveReplayVideoDurationV2WindowCardMobEvent;
import com.ss.android.ugc.aweme.xsearch.livereplay.LiveReplayVideoDurationWindowCardMobEvent;
import com.ss.ugc.aweme.DcmInfo;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes16.dex */
public class ACallableS15S0100100_22 implements Callable {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS15S0100100_22 aCallableS15S0100100_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        C943040aXT c943040aXT = (C943040aXT) aCallableS15S0100100_22.l0;
        ItemMobParam itemMobParam = c943040aXT.a.g;
        if (itemMobParam != null) {
            long j = aCallableS15S0100100_22.j1;
            VsVideoDurationWindowCardMobEvent vsVideoDurationWindowCardMobEvent = new VsVideoDurationWindowCardMobEvent(itemMobParam);
            vsVideoDurationWindowCardMobEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            VsVideoDurationWindowCardMobEvent vsVideoDurationWindowCardMobEvent2 = vsVideoDurationWindowCardMobEvent;
            vsVideoDurationWindowCardMobEvent2.LJJJLIIL(j);
            Aweme aweme = c943040aXT.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            vsVideoDurationWindowCardMobEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943040aXT.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    vsVideoDurationWindowCardMobEvent2.LIZLLL(key, string);
                }
            }
            vsVideoDurationWindowCardMobEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS15S0100100_22 aCallableS15S0100100_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        C943070aXW c943070aXW = (C943070aXW) aCallableS15S0100100_22.l0;
        ItemMobParam itemMobParam = c943070aXW.a.g;
        if (itemMobParam != null) {
            long j = aCallableS15S0100100_22.j1;
            LiveReplayVideoDurationWindowCardMobEvent liveReplayVideoDurationWindowCardMobEvent = new LiveReplayVideoDurationWindowCardMobEvent(itemMobParam);
            liveReplayVideoDurationWindowCardMobEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            liveReplayVideoDurationWindowCardMobEvent.appendExtraParams(C941620aVB.LJFF(c943070aXW.a.f));
            LiveReplayVideoDurationWindowCardMobEvent liveReplayVideoDurationWindowCardMobEvent2 = liveReplayVideoDurationWindowCardMobEvent;
            liveReplayVideoDurationWindowCardMobEvent2.LJJJLIIL(j);
            Aweme aweme = c943070aXW.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            liveReplayVideoDurationWindowCardMobEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943070aXW.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    liveReplayVideoDurationWindowCardMobEvent2.LIZLLL(key, string);
                }
            }
            liveReplayVideoDurationWindowCardMobEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS15S0100100_22 aCallableS15S0100100_22) {
        DcmInfo dcmInfo;
        Map<String, Object> mapLIZ;
        String string;
        C943070aXW c943070aXW = (C943070aXW) aCallableS15S0100100_22.l0;
        ItemMobParam itemMobParam = c943070aXW.a.g;
        if (itemMobParam != null) {
            long j = aCallableS15S0100100_22.j1;
            LiveReplayVideoDurationV2WindowCardMobEvent liveReplayVideoDurationV2WindowCardMobEvent = new LiveReplayVideoDurationV2WindowCardMobEvent(itemMobParam);
            liveReplayVideoDurationV2WindowCardMobEvent.appendExtraParams(itemMobParam.LJJIIJZLJL);
            liveReplayVideoDurationV2WindowCardMobEvent.appendExtraParams(C941620aVB.LJFF(c943070aXW.a.f));
            LiveReplayVideoDurationV2WindowCardMobEvent liveReplayVideoDurationV2WindowCardMobEvent2 = liveReplayVideoDurationV2WindowCardMobEvent;
            liveReplayVideoDurationV2WindowCardMobEvent2.LJJJLIIL(j);
            Aweme aweme = c943070aXW.a.f;
            if (aweme != null) {
                dcmInfo = aweme.getDcmInfo();
            } else {
                dcmInfo = null;
            }
            liveReplayVideoDurationV2WindowCardMobEvent2.LJJIJ(dcmInfo, false);
            C0Y4L c0y4l = c943070aXW.a.o;
            if (c0y4l != null && (mapLIZ = c0y4l.LIZ()) != null) {
                for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        string = value.toString();
                    } else {
                        string = null;
                    }
                    liveReplayVideoDurationV2WindowCardMobEvent2.LIZLLL(key, string);
                }
            }
            liveReplayVideoDurationV2WindowCardMobEvent2.post();
        }
        return Unit.INSTANCE;
    }

    public ACallableS15S0100100_22(Object obj, long j, int i) {
        this.$t = i;
        this.l0 = obj;
        this.j1 = j;
    }
}
