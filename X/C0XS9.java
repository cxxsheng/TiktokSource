package X;

import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.sidebar.bubble.BaseSideBarBubbleManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XS9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XS9 extends BaseSideBarBubbleManager {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0XS9(Fragment mFragment) {
        super(mFragment);
        Intrinsics.checkNotNullParameter(mFragment, "mFragment");
    }

    public final void LIZLLL(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (Intrinsics.areEqual(this.LJII, businessId) || Intrinsics.areEqual("component_release", businessId)) {
            DuxPopover duxPopover = this.LJIIIIZZ;
            if (duxPopover != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
            }
            this.LJIIIIZZ = null;
            this.LJII = "";
        }
    }

    public final int LIZJ(String pageName, String text) {
        boolean zIsCurrentPager;
        boolean z;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(text, "text");
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.LIZJ.getValue();
        if (abstractC21633419ej != null) {
            zIsCurrentPager = abstractC21633419ej.isCurrentPager(pageName);
        } else {
            zIsCurrentPager = false;
        }
        if (this.LIZ.isResumed() && this.LIZ.isVisible()) {
            z = true;
        } else {
            z = false;
        }
        if (text.length() == 0) {
            return 3;
        }
        if (zIsCurrentPager && z) {
            if (!this.LIZLLL) {
                return 0;
            }
            return 4;
        }
        return 1;
    }
}
