package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.entity.PlayEntity;
import java.util.Map;

/* renamed from: X.19Yr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21600619Yr {
    public static Activity LIZ(Context context) {
        if (context == null) {
            return null;
        }
        if (Activity.class.isInstance(context)) {
            return (Activity) context;
        }
        if (!ContextWrapper.class.isInstance(context)) {
            return null;
        }
        return LIZ(((ContextWrapper) context).getBaseContext());
    }

    public static void LIZIZ(PlayEntity playEntity, Object obj) {
        if (playEntity != null) {
            try {
                Map map = (Map) playEntity.getBusinessModel(Map.class);
                if (map != null) {
                    map.put("release_reason", obj);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ut.vid67", "setBusinessInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
