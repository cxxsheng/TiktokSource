package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070130dqS {

    @SerializedName("normal_state_color")
    public final C1070140dqT LIZ;

    @SerializedName("pressed_state_color")
    public final C1070140dqT LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1070130dqS)) {
            return false;
        }
        C1070130dqS c1070130dqS = (C1070130dqS) obj;
        return Intrinsics.areEqual(this.LIZ, c1070130dqS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1070130dqS.LIZIZ);
    }

    public final int hashCode() {
        C1070140dqT c1070140dqT = this.LIZ;
        int iHashCode = (c1070140dqT == null ? 0 : c1070140dqT.hashCode()) * 31;
        C1070140dqT c1070140dqT2 = this.LIZIZ;
        return iHashCode + (c1070140dqT2 != null ? c1070140dqT2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StoryFeedClickableNameConfig(normalStateColor=");
        sb.append(this.LIZ);
        sb.append(", pressedStateColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1070140dqT LIZ() {
        return this.LIZ;
    }

    public final C1070140dqT LIZIZ() {
        return this.LIZIZ;
    }

    public C1070130dqS() {
        this(new C1070140dqT("#FF161823", "#E6FFFFFF"), new C1070140dqT("#57161823", "#57FFFFFF"));
    }

    public C1070130dqS(C1070140dqT c1070140dqT, C1070140dqT c1070140dqT2) {
        this.LIZ = c1070140dqT;
        this.LIZIZ = c1070140dqT2;
    }
}
