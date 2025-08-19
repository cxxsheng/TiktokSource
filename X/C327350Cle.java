package X;

import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.android.ecom.arch.slice.SlcContext;
import com.bytedance.android.shopping.anchorv4.topnav.AnchorV4TopNavComponent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327350Cle {
    public final SlcContext LIZ;
    public final Map<String, Object> LIZIZ;
    public final InterfaceC327940Cmb LIZJ;
    public LinearLayout LIZLLL;
    public FrameLayout LJ;
    public String LJFF;
    public String LJI;

    public C327350Cle(SlcContext slcContext, Map map, AnchorV4TopNavComponent topNavComponent) {
        Intrinsics.checkNotNullParameter(topNavComponent, "topNavComponent");
        this.LIZ = slcContext;
        this.LIZIZ = map;
        this.LIZJ = topNavComponent;
    }
}
