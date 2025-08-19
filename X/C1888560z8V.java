package X;

import android.media.MediaMetadataRetriever;
import com.facebook.common.logging.FLog;

/* renamed from: X.0z8V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888560z8V {
    public static final C1888580z8X LIZ = new ThreadLocal<MediaMetadataRetriever>() { // from class: X.0z8X
        @Override // java.lang.ThreadLocal
        public final MediaMetadataRetriever initialValue() {
            return new MediaMetadataRetriever();
        }
    };

    public static MediaMetadataRetriever getRetriever() {
        C1888580z8X c1888580z8X = LIZ;
        MediaMetadataRetriever mediaMetadataRetriever = c1888580z8X.get();
        if (mediaMetadataRetriever == null) {
            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
            c1888580z8X.set(mediaMetadataRetriever2);
            return mediaMetadataRetriever2;
        }
        return mediaMetadataRetriever;
    }

    public static void release(MediaMetadataRetriever mediaMetadataRetriever) {
        if (mediaMetadataRetriever != null) {
            try {
                mediaMetadataRetriever.release();
            } catch (Throwable th) {
                FLog.e("MediaMetadataRetrieverUtils", "release error", th);
            }
        }
    }
}
