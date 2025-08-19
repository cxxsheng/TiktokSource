package X;

import com.bytedance.android.ec.model.ECApiData;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* renamed from: X.1GkK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345171GkK extends ECApiData {

    @SerializedName("StatusMessage")
    public final String a;

    @SerializedName("StatusCode")
    public final int b = -1;

    @SerializedName("Extra")
    public final Map<String, String> c;

    @SerializedName("RewardTexts")
    public final List<String> d;

    public final int LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.a;
    }

    public final List<String> LIZJ() {
        return this.d;
    }
}
