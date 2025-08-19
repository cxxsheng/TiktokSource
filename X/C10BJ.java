package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BJ, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10BJ {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("channel_page_response")
    public final ChannelPageResponse LIZIZ;

    @SerializedName("log_pb")
    public final LogPbBean LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Extra LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10BJ)) {
            return false;
        }
        C10BJ c10bj = (C10BJ) obj;
        return this.LIZ == c10bj.LIZ && Intrinsics.areEqual(this.LIZIZ, c10bj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10bj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10bj.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ChannelPageResponse channelPageResponse = this.LIZIZ;
        int iHashCode = (i + (channelPageResponse == null ? 0 : channelPageResponse.hashCode())) * 31;
        LogPbBean logPbBean = this.LIZJ;
        int iHashCode2 = (iHashCode + (logPbBean == null ? 0 : logPbBean.hashCode())) * 31;
        Extra extra = this.LIZLLL;
        return iHashCode2 + (extra != null ? extra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelTabResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", channelPageResponse=");
        sb.append(this.LIZIZ);
        sb.append(", logPbBean=");
        sb.append(this.LIZJ);
        sb.append(", extraLog=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChannelPageResponse LIZ() {
        return this.LIZIZ;
    }

    public final Extra LIZIZ() {
        return this.LIZLLL;
    }

    public final LogPbBean LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C10BJ() {
        this(0, null, null, null);
    }

    public C10BJ(int i, ChannelPageResponse channelPageResponse, LogPbBean logPbBean, Extra extra) {
        this.LIZ = i;
        this.LIZIZ = channelPageResponse;
        this.LIZJ = logPbBean;
        this.LIZLLL = extra;
    }
}
