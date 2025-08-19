package com.bytedance.android.livesdk.chatroom.event;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes34.dex */
public final class VSJumpCameraEvent {
    public long LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public Bundle LIZLLL;

    public final String getBackSource() {
        return this.LIZJ;
    }

    public final Bundle getExtra() {
        return this.LIZLLL;
    }

    public final boolean getShouldPushBackStack() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSJumpCameraEvent(cameraId=");
        sb.append(0L);
        sb.append(", streamUrl=");
        sb.append((Object) null);
        sb.append(", style=");
        sb.append(0);
        sb.append(", matchId=");
        sb.append(this.LIZ);
        sb.append(", shouldPushBackStack=");
        sb.append(this.LIZIZ);
        sb.append(", backSource=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBackSource(String str) {
        this.LIZJ = str;
    }

    public final void setExtra(Bundle bundle) {
        this.LIZLLL = bundle;
    }

    public final void setMatchId(long j) {
        this.LIZ = j;
    }

    public final void setShouldPushBackStack(boolean z) {
        this.LIZIZ = z;
    }
}
