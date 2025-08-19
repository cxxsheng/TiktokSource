package X;

import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.06aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1676006aZ extends MiddlewareRoomRecyclableWidget implements Observer<KVData> {
    public final C1676606af a = new C1676606af();
    public RecyclerView b;
    public TextView c;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d41ab;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(300L);
        duration.start();
        return duration;
    }

    public final void onEvent(C1483580obJ c1483580obJ) {
        View view;
        if (c1483580obJ != null && (view = this.contentView) != null) {
            view.setTranslationY(c1483580obJ.LIZ);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        findViewById(R.id._3tg_res_0x7f0ac16f);
        this.b = (RecyclerView) findViewById(R.id._3tf_res_0x7f0ac16e);
        this.c = (TextView) findViewById(R.id._3th_res_0x7f0ac170);
    }

    public static void Ig(String str) {
        HashMap map = new HashMap();
        map.put("action_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_group_live_member_list_entrance", map, IRoom.class, C274780Aj3.class);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IRoomContextService dataService;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 869073220 && key.equals("data_anchor_together_room_change") && (dataService = getDataService()) != null && (roomDataContext = dataService.getRoomDataContext(this.dataCenter, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
                Jg(value);
            }
        }
    }

    public final void Jg(IRoom iRoom) {
        String string;
        C2584109xk anchorTogetherLive;
        IBaseUser owner;
        C2584109xk anchorTogetherLive2;
        List<IBaseUser> list;
        final ArrayList arrayList = new ArrayList();
        IRoomOthersData roomOthers = iRoom.getRoomOthers();
        if (roomOthers != null && (anchorTogetherLive2 = roomOthers.getAnchorTogetherLive()) != null && (list = anchorTogetherLive2.g) != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        if (arrayList.size() == 1 && (owner = iRoom.getOwner()) != null) {
            arrayList.add(0, owner);
        }
        C1676606af c1676606af = this.a;
        c1676606af.getClass();
        final List<IBaseUser> list2 = c1676606af.a;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList, list2) { // from class: X.06ai
            public final List<IBaseUser> a;
            public final List<IBaseUser> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return RangesKt___RangesKt.coerceAtMost(this.a.size(), 2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return RangesKt___RangesKt.coerceAtMost(this.b.size(), 2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(arrayList, "newList");
                Intrinsics.checkNotNullParameter(list2, "oldList");
                this.a = arrayList;
                this.b = list2;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                if (i == i2 && Intrinsics.areEqual(this.a.get(i2), this.b.get(i))) {
                    return true;
                }
                return false;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                if (!Intrinsics.areEqual(this.b.get(i).getIdString(), this.a.get(i2).getIdString())) {
                    return false;
                }
                if (i == getOldListSize() - 1 && i2 != getNewListSize() - 1) {
                    return false;
                }
                if (i != getOldListSize() - 1 && i2 == getNewListSize() - 1) {
                    return false;
                }
                return true;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                if (!Intrinsics.areEqual(this.b.get(i).getIdString(), this.a.get(i2).getIdString())) {
                    return null;
                }
                if (i == getOldListSize() - 1 && i2 != getNewListSize() - 1) {
                    return 898;
                }
                if (i == getOldListSize() - 1 || i2 != getNewListSize() - 1) {
                    return null;
                }
                return 898;
            }
        });
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(c1676606af);
        ((ArrayList) c1676606af.a).clear();
        ((ArrayList) c1676606af.a).addAll(arrayList);
        TextView textView = this.c;
        if (textView != null) {
            IRoomOthersData roomOthers2 = iRoom.getRoomOthers();
            if (roomOthers2 == null || (anchorTogetherLive = roomOthers2.getAnchorTogetherLive()) == null || (string = anchorTogetherLive.e) == null) {
                Context context = this.context;
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f118f67);
                } else {
                    string = null;
                }
            }
            textView.setText(string);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        Integer numValueOf;
        C2584109xk anchorTogetherLive;
        C2584109xk anchorTogetherLive2;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        RecyclerView recyclerView = this.b;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        }
        RecyclerView recyclerView2 = this.b;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.a);
        }
        RecyclerView recyclerView3 = this.b;
        List<IBaseUser> list = null;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        IRoomContextService dataService = getDataService();
        if (dataService != null && (roomDataContext = dataService.getRoomDataContext(this.dataCenter, 0L)) != null && (room2 = roomDataContext.getRoom()) != null && (value2 = room2.getValue()) != null) {
            Jg(value2);
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLoad cloudCollaborateData:");
            sb.append(value.hashCode());
            sb.append(", ");
            RoomOthersData roomOthersData = value.others;
            if (roomOthersData != null && (anchorTogetherLive2 = roomOthersData.getAnchorTogetherLive()) != null) {
                numValueOf = Integer.valueOf(anchorTogetherLive2.hashCode());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", ");
            RoomOthersData roomOthersData2 = value.others;
            if (roomOthersData2 != null && (anchorTogetherLive = roomOthersData2.getAnchorTogetherLive()) != null) {
                list = anchorTogetherLive.g;
            }
            sb.append(list);
            ALogger.d("LiveAnchorTogetherWidget", StringBuilderCache.release(sb));
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 80));
        }
        View view2 = this.contentView;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJIILJJIL(0, view2);
            LayoutParamExtensionsKt.LJIIJJI(view2, 0);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_anchor_together_room_change", this);
        }
        Ig("show");
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1483580obJ.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 53));
    }
}
