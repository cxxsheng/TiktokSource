package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.client.RefreshStrangerSource;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.sdk.abtest.AbTestSessionFoldExp;
import com.ss.android.ugc.aweme.im.sdk.core.FoldManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper;
import com.ss.android.ugc.aweme.im.sdk.service.ImServiceProvider;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0yOH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859900yOH implements InterfaceC20461314vA {
    static {
        new C1859900yOH();
    }

    @Override // X.InterfaceC20461314vA
    public final String LIZLLL() {
        if (((C1856850yJM) ImServiceProvider.LJIJJ.getValue()).LIZJ()) {
            return ProfileManager.VERSION;
        }
        return null;
    }

    @Override // X.InterfaceC20461314vA
    public final void LJII() {
        C1859830yOA c1859830yOALJIIIIZZ = C1859830yOA.LJIIIIZZ();
        c1859830yOALJIIIIZZ.getClass();
        if (AbTestSessionFoldExp.LIZIZ) {
            FoldManager foldManager = c1859830yOALJIIIIZZ.h;
            foldManager.getClass();
            IMLog.i("FoldManager", "notice session init");
            foldManager.LIZIZ = true;
        }
    }

    @Override // X.InterfaceC20461314vA
    public final boolean LJFF(long j) {
        return DemoteExpiredSessionHelper.LIZIZ(j * 1000);
    }

    @Override // X.InterfaceC20461314vA
    public final void LIZ(String str) {
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("ImNoticeService_deleteGeneralNoticeSession", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJFF(str, traceLog);
    }

    @Override // X.InterfaceC20461314vA
    public final void LIZJ(AbstractC1867550yac abstractC1867550yac) {
        if (abstractC1867550yac != null) {
            String strLJIIZILJ = abstractC1867550yac.LJIIZILJ();
            TraceLog traceLog = new TraceLog(System.currentTimeMillis());
            traceLog.LIZIZ("ImNoticeService_deleteNoticeSession", true);
            C1859830yOA.LJIIIIZZ().getClass();
            C1859830yOA.LJFF(strLJIIZILJ, traceLog);
        }
    }

    @Override // X.InterfaceC20461314vA
    public final AbstractC1861480yQp LJ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        C1859830yOA.LJIIIIZZ().getClass();
        return C1859830yOA.LJII(id);
    }

    @Override // X.InterfaceC20461314vA
    public final void LJI(AbstractC1861480yQp data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("ImNoticeService_updateNoticeSessionInteract", true);
        C1859830yOA.LJIIIIZZ().getClass();
        C1859830yOA.LJIIL(data, traceLog);
    }

    @Override // X.InterfaceC20461314vA
    public final void LIZIZ(int i) {
        int i2 = C1754050vdY.LJ().LIZ.getInt("last_msghelper_unread_count", 0);
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        c1754050vdYLJ.LIZ.storeInt("last_msghelper_unread_count", RangesKt___RangesKt.coerceAtLeast(i2 - i, 0));
        C1859830yOA.LJIIIIZZ().g.LIZJ.sendEmptyMessage(1);
    }

    @Override // X.InterfaceC20461314vA
    public final void LJIIIIZZ(int i) {
        if (i != 1) {
            if (i != 3) {
                if (i == 4) {
                    EventBus.getDefault().post(new C1719270ujS());
                    return;
                }
                return;
            }
            C1860330yOy.LIZ().LIZ(RefreshStrangerSource.NOTICE_ARRIVE);
            return;
        }
        C1860330yOy.LIZ().LIZ(RefreshStrangerSource.NOTICE_ARRIVE);
    }
}
