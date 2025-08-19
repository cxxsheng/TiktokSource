package X;

import android.media.AudioAttributes;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0wYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1789190wYE implements InterfaceC1789210wYG {
    public AudioAttributes LIZ;
    public int LIZIZ = -1;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioAttributesCompat: audioattributes=");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1789190wYE)) {
            return false;
        }
        return this.LIZ.equals(((C1789190wYE) obj).LIZ);
    }
}
