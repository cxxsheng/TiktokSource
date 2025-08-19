package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261560A6t {

    @SerializedName("card_list")
    public final List<AiStreamCommand> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C261560A6t) && Intrinsics.areEqual(this.LIZ, ((C261560A6t) obj).LIZ);
    }

    public final int hashCode() {
        List<AiStreamCommand> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiDoubleColumnLoadMoreResponse(cardList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<AiStreamCommand> LIZ() {
        return this.LIZ;
    }

    public C261560A6t() {
        this(null);
    }

    public C261560A6t(List<AiStreamCommand> list) {
        this.LIZ = list;
    }
}
