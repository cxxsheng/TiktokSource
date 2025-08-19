package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934510aJi {
    public static C18U6 LIZ(InterfaceC1569450qpo interfaceC1569450qpo, boolean z, boolean z2) {
        String strLIZ;
        List list;
        if (interfaceC1569450qpo == null) {
            return new C18U6(false, null, null, null, null, null, null, z, z2);
        }
        C21332718Tq.LIZJ = interfaceC1569450qpo.LJJI();
        C21332718Tq.LIZLLL = interfaceC1569450qpo;
        boolean zLJJII = interfaceC1569450qpo.LJJII();
        String strLJJI = interfaceC1569450qpo.LJJI();
        if (strLJJI != null && strLJJI.length() != 0) {
            strLIZ = interfaceC1569450qpo.LJJI();
        } else {
            strLIZ = interfaceC1569450qpo.LIZ();
        }
        C18U6 c18u6 = new C18U6(zLJJII, strLIZ, interfaceC1569450qpo.LJJI(), interfaceC1569450qpo.getLogExtra(), Long.valueOf(interfaceC1569450qpo.getId()), Integer.valueOf(interfaceC1569450qpo.LJIIIZ()), Integer.valueOf(interfaceC1569450qpo.LIZJ()), z, z2);
        if (C304500zw.LIZ() > 0) {
            if (interfaceC1569450qpo.LIZJ() == 0) {
                JSONObject jSONObjectLJJIIZ = interfaceC1569450qpo.LJJIIZ();
                if (jSONObjectLJJIIZ != null) {
                    try {
                        AwemeSplashInfo.LiveTimeInfo[] liveTimeInfoArr = (AwemeSplashInfo.LiveTimeInfo[]) C09E0.LIZ().fromJson(JSONObjectProtectorUtils.getString(jSONObjectLJJIIZ, "live_time_period"), AwemeSplashInfo.LiveTimeInfo[].class);
                        Object obj = null;
                        if (liveTimeInfoArr != null) {
                            list = ArraysKt___ArraysKt.toList(liveTimeInfoArr);
                        } else {
                            list = null;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                AwemeSplashInfo.LiveTimeInfo liveTimeInfo = (AwemeSplashInfo.LiveTimeInfo) next;
                                if (jCurrentTimeMillis >= liveTimeInfo.getStart() && jCurrentTimeMillis <= liveTimeInfo.getEnd()) {
                                    obj = next;
                                    break;
                                }
                            }
                            if (((AwemeSplashInfo.LiveTimeInfo) obj) != null) {
                                c18u6.LJIILJJIL = Long.valueOf(JSONObjectProtectorUtils.getLong(jSONObjectLJJIIZ, "live_user_id"));
                                c18u6.LJIILLIIL = interfaceC1569450qpo;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.com1.spl.co.be.spl57", "aplivi", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                    c18u6.LJIILL = true;
                    return c18u6;
                }
            } else if (interfaceC1569450qpo.LIZJ() == 1) {
                C490401op c490401op = C490401op.LJ;
                String strLJJI2 = interfaceC1569450qpo.LJJI();
                Intrinsics.checkNotNullExpressionValue(strLJJI2, "getSplashAdId(...)");
                C490501oq c490501oqLIZJ = c490401op.LIZJ(strLJJI2);
                if (c490501oqLIZJ != null) {
                    if (c490501oqLIZJ.LIZ()) {
                        c18u6.LJIILJJIL = Long.valueOf(c490501oqLIZJ.LIZ);
                        c18u6.LJIILLIIL = interfaceC1569450qpo;
                    }
                    c18u6.LJIILL = true;
                }
            }
        }
        return c18u6;
    }
}
