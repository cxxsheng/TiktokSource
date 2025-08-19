package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.01xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C544701xa {
    public static final void LIZ(String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (str != null && str.length() != 0) {
            try {
                for (Map.Entry entry : ((HashMap) C01ZR.LJ(new JSONObject(str))).entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        eventMapBuilder.appendParam(str2, (String) value);
                    } else {
                        eventMapBuilder.appendParam(str2, value);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.mob14", "maccon2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
