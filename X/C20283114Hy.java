package X;

import com.ss.android.ugc.tc.api.video.VideoParam;
import java.util.HashMap;

/* renamed from: X.14Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20283114Hy {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZ(VideoParam videoParam) {
        if (videoParam.LIZ() == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        String strLIZIZ = videoParam.LIZ().LIZIZ();
        String str = "";
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        map.put("enter_from", strLIZIZ);
        String strLJI = videoParam.LIZ().LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        map.put("task_name", strLJI);
        String strLJFF = videoParam.LIZ().LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        map.put("sponsor_name", strLJFF);
        String strLIZJ = videoParam.LIZ().LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        map.put("group_id", str);
        return map;
    }
}
