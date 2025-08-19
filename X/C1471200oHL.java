package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.stamp.MemoryAbilityGetStatusResponse.Data")
/* renamed from: X.0oHL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471200oHL {

    @SerializedName("remember_status")
    public int LIZ;

    @SerializedName("remember_card_status")
    public int LIZIZ;

    @SerializedName("show_live_data")
    public int LIZJ;

    @SerializedName("show_important_card")
    public int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryAbilityGetStatusResponse{rememberStatus=");
        sb.append(this.LIZ);
        sb.append(", rememberCardStatus=");
        sb.append(this.LIZIZ);
        sb.append(", showLiveData=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
