package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0wrF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1800980wrF {
    public static boolean LIZIZ(Intent intent, Activity activity) {
        C0LIT.LIZIZ(intent);
        try {
            AppJumpEntry.startActivityUnsafe(activity, intent, (Cert) TokenCert.with("bpea-miniapp_MIUIPermissionUtils_startActivity_2"));
            return true;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.miu3", "safstac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            return false;
        }
    }

    public static void LIZ(Intent intent, String str) {
        intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("package://");
        sb.append(str);
        intent.setData(Uri.parse(StringBuilderCache.release(sb)));
        intent.putExtra("package", str);
        intent.setClassName("com.android.settings", "com.android.settings.applications.InstalledAppDetails");
    }
}
