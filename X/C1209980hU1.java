package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1209980hU1 extends C1207320hPj {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName("tabs")
    public List<C1210030hU6> b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1209980hU1)) {
            return false;
        }
        C1209980hU1 c1209980hU1 = (C1209980hU1) obj;
        return Intrinsics.areEqual(this.a, c1209980hU1.a) && Intrinsics.areEqual(this.b, c1209980hU1.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C1210030hU6> list = this.b;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiViewEvaluationTabInfo(title=");
        sb.append(this.a);
        sb.append(", tabs=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1210030hU6> LIZIZ() {
        return this.b;
    }

    public final String getTitle() {
        return this.a;
    }

    public C1209980hU1(String str, List<C1210030hU6> list) {
        this.a = str;
        this.b = list;
    }
}
