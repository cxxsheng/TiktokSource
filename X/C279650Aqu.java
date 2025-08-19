package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Aqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279650Aqu {

    @SerializedName("style")
    public int LIZ;

    @SerializedName("support_entrances")
    public List<String> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("opt_duplicate")
    public boolean LIZJ = true;

    @SerializedName("pass_link_scene")
    public final List<String> LIZLLL = CollectionsKt__CollectionsJVMKt.listOf(GeckoXAdapter.DEFAULT_BUCKET_ID);

    @SerializedName("opt_error_ret")
    public final boolean LJ = true;

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final List<String> LJ() {
        return this.LIZIZ;
    }
}
