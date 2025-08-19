package com.bytedance.android.livesdk.chatroom.widget.unionlive;

import X.C1483580obJ;
import X.C1634230sWI;
import X.C1676506ae;
import X.C1783506ru;
import X.C1783606rv;
import X.InterfaceC1162204Zt;
import X.InterfaceC1646006Pv;
import X.InterfaceC918970Zue;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS91S0100000_3;
import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.widget.unionlive.anchor.AnchorUnionLiveDataContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.GuestAnchor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.UnionLiveInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes34.dex */
public final class UnionAnchorWidget extends RoomRecyclableWidget implements Observer<KVData> {
    public final boolean a;
    public final C1676506ae b;
    public RecyclerView c;
    public TextView d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d41c6;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public UnionAnchorWidget() {
        this(false);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (this.a) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(300L);
            duration.start();
            return duration;
        }
        return super.startShowAnimation();
    }

    public UnionAnchorWidget(boolean z) {
        this.a = z;
        this.b = new C1676506ae();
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
        this.c = (RecyclerView) findViewById(R.id._3tf_res_0x7f0ac16e);
        this.d = (TextView) findViewById(R.id._3th_res_0x7f0ac170);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        RoomContext dataContext;
        InterfaceC1162204Zt<Room> room;
        Room value;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 560852175 && key.equals("data_union_room_change") && (dataContext = getDataContext()) != null && (room = dataContext.getRoom()) != null && (value = room.getValue()) != null) {
                Jg(value);
                Ig(value);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Ig(Room room) {
        List<GuestAnchor> list;
        InterfaceC1162204Zt interfaceC1162204ZtAm0;
        InterfaceC1162204Zt interfaceC1162204ZtAm02;
        UnionLiveInfo unionLiveInfo = room.unionLiveInfo;
        if (unionLiveInfo == null) {
            return;
        }
        C1783606rv c1783606rv = C1783506ru.d;
        LiveRoomPermission liveRoomPermission = LiveRoomPermission.LJJII;
        c1783606rv.getClass();
        boolean zLIZIZ = C1783606rv.LIZIZ(liveRoomPermission);
        RoomContext dataContext = getDataContext();
        if (dataContext == null) {
            return;
        }
        if ((DataCenterExtensionsKt.isAnchor(this.dataCenter, false) || zLIZIZ) && (list = unionLiveInfo.guestAnchors) != null && (!list.isEmpty())) {
            InterfaceC1646006Pv value = dataContext.Yn1().getValue();
            if (value != null && (interfaceC1162204ZtAm02 = value.Am0()) != null && ((Boolean) interfaceC1162204ZtAm02.getValue()).booleanValue()) {
                return;
            }
            if (!dataContext.Yn1().hasValue()) {
                dataContext.Yn1().LIZLLL(new AnchorUnionLiveDataContext());
            }
            InterfaceC1646006Pv value2 = dataContext.Yn1().getValue();
            if (value2 == null || (interfaceC1162204ZtAm0 = value2.Am0()) == null) {
                return;
            }
            interfaceC1162204ZtAm0.setValue(Boolean.TRUE);
        }
    }

    public final void Jg(Room room) {
        String str;
        List<GuestAnchor> list;
        User user;
        final ArrayList arrayList = new ArrayList();
        User owner = room.getOwner();
        if (owner != null) {
            arrayList.add(owner);
        }
        String str2 = (String) this.dataCenter.get("data_joint_anchor_id", "");
        UnionLiveInfo unionLiveInfo = room.unionLiveInfo;
        if (unionLiveInfo != null && (list = unionLiveInfo.guestAnchors) != null) {
            for (GuestAnchor guestAnchor : list) {
                if (guestAnchor != null && guestAnchor.isUnionStarted() && (user = guestAnchor.user) != null) {
                    if (UserIdCompat.Companion.compareEqual(user.getIdStr(), str2) && !room.unionLiveInfo.fixSort) {
                        arrayList.add(1, user);
                    } else {
                        arrayList.add(user);
                    }
                }
            }
        }
        C1676506ae c1676506ae = this.b;
        c1676506ae.getClass();
        final List<User> list2 = c1676506ae.a;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList, list2) { // from class: X.06aj
            public final List<User> a;
            public final List<User> b;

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
                if (!Intrinsics.areEqual(this.b.get(i).getIdStr(), this.a.get(i2).getIdStr())) {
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
                if (!Intrinsics.areEqual(this.b.get(i).getIdStr(), this.a.get(i2).getIdStr())) {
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
        diffResultCalculateDiff.dispatchUpdatesTo(c1676506ae);
        ((ArrayList) c1676506ae.a).clear();
        ((ArrayList) c1676506ae.a).addAll(arrayList);
        TextView textView = this.d;
        if (textView != null) {
            UnionLiveInfo unionLiveInfo2 = room.unionLiveInfo;
            if (unionLiveInfo2 == null || (str = unionLiveInfo2.avatarDescription) == null) {
                str = "共创团队";
            }
            textView.setText(str);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Room> room;
        Room value;
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this.context, 0, false));
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.b);
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            recyclerView3.setItemAnimator(null);
        }
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null && (value = room.getValue()) != null) {
            Jg(value);
            Ig(value);
        }
        View view = this.contentView;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 172));
        }
        View view2 = this.contentView;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJIILJJIL(0, view2);
            LayoutParamExtensionsKt.LJIIJJI(view2, 0);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_union_room_change", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && Intrinsics.areEqual(dataCenter2.get("data_extra_open_union_live_panel", (String) Boolean.FALSE), Boolean.TRUE)) {
            runWithRoomEntered(new ALambdaS887S0100000_3(this, 733));
        }
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1483580obJ.class).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS91S0100000_3(this, 490));
    }
}
