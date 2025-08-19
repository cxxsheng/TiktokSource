package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.api.battle.RivalsRecommendResponse.TabRivals")
/* renamed from: X.0ARR, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARR {

    @SerializedName("rivals")
    public List<C266400APj> LIZ;

    @SerializedName("tab")
    public C0AS0 LIZIZ;

    @SerializedName("group_rivals")
    public Map<Long, C267050ARw> LIZJ;

    @SerializedName("default_group")
    public int LIZLLL;
}
