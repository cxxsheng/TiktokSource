package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamSignal;

/* renamed from: X.0YYI, reason: invalid class name */
/* loaded from: classes15.dex */
public /* synthetic */ class C0YYI {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ChunkStreamSignal.values().length];
        try {
            iArr[ChunkStreamSignal.ON_FORECAST_DATA_RECEIVED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.topone.TopOneCardModule$initNetLoadStatus$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
