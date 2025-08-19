package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.video.AVScene;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329710CpS {
    public final AnchorV4VM LIZ;
    public final Context LIZIZ;
    public final ViewGroup LIZJ;
    public final C329840Cpf LIZLLL;
    public final C329850Cpg LJ;
    public InterfaceC329750CpW LJFF;
    public final Map<String, Object> LJI;
    public final C326560CkN LJII;
    public Runnable LJIIIIZZ;

    public final boolean LIZ() {
        if (this.LIZLLL.LIZLLL == AVScene.CONTENT_PRODUCT_DETAIL_HEADER) {
            return true;
        }
        return false;
    }

    public C329710CpS(AnchorV4VM anchorV4VM, Context context, ViewGroup container, C329840Cpf playerConfig, C329850Cpg uiConfig, InterfaceC329750CpW interfaceC329750CpW, Map<String, ? extends Object> map, C326560CkN c326560CkN) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(playerConfig, "playerConfig");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = anchorV4VM;
        this.LIZIZ = context;
        this.LIZJ = container;
        this.LIZLLL = playerConfig;
        this.LJ = uiConfig;
        this.LJFF = interfaceC329750CpW;
        this.LJI = map;
        this.LJII = c326560CkN;
    }
}
