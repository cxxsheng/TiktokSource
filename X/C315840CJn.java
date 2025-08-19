package X;

import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315840CJn {
    public final VideoStateSeiData LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C315840CJn)) {
            return false;
        }
        C315840CJn c315840CJn = (C315840CJn) obj;
        return Intrinsics.areEqual(this.LIZ, c315840CJn.LIZ) && Intrinsics.areEqual(this.LIZIZ, c315840CJn.LIZIZ);
    }

    public final int hashCode() {
        VideoStateSeiData videoStateSeiData = this.LIZ;
        int iHashCode = (videoStateSeiData == null ? 0 : videoStateSeiData.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvExitRoomEvent(lastVideoStateSeiData=");
        sb.append(this.LIZ);
        sb.append(", exitRoomSource=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C315840CJn() {
        this(null, "");
    }

    public C315840CJn(VideoStateSeiData videoStateSeiData, String str) {
        this.LIZ = videoStateSeiData;
        this.LIZIZ = str;
    }
}
