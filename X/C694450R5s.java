package X;

import com.ss.android.ugc.aweme.shortvideo.MaxDurationTip;

/* renamed from: X.0R5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694450R5s {
    public static MaxDurationTip LIZ(int i, long j, long j2, boolean z) {
        if (j2 <= 0) {
            return MaxDurationTip.NONE;
        }
        if (!z) {
            j2 -= i;
        }
        long jMin = Math.min(j, j2);
        if (jMin == j2 && jMin < j && jMin > 0) {
            return MaxDurationTip.MUSIC;
        }
        return MaxDurationTip.NONE;
    }
}
