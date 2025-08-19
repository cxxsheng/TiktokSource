package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0slB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643460slB {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("enable_pk")
    public boolean LJ;

    @SerializedName("count")
    public int LIZIZ = 1200;

    @SerializedName("interval")
    public long LIZJ = PageSessionHandleDelay.DEFAULT;

    @SerializedName("predict_interval")
    public long LIZLLL = 60000;

    @SerializedName("support_gift_list_page_type")
    public List<Integer> LJFF = CollectionsKt__CollectionsKt.mutableListOf(1, 15);

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZLLL() {
        return this.LJFF;
    }
}
