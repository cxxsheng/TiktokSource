package X;

import android.text.TextUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695320R9b {
    public static final long LIZ = C2268221DjV.LIZ().LIZLLL().newDuetMaxDefaultDuration();

    public static long LIZ(Boolean bool, String str, String str2) {
        long jLIZ;
        long j;
        long jLJJJJZI;
        VEUtils.VEVideoFileInfo videoFileInfo;
        if (C2268221DjV.LIZ().LJIJJLI().getDurationMode(true)) {
            jLIZ = C694470R5u.LIZ();
        } else {
            jLIZ = 15000;
        }
        if (!TextUtils.isEmpty(str2) && str2 != null && (videoFileInfo = VEUtils.getVideoFileInfo(str2)) != null) {
            j = videoFileInfo.duration;
        } else {
            j = -1;
        }
        if (!TextUtils.isEmpty(str)) {
            jLJJJJZI = C2268221DjV.LIZ().LJLJLLL().LJJJJZI(null, str);
        } else {
            jLJJJJZI = -1;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return 180000L;
        }
        long jMax = Math.max(j, jLJJJJZI);
        if (jMax == -1) {
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resolveMaxDuration duration=");
            sb.append(jLIZ);
            C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
            return jLIZ;
        }
        if (SettingsManager.getInstance().getBooleanValue("long_video_permitted", false) && C694470R5u.LIZ() > 15000) {
            jLIZ = LIZ;
        }
        long jMin = Math.min(jLIZ, jMax);
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("resolveMaxDuration min=");
        sb2.append(jMin);
        C1G59.LJIILIIL(c1339120kqJ2, StringBuilderCache.release(sb2));
        return jMin;
    }
}
