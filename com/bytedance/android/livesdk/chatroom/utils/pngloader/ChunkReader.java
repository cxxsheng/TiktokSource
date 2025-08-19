package com.bytedance.android.livesdk.chatroom.utils.pngloader;

import X.C2374741Hqv;

/* loaded from: classes49.dex */
public abstract class ChunkReader {
    public final ChunkReaderMode LIZ;
    public final C2374741Hqv LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    /* loaded from: classes42.dex */
    public enum ChunkReaderMode {
        BUFFER,
        PROCESS,
        SKIP
    }

    public ChunkReader(int i, String str, ChunkReaderMode chunkReaderMode) {
        boolean z;
        if (chunkReaderMode != null && str.length() == 4 && i >= 0) {
            this.LIZ = chunkReaderMode;
            if (chunkReaderMode == ChunkReaderMode.BUFFER) {
                z = true;
            } else {
                z = false;
            }
            this.LIZIZ = new C2374741Hqv(i, str, z);
            return;
        }
        throw new RuntimeException();
    }
}
