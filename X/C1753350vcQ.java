package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.input.live.model.WebcastAnnouncementInfo;

/* renamed from: X.0vcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1753350vcQ {

    @SerializedName("webcast_announcement")
    public final WebcastAnnouncementInfo LIZ;

    public final WebcastAnnouncementInfo LIZ() {
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{webcast_announcement:");
        sb.append(this.LIZ);
        sb.append("}\n");
        return StringBuilderCache.release(sb);
    }
}
