package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginProgressDialog;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301240jrD {
    public static volatile C1301240jrD LIZJ;
    public volatile PluginProgressDialog LIZ;
    public final List<InterfaceC1301220jrB> LIZIZ = new CopyOnWriteArrayList();

    public static final C1301240jrD LIZIZ() {
        return C1301230jrC.LIZ();
    }

    public final void LIZ() {
        Context context;
        PluginProgressDialog pluginProgressDialog;
        Activity activity;
        try {
            PluginProgressDialog pluginProgressDialog2 = this.LIZ;
            if (pluginProgressDialog2 != null && pluginProgressDialog2.isShowing()) {
                PluginProgressDialog pluginProgressDialog3 = this.LIZ;
                if (pluginProgressDialog3 != null) {
                    context = pluginProgressDialog3.getContext();
                } else {
                    context = null;
                }
                if ((!(context instanceof Activity) || ((activity = (Activity) context) != null && !activity.isFinishing() && !activity.isDestroyed())) && (pluginProgressDialog = this.LIZ) != null) {
                    pluginProgressDialog.dismiss();
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.ui.plu6", "disdi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.LIZ = null;
    }
}
