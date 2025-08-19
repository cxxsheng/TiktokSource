package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07BW, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07BW {
    public C1949207dX LIZ;
    public final boolean LIZIZ;
    public boolean LIZJ;

    public C07BW(String gameGuideParams) {
        Intrinsics.checkNotNullParameter(gameGuideParams, "gameGuideParams");
        try {
            this.LIZ = (C1949207dX) GsonHelper.get().fromJson(gameGuideParams, C1949207dX.class);
            this.LIZIZ = true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.int4.gam61", "<i", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("GameGuideHelper", e.getMessage(), e);
        }
    }
}
