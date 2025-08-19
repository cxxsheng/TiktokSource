package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.AbstractC1578660r4f;
import X.C07F3;
import X.C07FE;
import X.C1578490r4O;
import X.C1585570rFo;
import X.C16028069f;
import X.C1621630sBy;
import X.C636650OrM;
import X.InterfaceC1162204Zt;
import X.InterfaceC1579000r5D;
import X.InterfaceC1580710r7y;
import X.InterfaceC1702406ep;
import Y.AActionS415S0200000_32;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.IRoomChannelService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelLandscapeDialog;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelLandscapeDialog extends LiveDialogFragment implements C07FE, Observer<KVData> {
    public static final C1585570rFo Companion = new C1585570rFo();
    public static final int DIALOG_WIDTH = C1621630sBy.LIZJ(345.0f);
    public long channelId;
    public CompositeDisposable compositeDisposable;
    public DataCenter dataCenter;
    public RoomContext roomContext;

    @JvmStatic
    public static final void open(Context context, RoomContext roomContext, DataCenter dataCenter, long j) {
        Companion.getClass();
        C1585570rFo.LIZ(context, roomContext, dataCenter, j);
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return DIALOG_WIDTH;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<ChatChannelLinkStateController> interfaceC1702406epQg0;
        ChatChannelLinkStateController value;
        RoomContext roomContext = this.roomContext;
        if (roomContext != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) != null && (interfaceC1702406epQg0 = interfaceC1580710r7yLIZ.qg0()) != null && (value = interfaceC1702406epQg0.getValue()) != null) {
            long j = this.channelId;
            value.g = 0L;
            value.al1(j, ChannelLinkStateEvent.LandscapeDialogHide);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = ChatChannelUtils.LJ(this.roomContext);
        if (interfaceC1162204ZtLJ != null) {
            interfaceC1162204ZtLJ.setValue(Boolean.FALSE);
        }
        MatchRoomLandScapeAnimUtil.LIZ.LJI("ChatChannelLandscapeDialog");
        super.dismissAllowingStateLoss();
        C07F3.LIZLLL().LJFF();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        dismissAllowingStateLoss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b76);
        setAnimationType("right");
        setVertical(false);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        if (context != null) {
            return new LiveStandardSheetDialog(context, OrientationUtils.LJIIL(), false, false, false);
        }
        return super.onCreateDialog(bundle);
    }

    private final void initChatChannelWidget(DataCenter dataCenter, RoomContext roomContext) {
        IRoomChannelService iRoomChannelService = (IRoomChannelService) ServiceManager.getService(IRoomChannelService.class);
        if (iRoomChannelService != null) {
            RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(this, getView());
            recyclableWidgetManagerGV.setDataCenter(dataCenter);
            recyclableWidgetManagerGV.setWidgetConfigHandler(new C16028069f(roomContext));
            recyclableWidgetManagerGV.load(R.id._095_res_0x7f0ab125, (Widget) iRoomChannelService.createChatChannelLandscapeWidget(this.channelId), false);
            if (C636650OrM.LJIIIIZZ) {
                recyclableWidgetManagerGV.load(R.id._095_res_0x7f0ab125, iRoomChannelService.getChatChannelAtmosphereWidget(), false);
            }
            if (C636650OrM.LJFF) {
                recyclableWidgetManagerGV.BV(R.id._095_res_0x7f0ab125, iRoomChannelService.getChatChannelIMEmojiAnimWidget());
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Dialog dialog;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<ChatChannelLinkStateController> interfaceC1702406epQg0;
        ChatChannelLinkStateController value;
        Intrinsics.checkNotNullParameter(view, "view");
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIJJ("ChatChannelLandscapeDialog", this, -1);
        C07F3.LIZLLL().LIZ();
        super.onViewCreated(view, bundle);
        this.compositeDisposable = new CompositeDisposable();
        RoomContext roomContext = this.roomContext;
        DataCenter dataCenter = this.dataCenter;
        if (roomContext != null && dataCenter != null) {
            initChatChannelWidget(dataCenter, roomContext);
            dataCenter.observe("cmd_chat_channel_close_landscape_dialog", this);
            AbstractC1578660r4f abstractC1578660r4f = new AbstractC1578660r4f() { // from class: X.0r9V
                @Override // X.AbstractC1578660r4f
                public final void LIZ(InterfaceC1579180r5V chatChannel, boolean z) {
                    Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
                }

                @Override // X.AbstractC1578660r4f
                public final void LIZIZ(long j) {
                    ChatChannelLandscapeDialog chatChannelLandscapeDialog = this.a;
                    if (chatChannelLandscapeDialog.channelId == j) {
                        chatChannelLandscapeDialog.dismiss();
                    }
                }
            };
            InterfaceC1579000r5D interfaceC1579000r5DLIZIZ = ChatChannelUtils.LIZIZ(roomContext);
            if (interfaceC1579000r5DLIZIZ != null) {
                interfaceC1579000r5DLIZIZ.ic0(abstractC1578660r4f);
            }
            RxUtilKt.LIZIZ(Disposables.LIZ(new AActionS415S0200000_32(roomContext, abstractC1578660r4f, 15)), this.compositeDisposable);
        }
        RoomContext roomContext2 = this.roomContext;
        if (roomContext2 != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext2)) != null && (interfaceC1702406epQg0 = interfaceC1580710r7yLIZ.qg0()) != null && (value = interfaceC1702406epQg0.getValue()) != null) {
            long j = this.channelId;
            value.g = j;
            value.al1(j, ChannelLinkStateEvent.LandscapeDialogShow);
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJ = ChatChannelUtils.LJ(this.roomContext);
        if (interfaceC1162204ZtLJ != null) {
            interfaceC1162204ZtLJ.setValue(Boolean.TRUE);
        }
        if (!PadConfigUtils.LIZJ() && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id._1fo_res_0x7f0ab2a4)) != null) {
            LayoutParamExtensionsKt.LJIILIIL(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, DIALOG_WIDTH);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d38d1, viewGroup, false);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(DIALOG_WIDTH, -1);
        layoutParams.gravity = 8388613;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
