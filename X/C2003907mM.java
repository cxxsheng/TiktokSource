package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07mM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2003907mM {

    @SerializedName("audio_focus_cannot_lancet_list")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2003907mM) && Intrinsics.areEqual(this.LIZ, ((C2003907mM) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MuteSettingsContent(audioFocusCannotLancetList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C2003907mM() {
        this(null);
    }

    public C2003907mM(List<String> list) {
        this.LIZ = list;
    }
}
