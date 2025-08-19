package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04vW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1296304vW extends C1296504vY implements InterfaceC1129004Mz, ILiveAudienceEndFragment {
    public InterfaceC1296404vX c;

    @Override // X.C1296504vY, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/vs_host/VSEndDelegateFragment";
    }

    @Override // X.C1296504vY, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VSEndDelegateFragment";
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void hT(int i) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onHideFragment() {
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX != null) {
            interfaceC1296404vX.onHideFragment();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onHideInteractionFragment() {
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX != null) {
            interfaceC1296404vX.onHideInteractionFragment();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onShowFragment() {
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX != null) {
            interfaceC1296404vX.onHideFragment();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final boolean fragmentIsVisible() {
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX == null || !interfaceC1296404vX.fragmentIsVisible()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1129004Mz
    public final boolean onBackPressed() {
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX == null || !interfaceC1296404vX.onBackPressed()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final View backToMainView() {
        View viewBackToMainView;
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX == null || (viewBackToMainView = interfaceC1296404vX.backToMainView()) == null) {
            return new View(getContext());
        }
        return viewBackToMainView;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final Room getCurRoom() {
        Room room;
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        IRoom curRoom = null;
        if (interfaceC1296404vX != null) {
            curRoom = interfaceC1296404vX.getCurRoom();
        }
        if (!(curRoom instanceof Room) || (room = (Room) curRoom) == null) {
            return new Room();
        }
        return room;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setDataCenter(DataCenter dataCenter) {
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX != null) {
            interfaceC1296404vX.setDataCenter(dataCenter);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setMicRoomNotLoyalUser(boolean z) {
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX != null) {
            interfaceC1296404vX.setMicRoomNotLoyalUser(z);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        Fragment fragmentSelf;
        Bundle arguments;
        super.onActivityCreated(bundle);
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX != null && (fragmentSelf = interfaceC1296404vX.self()) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null && (arguments = fragmentSelf.getArguments()) != null) {
                arguments.putAll(arguments2);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.tib, fragmentSelf, "VSEndFragment");
            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3be0, viewGroup, false);
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setData(Room room, Function0<Boolean> function0, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(room, "room");
        InterfaceC1296404vX interfaceC1296404vX = this.c;
        if (interfaceC1296404vX != null) {
            interfaceC1296404vX.Vp(room, function0, bundle);
        }
    }
}
