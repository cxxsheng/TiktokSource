package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.HotSpotBoardTabStruct;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0kKb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319460kKb {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("boardType:");
        sb.append(i);
        sb.append(", subType:");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static int LIZ(int i, String str, List list) {
        if (list == null || list.isEmpty()) {
            return 0;
        }
        Iterator it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            HotSpotBoardTabStruct hotSpotBoardTabStruct = (HotSpotBoardTabStruct) it.next();
            if (hotSpotBoardTabStruct.getMBoardType() == i) {
                String mBoardSubType = hotSpotBoardTabStruct.getMBoardSubType();
                String str2 = "";
                if (mBoardSubType == null) {
                    mBoardSubType = "";
                }
                if (str != null) {
                    str2 = str;
                }
                if (TextUtils.equals(mBoardSubType, str2)) {
                    if (i2 >= 0) {
                        return i2;
                    }
                }
            }
            i2++;
        }
        return 0;
    }
}
