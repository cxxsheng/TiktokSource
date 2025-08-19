package X;

import android.app.Application;
import android.content.ClipData;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.applog.AppLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.UriType;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.19tN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21724219tN implements InterfaceC21728519u4 {
    public static String LIZ;
    public static ClipData LIZIZ;
    public static volatile C21724219tN LIZJ;

    public static C21724219tN LJI() {
        if (LIZJ == null) {
            synchronized (C21724219tN.class) {
                if (LIZJ == null) {
                    LIZJ = new C21724219tN();
                }
            }
        }
        return LIZJ;
    }

    @Override // X.InterfaceC21728519u4
    public final boolean LIZ(String str) {
        return LJ(str);
    }

    @Override // X.InterfaceC21728519u4
    public final boolean LIZIZ(String str) {
        return C154Z.LIZ(str);
    }

    public static boolean LJ(String str) {
        String queryParameter;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith("ttcb")) {
            return true;
        }
        try {
            queryParameter = Uri.parse(str).getQueryParameter("zlink");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.clipboard_handler.SchemeClipboardChecker", "canh", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            queryParameter = null;
        }
        return !TextUtils.isEmpty(queryParameter);
    }

    @Override // X.InterfaceC21728519u4
    public final boolean LIZLLL(long j, ClipData clipData) {
        try {
            return C21728319u2.LIZ.LIZ(clipData);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.clipboard_handler.SchemeClipboardChecker", "pr", "java/lang/Throwable", ProfileManager.VERSION);
            C21722019t1.LIZ(clipData, "", "", false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    @Override // X.InterfaceC21728519u4
    public final boolean LIZJ(Context context, String str, ClipData clipData) {
        if (!LJ(str)) {
            return false;
        }
        LIZ = str;
        LIZIZ = clipData;
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        if (iZlinkDependLIZ != null && TextUtils.isEmpty(iZlinkDependLIZ.getDeviceId())) {
            try {
                C462750HyY.LIZJ(new RunnableC21727019tp("clipboard_invoke", "did is empty", null, C21724519tQ.LIZ));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onDidEmpty", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (C440010H7c.LIZIZ(context)) {
                try {
                    if (C21726619tl.a == null) {
                        synchronized (C21726619tl.class) {
                            if (C21726619tl.a == null) {
                                C21726619tl.a = new C21726619tl();
                            }
                        }
                    }
                    DeviceRegisterManager.addOnDeviceConfigUpdateListener(C21726619tl.a);
                } catch (NoClassDefFoundError e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ug.sd.clipboard_handler.SchemeClipboardChecker", "addDidCallBack", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                    try {
                        AppLog.addDataObserver(C21726519tk.LIZ());
                    } catch (NoClassDefFoundError e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.ug.sd.clipboard_handler.SchemeClipboardChecker", "addDidCallBack", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
                    }
                }
            }
        }
        return LJFF(str, clipData, false);
    }

    public final boolean LJFF(final String str, final ClipData clipData, boolean z) {
        final String strLIZ;
        Uri uri;
        String queryParameter;
        CopyOnWriteArrayList<Uri> copyOnWriteArrayList;
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            strLIZ = str;
        } else {
            strLIZ = C21724119tM.LIZ("", str, jSONObject);
        }
        C21721319su.LIZ("zlink_clipboard_verify", jSONObject);
        if (z) {
            return true;
        }
        if (!TextUtils.isEmpty(strLIZ) && (copyOnWriteArrayList = C21729619uF.LIZ) != null && copyOnWriteArrayList.size() > 0) {
            C21725019tV.LIZ(C21722719t8.LIZ(), str, clipData);
            return true;
        }
        if (C154Z.LIZ(strLIZ)) {
            UriType uriType = UriType.CLIPBOARD;
            C21722719t8.LIZIZ = uriType;
            C21721319su.LIZJ(uriType, strLIZ);
            final JSONObject jSONObject2 = null;
            if (!TextUtils.isEmpty(strLIZ)) {
                uri = Uri.parse(strLIZ);
            } else {
                uri = null;
            }
            if (uri != null) {
                try {
                    queryParameter = uri.getQueryParameter("zlink_data");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.ut.uri1", "getCustomParamsFromScheme", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                queryParameter = null;
            }
            if (!TextUtils.isEmpty(queryParameter)) {
                try {
                    jSONObject2 = new JSONObject(queryParameter);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.ut.uri1", "getCustomParamsFromScheme", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
            C462750HyY.LJFF(new Runnable(strLIZ, str, clipData, jSONObject2) { // from class: X.19tj
                public CallbackRunnable _d_p;
                public final /* synthetic */ String a;
                public final /* synthetic */ String b;
                public final /* synthetic */ ClipData c;

                @Override // java.lang.Runnable
                public final void run() {
                    C21722019t1.LIZ(this.c, this.a, this.b, false);
                    InterfaceC21728619u5 interfaceC21728619u5 = (InterfaceC21728619u5) C21722819t9.LIZIZ(InterfaceC21728619u5.class);
                    if (interfaceC21728619u5 != null) {
                        interfaceC21728619u5.LJIIIZ();
                    }
                }
            });
            Application applicationLIZ = C21722719t8.LIZ();
            List<WeakReference<InterfaceC21721119ss>> list = C21720919sq.LIZ;
            if (C20341814bt.LIZIZ(applicationLIZ).optBoolean("deeplink_device_fingerprint_ab", true)) {
                C21729219uB.LIZ.LIZ(C21722719t8.LIZ(), strLIZ);
            }
            return true;
        }
        try {
            C462750HyY.LIZJ(new RunnableC21727219tr("clipboard_invoke", "scheme not in schemeList", new JSONObject(), C21724519tQ.LIZ));
            return false;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.dee.ut.UGZlinkLogger", "onSchemeNotInList", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
