package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.data.TeamTask.Config")
/* renamed from: X.0AMV, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMV {

    @SerializedName("period_config")
    public Map<Long, C0AMX> LIZ;

    @SerializedName("reward_buff_multiple")
    public long LIZIZ;

    @SerializedName("task_type")
    public long LIZJ;
}
