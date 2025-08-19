package X;

import android.view.KeyEvent;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eb0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C371710Eb0 {
    public final KeyEvent LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        KeyEvent keyEvent = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyEvent(nativeKeyEvent=");
        sb.append(keyEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        KeyEvent keyEvent = this.LIZ;
        if (!(obj instanceof C371710Eb0) || !Intrinsics.areEqual(keyEvent, ((C371710Eb0) obj).LIZ)) {
            return false;
        }
        return true;
    }
}
