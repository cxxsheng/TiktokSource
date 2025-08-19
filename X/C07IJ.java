package X;

import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoDecode;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* renamed from: X.07IJ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07IJ extends Extra {

    @IgnoreProtoFieldCheck
    @IgnoreProtoDecode
    public int a;

    @SerializedName("prompt_curr_count")
    public int b;

    @SerializedName("prompt_max_count")
    public int c;

    @SerializedName("admin_max_count")
    public int d;

    @SerializedName("privilege_extra_info")
    public Map<Long, C1878307He> e;

    @SerializedName("privilege_max_count")
    public Map<Integer, Integer> f;

    public final int LIZ() {
        return this.d;
    }
}
