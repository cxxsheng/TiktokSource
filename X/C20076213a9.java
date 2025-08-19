package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13a9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20076213a9 {
    public static void LIZ(Aweme aweme) {
        int size;
        C20081113aw c20081113aw;
        List<JsonElement> videoThumbs;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SimVideo simVideoLJIIJ = C20055213Sh.LJIIJ(aweme.getAid(), aweme.getVideo());
        if (simVideoLJIIJ != null && (videoThumbs = simVideoLJIIJ.getVideoThumbs()) != null) {
            size = videoThumbs.size();
        } else {
            size = 0;
        }
        if (size > 0) {
            try {
                c20081113aw = new C20081113aw();
                Intrinsics.checkNotNull(simVideoLJIIJ);
                c20081113aw.LIZ(FastJSONObject.LIZIZ(simVideoLJIIJ.getVideoThumbs().get(0)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.vid157", "gvithuifvi", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            c20081113aw = null;
        }
        C20081013av.LJI(null, null, c20081113aw);
    }
}
