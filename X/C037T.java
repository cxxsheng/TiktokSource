package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;

/* renamed from: X.037T, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037T {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(Aweme aweme) {
        Video video;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            return LIZ(video.getDuration(), false);
        }
        return "";
    }

    public static String LIZ(long j, boolean z) {
        StringBuilder sb;
        String strValueOf;
        String strValueOf2;
        String strRelease = "";
        if (j < 0) {
            return "";
        }
        long j2 = j / 1000;
        long j3 = 60;
        long j4 = j2 / j3;
        long j5 = j4 / j3;
        long j6 = j4 % j3;
        long j7 = j2 % j3;
        StringBuilder sb2 = StringBuilderCache.get();
        if (j5 > 0 || z) {
            if (j5 < 10) {
                sb = StringBuilderCache.get();
                sb.append('0');
            } else {
                sb = StringBuilderCache.get();
            }
            sb.append(j5);
            sb.append(':');
            strRelease = StringBuilderCache.release(sb);
        }
        sb2.append(strRelease);
        if (j6 < 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append('0');
            sb3.append(j6);
            strValueOf = StringBuilderCache.release(sb3);
        } else {
            strValueOf = String.valueOf(j6);
        }
        sb2.append(strValueOf);
        sb2.append(':');
        if (j7 < 10) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append('0');
            sb4.append(j7);
            strValueOf2 = StringBuilderCache.release(sb4);
        } else {
            strValueOf2 = String.valueOf(j7);
        }
        sb2.append(strValueOf2);
        return StringBuilderCache.release(sb2);
    }
}
