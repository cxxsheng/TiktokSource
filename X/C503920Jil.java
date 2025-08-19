package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.MergeMsgInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503920Jil {

    @SerializedName("Messages")
    public List<MergeMsgInfo> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C503920Jil) && Intrinsics.areEqual(this.LIZ, ((C503920Jil) obj).LIZ);
    }

    public final int hashCode() {
        List<MergeMsgInfo> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Messages(msgList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<MergeMsgInfo> LIZ() {
        return this.LIZ;
    }

    public C503920Jil() {
        this(null);
    }

    public C503920Jil(List<MergeMsgInfo> list) {
        this.LIZ = list;
    }
}
