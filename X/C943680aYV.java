package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aYV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943680aYV {
    public static SoftReference<C943660aYT> LIZ;

    @JvmStatic
    public static final void LIZ(long j, String enterRoomConfigStr) {
        C943660aYT c943660aYT;
        Function1<? super Map<String, String>, Unit> function1;
        Intrinsics.checkNotNullParameter(enterRoomConfigStr, "enterRoomConfigStr");
        C1EWD.LIZJ(4, "LynxSharePlayerHelper", O.C("origin config: ", enterRoomConfigStr));
        try {
            C943670aYU c943670aYU = (C943670aYU) C0E5W.LIZJ.fromJson(enterRoomConfigStr, C943670aYU.class);
            if (c943670aYU == null) {
                C1EWD.LIZJ(4, "LynxSharePlayerHelper", "parse enter config failed!");
                return;
            }
            if (!c943670aYU.LIZIZ()) {
                C1EWD.LIZJ(4, "LynxSharePlayerHelper", "can not share player");
            }
            HashMap map = new HashMap();
            map.put("room_id", String.valueOf(j));
            String strLIZ = c943670aYU.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            map.put("transparent_biz_tag", strLIZ);
            SoftReference<C943660aYT> softReference = LIZ;
            if (softReference != null && (c943660aYT = softReference.get()) != null && (function1 = c943660aYT.LIZ) != null) {
                function1.invoke(map);
            }
            LIZ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.pl.lyn87", "oroexifoly", "java/lang/Exception", ProfileManager.VERSION);
            C1EWD.LIZJ(4, "LynxSharePlayerHelper", e.getMessage());
        }
    }
}
