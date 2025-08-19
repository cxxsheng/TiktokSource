package X;

import com.bytedance.android.ec.core.utils.ECLiveImageUtils;
import java.util.List;

/* renamed from: X.15FM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15FM extends AbstractC20528215Ef {
    public final List<String> LIZ;

    @Override // X.AbstractC20528215Ef
    public final List<String> LIZIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC20528215Ef
    public final <T> T LIZ() {
        T t2;
        List<String> list = this.LIZ;
        if (list == null || (t2 = (T) ECLiveImageUtils.createImageRequests(list)) == null) {
            return null;
        }
        return t2;
    }

    public C15FM(List<String> list) {
        this.LIZ = list;
    }
}
