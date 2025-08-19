package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.awemepushapi.IPushApi;
import com.ss.android.ugc.awemepushapi.PushApiDefault;
import com.ss.android.ugc.awemepushlib.interaction.PushService;

/* renamed from: X.0HkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454070HkY {
    public static IPushApi LIZ() {
        IPushApi iPushApiCreateIPushApibyMonsterPlugin;
        try {
            iPushApiCreateIPushApibyMonsterPlugin = PushService.createIPushApibyMonsterPlugin(false);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.di.pus.Push", "g", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (iPushApiCreateIPushApibyMonsterPlugin == null) {
            return new PushApiDefault();
        }
        return iPushApiCreateIPushApibyMonsterPlugin;
    }
}
