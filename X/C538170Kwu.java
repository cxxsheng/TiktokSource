package X;

import com.bytedance.timon.permission.storage.constant.TimonMediaType;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0Kwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538170Kwu {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(TimonMediaType timonMediaType) {
        int i = C538180Kwv.LIZIZ[timonMediaType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return "mp3";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "mp4";
        }
        return "jpeg";
    }
}
