package X;

import com.bytedance.android.shopping.model.VisualSearchLogData;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271981DpZ extends C328940CoD {
    public final Set<String> c;
    public VisualSearchLogData d;

    public C2271981DpZ() {
        super(0);
        this.c = new LinkedHashSet();
        this.d = new VisualSearchLogData("", "", "", "");
    }

    public final void Yk1(String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        doEventAction("click_visual_search_exit", TuplesKt.to("exit_type", exitType), TuplesKt.to("lab_luckypig_obj", this.d.getLabLuckPigObjString()));
    }
}
