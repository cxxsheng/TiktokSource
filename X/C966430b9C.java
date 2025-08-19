package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0b9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966430b9C {

    @SerializedName("time_throttle")
    public final long LIZ = 43200000;

    @SerializedName("modify_throttle")
    public final int LIZIZ = 5;

    @SerializedName("support_group_type")
    public final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"0", ProfileManager.VERSION, GeckoXAdapter.DEFAULT_BUCKET_ID, "16", "20", "21"});

    @SerializedName("support_msg_type")
    public final List<Integer> LIZLLL = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7, 83});

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }
}
