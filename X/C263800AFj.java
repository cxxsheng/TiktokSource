package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.BurstInfo")
/* renamed from: X.0AFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263800AFj {

    @SerializedName("burst_time_remain_seconds")
    public long LIZ;

    @SerializedName("multiple")
    public long LIZIZ;

    @SerializedName("property_definition_id")
    public long LIZJ;

    @SerializedName("property_icon")
    public ImageModel LIZLLL;
}
