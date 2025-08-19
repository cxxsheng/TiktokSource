package X;

import Y.AActionS415S0200000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.gift.IGiftCoreService;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_CHAT_CHANNEL_GIFT_BLOCK_FIX;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelMemberManagerDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578600r4Z implements Observer<KVData> {
    public RoomContext a;
    public DataCenter b;
    public InterfaceC1579000r5D c;
    public Context d;
    public CompositeDisposable e;

    public final void LIZJ(InterfaceC1579180r5V channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_room_channel_show_invite_dialog", new C1578530r4S(false, null, channel));
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        Context context;
        InterfaceC1579000r5D interfaceC1579000r5D;
        InterfaceC1579180r5V interfaceC1579180r5VLIZJ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        InterfaceC1579180r5V interfaceC1579180r5VLIZJ2;
        InterfaceC1579000r5D interfaceC1579000r5D2;
        KVData data = kVData;
        Intrinsics.checkNotNullParameter(data, "data");
        String key = data.getKey();
        if (key != null && key.hashCode() == -1575056762 && key.equals("cmd_p0_widget_loaded") && (context = this.d) != null) {
            DataCenter dataCenter = this.b;
            if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
                Boolean bool = Boolean.FALSE;
                if (Intrinsics.areEqual(dataCenter.get("data_pending_show_create_chat_channel", (String) bool), Boolean.TRUE)) {
                    dataCenter.lambda$put$1("data_pending_show_create_chat_channel", bool);
                    RoomContext roomContext = this.a;
                    if (roomContext != null && (interfaceC1579000r5D2 = this.c) != null) {
                        C1578620r4b.LIZ(context, roomContext, interfaceC1579000r5D2, new C1578630r4c(true, 0L, false, new C1578720r4l("landscape")), dataCenter).LIZJ(this.e);
                    }
                }
            }
            DataCenter dataCenter2 = this.b;
            if (dataCenter2 != null && DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
                Boolean bool2 = Boolean.FALSE;
                Object obj = dataCenter2.get("data_pending_show_chat_channel_member_panel", (String) bool2);
                Boolean bool3 = Boolean.TRUE;
                if (Intrinsics.areEqual(obj, bool3)) {
                    dataCenter2.lambda$put$1("data_pending_show_chat_channel_member_panel", bool2);
                    RoomContext roomContext2 = this.a;
                    if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null) {
                        long roomId = value.getRoomId();
                        InterfaceC1579000r5D interfaceC1579000r5D3 = this.c;
                        if (interfaceC1579000r5D3 != null && (interfaceC1579180r5VLIZJ2 = ChatChannelUtils.LIZJ(this.a)) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChannelMemberManagerDialog(context, dataCenter2, roomId, interfaceC1579180r5VLIZJ2, interfaceC1579000r5D3));
                            dataCenter2.lambda$put$1("match_scroll_to_chat_channel", bool3);
                        }
                    }
                }
            }
            DataCenter dataCenter3 = this.b;
            if (dataCenter3 != null && DataCenterExtensionsKt.isPortrait(dataCenter3, true)) {
                Boolean bool4 = Boolean.FALSE;
                Object obj2 = dataCenter3.get("data_pending_show_chat_channel_invite_panel", (String) bool4);
                Boolean bool5 = Boolean.TRUE;
                if (Intrinsics.areEqual(obj2, bool5)) {
                    dataCenter3.lambda$put$1("data_pending_show_chat_channel_invite_panel", bool4);
                    RoomContext roomContext3 = this.a;
                    if (roomContext3 != null && (interfaceC1579000r5D = this.c) != null && (interfaceC1579180r5VLIZJ = ChatChannelUtils.LIZJ(roomContext3)) != null) {
                        C1578620r4b.LIZIZ(context, roomContext3, interfaceC1579000r5D, dataCenter3).LJ(interfaceC1579180r5VLIZJ, null);
                        dataCenter3.lambda$put$1("match_scroll_to_chat_channel", bool5);
                    }
                }
            }
        }
    }

    public static void LIZ(DataCenter dataCenter, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableGiftAndEnterAnim disable=");
        sb.append(z);
        C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
        if (z) {
            IGiftCoreService iGiftCoreService = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
            if (iGiftCoreService != null) {
                iGiftCoreService.setNeedShowGiftEffectSwitch(false);
            }
            C1578610r4a c1578610r4a = new C1578610r4a();
            c1578610r4a.LIZ = 5;
            c1578610r4a.LIZIZ = false;
            dataCenter.lambda$put$1("cmd_enter_widget_visible_change", c1578610r4a);
            return;
        }
        IGiftCoreService iGiftCoreService2 = (IGiftCoreService) ServiceManager.getService(IGiftCoreService.class);
        if (iGiftCoreService2 != null) {
            iGiftCoreService2.setNeedShowGiftEffectSwitch(true);
        }
        C1578610r4a c1578610r4a2 = new C1578610r4a();
        c1578610r4a2.LIZ = 5;
        c1578610r4a2.LIZIZ = true;
        dataCenter.lambda$put$1("cmd_enter_widget_visible_change", c1578610r4a2);
    }

    public final void LIZIZ(Context context, RoomContext roomContext, InterfaceC1579000r5D manager, DataCenter dataCenter) {
        DataCenter dataCenter2;
        InterfaceC1579000r5D interfaceC1579000r5D;
        C1579190r5W config;
        InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ;
        InterfaceC1162204Zt<C1578920r55> state;
        Disposable disposableLIZ;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = roomContext;
        this.b = dataCenter;
        this.c = manager;
        this.d = context;
        this.e = new CompositeDisposable();
        if (manager.getConfig().LIZ == ContainerType.MultiTab) {
            InterfaceC1578860r4z interfaceC1578860r4z = new InterfaceC1578860r4z() { // from class: X.0r4d
                @Override // X.InterfaceC1578860r4z
                public final void Bb(long j, Throwable th) {
                }

                @Override // X.InterfaceC1578860r4z
                public final void D1(long j) {
                }

                @Override // X.InterfaceC1578860r4z
                public final void L1(long j) {
                }

                @Override // X.InterfaceC1578860r4z
                public final void M4(long j, long j2, Long l, Long l2, Throwable th) {
                }

                @Override // X.InterfaceC1578860r4z
                public final void P6() {
                }

                @Override // X.InterfaceC1578860r4z
                public final void V8(long j) {
                }

                @Override // X.InterfaceC1578860r4z
                public final void h0(long j) {
                }

                @Override // X.InterfaceC1578860r4z
                public final void u2() {
                }

                @Override // X.InterfaceC1578860r4z
                public final void Mb() {
                    DataCenter dataCenter3 = this.a.b;
                    if (dataCenter3 != null) {
                        dataCenter3.lambda$put$1("match_scroll_to_chat_channel", Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC1578860r4z
                public final void Dg(InterfaceC1579180r5V channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                }

                @Override // X.InterfaceC1578860r4z
                public final void S9(List<? extends InterfaceC1579180r5V> channels) {
                    Intrinsics.checkNotNullParameter(channels, "channels");
                }

                @Override // X.InterfaceC1578860r4z
                public final void af(InterfaceC1579180r5V channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                }

                @Override // X.InterfaceC1578860r4z
                public final void f3(InterfaceC1579180r5V channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                }

                @Override // X.InterfaceC1578860r4z
                public final void p6(InterfaceC1579180r5V channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                }

                @Override // X.InterfaceC1578860r4z
                public final void F0(InterfaceC1579180r5V channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    DataCenter dataCenter3 = this.a.b;
                    if (dataCenter3 != null) {
                        dataCenter3.lambda$put$1("match_scroll_to_chat_channel", Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC1578860r4z
                public final void i6(InterfaceC1579180r5V channel) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    DataCenter dataCenter3 = this.a.b;
                    if (dataCenter3 != null) {
                        dataCenter3.lambda$put$1("match_scroll_to_chat_channel", Boolean.TRUE);
                    }
                }

                @Override // X.InterfaceC1578860r4z
                public final void Ab(long j, C1578890r52 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC1578860r4z
                public final void F1(long j, C1578880r51 response) {
                    Intrinsics.checkNotNullParameter(response, "response");
                }

                @Override // X.InterfaceC1578860r4z
                public final void Vf(InterfaceC1579180r5V channel, int i) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                }

                @Override // X.InterfaceC1578860r4z
                public final void Vc(InterfaceC1579180r5V channel, C1579400r5r c1579400r5r) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    DataCenter dataCenter3 = this.a.b;
                    if (dataCenter3 != null) {
                        dataCenter3.lambda$put$1("match_scroll_to_chat_channel", Boolean.TRUE);
                    }
                }
            };
            InterfaceC1579000r5D interfaceC1579000r5D2 = this.c;
            if (interfaceC1579000r5D2 != null) {
                interfaceC1579000r5D2.ic0(interfaceC1578860r4z);
            }
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS415S0200000_32(this, interfaceC1578860r4z, 14)), this.e);
        } else {
            RoomContext roomContext2 = this.a;
            if (roomContext2 != null && (dataCenter2 = this.b) != null && (interfaceC1579000r5D = this.c) != null && (config = interfaceC1579000r5D.getConfig()) != null && config.LJ && (interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ(roomContext2)) != null && (state = interfaceC1579360r5nLJIIIIZZ.getState()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(state, new ALambdaS505S0200000_32(this, dataCenter2, 163))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ, this.e);
            }
        }
        if (LIVE_CHAT_CHANNEL_GIFT_BLOCK_FIX.INSTANCE.getValue().booleanValue()) {
            RxUtilKt.LIZIZ(roomContext.Fm1().onValueChanged().subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS255S0300000_32(roomContext, this, dataCenter, 27), 283)), this.e);
        }
        dataCenter.observe("cmd_p0_widget_loaded", this);
    }
}
