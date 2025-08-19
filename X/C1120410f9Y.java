package X;

import com.ss.android.ugc.aweme.setting.services.DiskCacheService;

/* renamed from: X.0f9Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1120410f9Y {
    public static final int LIZ;

    static {
        int iLIZ = DiskCacheService.LJII().LIZ();
        int i = 2;
        if (iLIZ != 1 && iLIZ != 3) {
            i = iLIZ == 2 ? 1 : 0;
        }
        LIZ = i;
    }
}
