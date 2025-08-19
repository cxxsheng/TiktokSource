package X;

import com.ss.android.ugc.aweme.homepage.caption.CaptionBusiness;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.homepage.caption.HomeCaptionAbility;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYC, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XYC implements C0XUX {
    public final /* synthetic */ C0XUX LIZ;
    public final /* synthetic */ HomeCaptionAbility LIZIZ;

    @Override // X.C0XUX
    public final void onClickClose() {
        C0XUX c0xux = this.LIZ;
        if (c0xux != null) {
            c0xux.onClickClose();
        }
    }

    @Override // X.C0XUX
    public final void LIZ() {
        String componentId;
        String id;
        C0XUW c0xuwLIZLLL;
        String id2;
        C0XUW c0xuwLIZLLL2;
        CaptionBusiness captionBusiness;
        C0XUW c0xuwLIZLLL3;
        CaptionBusiness captionBusiness2;
        C0XUX c0xux = this.LIZ;
        if (c0xux != null) {
            c0xux.LIZ();
        }
        HomeCaptionAbility homeCaptionAbility = this.LIZIZ;
        C0XYD c0xyd = homeCaptionAbility.d;
        CaptionBusiness captionBusiness3 = null;
        if (c0xyd != null) {
            componentId = c0xyd.getComponentId();
        } else {
            componentId = null;
        }
        homeCaptionAbility.h = componentId;
        HomeCaptionAbility homeCaptionAbility2 = this.LIZIZ;
        C0XYD c0xyd2 = homeCaptionAbility2.d;
        if (c0xyd2 != null && (c0xuwLIZLLL3 = c0xyd2.LIZLLL()) != null && (captionBusiness2 = c0xuwLIZLLL3.LIZLLL) != null) {
            id = captionBusiness2.getId();
        } else {
            id = null;
        }
        homeCaptionAbility2.i = id;
        HomeCaptionAbility homeCaptionAbility3 = this.LIZIZ;
        if (homeCaptionAbility3.g) {
            Set<String> set = C853790XUo.LIZ;
            C0XYD c0xyd3 = homeCaptionAbility3.d;
            if (c0xyd3 == null || (c0xuwLIZLLL2 = c0xyd3.LIZLLL()) == null || (captionBusiness = c0xuwLIZLLL2.LIZLLL) == null || (id2 = captionBusiness.getId()) == null) {
                id2 = "unknown";
            }
            C853790XUo.LIZIZ(id2, true);
        }
        C0XYD c0xyd4 = this.LIZIZ.d;
        if (c0xyd4 != null) {
            c0xyd4.onShow();
        }
        C0XYD c0xyd5 = this.LIZIZ.d;
        if (c0xyd5 != null && (c0xuwLIZLLL = c0xyd5.LIZLLL()) != null) {
            captionBusiness3 = c0xuwLIZLLL.LIZLLL;
        }
        if (captionBusiness3 == CaptionBusiness.SIDE_BAR_ENTRANCE_CAPTION) {
            HomeCaptionAbility homeCaptionAbility4 = this.LIZIZ;
            homeCaptionAbility4.j = homeCaptionAbility4.d;
        }
    }

    @Override // X.C0XUX
    public final void LIZJ(String str) {
        C0XUX c0xux = this.LIZ;
        if (c0xux != null) {
            c0xux.LIZJ(str);
        }
        C0XYD c0xyd = this.LIZIZ.d;
        if (c0xyd != null) {
            c0xyd.onClick();
        }
    }

    public C0XYC(C0XUX c0xux, HomeCaptionAbility homeCaptionAbility) {
        this.LIZ = c0xux;
        this.LIZIZ = homeCaptionAbility;
    }

    @Override // X.C0XUX
    public final void LIZLLL(CaptionShowFailedReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0XUX c0xux = this.LIZ;
        if (c0xux != null) {
            c0xux.LIZLLL(reason, str);
        }
        this.LIZIZ.LIZ();
    }

    @Override // X.C0XUX
    public final void LIZIZ(CaptionDismissReason reason, String str) {
        String id;
        C0XUW c0xuwLIZLLL;
        CaptionBusiness captionBusiness;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0XUX c0xux = this.LIZ;
        if (c0xux != null) {
            c0xux.LIZIZ(reason, str);
        }
        HomeCaptionAbility homeCaptionAbility = this.LIZIZ;
        if (homeCaptionAbility.g) {
            Set<String> set = C853790XUo.LIZ;
            C0XYD c0xyd = homeCaptionAbility.d;
            if (c0xyd == null || (c0xuwLIZLLL = c0xyd.LIZLLL()) == null || (captionBusiness = c0xuwLIZLLL.LIZLLL) == null || (id = captionBusiness.getId()) == null) {
                id = "unknown";
            }
            C853790XUo.LIZIZ(id, false);
        }
        C0XYD c0xyd2 = this.LIZIZ.d;
        if (c0xyd2 != null) {
            c0xyd2.onDismiss();
        }
        this.LIZIZ.LIZ();
    }
}
