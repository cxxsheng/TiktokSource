package X;

import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;

/* renamed from: X.1Csd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248401Csd {
    public final boolean LIZ;
    public final List<Interceptor> LIZIZ;
    public final List<Converter.Factory> LIZJ;

    public C2248401Csd(List list, List list2, int i) {
        list = (i & 8) != 0 ? null : list;
        list2 = (i & 16) != 0 ? null : list2;
        this.LIZ = false;
        this.LIZIZ = list;
        this.LIZJ = list2;
    }
}
