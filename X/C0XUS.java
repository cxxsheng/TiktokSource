package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XUS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XUS {
    public final C0XUW LIZ;
    public final C0XUX LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XUS)) {
            return false;
        }
        C0XUS c0xus = (C0XUS) obj;
        return Intrinsics.areEqual(this.LIZ, c0xus.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xus.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0XUX c0xux = this.LIZIZ;
        return iHashCode + (c0xux == null ? 0 : c0xux.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InjectHomeCaptionData(homeCaptionConfig=");
        sb.append(this.LIZ);
        sb.append(", listener=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XUS(C0XUW homeCaptionConfig, C0XUX c0xux) {
        Intrinsics.checkNotNullParameter(homeCaptionConfig, "homeCaptionConfig");
        this.LIZ = homeCaptionConfig;
        this.LIZIZ = c0xux;
    }
}
