package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.SkinSelection;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607600rpL implements InterfaceC1607360rox {
    public AbstractC1607590rpK LIZ;
    public AbstractC1607460rp7 LIZIZ;
    public final C1607630rpO LIZJ = new InterfaceC1607680rpT() { // from class: X.0rpO
        @Override // X.InterfaceC1607680rpT
        public final void LJIIJ() {
            C1607610rpM c1607610rpM;
            AbstractC1607460rp7 abstractC1607460rp7 = this.LIZ.LIZIZ;
            if ((abstractC1607460rp7 instanceof C1607610rpM) && (c1607610rpM = (C1607610rpM) abstractC1607460rp7) != null) {
                c1607610rpM.LIZJ(null);
            }
        }

        @Override // X.InterfaceC1607680rpT
        public final void LIZLLL(boolean z) {
            C1607610rpM c1607610rpM;
            AbstractC1607460rp7 abstractC1607460rp7 = this.LIZ.LIZIZ;
            if ((abstractC1607460rp7 instanceof C1607610rpM) && (c1607610rpM = (C1607610rpM) abstractC1607460rp7) != null) {
                c1607610rpM.LIZIZ(z);
            }
        }

        @Override // X.InterfaceC1607680rpT
        public final void LJIIIIZZ(SkinSelection skinSelection) {
            C1607610rpM c1607610rpM;
            VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
            C1607600rpL c1607600rpL = this.LIZ;
            AbstractC1607460rp7 abstractC1607460rp7 = c1607600rpL.LIZIZ;
            DataCenter widgetDataCenter = null;
            if ((abstractC1607460rp7 instanceof C1607610rpM) && (c1607610rpM = (C1607610rpM) abstractC1607460rp7) != null) {
                boolean z = false;
                if (skinSelection != null) {
                    AbstractC1607590rpK abstractC1607590rpK = c1607600rpL.LIZ;
                    if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK.LJIIZILJ()) != null) {
                        widgetDataCenter = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
                    }
                    if (skinSelection.LIZ(widgetDataCenter)) {
                        z = true;
                    }
                }
                c1607610rpM.LJIIIZ = z;
                c1607610rpM.LIZIZ(c1607610rpM.LJIIJ);
            }
        }
    };
    public final VSInputSectionType LIZLLL = VSInputSectionType.CONTROL_PORTRAIT;

    @Override // X.InterfaceC1607360rox
    public final void LIZ() {
    }

    @Override // X.InterfaceC1607360rox
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1607360rox
    public final void LJ() {
    }

    @Override // X.InterfaceC1607360rox
    public final VSInputSectionType LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1607360rox
    public final AbstractC1607460rp7 LIZJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0169 A[PHI: r7
      0x0169: PHI (r7v11 X.0rpf) = (r7v6 X.0rpf), (r7v13 X.0rpf) binds: [B:61:0x0167, B:55:0x0156] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b4  */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0rp3] */
    @Override // X.InterfaceC1607360rox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIIIZ(X.AbstractC1607590rpK r10) {
        /*
            Method dump skipped, instructions count: 765
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1607600rpL.LJIIIZ(X.0rpK):android.view.View");
    }

    @Override // X.InterfaceC1607360rox
    public final void LJI(VSInputSectionType sectionType, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        Intrinsics.checkNotNullParameter(view, "view");
        C1607450rp6.LIZ(sectionType, view);
        int i = C1607350row.LIZ[sectionType.ordinal()];
        if (i != 1) {
            if (i == 2 && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e7r)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                return;
            }
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e7h);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
    }
}
