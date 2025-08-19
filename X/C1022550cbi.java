package X;

import com.google.gson.annotations.SerializedName;
import java.util.Set;

/* renamed from: X.0cbi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022550cbi {

    @SerializedName("strategy_id")
    public final String LIZ;

    @SerializedName("degrade_groups")
    public final Set<Integer> LIZIZ;

    public final Set<Integer> LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1022550cbi() {
        this(null, null);
    }

    public C1022550cbi(String str, Set<Integer> set) {
        this.LIZ = str;
        this.LIZIZ = set;
    }
}
