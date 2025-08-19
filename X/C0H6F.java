package X;

import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.newmedia.redbadge.RedBadgerException;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0H6F, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H6F implements C0HA0 {
    @Override // X.C0HA0
    public final List<String> LIZ() {
        return Collections.singletonList("com.transsion.itel.launcher");
    }

    @Override // X.C0HA0
    public final void LIZIZ(ComponentName componentName, int i, Context context) throws RedBadgerException {
        Bundle bundle = new Bundle();
        try {
            bundle.putString("package", context.getPackageName());
            bundle.putString("class", componentName.getClassName());
            bundle.putInt("badgenumber", i);
            GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), Uri.parse("content://com.transsion.itel.launcher.unreadprovider"), "change_badge", null, bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.new3.redbadge.im.ITELLauncherHomeBadge", "executeBadge", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            throw new RedBadgerException(e.getMessage(), e);
        }
    }
}
