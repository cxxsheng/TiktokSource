package com.bytedance.android.chunkstreamprediction.network;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes15.dex */
public class ChunkDataException extends RuntimeException {
    public final Map<String, String> extraInfo;

    public ChunkDataException(Throwable th, Map<String, String> map) {
        super(th);
        if (th instanceof PrematureEOFException) {
            HashMap map2 = new HashMap(map);
            this.extraInfo = map2;
            map2.putAll(((PrematureEOFException) th).extraInfo);
            return;
        }
        this.extraInfo = map;
    }
}
