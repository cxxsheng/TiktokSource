package X;

import com.bytedance.common.utility.StringUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0Gvx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435660Gvx {
    public static volatile C435660Gvx LIZ;

    public static C435660Gvx LIZ() {
        if (LIZ == null) {
            synchronized (C435660Gvx.class) {
                if (LIZ == null) {
                    LIZ = new C435660Gvx();
                }
            }
        }
        return LIZ;
    }

    public static List LIZIZ(String str) {
        ArrayList arrayList = new ArrayList();
        if (StringUtils.isEmpty(str)) {
            return arrayList;
        }
        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (!StringUtils.isEmpty(str2)) {
                arrayList.add(str2.trim());
            }
        }
        return arrayList;
    }
}
