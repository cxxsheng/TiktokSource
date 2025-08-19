package X;

import Y.AActionS592S0100000_32;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.interactivity.chatchannel.config.RoomChannelWidgetConfigProvider;
import com.bytedance.android.livesdk.interactivity.chatchannel.v2.view.ChannelTrayListViewV2;
import com.bytedance.android.livesdk.interactivity.chatchannel.v2.widget.ChatChannelPresenter;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelMemberManagerDialog;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS40S0200100_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r88, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1580810r88 extends RoomRecyclableWidget implements InterfaceC1586490rHI, InterfaceC1579090r5M {
    public InterfaceC1580850r8C a;
    public C1581320r8x b;
    public RecyclerView c;
    public ViewGroup d;
    public TextView e;
    public LinearLayout f;
    public NoMoreSpaceTextView g;
    public ChannelTrayListViewV2 h;
    public Disposable k;
    public ChatChannelPresenter l;
    public final int n;
    public CompositeDisposable i = new CompositeDisposable();
    public final CompositeDisposable j = new CompositeDisposable();

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1580840r8B f3450m = new RunnableC1580840r8B(this);

    @Override // X.InterfaceC1586490rHI
    public final void LLLLLIL() {
    }

    @Override // X.InterfaceC1586490rHI
    public final void LLLLZLLLI() {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public int getLayoutId() {
        return R.layout.__res_0x7f0d38db;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        if (isScreenPortrait()) {
            return this.n;
        }
        return 0;
    }

    @Override // X.InterfaceC1579090r5M
    public final void A40() {
        MainThreadPostUtils.LIZLLL(this.f3450m);
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            UtilityKotlinExtentionsKt.LJIJJ(recyclerView);
        }
        MainThreadPostUtils.LIZJ(this.f3450m, 50L);
    }

    public final InterfaceC1579000r5D Ig() {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epMS;
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) != null && (interfaceC1702406epMS = interfaceC1580710r7yLIZ.MS()) != null) {
            return interfaceC1702406epMS.getValue();
        }
        return null;
    }

    public C1580810r88() {
        int i;
        if (PadConfigUtils.LIZJ()) {
            i = 0;
        } else if (C636650OrM.LJIIJ) {
            i = 20;
        } else {
            i = 16;
        }
        this.n = i;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        C1578850r4y.LIZIZ("ChatChannelWidget unload");
        MainThreadPostUtils.LIZLLL(this.f3450m);
        this.i.dispose();
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.j.clear();
        ChatChannelPresenter chatChannelPresenter = this.l;
        if (chatChannelPresenter != null) {
            chatChannelPresenter.detachView();
        }
    }

    @Override // X.InterfaceC1579090r5M
    public final void U61(DiffUtil.DiffResult diff) {
        Intrinsics.checkNotNullParameter(diff, "diff");
        ChannelTrayListViewV2 channelTrayListViewV2 = this.h;
        if (channelTrayListViewV2 != null) {
            diff.dispatchUpdatesTo(channelTrayListViewV2.b);
        }
    }

    @Override // X.InterfaceC1579090r5M
    public final void d21(int i) {
        ChannelTrayListViewV2 channelTrayListViewV2 = this.h;
        if (channelTrayListViewV2 != null) {
            channelTrayListViewV2.b.notifyItemRemoved(i);
        }
    }

    @Override // X.InterfaceC1579090r5M
    public final void zr(List<C1579350r5m> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ChannelTrayListViewV2 channelTrayListViewV2 = this.h;
        if (channelTrayListViewV2 != null) {
            C849740XEz c849740XEz = channelTrayListViewV2.b;
            c849740XEz.a = data;
            c849740XEz.notifyDataSetChanged();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        if ((this.n & i) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onEnterClear scene=");
            sb.append(i);
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIJI(contentView);
            C1581320r8x c1581320r8x = this.b;
            if (c1581320r8x != null) {
                c1581320r8x.LIZJ.LJIIL = false;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        if ((this.n & i) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onExitClear scene=");
            sb.append(i);
            C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIL(contentView);
            C1581320r8x c1581320r8x = this.b;
            if (c1581320r8x != null) {
                c1581320r8x.LIZJ.LJIIL = true;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
        C1578850r4y.LIZIZ("ChatChannelWidget init");
        this.h = (ChannelTrayListViewV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.owo);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfo);
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfm);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfn);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfl);
        this.g = (NoMoreSpaceTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wfk);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        InterfaceC1580850r8C publicScreenSyncConfig;
        long id;
        float fLIZIZ;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        RecyclerView recyclerView;
        ViewGroup viewGroup;
        TextView textView;
        PropertyOwner propertyOwnerX3;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Room> room;
        Room value;
        this.f3450m.run();
        C1578850r4y.LIZIZ("ChatChannelWidget load");
        this.i = new CompositeDisposable();
        InterfaceC1579000r5D interfaceC1579000r5DIg = Ig();
        if (interfaceC1579000r5DIg != null) {
            ChatChannelPresenter chatChannelPresenter = new ChatChannelPresenter(interfaceC1579000r5DIg, this.i, getRoomContext(), this.dataCenter);
            this.l = chatChannelPresenter;
            chatChannelPresenter.attachView(this);
        }
        if (this.contentView.getVisibility() != 0) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIL(contentView);
        }
        RoomContext roomContext = getRoomContext();
        if (roomContext != null) {
            publicScreenSyncConfig = new RoomChannelWidgetConfigProvider.PublicScreenSyncConfig(roomContext);
        } else {
            publicScreenSyncConfig = C1581680r9X.LIZ;
        }
        this.a = publicScreenSyncConfig;
        RoomContext roomContext2 = getRoomContext();
        if (roomContext2 != null && (room = roomContext2.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        InterfaceC1579000r5D interfaceC1579000r5DIg2 = Ig();
        if (interfaceC1579000r5DIg2 != null) {
            ALambdaS40S0200100_32 aLambdaS40S0200100_32 = new ALambdaS40S0200100_32(interfaceC1579000r5DIg2, this, id, 7);
            ChannelTrayListViewV2 channelTrayListViewV2 = this.h;
            if (channelTrayListViewV2 != null) {
                channelTrayListViewV2.setTrayClickCallback(aLambdaS40S0200100_32);
            }
            ChannelTrayListViewV2 channelTrayListViewV22 = this.h;
            if (channelTrayListViewV22 != null) {
                UtilityKotlinExtentionsKt.LJIL(channelTrayListViewV22);
            }
        }
        InterfaceC1580850r8C interfaceC1580850r8C = this.a;
        if (interfaceC1580850r8C != null && (recyclerView = this.c) != null && (viewGroup = this.d) != null && (textView = this.e) != null) {
            viewGroup.setMinimumHeight(interfaceC1580850r8C.LJ());
            viewGroup.setBackgroundResource(interfaceC1580850r8C.LIZIZ());
            textView.setTextColor(interfaceC1580850r8C.LIZ());
            textView.setTextSize(0, interfaceC1580850r8C.LIZJ());
            C1581320r8x c1581320r8x = new C1581320r8x(recyclerView, viewGroup, textView, C1621630sBy.LIZJ(8.0f), C636650OrM.LJIILL);
            c1581320r8x.LIZIZ(C1581110r8c.class, new C1581670r9W());
            c1581320r8x.LIZIZ(ViewOnClickListenerC1581590r9O.class, new C1581170r8i());
            c1581320r8x.LIZIZ(C1581130r8e.class, new C1581230r8o());
            c1581320r8x.LIZIZ(C1581120r8d.class, new C1581260r8r());
            c1581320r8x.LIZIZ(C1580350r7O.class, new C1581220r8n());
            c1581320r8x.LIZIZ(ViewOnClickListenerC1581610r9Q.class, new C1581180r8j());
            c1581320r8x.LIZIZ(ViewOnClickListenerC1581600r9P.class, new C1581310r8w(interfaceC1580850r8C.LIZLLL()));
            c1581320r8x.LIZIZ(C1579660r6H.class, new C1581160r8h());
            c1581320r8x.LIZJ.getClass();
            this.b = c1581320r8x;
            InterfaceC1579000r5D interfaceC1579000r5DIg3 = Ig();
            if (interfaceC1579000r5DIg3 != null && (propertyOwnerX3 = interfaceC1579000r5DIg3.x3()) != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(propertyOwnerX3, new ALambdaS505S0200000_32(this, recyclerView, 169))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ, this.i);
            }
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS592S0100000_32(this, 26)), this.i);
        }
        if (ChatChannelUtils.LIZ(getRoomContext()) == ContainerType.PublicScreen && ChatChannelUtils.LJIIJJI(getRoomContext())) {
            fLIZIZ = C1621630sBy.LIZIZ(2.0f);
        } else {
            fLIZIZ = C1621630sBy.LIZIZ(8.0f);
        }
        int i = (int) fLIZIZ;
        ChannelTrayListViewV2 channelTrayListViewV23 = this.h;
        ViewGroup.LayoutParams layoutParams = null;
        if (channelTrayListViewV23 != null) {
            layoutParams = channelTrayListViewV23.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = i;
            ChannelTrayListViewV2 channelTrayListViewV24 = this.h;
            if (channelTrayListViewV24 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(channelTrayListViewV24, marginLayoutParams);
            }
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        RxUtilKt.LIZIZ(ChatChannelUtils.LJIILIIL(dataCenter, new ALambdaS916S0100000_32(this, 584)), this.i);
    }

    @Override // X.InterfaceC1579090r5M
    public final void Bm(int i, int i2) {
        C1580980r8P c1580980r8P;
        C1579350r5m c1579350r5m;
        ChannelTrayListViewV2 channelTrayListViewV2 = this.h;
        if (channelTrayListViewV2 != null) {
            if (i2 == 5) {
                channelTrayListViewV2.b.notifyItemChanged(i);
                return;
            }
            if (i == 0) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = channelTrayListViewV2.a.findViewHolderForAdapterPosition(0);
                Long lValueOf = null;
                if ((viewHolderFindViewHolderForAdapterPosition instanceof C1580980r8P) && (c1580980r8P = (C1580980r8P) viewHolderFindViewHolderForAdapterPosition) != null) {
                    if (i2 != 2) {
                        if (i2 == 6) {
                            return;
                        }
                        channelTrayListViewV2.b.notifyItemChanged(0);
                        return;
                    } else {
                        TextView textView = c1580980r8P.g;
                        Object obj = channelTrayListViewV2.b.a.get(i);
                        if ((obj instanceof C1579350r5m) && (c1579350r5m = (C1579350r5m) obj) != null) {
                            lValueOf = Long.valueOf(c1579350r5m.LJI);
                        }
                        textView.setText(String.valueOf(lValueOf));
                        return;
                    }
                }
                channelTrayListViewV2.b.notifyItemChanged(i);
                return;
            }
            if (i2 != 3 && i2 != 6 && i2 != 7) {
                return;
            }
            channelTrayListViewV2.b.notifyItemChanged(i);
        }
    }

    public void Kg(Context context, long j, InterfaceC1579180r5V chatChannel, InterfaceC1579000r5D chatManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        Intrinsics.checkNotNullParameter(chatManager, "chatManager");
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChannelMemberManagerDialog(context, dataCenter, j, chatChannel, chatManager));
    }

    public static void Jg(String str, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4) {
        String str4;
        Object obj;
        Object obj2;
        if (z) {
            str4 = "manage";
        } else {
            str4 = "switch";
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("click_result", str4);
        String str5 = ProfileManager.VERSION;
        if (!z2) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_red", obj);
        pairArr[2] = TuplesKt.to("create_type", str);
        if (!z3) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[3] = TuplesKt.to("is_creator", obj2);
        pairArr[4] = TuplesKt.to("channel_id", str2);
        pairArr[5] = TuplesKt.to("create_app_id", str3);
        if (!z4) {
            str5 = "0";
        }
        pairArr[6] = TuplesKt.to("is_valid_click", str5);
        middlewareLiveLoggerInst.sendLog("livesdk_live_message_private_chat_tab_click", MapsKt__MapsKt.mapOf(pairArr), C274780Aj3.class, IRoom.class);
    }
}
