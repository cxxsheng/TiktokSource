package X;

import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19tH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21723619tH implements InterfaceC21723319tE {
    public static boolean LIZLLL(Uri uri) {
        if (uri == null) {
            return false;
        }
        return "zlink".equals(uri.getHost());
    }

    @Override // X.InterfaceC21723319tE
    public final boolean LIZ(Uri uri) {
        if (!LIZLLL(uri) && !LJ(uri) && !LIZJ(uri)) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(Uri uri) {
        if (uri == null) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(uri.getQueryParameter("ug_attr_lxft"))) {
                if (TextUtils.isEmpty(uri.getQueryParameter("ug_attr_lxft_repair"))) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.dee.res42.DeepLinkResolver", "isAttributeScheme", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static boolean LJ(Uri uri) {
        String queryParameter;
        if (uri == null) {
            return false;
        }
        try {
            queryParameter = uri.getQueryParameter("zlink");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.res42.DeepLinkResolver", "isSingleScheme", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            queryParameter = null;
        }
        return !TextUtils.isEmpty(queryParameter);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012c  */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.19td] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.19te] */
    @Override // X.InterfaceC21723319tE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final android.net.Uri r10, X.C21728119u0 r11) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21723619tH.LIZIZ(android.net.Uri, X.19u0):void");
    }
}
