package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.PopularCardMessage.PopularCardInfo")
/* renamed from: X.09Y7, reason: invalid class name */
/* loaded from: classes51.dex */
public class C09Y7 {

    @SerializedName("status")
    public int LIZ;

    @SerializedName("start_time")
    public long LIZIZ;

    @SerializedName("end_time")
    public long LIZJ;

    @SerializedName("enter_number")
    public int LIZLLL;

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }
}
