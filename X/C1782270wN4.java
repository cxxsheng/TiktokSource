package X;

import com.bytedance.bdp.appbase.media.BdpFolder;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0wN4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1782270wN4 {
    public static String LIZ(String str) {
        String[] strArrSplit = str.split(File.separator);
        if (strArrSplit.length >= 2) {
            return strArrSplit[strArrSplit.length - 2];
        }
        return "";
    }

    public static int LIZIZ(ArrayList<BdpFolder> arrayList, String str) {
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayList.get(i).a.equals(str)) {
                return i;
            }
        }
        return -1;
    }
}
