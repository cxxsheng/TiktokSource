package X;

import com.bytedance.android.btm.api.model.PageFinder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C351820Dk1 {
    public final String LIZ;
    public final String LIZIZ;
    public final PageFinder LIZJ;
    public final Map<String, String> LIZLLL;

    public C351820Dk1(String actionName, String str, PageFinder pageFinder, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZ = actionName;
        this.LIZIZ = str;
        this.LIZJ = pageFinder;
        this.LIZLLL = params;
    }
}
