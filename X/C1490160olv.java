package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0olv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490160olv {
    public static final /* synthetic */ int LJ = 0;

    @SerializedName("msg_key")
    public String LIZ;

    @SerializedName("callback_header")
    public String LIZIZ;

    @SerializedName("room_id")
    public String LIZJ;

    @SerializedName("anchor_id")
    public String LIZLLL;

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveHighValueMessage(msgKey=");
        sb.append(this.LIZ);
        sb.append(", refreshRequestTag=");
        sb.append(this.LIZIZ);
        sb.append(", startRoomId=");
        sb.append(this.LIZJ);
        sb.append(", startAnchorId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
