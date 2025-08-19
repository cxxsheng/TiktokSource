package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.DownloadListManager;
import com.bytedance.android.gamecp.business.download.multichannel.LaunchType;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostContext;
import com.bytedance.android.gamecp.host_api.service.IHostService;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11S0, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11S0 {
    public static final C11S0 LIZ = new C11S0();
    public static final ConcurrentHashMap<String, C11S1> LIZIZ = new ConcurrentHashMap<>();

    public final void LIZIZ(JSONObject jSONObject) {
        String str;
        Map.Entry<String, C11S1> next;
        LaunchType launchType;
        IHostContext hostContext;
        Context appContext;
        PackageManager packageManager;
        ConcurrentHashMap<String, C11S1> concurrentHashMap = LIZIZ;
        if (concurrentHashMap.isEmpty()) {
            return;
        }
        String strOptString = jSONObject.optString(Constants.PACKAGE_NAME);
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        Intrinsics.checkNotNull(strOptString);
        Iterator<Map.Entry<String, C11S1>> it = concurrentHashMap.entrySet().iterator();
        do {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                C11S1 value = next.getValue();
                if (value != null) {
                    str = value.LIZ;
                }
            } else {
                return;
            }
        } while (!Intrinsics.areEqual(str, strOptString));
        C11S1 value2 = next.getValue();
        if (value2 != null) {
            String strOptString2 = jSONObject.optString("deeplink_schema");
            if (jSONObject.optInt("applink_scene", 1) != 2 || TextUtils.isEmpty(strOptString2)) {
                launchType = LaunchType.NO_SCHEMA;
            } else {
                Uri uri = Uri.parse(strOptString2);
                Intent intent = new Intent();
                intent.setData(uri);
                IHostService hostService = HostProxy.getHostService();
                if (hostService != null && (hostContext = hostService.getHostContext()) != null && (appContext = hostContext.getAppContext()) != null && (packageManager = appContext.getPackageManager()) != null && packageManager.resolveActivity(intent, 0) != null) {
                    launchType = LaunchType.SCHEMA_SCHEMA;
                } else {
                    launchType = LaunchType.SCHEMA_PACKAGE;
                }
            }
            onOpenEvent(value2.LIZIZ, value2.LIZ, launchType);
        }
    }

    public final void onJumpInstallEvent(String taskGroup, int i) {
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        if (i == 0) {
            GameCPLogger.LIZJ("DownloadClickResult", "onJumpInstallEvent");
            LIZ(LIZIZ.remove(taskGroup), null, "install", null);
        }
    }

    public static void LIZJ(String taskGroup, C11S1 reportParams) {
        int i;
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        Intrinsics.checkNotNullParameter(reportParams, "reportParams");
        AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
        C19545211Sd c19545211SdLIZJ = DownloadListManager.LIZJ(taskGroup);
        if (c19545211SdLIZJ == null || (i = c19545211SdLIZJ.LJJZZIII) == 0 || i == 7 || i == 6 || i == 3 || i == 12 || i == 13) {
            LIZIZ.put(taskGroup, reportParams);
        }
    }

    public final void onOpenEvent(String taskGroup, String packageName, LaunchType launchType) {
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        GameCPLogger.LIZJ("DownloadClickResult", "onOpenEvent");
        LIZ(LIZIZ.remove(taskGroup), packageName, "launch", launchType);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02bb A[Catch: all -> 0x02e5, TryCatch #0 {all -> 0x02e5, blocks: (B:85:0x0261, B:87:0x026a, B:88:0x026c, B:92:0x027b, B:94:0x0280, B:95:0x0287, B:97:0x028b, B:98:0x028f, B:100:0x0295, B:102:0x02a6, B:108:0x02b1, B:109:0x02b5, B:111:0x02bb, B:112:0x02c7, B:114:0x02cf, B:115:0x02d8), top: B:120:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02cf A[Catch: all -> 0x02e5, TryCatch #0 {all -> 0x02e5, blocks: (B:85:0x0261, B:87:0x026a, B:88:0x026c, B:92:0x027b, B:94:0x0280, B:95:0x0287, B:97:0x028b, B:98:0x028f, B:100:0x0295, B:102:0x02a6, B:108:0x02b1, B:109:0x02b5, B:111:0x02bb, B:112:0x02c7, B:114:0x02cf, B:115:0x02d8), top: B:120:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fa A[Catch: all -> 0x0237, TryCatch #1 {all -> 0x0237, blocks: (B:51:0x0189, B:53:0x01cd, B:55:0x01e3, B:64:0x01f5, B:66:0x01fa, B:67:0x0209, B:69:0x020f, B:72:0x021f, B:73:0x0228, B:74:0x0231), top: B:122:0x0189 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x026a A[Catch: all -> 0x02e5, TryCatch #0 {all -> 0x02e5, blocks: (B:85:0x0261, B:87:0x026a, B:88:0x026c, B:92:0x027b, B:94:0x0280, B:95:0x0287, B:97:0x028b, B:98:0x028f, B:100:0x0295, B:102:0x02a6, B:108:0x02b1, B:109:0x02b5, B:111:0x02bb, B:112:0x02c7, B:114:0x02cf, B:115:0x02d8), top: B:120:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0280 A[Catch: all -> 0x02e5, TryCatch #0 {all -> 0x02e5, blocks: (B:85:0x0261, B:87:0x026a, B:88:0x026c, B:92:0x027b, B:94:0x0280, B:95:0x0287, B:97:0x028b, B:98:0x028f, B:100:0x0295, B:102:0x02a6, B:108:0x02b1, B:109:0x02b5, B:111:0x02bb, B:112:0x02c7, B:114:0x02cf, B:115:0x02d8), top: B:120:0x0261 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x028b A[Catch: all -> 0x02e5, TryCatch #0 {all -> 0x02e5, blocks: (B:85:0x0261, B:87:0x026a, B:88:0x026c, B:92:0x027b, B:94:0x0280, B:95:0x0287, B:97:0x028b, B:98:0x028f, B:100:0x0295, B:102:0x02a6, B:108:0x02b1, B:109:0x02b5, B:111:0x02bb, B:112:0x02c7, B:114:0x02cf, B:115:0x02d8), top: B:120:0x0261 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.C11S1 r22, java.lang.String r23, java.lang.String r24, com.bytedance.android.gamecp.business.download.multichannel.LaunchType r25) {
        /*
            Method dump skipped, instructions count: 768
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11S0.LIZ(X.11S1, java.lang.String, java.lang.String, com.bytedance.android.gamecp.business.download.multichannel.LaunchType):void");
    }
}
