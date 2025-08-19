package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0rML, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final /* synthetic */ class C1589620rML implements InterfaceC1589990rMw {
    public final /* synthetic */ C1589580rMH LIZ;

    public /* synthetic */ C1589620rML(C1589580rMH c1589580rMH) {
        this.LIZ = c1589580rMH;
    }

    public final void LIZ(List list) {
        C1589580rMH c1589580rMH = this.LIZ;
        c1589580rMH.S = false;
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            try {
                if (((ArrayList) c1589580rMH.d).size() + arrayList.size() > 200) {
                    list = arrayList.subList(0, Math.max(CameraPositionSearchWaitTime.DEFAULT - ((ArrayList) c1589580rMH.d).size(), 0));
                    c1589580rMH.v = true;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC1587520rIx<?> abstractC1587520rIxLJI = C1587660rJB.LJI((IBaseLiveMessage) it.next(), c1589580rMH.LJJJJZI().LJIIL, c1589580rMH.c);
                    if (abstractC1587520rIxLJI != null) {
                        abstractC1587520rIxLJI.LJI = true;
                        if (!c1589580rMH.LJJLIIIJJIZ(abstractC1587520rIxLJI)) {
                            ((ArrayList) c1589580rMH.d).add(0, abstractC1587520rIxLJI);
                            InterfaceC1589810rMe interfaceC1589810rMeLJJJLIIL = c1589580rMH.getViewInterface();
                            if (interfaceC1589810rMeLJJJLIIL != null) {
                                interfaceC1589810rMeLJJJLIIL.dP(0, 1, 0L);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pre.tra65", "lambda$loadMore$12", "java/lang/Exception", ProfileManager.VERSION);
                c1589580rMH.v = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load more error,");
                sb.append(list.size());
                sb.append("/");
                sb.append(((ArrayList) c1589580rMH.d).size());
                ALogger.e("HISTORY_COMMENT_TAG", StringBuilderCache.release(sb));
            }
            HashMap map = new HashMap();
            map.put("comment_send_num", String.valueOf(list.size()));
            MiddlewareLiveLogger.inst().sendLog("livesdk_history_comment_load", map, new C274780Aj3(), IRoom.class);
        }
    }
}
