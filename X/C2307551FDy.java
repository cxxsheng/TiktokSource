package X;

import com.bytedance.ies.effecteditor.swig.UIAnnotationCompletion;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1FDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307551FDy extends UIAnnotationCompletion {
    public static final List<C2307551FDy> LIZIZ = new ArrayList();
    public final C1FE2 LIZ;

    @Override // com.bytedance.ies.effecteditor.swig.UIAnnotationCompletion
    public final void onSuccess() {
        C2307541FDx.LIZIZ(this.LIZ);
        List<C2307551FDy> list = LIZIZ;
        synchronized (list) {
            ((ArrayList) list).remove(this);
        }
    }

    public C2307551FDy(C1FE2 c1fe2) {
        this.LIZ = c1fe2;
        List<C2307551FDy> list = LIZIZ;
        synchronized (list) {
            ((ArrayList) list).add(this);
        }
    }

    @Override // com.bytedance.ies.effecteditor.swig.UIAnnotationCompletion
    public final void onError(UIAnnotationErrorCode uIAnnotationErrorCode) {
        C2307541FDx.LIZ(this.LIZ, uIAnnotationErrorCode);
        List<C2307551FDy> list = LIZIZ;
        synchronized (list) {
            ((ArrayList) list).remove(this);
        }
    }
}
