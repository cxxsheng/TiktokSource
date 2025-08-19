package X;

import com.bytedance.ies.effecteditor.swig.UIAnnotationUIType;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.1FDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307351FDe {
    public static volatile C2307351FDe LIZIZ;
    public final Map<UIAnnotationUIType, InterfaceC2307361FDf> LIZ = new HashMap(0);

    public static C2307351FDe LIZ() {
        if (LIZIZ != null) {
            return LIZIZ;
        }
        synchronized (C2307351FDe.class) {
            if (LIZIZ != null) {
                return LIZIZ;
            }
            LIZIZ = new C2307351FDe();
            return LIZIZ;
        }
    }

    public static void LIZIZ(UIAnnotationUIType uIAnnotationUIType, InterfaceC2307361FDf interfaceC2307361FDf) {
        ((HashMap) LIZ().LIZ).put(uIAnnotationUIType, interfaceC2307361FDf);
    }
}
