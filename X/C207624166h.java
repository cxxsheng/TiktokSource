package X;

import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207624166h {
    public static final Map<String, AbstractC1023460cdB<?, ?>> LIZ = new LinkedHashMap();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final Map<String, C166T> LIZJ = new LinkedHashMap();
    public static final Map<String, String> LIZLLL = new LinkedHashMap();

    @JvmStatic
    public static final void LIZIZ(DitoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        String strValueOf = String.valueOf(viewModel.hashCode());
        LIZ.remove(strValueOf);
        LIZJ.remove(strValueOf);
        LIZIZ.remove(strValueOf);
    }

    public static List LIZ(DitoViewModel ditoViewModel) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = C1912220zkf.LJ(ditoViewModel).iterator();
        while (it.hasNext()) {
            BaseDitoModel baseDitoModel = (BaseDitoModel) it.next();
            if (baseDitoModel instanceof C1009530cGi) {
                Object objLIZJ = baseDitoModel.LIZJ();
                if ((objLIZJ instanceof Aweme) && objLIZJ != null) {
                    arrayList.add(objLIZJ);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c7  */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.util.ArrayList] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(final com.bytedance.locallife.dito.model.BaseDitoModel r8) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207624166h.LIZJ(com.bytedance.locallife.dito.model.BaseDitoModel):void");
    }
}
