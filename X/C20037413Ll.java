package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20037413Ll {
    public final int LIZ;
    public final Bundle LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventToApp{eventId=");
        sb.append(this.LIZ);
        sb.append(", eventCode=");
        sb.append(101);
        sb.append(", bundle=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20037413Ll(int i, Bundle bundle) {
        this.LIZ = i;
        this.LIZIZ = bundle;
    }
}
