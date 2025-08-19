package X;

import android.content.Context;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.anchorv4.components.ScreenCaptureManager;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333080Cut extends AbstractC333690Cvs implements InterfaceC331950Ct4 {
    public final AnchorV4VM c;
    public final ScreenCaptureManager d;

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onPause() {
        this.d.LJFF();
    }

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onResume() {
        this.d.LJI();
    }

    public C333080Cut(Context context, AnchorV4VM anchorV4VM, PageFinder pageFinder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        this.c = anchorV4VM;
        this.d = new ScreenCaptureManager(context, anchorV4VM, pageFinder, new InterfaceC2347681GoN() { // from class: X.0Cv9
            @Override // X.InterfaceC2347681GoN
            public final Boolean LIZ() {
                return null;
            }

            @Override // X.InterfaceC2347681GoN
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC2347681GoN
            public final String LIZJ() {
                CommonMeta commonMetaBl1 = this.LIZ.c.bl1();
                if (commonMetaBl1 != null) {
                    return commonMetaBl1.getScreenShotPopupSchema();
                }
                return null;
            }

            @Override // X.InterfaceC2347681GoN
            public final String LIZLLL() {
                CommonMeta commonMetaBl1 = this.LIZ.c.bl1();
                if (commonMetaBl1 != null) {
                    return commonMetaBl1.getScreenShotPhotoSchema();
                }
                return null;
            }
        });
    }
}
