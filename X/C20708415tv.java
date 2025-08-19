package X;

import android.net.Uri;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.ss.android.ugc.aweme.hotspot.share.longimage.LongImageShareDialog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15tv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20708415tv {
    public final InterfaceC20708915u0 LIZ;
    public final InterfaceC20708115ts LIZIZ;
    public HunterContainerView LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public final void LIZ(C20685715qG c20685715qG) {
        HunterContainerView hunterContainerView = this.LIZJ;
        if (hunterContainerView != null) {
            Uri uri = Uri.parse(this.LIZ.getLongImageSchema());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            HunterDynamicData hunterDynamicData = new HunterDynamicData(C20685815qH.LIZ(c20685715qG), null, null, null, null, null, null, null, 1022);
            C20685415qD.LIZ.getClass();
            HunterConfig hunterConfig = new HunterConfig(null, null, null, C20685415qD.LIZLLL, false, null, null, 119);
            hunterConfig.LJIIIIZZ = new InterfaceC2322921FpX() { // from class: X.0teH
                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZ(HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    return null;
                }

                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZIZ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    return Boolean.FALSE;
                }

                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZJ(HunterContext oldHunterContext, HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    return Boolean.FALSE;
                }

                @Override // X.InterfaceC2322921FpX
                public final Boolean LIZLLL(HunterContext oldHunterContext, HunterContext newHunterContext) {
                    Intrinsics.checkNotNullParameter(oldHunterContext, "oldHunterContext");
                    Intrinsics.checkNotNullParameter(newHunterContext, "newHunterContext");
                    return null;
                }
            };
            hunterContainerView.LIZ(uri, hunterDynamicData, hunterConfig, (C2322721FpD) this.LIZLLL.getValue());
        }
        HunterContainerView hunterContainerView2 = this.LIZJ;
        if (hunterContainerView2 != null) {
            hunterContainerView2.registerListener("hotspot_long_image_render_result", (C20708215tt) this.LJ.getValue());
        }
    }

    public C20708415tv(InterfaceC20708915u0 params, LongImageShareDialog callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = params;
        this.LIZIZ = callback;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 291));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 292));
    }
}
