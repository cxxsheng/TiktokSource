package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBar;
import java.util.List;

/* renamed from: X.0uVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710890uVw {

    @SerializedName("general_floating_bars")
    public final List<GeneralFloatingBar> LIZ;

    public final List<GeneralFloatingBar> LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{general_floating_bars: ");
        sb.append(this.LIZ);
        sb.append("}\n");
        return StringBuilderCache.release(sb);
    }
}
