package X;

import Y.AOSubscribeS782S0100000_46;
import androidx.collection.RenamedLruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackLyric;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.lyric.LyricsEmptyError;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Au9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198381Au9 {
    public static final RenamedLruCache<String, C2198281Atz> LIZ = new RenamedLruCache<>(10);

    public static Observable LIZ(TrackPlayable trackPlayable) {
        String lyric;
        Intrinsics.checkNotNullParameter(trackPlayable, "trackPlayable");
        C2198281Atz c2198281Atz = LIZ.get(trackPlayable.getPlayableId());
        if (c2198281Atz != null) {
            Observable observableJust = Observable.just(c2198281Atz);
            Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
            return observableJust;
        }
        TrackLyric trackLyric = trackPlayable.getTrack().getTrackLyric();
        if (trackLyric != null && (lyric = trackLyric.getLyric()) != null && lyric.length() != 0) {
            Observable observableCreate = Observable.create(new AOSubscribeS782S0100000_46(trackPlayable, 3));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableSubscribeOn = observableCreate.subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("track lyric is null, track: ");
        sb.append(trackPlayable);
        Observable observableError = Observable.error(new LyricsEmptyError(StringBuilderCache.release(sb), null));
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }
}
