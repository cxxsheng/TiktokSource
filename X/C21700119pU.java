package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.internal.DownloadEventType;
import com.bytedance.lynx.webview.internal.LibraryLoader;
import com.bytedance.lynx.webview.internal.LoadEventType;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* renamed from: X.19pU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21700119pU {
    public static final StringBuffer LIZ = new StringBuffer();
    public static boolean LIZIZ = false;
    public static boolean LIZJ = false;

    public static String LIZIZ() {
        int i = TTWebContext.getInstance().getSdkSharedPrefs().LIZIZ.getInt("enable_ttwebview_status", -1);
        if (i != -1) {
            if (i != 0) {
                if (i != 1) {
                    return null;
                }
                return "";
            }
            if (LIZJ) {
                return " and setting-switch is off from PreVersion";
            }
            return " and setting-switch is off";
        }
        return " and not get setting";
    }

    public static String LIZJ() {
        int iOrdinal;
        ArrayList arrayList = new ArrayList();
        try {
            for (String str : "".split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                if (str != null && !str.equals("")) {
                    for (int i = 0; i < str.length(); i++) {
                        if (str.charAt(i) > '9' || str.charAt(i) < '0') {
                            return "Failed";
                        }
                    }
                    arrayList.add(DownloadEventType.getDownloadEventType(Integer.parseInt(str)));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.DataUploadUtils", "processDownloadEventList", "java/lang/Exception", ProfileManager.VERSION);
            C21695619ol.LIZ(O.C("sendCommonEvent:", e.toString()));
        }
        if (arrayList.size() < 2) {
            return "Failed";
        }
        DownloadEventType downloadEventType = (DownloadEventType) arrayList.get(arrayList.size() - 1);
        DownloadEventType downloadEventType2 = (DownloadEventType) arrayList.get(arrayList.size() - 2);
        if (downloadEventType == null || downloadEventType2 == null) {
            return "Failed";
        }
        if (DownloadEventType.isSucessStatus(downloadEventType.name()) && DownloadEventType.isSucessStatus(downloadEventType2.name())) {
            return "Success";
        }
        if (downloadEventType == DownloadEventType.Prepare_download_end) {
            iOrdinal = downloadEventType2.ordinal();
        } else {
            iOrdinal = downloadEventType.ordinal();
        }
        try {
            new StringBuilder();
            return O.C("Not reach ", DownloadEventType.getDownloadEventTypeByIndex(iOrdinal + 1).name());
        } catch (NullPointerException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.uti.DataUploadUtils", "processDownloadEventList", "java/lang/NullPointerException", ProfileManager.VERSION);
            C21695619ol.LIZ(O.C("sendCommonEvent:", e2.toString()));
            return null;
        }
    }

    public static void LIZ(final LoadEventType loadEventType) {
        TTWebContext.LJJII(new Runnable() { // from class: X.19pV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuffer stringBuffer = C21700119pU.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(loadEventType.getStatusCode());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(StringBuilderCache.release(sb));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZLLL(String str) {
        LoadEventType loadEventType;
        String strName;
        ArrayList arrayList = new ArrayList();
        char c = 0;
        try {
            for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                if (str2 != null && !str2.equals("")) {
                    for (int i = 0; i < str2.length(); i++) {
                        if (str2.charAt(i) > '9' || str2.charAt(i) < '0') {
                            return "Failed";
                        }
                    }
                    arrayList.add(LoadEventType.getLoadEventType(Integer.parseInt(str2)));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.DataUploadUtils", "processLoadEventList", "java/lang/Exception", ProfileManager.VERSION);
            C21695619ol.LIZ(O.C("sendCommonEvent:", e.toString()));
        }
        if (arrayList.size() < 2 || (loadEventType = (LoadEventType) arrayList.get(arrayList.size() - 2)) == null) {
            return "Failed";
        }
        if (LoadEventType.isSucessStatus(loadEventType.name())) {
            return "Success";
        }
        int statusCode = loadEventType.getStatusCode();
        String str3 = null;
        if (statusCode != LoadEventType.LoadPreCheck_first_download.getStatusCode() && statusCode != LoadEventType.LoadPreCheck_not_first_download.getStatusCode()) {
            try {
                strName = LoadEventType.getLoadEventTypeByIndex(loadEventType.ordinal() + 1).name();
            } catch (NullPointerException e2) {
                e = e2;
                strName = null;
            }
            try {
                if (strName.equals(LoadEventType.CheckSwitch_enable_ttwebview.name())) {
                    new StringBuilder();
                    strName = O.C(strName, LIZIZ());
                }
                if (strName.equals(LoadEventType.DoCrossProcessInitialization_load_ttwebview.name())) {
                    new StringBuilder();
                    if (LibraryLoader.LJIILLIIL.get().booleanValue()) {
                        c = 2;
                    }
                    boolean z = c | (LibraryLoader.LJIIZILJ.get().booleanValue() ? 1 : 0);
                    if (z != 0) {
                        if (z != 1) {
                            if (z == 2) {
                                str3 = " and get setting in self-process";
                            }
                        } else {
                            str3 = " and get setting cross process";
                        }
                    } else {
                        str3 = " and get contentlock failed";
                    }
                    strName = O.C(strName, str3);
                }
                new StringBuilder();
                strName = O.C("Not Pass ", strName);
                return strName;
            } catch (NullPointerException e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.ly.we.uti.DataUploadUtils", "processLoadEventList", "java/lang/NullPointerException", ProfileManager.VERSION);
                C21695619ol.LIZ(O.C("sendCommonEvent:", e.toString()));
                return strName;
            }
        }
        try {
            new StringBuilder();
            return O.C("so not exits and ", LoadEventType.getLoadEventType(statusCode).name());
        } catch (NullPointerException e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ly.we.uti.DataUploadUtils", "processLoadEventList", "java/lang/NullPointerException", ProfileManager.VERSION);
            C21695619ol.LIZ(O.C("sendCommonEvent:", e4.toString()));
            return null;
        }
    }
}
