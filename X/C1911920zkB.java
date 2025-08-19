package X;

import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.data.DitoActionModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911920zkB {
    public static final void LIZ(BaseDitoView<?> baseDitoView, float f) {
        String str;
        Intrinsics.checkNotNullParameter(baseDitoView, "<this>");
        BaseDitoModel model = baseDitoView.getModel();
        if (model == null || (str = model.LIZIZ.LIZIZ) == null) {
            str = "";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("alpha", Float.valueOf(f));
        baseDitoView.getDitoViewModel().i.LIZLLL(new C1911960zkF(new DitoActionModel("nav_bar_alpha_change", linkedHashMap, null), str, baseDitoView.getModel(), (Map) null, 24));
    }
}
