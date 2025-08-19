package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;

/* renamed from: X.0kID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317980kID {

    @SerializedName("config_style")
    public final C1317950kIA LIZ;

    @SerializedName("aweme_cache")
    public final Map<String, Aweme> LIZIZ;

    public final Map<String, Aweme> LIZ() {
        return this.LIZIZ;
    }

    public final C1317950kIA LIZIZ() {
        return this.LIZ;
    }

    public C1317980kID() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1317980kID(C1317950kIA c1317950kIA, Map<String, ? extends Aweme> map) {
        this.LIZ = c1317950kIA;
        this.LIZIZ = map;
    }
}
