package X;

import android.util.ArrayMap;
import com.ss.android.ugc.aweme.miniluna.idl.media.GetVideoResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.Video;
import java.util.Collections;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AoP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2194821AoP {
    public final Map<String, Long> LIZ;

    public abstract void LIZ(Video video, GetVideoResponse getVideoResponse);

    public AbstractC2194821AoP() {
        Map<String, Long> mapSynchronizedMap = Collections.synchronizedMap(new ArrayMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(...)");
        this.LIZ = mapSynchronizedMap;
    }
}
