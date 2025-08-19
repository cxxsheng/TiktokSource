package X;

import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: X.0wPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1784070wPy {
    public final ArrayList<String> LIZ;
    public final String LIZIZ;
    public MediaMuxer LIZJ;
    public final ByteBuffer LIZLLL = ByteBuffer.allocate(1048576);
    public int LJ;
    public MediaFormat LJFF;

    public static int LIZ(MediaExtractor mediaExtractor) {
        int trackCount = mediaExtractor.getTrackCount();
        for (int i = 0; i < trackCount; i++) {
            if (mediaExtractor.getTrackFormat(i).getString("mime").startsWith("video/")) {
                return i;
            }
        }
        return -1;
    }

    public C1784070wPy(ArrayList<String> arrayList, String str) {
        this.LIZ = arrayList;
        this.LIZIZ = str;
    }
}
