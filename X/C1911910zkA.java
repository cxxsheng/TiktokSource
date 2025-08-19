package X;

import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911910zkA {
    public static final void LIZ(BaseDitoView<?> baseDitoView, float f) {
        String str;
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        BaseDitoModel model = baseDitoView.getModel();
        if (model == null || (str = model.LIZIZ.LIZIZ) == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("alpha", Float.valueOf(f));
        baseDitoView.getDitoViewModel().i.LIZJ(new C1911940zkD(new DitoActionModel("nav_bar_alpha_change", linkedHashMap, null), str, baseDitoView.getModel()));
    }
}
