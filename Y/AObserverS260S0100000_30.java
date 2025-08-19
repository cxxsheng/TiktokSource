package Y;

import X.AbstractBinderC1450780nkP;
import X.AbstractC1432490nGu;
import X.C0BVD;
import X.C1432530nGy;
import X.C1432650nHA;
import X.C1450730nkK;
import X.C1451990nmM;
import X.C1454450nqK;
import X.C2359291HGy;
import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveAction;
import com.bytedance.android.live.broadcast.api.monitor.OpenLiveCostMonitor;
import com.bytedance.android.live.broadcast.api.monitor.game.CoreLinkTrace;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.AnchorSubInteractionFragment;
import com.bytedance.android.live.broadcast.com.bytedance.android.live.broadcast.viewmodel.DeviceStatus;
import com.bytedance.android.live.broadcastgame.AudienceGameWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerMultiCategoryTabView;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerNormalTabView;
import com.bytedance.android.livesdk.chatroom.broadcast.LiveBgBroadcastShellFragment;
import com.bytedance.android.livesdk.chatroom.broadcast.LiveBroadcastShellFragment;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AObserverS260S0100000_30 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
        }
    }

    public AObserverS260S0100000_30(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$2(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        StickerLoadingStatus it = (StickerLoadingStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1432530nGy) aObserverS260S0100000_30.l0).D1(it);
    }

    public static final void onChanged$4(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        CategoryInfoModelList it = (CategoryInfoModelList) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((StickerMultiCategoryTabView) aObserverS260S0100000_30.l0).L1(it);
    }

    public static final void onChanged$7(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        List<Sticker> it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((StickerNormalTabView) aObserverS260S0100000_30.l0).L1(it);
    }

    public static final void onChanged$10(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        LiveMode streamType;
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SHOW_INTERACTION_END);
        Room room = (Room) aObserverS260S0100000_30.l0;
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        OpenLiveCostMonitor.LIZJ(streamType);
    }

    public static final void onChanged$13(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        C1451990nmM c1451990nmM = (C1451990nmM) aObserverS260S0100000_30.l0;
        c1451990nmM.f.setVisibility(8);
        c1451990nmM.e.setVisibility(8);
        AbstractBinderC1450780nkP abstractBinderC1450780nkP = ((C1450730nkK) c1451990nmM.b).K;
        if (abstractBinderC1450780nkP != null) {
            abstractBinderC1450780nkP.startStream(false);
        }
    }

    public static final void onChanged$5(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        StickerLoadingStatus it = (StickerLoadingStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1432490nGu.H1(((StickerMultiCategoryTabView) aObserverS260S0100000_30.l0).getLoading(), it);
    }

    public static final void onChanged$6(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        StickerLoadingStatus it = (StickerLoadingStatus) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC1432490nGu.H1(((StickerNormalTabView) aObserverS260S0100000_30.l0).getLoading(), it);
    }

    public static final void onChanged$9(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        LiveMode streamType;
        Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
        OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SHOW_INTERACTION_END);
        Room room = ((LiveBroadcastShellFragment) aObserverS260S0100000_30.l0).j;
        if (room != null) {
            streamType = room.getStreamType();
        } else {
            streamType = null;
        }
        OpenLiveCostMonitor.LIZJ(streamType);
    }

    public static final void onChanged$1(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "data_linkmic_game_switch")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("observe DATA_LINKMIC_GAME_STATE_CHANGE ");
            sb.append(kVData.getData());
            ALogger.i("AAM.AudienceGameWidget", StringBuilderCache.release(sb));
            AudienceGameWidget audienceGameWidget = (AudienceGameWidget) aObserverS260S0100000_30.l0;
            audienceGameWidget.f = false;
            audienceGameWidget.g = false;
        }
    }

    public static final void onChanged$11(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        C1451990nmM c1451990nmM = (C1451990nmM) aObserverS260S0100000_30.l0;
        c1451990nmM.getClass();
        if (((Boolean) obj).booleanValue()) {
            c1451990nmM.f.setVisibility(8);
            c1451990nmM.e.setVisibility(8);
            AbstractBinderC1450780nkP abstractBinderC1450780nkP = ((C1450730nkK) c1451990nmM.b).K;
            if (abstractBinderC1450780nkP != null) {
                abstractBinderC1450780nkP.startStream(false);
            }
        }
    }

    public static final void onChanged$12(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        C1451990nmM c1451990nmM = (C1451990nmM) aObserverS260S0100000_30.l0;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            if (!c1451990nmM.i && bool.booleanValue()) {
                c1451990nmM.f.setVisibility(0);
                c1451990nmM.e.setVisibility(0);
                return;
            }
            return;
        }
        c1451990nmM.getClass();
    }

    public static final void onChanged$8(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        LiveMode streamType;
        LiveBgBroadcastShellFragment liveBgBroadcastShellFragment = (LiveBgBroadcastShellFragment) aObserverS260S0100000_30.l0;
        if (!liveBgBroadcastShellFragment.h) {
            liveBgBroadcastShellFragment.h = true;
            CoreLinkTrace.LJIIIIZZ(LiveMode.SCREEN_RECORD, "game_broadcast_core_trace_end_show_interaction");
            Map<OpenLiveAction, Long> map = OpenLiveCostMonitor.LIZ;
            OpenLiveCostMonitor.LIZIZ(OpenLiveAction.SHOW_INTERACTION_END);
            Room room = ((LiveBgBroadcastShellFragment) aObserverS260S0100000_30.l0).f;
            if (room != null) {
                streamType = room.getStreamType();
            } else {
                streamType = null;
            }
            OpenLiveCostMonitor.LIZJ(streamType);
        }
    }

    public static final void onChanged$3(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        long id;
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1432650nHA stickerListAdapter = ((C1432530nGy) aObserverS260S0100000_30.l0).getStickerListAdapter();
        stickerListAdapter.getClass();
        Sticker stickerLIZIZ = stickerListAdapter.e.LIZIZ();
        if (stickerLIZIZ != null) {
            id = stickerLIZIZ.getId();
        } else {
            id = 0;
        }
        stickerListAdapter.j = id;
        ((ArrayList) stickerListAdapter.h).clear();
        ((ArrayList) stickerListAdapter.h).addAll(it);
        ((ArrayList) stickerListAdapter.i).clear();
        List<Long> list = stickerListAdapter.i;
        List<Sticker> list2 = stickerListAdapter.h;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = ((ArrayList) list2).iterator();
        while (it2.hasNext()) {
            arrayList.add(Long.valueOf(((Sticker) it2.next()).getId()));
        }
        ((ArrayList) list).addAll(arrayList);
        stickerListAdapter.notifyDataSetChanged();
    }

    public static final void onChanged$0(AObserverS260S0100000_30 aObserverS260S0100000_30, Object obj) {
        MutableLiveData<Integer> mutableLiveData;
        if (Intrinsics.areEqual(((KVData) obj).getData(), Boolean.TRUE)) {
            C1454450nqK c1454450nqK = ((AnchorSubInteractionFragment) aObserverS260S0100000_30.l0).viewModel;
            if (c1454450nqK != null && (mutableLiveData = c1454450nqK.e) != null) {
                Integer value = mutableLiveData.getValue();
                int type = DeviceStatus.PLAYING.getType();
                if (value != null && value.intValue() == type) {
                    C0BVD c0bvdLIZ = C0BVD.LIZ();
                    Context context = ((AnchorSubInteractionFragment) aObserverS260S0100000_30.l0).getContext();
                    c0bvdLIZ.getClass();
                    LiveDialog.Builder builder = new LiveDialog.Builder(context, 10);
                    builder.LJI(R.string.__res_0x7f11a4f6);
                    builder.LIZ.LIZLLL = "当前设备正在转播画面，是否断开？";
                    builder.LIZIZ(0, R.string.__res_0x7f119424, new ACListenerS554S0100000_30((AnchorSubInteractionFragment) aObserverS260S0100000_30.l0, 11));
                    builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS554S0100000_30((AnchorSubInteractionFragment) aObserverS260S0100000_30.l0, 12));
                    builder.LJII();
                    C2359291HGy.LIZLLL().sendLog("subdevice_disconnect_confirm_pop_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("room_id", String.valueOf(((AnchorSubInteractionFragment) aObserverS260S0100000_30.l0).roomId))), new Object[0]);
                    return;
                }
            }
            ((AnchorSubInteractionFragment) aObserverS260S0100000_30.l0).closeLive();
        }
    }
}
