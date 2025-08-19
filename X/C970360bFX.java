package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970360bFX {

    @SerializedName("templates")
    public final List<SystemContent.Key> LIZ;

    @SerializedName("tips")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970360bFX)) {
            return false;
        }
        C970360bFX c970360bFX = (C970360bFX) obj;
        return Intrinsics.areEqual(this.LIZ, c970360bFX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970360bFX.LIZIZ);
    }

    public final int hashCode() {
        List<SystemContent.Key> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImBanMessageInfo(templates=");
        sb.append(this.LIZ);
        sb.append(", tips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<SystemContent.Key> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C970360bFX() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C970360bFX(List<? extends SystemContent.Key> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
