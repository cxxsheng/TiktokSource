package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eYE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097270eYE {

    @SerializedName("styles")
    public final List<C1099210ebM> LIZ;

    @SerializedName("entry_enable")
    public final boolean LIZIZ;

    @SerializedName("speed_config")
    public final C1097280eYF LIZJ;

    public final C1097280eYF LIZ() {
        return this.LIZJ;
    }

    public final List<C1099210ebM> LIZIZ() {
        return this.LIZ;
    }

    public C1097270eYE() {
        this(CollectionsKt__CollectionsKt.emptyList(), true, null);
    }

    public C1097270eYE(List<C1099210ebM> styles, boolean z, C1097280eYF c1097280eYF) {
        Intrinsics.checkNotNullParameter(styles, "styles");
        this.LIZ = styles;
        this.LIZIZ = z;
        this.LIZJ = c1097280eYF;
    }
}
