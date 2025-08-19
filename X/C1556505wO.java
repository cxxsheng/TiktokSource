package X;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1556505wO implements InterfaceC1540405tn {
    public final C1544905uW a;
    public InterfaceC1558805wl b;
    public final PropertyOwner c;

    @Override // X.InterfaceC1540405tn
    public final Property<Boolean> DX() {
        return null;
    }

    @Override // X.InterfaceC1540405tn
    public final boolean LP0() {
        return false;
    }

    @Override // X.InterfaceC1540405tn
    public final boolean Pr0() {
        return true;
    }

    @Override // X.InterfaceC1540405tn
    public final List<View.OnTouchListener> Tm0() {
        return null;
    }

    @Override // X.InterfaceC1540405tn
    public final List<DialogInterface.OnKeyListener> ak() {
        return null;
    }

    @Override // X.InterfaceC1540405tn
    public final /* bridge */ /* synthetic */ Object ci0() {
        return null;
    }

    @Override // X.InterfaceC1540405tn
    public final InterfaceC639450Ovs getLiveStream() {
        return null;
    }

    @Override // X.InterfaceC1540405tn
    public final InterfaceC316240CLb getLiveVideoClientFactory() {
        return null;
    }

    @Override // X.InterfaceC1540405tn
    public final /* bridge */ /* synthetic */ Object jQ() {
        return null;
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    @Override // X.InterfaceC1540405tn
    public final PropertyOwner IL() {
        return this.c;
    }

    @Override // X.InterfaceC1540405tn
    public final Bundle D70() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC1540405tn
    public final boolean Qj0() {
        return this.a.LJI;
    }

    @Override // X.InterfaceC1540405tn
    public final Fragment getFragment() {
        return this.a.LIZ;
    }

    @Override // X.InterfaceC1540405tn
    public final LiveMode getLiveMode() {
        return this.a.LJIIJ;
    }

    @Override // X.InterfaceC1540405tn
    public final Room getRoom() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC1540405tn
    public final EnterRoomExtra getRoomExtra() {
        return this.a.LJIIIZ;
    }

    @Override // X.InterfaceC1540405tn
    public final boolean isNestedOutside() {
        return this.a.LJIJI;
    }

    @Override // X.InterfaceC1540405tn
    public final boolean isPortrait() {
        return this.a.LIZJ;
    }

    @Override // X.InterfaceC1540405tn
    public final AbstractC1554105w0 tk0() {
        return this.a.LJIIL;
    }

    @Override // X.InterfaceC1540405tn
    public final C04R9 MN() {
        C04R9 c04r9 = this.a.LJIIZILJ;
        if (c04r9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("roomLogger");
            return null;
        }
        return c04r9;
    }

    @Override // X.InterfaceC1540405tn
    public final FragmentManager getChildFragmentManager() {
        FragmentManager childFragmentManager = this.a.LIZ.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        return childFragmentManager;
    }

    @Override // X.InterfaceC1540405tn
    public final RadioStateCallback getRadioStateCallback() {
        C1544905uW c1544905uW = this.a;
        RadioStateCallback radioStateCallback = c1544905uW.LJIILJJIL;
        if (radioStateCallback == null) {
            RadioStateCallback radioStateCallback2 = new RadioStateCallback() { // from class: X.05wP
                @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
                public final void onWaitingListChanged(List<ILinkPlayerInfoBridge> list) {
                    Iterator<RadioStateCallback> it = this.a.a.LJIILIIL.iterator();
                    while (it.hasNext()) {
                        it.next().onWaitingListChanged(list);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
                public final void onGuestTalkStateUpdated(IBaseUser iBaseUser, boolean z) {
                    Iterator<RadioStateCallback> it = this.a.a.LJIILIIL.iterator();
                    while (it.hasNext()) {
                        it.next().onGuestTalkStateUpdated(iBaseUser, z);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
                public final void onSilenceStateChanged(String str, boolean z) {
                    Iterator<RadioStateCallback> it = this.a.a.LJIILIIL.iterator();
                    while (it.hasNext()) {
                        it.next().onSilenceStateChanged(str, z);
                    }
                }

                @Override // com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback
                public final void onTalkStateUpdated(String str, boolean z) {
                    Iterator<RadioStateCallback> it = this.a.a.LJIILIIL.iterator();
                    while (it.hasNext()) {
                        it.next().onTalkStateUpdated(str, z);
                    }
                }
            };
            c1544905uW.LJIILJJIL = radioStateCallback2;
            return radioStateCallback2;
        }
        return radioStateCallback;
    }

    @Override // X.InterfaceC1540405tn
    public final FragmentActivity ii() {
        return this.a.LIZ.getActivity();
    }

    @Override // X.InterfaceC1540405tn
    public final boolean isAudienceLandscape() {
        if (this.a.LIZIZ && (!r1.LIZJ)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1540405tn
    public final boolean isAudiencePortrait() {
        C1544905uW c1544905uW = this.a;
        if (c1544905uW.LIZIZ && c1544905uW.LIZJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1540405tn
    public final InterfaceC1558805wl oR() {
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl == null) {
            InterfaceC1558805wl interfaceC1558805wlLJI = C1572805z1.LJI(this.a.LJFF);
            this.b = interfaceC1558805wlLJI;
            return interfaceC1558805wlLJI;
        }
        return interfaceC1558805wl;
    }

    @Override // X.InterfaceC1540405tn
    public final FragmentManager ox() {
        FragmentManager parentFragmentManager = this.a.LIZ.getParentFragmentManager();
        Intrinsics.checkNotNullExpressionValue(parentFragmentManager, "getParentFragmentManager(...)");
        return parentFragmentManager;
    }

    public C1556505wO(C1544905uW interactionContext) {
        Intrinsics.checkNotNullParameter(interactionContext, "interactionContext");
        this.a = interactionContext;
        PropertyOwner<Boolean> propertyOwner = interactionContext.LJJI;
        propertyOwner.getClass();
        this.c = propertyOwner;
    }
}
