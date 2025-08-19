package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ie6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254670ie6 {
    public static final C1254670ie6 LIZJ = new C1254670ie6(false, CollectionsKt__CollectionsKt.mutableListOf(new C1253730ica("com.ss.android.ugc.aweme.live.LiveDummyActivity", true, false, "origin_scheme")));

    @SerializedName("enable_report_extra_data")
    public final boolean LIZ;

    @SerializedName("page_report_config_list")
    public final List<C1253730ica> LIZIZ;

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<C1253730ica> LIZIZ() {
        return this.LIZIZ;
    }

    public C1254670ie6() {
        this(false, CollectionsKt__CollectionsKt.mutableListOf(new C1253730ica("com.ss.android.ugc.aweme.live.LiveDummyActivity", true, false, "origin_scheme")));
    }

    public C1254670ie6(boolean z, List<C1253730ica> pageReportConfigList) {
        Intrinsics.checkNotNullParameter(pageReportConfigList, "pageReportConfigList");
        this.LIZ = z;
        this.LIZIZ = pageReportConfigList;
    }
}
