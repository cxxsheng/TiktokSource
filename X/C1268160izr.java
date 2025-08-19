package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.ICommonParams;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0izr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268160izr implements ICommonParams {
    public static boolean LIZIZ;
    public final Context LIZ;

    @Override // com.bytedance.crash.ICommonParams
    public final long getUserId() {
        return 0L;
    }

    @Override // com.bytedance.crash.ICommonParams
    public final List<String> getPatchInfo() {
        return new ArrayList();
    }

    @Override // com.bytedance.crash.ICommonParams
    public final String getSessionId() {
        if (LIZIZ) {
            try {
                AbstractC1633080sUR<C790930Utc> abstractC1633080sUR = C21684219mv.LIZ;
                return C21684219mv.LIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.cra1", "gsesid", "java/lang/Throwable", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    @Override // com.bytedance.crash.ICommonParams
    public final String getDeviceId() {
        String strLIZLLL;
        try {
            strLIZLLL = DeviceRegisterManager.getDeviceId();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.cra1", "gdevid", "java/lang/Throwable", ProfileManager.VERSION);
            strLIZLLL = "";
        }
        try {
            if (TextUtils.isEmpty(strLIZLLL)) {
                strLIZLLL = new C443680HLf(this.LIZ).LIZLLL("", "");
                return strLIZLLL;
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.le.ta.cr.cra1", "gdevid", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return strLIZLLL;
    }

    @Override // com.bytedance.crash.ICommonParams
    public final Map<String, Integer> getPluginInfo() {
        List<String> installedPackageNames;
        if (LIZIZ) {
            try {
                HashMap map = new HashMap();
                IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
                if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkInitialized(false) && (installedPackageNames = iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledPackageNames()) != null && !installedPackageNames.isEmpty()) {
                    for (String str : installedPackageNames) {
                        map.put(str, Integer.valueOf(iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersion(str)));
                    }
                }
                return map;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.cr.cra1", "gplui", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca A[Catch: all -> 0x00d3, TRY_LEAVE, TryCatch #1 {all -> 0x00d3, blocks: (B:18:0x0085, B:20:0x0091, B:23:0x009c, B:25:0x00a2, B:28:0x00ad, B:30:0x00b3, B:32:0x00c1, B:33:0x00ca), top: B:45:0x0085, outer: #0 }] */
    @Override // com.bytedance.crash.ICommonParams
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> getCommonParams() {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1268160izr.getCommonParams():java.util.Map");
    }

    public C1268160izr(Context context) {
        this.LIZ = context;
    }
}
