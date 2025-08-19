package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fe2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139310fe2 {

    @SerializedName("is_open")
    public final boolean LIZ;

    @SerializedName("task_url_android")
    public final String LIZIZ;

    @SerializedName("gecko_channels")
    public final List<String> LIZJ;

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1139310fe2() {
        this(false, "https://tosv.byted.org/obj/gecko-internal/aweme/lite/luckycat/aweme_fission_split/template/aweme_fission_split/task.html?hide_bar=1&hide_back_button=1", CollectionsKt__CollectionsKt.arrayListOf("aweme_fission_spilt"));
    }

    public C1139310fe2(boolean z, String taskUrl, List<String> list) {
        Intrinsics.checkNotNullParameter(taskUrl, "taskUrl");
        this.LIZ = z;
        this.LIZIZ = taskUrl;
        this.LIZJ = list;
    }
}
