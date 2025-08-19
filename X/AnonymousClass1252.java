package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.1252, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1252 {

    @SerializedName("enable_gmcp_detail_exit_sidebar_animation")
    public boolean LIZ;

    @SerializedName("gmcp_detail_exit_within_seconds")
    public int LIZIZ;

    @SerializedName("gmcp_support_sidebar_channel")
    public List<String> LIZJ;

    @SerializedName("gmcp_detail_exit_support_enter_from")
    public List<String> LIZLLL;

    @SerializedName("gmcp_detail_exit_support_promote_scene")
    public List<String> LJ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZJ;
    }

    public final List<String> LJ() {
        return this.LJ;
    }

    public AnonymousClass1252() {
        this(false, 5, CollectionsKt__CollectionsJVMKt.listOf("108_gamecp_1"), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_follow", "homepage_hot"}), CollectionsKt__CollectionsJVMKt.listOf(UGCMonitor.TYPE_VIDEO));
    }

    public AnonymousClass1252(boolean z, int i, List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = list2;
        this.LJ = list3;
    }
}
