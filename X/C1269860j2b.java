package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.ILoadDownloadModelInfo;
import com.ss.android.ugc.aweme.feed.opt.LoadDownloadModelInfoImpl;

/* renamed from: X.0j2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269860j2b {
    public static volatile String LIZ;

    public static void LIZ() {
        ILoadDownloadModelInfo iLoadDownloadModelInfoLIZIZ;
        if (LIZ == null) {
            synchronized (C1269860j2b.class) {
                if (LIZ == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILoadDownloadModelInfo.class, false);
                    if (serviceFromMap != null) {
                        iLoadDownloadModelInfoLIZIZ = (ILoadDownloadModelInfo) serviceFromMap;
                    } else {
                        iLoadDownloadModelInfoLIZIZ = LoadDownloadModelInfoImpl.LIZIZ();
                    }
                    String strLIZ = iLoadDownloadModelInfoLIZIZ.LIZ();
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    LIZ = strLIZ;
                }
            }
        }
    }
}
