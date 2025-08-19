package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.usercenter.internal.model.api.SyncMsgPayload;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Erl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382100Erl {

    @SerializedName("msg_payloads")
    public final SyncMsgPayload LIZ;

    @SerializedName("params")
    public final C383910Eug LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C382100Erl)) {
            return false;
        }
        C382100Erl c382100Erl = (C382100Erl) obj;
        return Intrinsics.areEqual(this.LIZ, c382100Erl.LIZ) && Intrinsics.areEqual(this.LIZIZ, c382100Erl.LIZIZ);
    }

    public final int hashCode() {
        SyncMsgPayload syncMsgPayload = this.LIZ;
        int iHashCode = (syncMsgPayload == null ? 0 : syncMsgPayload.hashCode()) * 31;
        C383910Eug c383910Eug = this.LIZIZ;
        return iHashCode + (c383910Eug != null ? c383910Eug.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleCheckData(payloads=");
        sb.append(this.LIZ);
        sb.append(", params=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C382100Erl() {
        this(null, null);
    }

    public C382100Erl(SyncMsgPayload syncMsgPayload, C383910Eug c383910Eug) {
        this.LIZ = syncMsgPayload;
        this.LIZIZ = c383910Eug;
    }
}
