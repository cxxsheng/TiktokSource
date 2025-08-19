package X;

import android.os.SystemClock;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CMS, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CMS {
    public final LinkPkUserInfoCenter LIZ;
    public final C0CMT LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public long LJ;

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportSeeGuestConnectionDuration: showStartTime=");
        sb.append(this.LJ);
        ALogger.i("LinkInfoReportHelper", StringBuilderCache.release(sb));
        if (this.LJ > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("reportSeeGuestConnectionDuration: livesdk_audience_guest_connection_duration, duration=");
            sb2.append(jElapsedRealtime);
            sb2.append(" ms");
            ALogger.i("LinkInfoReportHelper", StringBuilderCache.release(sb2));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C297250BeC.LJIIL(linkedHashMap);
            C297250BeC.LJIIIZ(1, linkedHashMap);
            linkedHashMap.put("duration", String.valueOf(jElapsedRealtime));
            C297250BeC.LJIILIIL(1, linkedHashMap);
            C2359291HGy.LIZLLL().sendLog("livesdk_audience_guest_connection_duration", linkedHashMap, Room.class, C274780Aj3.class);
            this.LJ = 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0AZ8, X.0CMT] */
    public C0CMS(LinkPkUserInfoCenter userCenter) {
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        this.LIZ = userCenter;
        ?? r0 = new C316770CNc() { // from class: X.0CMT
            @Override // X.C316770CNc, X.C0AZ8
            public final void LJIIJ(List<? extends LinkPlayerInfo> list) {
                super.LJIIJ(list);
                if (list != null) {
                    C0CMS c0cms = this.a;
                    if (!c0cms.LIZLLL) {
                        int iLIZJ = c0cms.LIZ.LIZJ();
                        int i = c0cms.LIZJ;
                        if (i == 0) {
                            if (iLIZJ > 0) {
                                ALogger.i("LinkInfoReportHelper", "reportSeeGuestShow: livesdk_audience_guest_connection_show");
                                c0cms.LJ = SystemClock.elapsedRealtime();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                C297250BeC.LJIIL(linkedHashMap);
                                C297250BeC.LJIIIZ(1, linkedHashMap);
                                C297250BeC.LJIILIIL(1, linkedHashMap);
                                C2359291HGy.LIZLLL().sendLog("livesdk_audience_guest_connection_show", linkedHashMap, Room.class, C274780Aj3.class);
                            }
                        } else if (i > 0 && iLIZJ == 0) {
                            c0cms.LIZ();
                        }
                        c0cms.LIZJ = iLIZJ;
                    }
                }
            }
        };
        this.LIZIZ = r0;
        userCenter.LIZ(r0);
    }
}
