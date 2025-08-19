package X;

import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.model.GroupCreateFrom;

/* renamed from: X.0xpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1838200xpH {
    public String LIZ;
    public GroupCreateFrom LIZIZ;

    public final String LIZ() {
        CheckMsgInfo checkMsgInfoLIZ = C1389100m8v.LIZ(this.LIZ);
        if (checkMsgInfoLIZ == null) {
            return null;
        }
        return checkMsgInfoLIZ.getStatusMsg();
    }
}
