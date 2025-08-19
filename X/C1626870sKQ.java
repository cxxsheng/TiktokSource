package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.gift.IGiftService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sKQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1626870sKQ {
    public FrameLayout LIZ;
    public InterfaceC1605650rmC LIZIZ;
    public InterfaceC1606650rno LIZJ;
    public InterfaceC2354451GzI LIZLLL;

    public final void LIZ() {
        InterfaceC1605650rmC interfaceC1605650rmC;
        InterfaceC1605650rmC interfaceC1605650rmC2 = this.LIZIZ;
        if (interfaceC1605650rmC2 != null) {
            ((C2354331Gz6) interfaceC1605650rmC2).LIZJ = null;
            C2354331Gz6 c2354331Gz6 = (C2354331Gz6) interfaceC1605650rmC2;
            synchronized (c2354331Gz6.LJI) {
                c2354331Gz6.LJFF = null;
            }
        }
        FrameLayout frameLayout = this.LIZ;
        if (frameLayout != null && (interfaceC1605650rmC = this.LIZIZ) != null) {
            ((C2354331Gz6) interfaceC1605650rmC).LIZIZ(frameLayout);
        }
        InterfaceC1605650rmC interfaceC1605650rmC3 = this.LIZIZ;
        if (interfaceC1605650rmC3 != null) {
            ((C2354331Gz6) interfaceC1605650rmC3).LIZLLL();
        }
        this.LIZ = null;
        this.LIZIZ = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(Context context, FrameLayout frameLayout, String filePath, boolean z, C1639550ses c1639550ses, C1639580sev c1639580sev) {
        InterfaceC1605650rmC interfaceC1605650rmC;
        InterfaceC1605650rmC interfaceC1605650rmC2;
        InterfaceC1605650rmC interfaceC1605650rmC3;
        View viewLIZJ;
        ViewParent parent;
        C2354331Gz6 c2354331Gz6LIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (frameLayout == null) {
            return;
        }
        InterfaceC1605650rmC interfaceC1605650rmC4 = this.LIZIZ;
        View viewLIZJ2 = null;
        if (interfaceC1605650rmC4 != null) {
            ((C2354331Gz6) interfaceC1605650rmC4).LIZLLL();
            InterfaceC1606650rno interfaceC1606650rno = this.LIZJ;
            if (interfaceC1606650rno != null) {
                interfaceC1606650rno.onEnd();
            }
            this.LIZIZ = null;
            C1638910sdq.LIZIZ("LynxVideoController", "playerController is not null and release");
        }
        this.LIZ = frameLayout;
        this.LIZJ = c1639550ses;
        this.LIZLLL = c1639580sev;
        if (this.LIZIZ == null && (context instanceof FragmentActivity)) {
            InterfaceC1640410sgG interfaceC1640410sgGGiftPlayControllerManager = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).giftPlayControllerManager();
            if (interfaceC1640410sgGGiftPlayControllerManager != null) {
                c2354331Gz6LIZJ = interfaceC1640410sgGGiftPlayControllerManager.LIZJ((LifecycleOwner) context);
            } else {
                c2354331Gz6LIZJ = null;
            }
            this.LIZIZ = c2354331Gz6LIZJ;
        }
        InterfaceC1605650rmC interfaceC1605650rmC5 = this.LIZIZ;
        if (interfaceC1605650rmC5 != null && (viewLIZJ = ((C2354331Gz6) interfaceC1605650rmC5).LIZJ()) != null && (parent = viewLIZJ.getParent()) != null) {
            ViewGroup viewGroup = (ViewGroup) parent;
            InterfaceC1605650rmC interfaceC1605650rmC6 = this.LIZIZ;
            if (interfaceC1605650rmC6 != null) {
                viewLIZJ2 = ((C2354331Gz6) interfaceC1605650rmC6).LIZJ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZJ2);
        }
        InterfaceC1606650rno interfaceC1606650rno2 = this.LIZJ;
        if (interfaceC1606650rno2 != null && (interfaceC1605650rmC3 = this.LIZIZ) != null) {
            ((C2354331Gz6) interfaceC1605650rmC3).LIZJ = interfaceC1606650rno2;
        }
        InterfaceC2354451GzI interfaceC2354451GzI = this.LIZLLL;
        if (interfaceC2354451GzI != null && (interfaceC1605650rmC2 = this.LIZIZ) != null) {
            ((C2354331Gz6) interfaceC1605650rmC2).LJFF = interfaceC2354451GzI;
        }
        FrameLayout frameLayout2 = this.LIZ;
        if (frameLayout2 != null && (interfaceC1605650rmC = this.LIZIZ) != null) {
            ((C2354331Gz6) interfaceC1605650rmC).LIZ(frameLayout2);
        }
        if (this.LIZIZ == null) {
            C1638910sdq.LIZIZ("LynxVideoController", "playerController is null");
        }
        InterfaceC1605650rmC interfaceC1605650rmC7 = this.LIZIZ;
        if (interfaceC1605650rmC7 != null) {
            C2354271Gz0.LIZ(interfaceC1605650rmC7, filePath, false, z, false, null, 24);
        }
    }
}
