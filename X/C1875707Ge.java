package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_impl.component.multicamera.linkedroom.MultiCameraLinkedRoomContext;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1875707Ge implements InterfaceC1884007Jj, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1884007Jj
    public final NextLiveData<Boolean> LIZJ() {
        NextLiveData<Boolean> nextLiveData;
        Object value;
        C1HOT gameStickerServiceV2;
        C183O c183oLJFF;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (gameStickerServiceV2 = liveService.getGameStickerServiceV2()) != null && (c183oLJFF = gameStickerServiceV2.LJFF(GameStickerScene.ENTER)) != null) {
            nextLiveData = c183oLJFF.i;
        } else {
            nextLiveData = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGameStickerShowEvent : value = ");
        if (nextLiveData == null || (value = nextLiveData.getValue()) == null) {
            value = "null";
        }
        sb.append(value);
        StringBuilderCache.release(sb);
        return nextLiveData;
    }

    @Override // X.InterfaceC1884007Jj
    public final MutableLiveData<Boolean> LJFF() {
        MutableLiveData<Boolean> mutableLiveData;
        Object value;
        C0ZOY c0zoyGameExtraRenderController;
        C1685206c3 c1685206c3LIZLLL;
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null && (c0zoyGameExtraRenderController = currentClient.gameExtraRenderController()) != null && (c1685206c3LIZLLL = c0zoyGameExtraRenderController.LIZLLL()) != null) {
            mutableLiveData = c1685206c3LIZLLL.LIZ;
        } else {
            mutableLiveData = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGameExtraViewShowEvent : value = ");
        if (mutableLiveData == null || (value = mutableLiveData.getValue()) == null) {
            value = "null";
        }
        sb.append(value);
        StringBuilderCache.release(sb);
        return mutableLiveData;
    }

    @Override // X.InterfaceC1884007Jj
    public final boolean LIZIZ(DataCenter dataCenter) {
        int iIntValue;
        boolean z;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isInLinkState ");
        if (iIntValue != 0) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(" ： linkState = ");
        sb.append(iIntValue);
        StringBuilderCache.release(sb);
        if (iIntValue == 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1884007Jj
    public final void LIZ(DataCenter dataCenter, Observer<KVData> observer) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(observer, "observer");
        dataCenter.observe("data_link_state", observer);
    }

    @Override // X.InterfaceC1884007Jj
    public final void LIZLLL(DataCenter dataCenter, MultiCameraLinkedRoomContext observer) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(observer, "observer");
        dataCenter.removeObserver("data_link_state", observer);
    }

    @Override // X.InterfaceC1884007Jj
    public final void LJII(int i, DataCenter dataCenter) {
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_ugc_linked_room_state_change", new C1875807Gf(i));
        }
        RxBus.LIZJ().LIZ(new C1587250rIW(false, true, "UGC_LINKED_ROOM"));
    }
}
