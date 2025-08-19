package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316680CMt {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final MultiChannelInfo LIZJ;
    public final String LIZLLL;

    public C316680CMt() {
        this(null, null, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C316680CMt)) {
            return false;
        }
        C316680CMt c316680CMt = (C316680CMt) obj;
        return this.LIZ == c316680CMt.LIZ && this.LIZIZ == c316680CMt.LIZIZ && Intrinsics.areEqual(this.LIZJ, c316680CMt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c316680CMt.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        MultiChannelInfo multiChannelInfo = this.LIZJ;
        return ((i + (multiChannelInfo == null ? 0 : multiChannelInfo.hashCode())) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StartEngineParams(needPushStream=");
        sb.append(this.LIZ);
        sb.append(", enableAllRemoteRender=");
        sb.append(this.LIZIZ);
        sb.append(", multiChannelInfo=");
        sb.append(this.LIZJ);
        sb.append(", channelId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C316680CMt(MultiChannelInfo multiChannelInfo, String channelId, int i) {
        boolean z;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        multiChannelInfo = (i & 4) != 0 ? null : multiChannelInfo;
        channelId = (i & 8) != 0 ? "" : channelId;
        Intrinsics.checkNotNullParameter(channelId, "channelId");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = multiChannelInfo;
        this.LIZLLL = channelId;
    }
}
