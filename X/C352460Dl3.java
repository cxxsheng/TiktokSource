package X;

import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.order.IBuyNowQuery;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352460Dl3 {
    public IBuyNowQuery LIZ = null;
    public String LIZIZ = null;
    public String LIZJ = null;
    public PageFinder LIZLLL = null;
    public long LJ = 0;
    public Float LJFF = null;
    public String LJI = "buyNow";
    public int LJII = 0;
    public boolean LJIIIIZZ = false;
    public Map<String, ? extends Object> LJIIIZ = null;
    public String LJIIJ = null;

    public final boolean LIZ() {
        return Intrinsics.areEqual(this.LJI, "continuePay");
    }

    public final boolean LIZIZ() {
        return Intrinsics.areEqual(this.LJI, "ultimateBuyNow");
    }

    public C352460Dl3(int i) {
    }
}
