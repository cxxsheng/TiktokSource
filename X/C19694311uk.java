package X;

import com.bytedance.android.gamecp.common.track.GPCommonFilterName;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19694311uk {
    public final HashMap<GPCommonFilterName, C0IQF<?>> LIZ;
    public final C19605711gS LIZIZ;
    public final boolean LIZJ;

    public C19694311uk(HashMap<GPCommonFilterName, C0IQF<?>> paramFiltersMap, C19605711gS inheritConfig, boolean z) {
        Intrinsics.checkNotNullParameter(paramFiltersMap, "paramFiltersMap");
        Intrinsics.checkNotNullParameter(inheritConfig, "inheritConfig");
        this.LIZ = paramFiltersMap;
        this.LIZIZ = inheritConfig;
        this.LIZJ = z;
    }
}
