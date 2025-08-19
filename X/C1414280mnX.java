package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1414280mnX extends AbstractC1409600mfz<C1414290mnY, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
        long j;
        C1414290mnY params = (C1414290mnY) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = params.LIZ();
        if (strLIZ != null && strLIZ.length() != 0) {
            try {
                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                String strLIZJ = params.LIZJ();
                C1484910odS c1484910odS = new C1484910odS();
                c1484910odS.LIZLLL(params.LIZLLL());
                String strLIZ2 = params.LIZ();
                if (strLIZ2 != null) {
                    j = Long.parseLong(strLIZ2);
                } else {
                    j = 0;
                }
                iLiveDouPlusService.sendThirdTrack(strLIZJ, c1484910odS, Long.valueOf(j), params.LIZIZ());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.sen59", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
