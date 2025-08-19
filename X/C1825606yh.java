package X;

import com.bytedance.android.livehostapi.business.shareinter.LiveIMShareContactType;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.06yh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1825606yh {
    public static final /* synthetic */ int LIZ = 0;

    public static LiveIMShareContactType LIZ(IMShareContactType iMShareContactType) {
        int i = C1034430cus.LIZ[iMShareContactType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        return LiveIMShareContactType.CONTACT;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return LiveIMShareContactType.MORE;
            }
            return LiveIMShareContactType.WECHAT;
        }
        return LiveIMShareContactType.RECENT;
    }
}
