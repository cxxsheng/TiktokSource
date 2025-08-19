package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04dO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1183904dO {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(String str) {
        return Intrinsics.areEqual(str, "multi_photo") ? 1 : 0;
    }

    public static String LIZ(String str, List keyList, Map map, Map map2) {
        Object obj;
        Intrinsics.checkNotNullParameter(keyList, "keyList");
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            Iterator it = keyList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (map != null && (obj = map.get(str2)) != null) {
                    builderBuildUpon.appendQueryParameter(str2, obj.toString());
                }
            }
            if (map2 != null) {
                for (Map.Entry entry : map2.entrySet()) {
                    builderBuildUpon.appendQueryParameter((String) entry.getKey(), entry.getValue().toString());
                }
            }
            str = builderBuildUpon.build().toString();
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.ut.poi35", "appfmatur", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }
}
