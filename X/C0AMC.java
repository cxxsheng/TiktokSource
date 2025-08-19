package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.data.MultipleMatches3")
/* renamed from: X.0AMC, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMC {

    @SerializedName("user_infos")
    public Map<String, C265380ALl> LIZ;

    @SerializedName("current_match")
    public long LIZIZ;

    @SerializedName("end")
    public boolean LIZJ;

    @SerializedName("winner_open_id")
    public String LIZLLL;

    @SerializedName("current_winner_open_id")
    public String LJ;
}
