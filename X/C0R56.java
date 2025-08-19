package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;

/* renamed from: X.0R56, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R56 {
    public final RecordingSpeed LIZ;
    public int LIZIZ;
    public final Bundle LIZJ = new Bundle();
    public final Bundle LIZLLL = new Bundle();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartRecordingCommandEvent{speed=");
        sb.append(this.LIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C0R56(RecordingSpeed recordingSpeed) {
        this.LIZ = recordingSpeed;
    }
}
