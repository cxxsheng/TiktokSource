package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.model.CommonResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192270103t extends CommonResponse {

    @SerializedName("msg_type")
    public final Integer a;

    @SerializedName("msg_content")
    public final String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192270103t)) {
            return false;
        }
        C192270103t c192270103t = (C192270103t) obj;
        return Intrinsics.areEqual(this.a, c192270103t.a) && Intrinsics.areEqual(this.b, c192270103t.b);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BookImShareResponse(msgType=");
        sb.append(this.a);
        sb.append(", msgContent=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.b;
    }

    public final Integer LIZIZ() {
        return this.a;
    }

    public C192270103t() {
        this(110, null);
    }

    public C192270103t(Integer num, String str) {
        this.a = num;
        this.b = str;
    }
}
