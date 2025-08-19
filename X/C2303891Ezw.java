package X;

import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ezw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2303891Ezw {
    public static final Map<String, PageInfoStack> LIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Object obj, PageProp pageProp, boolean z) {
        if (!pageProp.getSingleton()) {
            return;
        }
        String str = BtmPageRecorder.LIZ;
        PageInfoStack pageInfoStackLJIIJ = BtmPageRecorder.LJIIJ(obj, z);
        String className = obj.getClass().getName();
        Map<String, PageInfoStack> map = LIZ;
        Object obj2 = ((LinkedHashMap) map).get(className);
        if (obj2 == null) {
            Intrinsics.checkExpressionValueIsNotNull(className, "className");
            map.put(className, pageInfoStackLJIIJ);
            return;
        }
        String btmPre = pageInfoStackLJIIJ.getBtmPre();
        if (btmPre != null && btmPre.length() != 0) {
            Intrinsics.checkExpressionValueIsNotNull(className, "className");
            map.put(className, pageInfoStackLJIIJ);
        } else {
            BtmPageRecorder.LIZLLL.put(new C438700H2b(obj), obj2);
        }
    }
}
