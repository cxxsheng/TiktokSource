package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* renamed from: X.04SS, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04SS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Function1 function1) {
        try {
            HashMap map = new HashMap();
            function1.invoke(map);
            C2359291HGy.LIZLLL().sendLog(str, map, new C274780Aj3(), Room.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.pub.vid269", "sene", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
