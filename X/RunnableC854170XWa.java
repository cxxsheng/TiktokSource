package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.keva.DialogMobKevaHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0XWa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC854170XWa implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ Map<String, String> b;

    public RunnableC854170XWa(String str, Map<String, String> map) {
        this.a = str;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            DialogMobKevaHelper.LIZ.getClass();
            DialogMobKevaHelper.LIZ();
            ((Keva) DialogMobKevaHelper.LIZIZ.getValue()).storeString(this.a, GsonUtils.LIZJ(this.b));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.dia10.kev.DialogMobKevaHelper$storeMobShowParams$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("DialogMobKevaHelper", "storeMobShowParams ", e);
        }
    }
}
