package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mK4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396010mK4 {

    @SerializedName("queue_background")
    public final String LIZ;

    @SerializedName("draft_background")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1396010mK4)) {
            return false;
        }
        C1396010mK4 c1396010mK4 = (C1396010mK4) obj;
        return Intrinsics.areEqual(this.LIZ, c1396010mK4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1396010mK4.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(queueBackground=");
        sb.append(this.LIZ);
        sb.append(", draftBackground=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1396010mK4() {
        this("https://lf3-static.bytednsdoc.com/obj/eden-cn/azlieh7uhbenuhog/aigc_icon/lora_ugc_upload_bg.png", "https://lf3-static.bytednsdoc.com/obj/eden-cn/azlieh7uhbenuhog/aigc_icon/ugc_new_draft_box_bg.png");
    }

    public C1396010mK4(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
