package com.bytedance.android.horizon.player;

import com.ss.android.ugc.playerkit.model.MediaError;

/* loaded from: classes28.dex */
public final class MediaErrorException extends Exception {
    public final MediaError error;
    public final boolean onRetry;

    public MediaErrorException(MediaError mediaError, boolean z) {
        this.error = mediaError;
        this.onRetry = z;
    }
}
