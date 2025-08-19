package X;

import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.theater.newui.model.EntTheaterResp;
import java.util.List;

/* renamed from: X.09GA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09GA {
    public static final boolean LIZ(EntTheaterResp entTheaterResp) {
        List<EntTheaterBlockStruct> blockList;
        if (entTheaterResp == null || entTheaterResp.status_code != 0 || (blockList = entTheaterResp.getBlockList()) == null || blockList.isEmpty()) {
            return false;
        }
        return true;
    }
}
