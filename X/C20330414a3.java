package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.protocal.BsyncProtocol;
import com.bytedance.sync.v4.protocal.BsyncTopic;
import com.bytedance.sync.v4.protocal.Flag;
import com.mp4parser.iso14496.part15.SyncSampleEntry;
import java.util.List;

/* renamed from: X.14a3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20330414a3 {
    public static final /* synthetic */ int LIZ = 0;

    public static Integer LIZ(BsyncProtocol bsyncProtocol) {
        if (bsyncProtocol == null) {
            return 0;
        }
        try {
            return Integer.valueOf(bsyncProtocol.topics.get(0).flag.getValue());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ut.pro27", "protocolMsgType", "java/lang/Throwable", ProfileManager.VERSION);
            return 0;
        }
    }

    public static String LIZIZ(BsyncProtocol bsyncProtocol) {
        if (bsyncProtocol == null) {
            return "";
        }
        try {
            Flag flag = bsyncProtocol.topics.get(0).flag;
            if (flag != null) {
                int i = C20330514a4.LIZ[flag.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i == 4) {
                                return "fin";
                            }
                        } else {
                            return "report";
                        }
                    } else {
                        return "poll";
                    }
                } else {
                    List<BsyncTopic> list = bsyncProtocol.topics;
                    if (list.get(list.size() - 1).flag == Flag.Poll) {
                        return "syncpoll";
                    }
                    return SyncSampleEntry.TYPE;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.ut.pro27", "protocolMsgTypeString", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return "";
    }
}
