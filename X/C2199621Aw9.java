package X;

import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Aw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199621Aw9 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LIZ(Music music) {
        int duration;
        Intrinsics.checkNotNullParameter(music, "music");
        if (music.getAuditionDuration() > 0) {
            duration = RangesKt___RangesKt.coerceAtMost(music.getDuration(), music.getAuditionDuration());
        } else {
            duration = music.getDuration();
        }
        return duration * 1000;
    }

    @JvmStatic
    public static final long LIZIZ(MusicModel music) {
        int duration;
        Intrinsics.checkNotNullParameter(music, "music");
        if (music.getAuditionDuration().intValue() > 0) {
            int duration2 = music.getDuration();
            Integer auditionDuration = music.getAuditionDuration();
            Intrinsics.checkNotNullExpressionValue(auditionDuration, "getAuditionDuration(...)");
            duration = RangesKt___RangesKt.coerceAtMost(duration2, auditionDuration.intValue());
        } else {
            duration = music.getDuration();
        }
        return duration;
    }

    public static long LIZJ(Music music) {
        int iCoerceAtMost;
        Intrinsics.checkNotNullParameter(music, "<this>");
        if (music.getAuditionDuration() > 0 && music.getAuditionDuration() != music.getDuration()) {
            iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(music.getDuration(), music.getAuditionDuration());
        } else {
            iCoerceAtMost = 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(iCoerceAtMost, 0);
    }
}
