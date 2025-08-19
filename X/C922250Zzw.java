package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsDialogListener;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.dislike.RecommendLivePromptDialog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zzw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C922250Zzw implements ILiveRecommendToFriendsService {
    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final boolean isFirstRecommend() {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        if (interfaceC922270ZzyLIZ != null) {
            return interfaceC922270ZzyLIZ.isFirstRecommend();
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final void setIsFirstRecommend() {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        if (interfaceC922270ZzyLIZ != null) {
            interfaceC922270ZzyLIZ.setIsFirstRecommend();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final boolean isRoomRecommended(long j) {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        if (interfaceC922270ZzyLIZ != null) {
            return interfaceC922270ZzyLIZ.LJ(j);
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final void removeRoomRecommended(long j) {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        if (interfaceC922270ZzyLIZ != null) {
            interfaceC922270ZzyLIZ.LIZIZ(j);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final void setRoomRecommended(long j) {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        if (interfaceC922270ZzyLIZ != null) {
            interfaceC922270ZzyLIZ.LIZJ(j);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final boolean canShowItem(Room room) {
        InterfaceC925600a5L interfaceC925600a5L;
        User owner;
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn() || (interfaceC925600a5L = (InterfaceC925600a5L) C0ZU1.LIZ(InterfaceC925600a5L.class)) == null || !((Boolean) interfaceC925600a5L.getLiveSettingValue("allow_recommend_to_friends", Boolean.FALSE)).booleanValue() || room == null || (((owner = room.getOwner()) != null && owner.getSecret() == 1) || room.isMediaRoom())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final void postRecommendEvent(long j, boolean z) {
        EventBusWrapper.post(new C922240Zzv(1L, j, z));
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final Disposable getRoomRecommendStatus(long j, ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback) {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        C1092850eR6 c1092850eR6 = null;
        if (interfaceC922270ZzyLIZ == null) {
            return null;
        }
        if (iLiveRecommendToFriendsCallback != null) {
            c1092850eR6 = new C1092850eR6(iLiveRecommendToFriendsCallback);
        }
        return interfaceC922270ZzyLIZ.LIZLLL(j, c1092850eR6);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final Disposable cancelRecommendRoom(long j, boolean z, ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback) {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        C1092850eR6 c1092850eR6 = null;
        if (interfaceC922270ZzyLIZ == null) {
            return null;
        }
        if (iLiveRecommendToFriendsCallback != null) {
            c1092850eR6 = new C1092850eR6(iLiveRecommendToFriendsCallback);
        }
        return interfaceC922270ZzyLIZ.LJFF(j, z, c1092850eR6);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final Disposable recommendRoom(long j, boolean z, ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback) {
        InterfaceC922270Zzy interfaceC922270ZzyLIZ = C922330a04.LIZ();
        C1092850eR6 c1092850eR6 = null;
        if (interfaceC922270ZzyLIZ == null) {
            return null;
        }
        if (iLiveRecommendToFriendsCallback != null) {
            c1092850eR6 = new C1092850eR6(iLiveRecommendToFriendsCallback);
        }
        return interfaceC922270ZzyLIZ.LIZ(j, z, c1092850eR6);
    }

    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService
    public final DialogFragment showPromptDialog(FragmentManager fragmentManager, C1794806tj c1794806tj, ILiveRecommendToFriendsDialogListener iLiveRecommendToFriendsDialogListener) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        RecommendLivePromptDialog.Companion.getClass();
        RecommendLivePromptDialog recommendLivePromptDialog = null;
        if (c1794806tj != null && iLiveRecommendToFriendsDialogListener != null) {
            recommendLivePromptDialog = new RecommendLivePromptDialog();
            recommendLivePromptDialog.params = c1794806tj;
            recommendLivePromptDialog.listener = iLiveRecommendToFriendsDialogListener;
        }
        if ((recommendLivePromptDialog instanceof RecommendLivePromptDialog) && recommendLivePromptDialog != null) {
            recommendLivePromptDialog.showNow(fragmentManager);
        }
        return recommendLivePromptDialog;
    }
}
