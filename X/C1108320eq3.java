package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108320eq3 {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final C404800FnH LIZ;

    @SerializedName("click_action")
    public final C789420UrB LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108320eq3)) {
            return false;
        }
        C1108320eq3 c1108320eq3 = (C1108320eq3) obj;
        return Intrinsics.areEqual(this.LIZ, c1108320eq3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1108320eq3.LIZIZ);
    }

    public final int hashCode() {
        C404800FnH c404800FnH = this.LIZ;
        int iHashCode = (c404800FnH == null ? 0 : c404800FnH.hashCode()) * 31;
        C789420UrB c789420UrB = this.LIZIZ;
        return iHashCode + (c789420UrB != null ? c789420UrB.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Capsule(title=");
        sb.append(this.LIZ);
        sb.append(", clickAction=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C404800FnH LIZ() {
        return this.LIZ;
    }

    public C1108320eq3() {
        this(null, null);
    }

    public C1108320eq3(C404800FnH c404800FnH, C789420UrB c789420UrB) {
        this.LIZ = c404800FnH;
        this.LIZIZ = c789420UrB;
    }
}
