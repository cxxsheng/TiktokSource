package X;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.PrecisionMatch")
/* renamed from: X.0AMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265750AMw {

    @SerializedName("sponsor_open_id")
    public String LIZ;

    @SerializedName("matchers")
    public List<C265770AMy> LIZIZ;

    @SerializedName("match_reason")
    public String LIZJ;

    @SerializedName("wait_seconds")
    public long LIZLLL;

    @SerializedName("precision_match_id")
    public long LJ;
}
