package X;

import com.bytedance.classroom.hostapi.dependency.filepicker.FilePickInfo;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0xek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831670xek {
    public static C1831660xej LIZ(JSONObject jsonObject) {
        String strOptString;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        FilePickInfo filePickInfo = new FilePickInfo();
        filePickInfo.LJFF(jsonObject.optLong("id"));
        filePickInfo.LJIIJJI(jsonObject.optInt("type"));
        filePickInfo.LJIIIZ(jsonObject.optString("file_name"));
        filePickInfo.LJI(jsonObject.optString("local_uri"));
        filePickInfo.LJII(jsonObject.optString("local_url"));
        filePickInfo.setDuration(jsonObject.optLong("duration"));
        C1831660xej c1831660xej = new C1831660xej(filePickInfo);
        int iLJ = filePickInfo.LJ();
        if (iLJ != 1) {
            if (iLJ != 2) {
                if (iLJ != 3) {
                    strOptString = null;
                } else {
                    strOptString = jsonObject.optString("vid");
                }
            } else {
                strOptString = jsonObject.optString("uri");
            }
        } else {
            strOptString = jsonObject.optString("vid");
        }
        c1831660xej.LIZIZ = strOptString;
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(strOptString)) {
            C1828790xa6 c1828790xa6 = C1828790xa6.LIZ;
            Intrinsics.checkNotNullParameter(c1828790xa6, "<set-?>");
            c1831660xej.LIZLLL = c1828790xa6;
        }
        return c1831660xej;
    }
}
