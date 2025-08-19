package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.UploadMsgData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02HM, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HM {

    @SerializedName("msg_list")
    public final List<UploadMsgData> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C02HM) && Intrinsics.areEqual(this.LIZ, ((C02HM) obj).LIZ);
    }

    public final int hashCode() {
        List<UploadMsgData> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestBodyWrapper(msgData=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C02HM() {
        this(null);
    }

    public C02HM(List<UploadMsgData> list) {
        this.LIZ = list;
    }
}
