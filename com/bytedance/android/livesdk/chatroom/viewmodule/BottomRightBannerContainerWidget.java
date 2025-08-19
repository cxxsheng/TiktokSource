package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.AbstractC1615370s1s;
import X.C06FN;
import X.C06NY;
import X.C1615380s1t;
import X.C1634230sWI;
import X.InterfaceC1615350s1q;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.ToolbarMiniAppState;
import com.bytedance.android.livesdk.chatroom.event.VideoTalkRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.VisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.message.model.BannerUpdateMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BottomRightBannerContainerWidget extends LiveRecyclableWidget implements InterfaceC1615350s1q, OnMessageListener, Observer<KVData>, C06FN {
    public C1615380s1t a;
    public IMessageManager b;
    public ViewGroup c;
    public final ContentViewHideController d = new ContentViewHideController();
    public final PropertyOwner<Boolean> e;

    public static final class ContentViewHideController {
        public View LIZ;
        public final Set<HideLock> LIZIZ = new LinkedHashSet();

        public enum HideLock {
            MiniApp,
            TalkRoom,
            BlindBox
        }
    }

    @Override // X.InterfaceC1615350s1q
    public final void e3(AbstractC1615370s1s<? extends Widget> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4380;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C06FN
    public final PropertyOwner we() {
        return this.e;
    }

    @Override // X.C06FN
    public final boolean u8() {
        C1615380s1t c1615380s1t = this.a;
        if (c1615380s1t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomRightBannerHolder");
            c1615380s1t = null;
        }
        BottomRightBannerWidget bottomRightBannerWidget = (BottomRightBannerWidget) c1615380s1t.LJ;
        if (bottomRightBannerWidget != null) {
            return bottomRightBannerWidget.f;
        }
        return false;
    }

    public BottomRightBannerContainerWidget() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0s1m
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.e = new PropertyOwner<>(value, AFLambdaS445S0000000_32.get$arr$(12));
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.d.LIZ = null;
        C1615380s1t c1615380s1t = this.a;
        if (c1615380s1t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomRightBannerHolder");
            c1615380s1t = null;
        }
        if (c1615380s1t.LJ != 0) {
            c1615380s1t.LJIILJJIL.setText("");
            c1615380s1t.LJIILIIL.setActualImageResource(0);
            c1615380s1t.LJIILIIL.setBackgroundResource(R.drawable.__res_0x7f0864b7);
            WidgetManager widgetManager = c1615380s1t.LJI;
            if (widgetManager != null) {
                widgetManager.unload(c1615380s1t.LJ);
            }
            c1615380s1t.LJI = null;
            c1615380s1t.LJ = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c1615380s1t.LIZ, c1615380s1t.LIZJ());
            c1615380s1t.hide();
            c1615380s1t.LIZJ.e3(c1615380s1t);
        }
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.dataCenter.removeObserver(this);
    }

    @Override // X.InterfaceC1615350s1q
    public final void A9(AbstractC1615370s1s holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.vu1);
        this.c = viewGroup;
        if (viewGroup != null) {
            ViewGroup viewGroup2 = this.c;
            Intrinsics.checkNotNull(viewGroup2);
            this.a = new C1615380s1t(viewGroup2, this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        BannerInRoomCollection bannerInRoomCollection;
        BannerInRoomCollection.BannerInfo bottomRightBanner;
        if ((iMessage instanceof BannerUpdateMessage) && (bannerInRoomCollection = ((BannerUpdateMessage) iMessage).b) != null && (bottomRightBanner = bannerInRoomCollection.getBottomRightBanner()) != null) {
            C1615380s1t c1615380s1t = this.a;
            if (c1615380s1t == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomRightBannerHolder");
                c1615380s1t = null;
            }
            c1615380s1t.LJ(bottomRightBanner);
        }
    }

    public static void Jg(String str) {
        HashMap map = new HashMap();
        map.put("event_name", "on_adjust_text_message_widget");
        map.put("adjust_reason", "bc_container_extend_banner_change");
        map.put("adjust_param", str);
        LiveTraceLogger.inst().LJIIJJI("ttlive_room", map);
    }

    public final void Ig(ContentViewHideController.HideLock type) {
        int i;
        ContentViewHideController contentViewHideController = this.d;
        contentViewHideController.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        contentViewHideController.LIZIZ.add(type);
        boolean zIsEmpty = contentViewHideController.LIZIZ.isEmpty();
        View view = contentViewHideController.LIZ;
        if (view != null) {
            if (zIsEmpty) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public final void Kg(ContentViewHideController.HideLock type) {
        int i;
        ContentViewHideController contentViewHideController = this.d;
        contentViewHideController.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        contentViewHideController.LIZIZ.remove(type);
        boolean zIsEmpty = contentViewHideController.LIZIZ.isEmpty();
        View view = contentViewHideController.LIZ;
        if (view != null) {
            if (zIsEmpty) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Object data;
        VisibilityChangeEvent visibilityChangeEvent;
        ToolbarMiniAppState toolbarMiniAppState;
        VideoTalkRoomEvent videoTalkRoomEvent;
        KVData kVData = (KVData) obj;
        if (kVData != null && (data = kVData.getData()) != null) {
            String key = kVData.getKey();
            Object obj2 = null;
            switch (key.hashCode()) {
                case -261927283:
                    if (!key.equals("cmd_video_talkroom_state_change")) {
                        return;
                    }
                    if ((data instanceof VideoTalkRoomEvent) && (videoTalkRoomEvent = (VideoTalkRoomEvent) data) != null && videoTalkRoomEvent.what == 0) {
                        Ig(ContentViewHideController.HideLock.TalkRoom);
                        return;
                    } else {
                        Kg(ContentViewHideController.HideLock.TalkRoom);
                        return;
                    }
                case 985679695:
                    if (!key.equals("data_bottom_right_state")) {
                        return;
                    }
                    if ((data instanceof ToolbarMiniAppState) && (toolbarMiniAppState = (ToolbarMiniAppState) data) != null && toolbarMiniAppState.isShow()) {
                        Ig(ContentViewHideController.HideLock.MiniApp);
                        return;
                    } else {
                        Kg(ContentViewHideController.HideLock.MiniApp);
                        return;
                    }
                case 1324747558:
                    if (!key.equals("data_is_blind_box_banner_present")) {
                        return;
                    }
                    if (data instanceof Boolean) {
                        obj2 = data;
                    }
                    if (Intrinsics.areEqual(obj2, Boolean.TRUE)) {
                        Ig(ContentViewHideController.HideLock.BlindBox);
                        return;
                    } else {
                        Kg(ContentViewHideController.HideLock.BlindBox);
                        return;
                    }
                case 1446063636:
                    if (!key.equals("data_right_bottom_banner_show") || !(kVData.getData() instanceof VisibilityChangeEvent) || (visibilityChangeEvent = (VisibilityChangeEvent) kVData.getData()) == null) {
                        return;
                    }
                    boolean z = visibilityChangeEvent.show;
                    if (z) {
                        Jg("state: 1");
                        DataCenter dataCenter = this.dataCenter;
                        if (dataCenter == null) {
                            return;
                        }
                        dataCenter.lambda$put$1("data_right_bottom_banner_container_show", Boolean.TRUE);
                        return;
                    }
                    if (!z) {
                        Jg("state: 2");
                        DataCenter dataCenter2 = this.dataCenter;
                        if (dataCenter2 == null) {
                            return;
                        }
                        dataCenter2.lambda$put$1("data_right_bottom_banner_container_show", Boolean.FALSE);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                default:
                    return;
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        PropertyOwner<Boolean> propertyOwner;
        InterfaceC918970Zue interfaceC918970Zue;
        ViewGroup.LayoutParams layoutParams;
        View view;
        ViewGroup.LayoutParams layoutParams2;
        if (PerformanceTestSettings.TEST_DISABLE_BANNER.getValue().booleanValue()) {
            return;
        }
        this.d.LIZ = this.contentView;
        C06NY c06ny = C06NY.LIZ;
        if (c06ny.getValue().booleanValue() && (view = this.contentView) != null && (layoutParams2 = view.getLayoutParams()) != null) {
            layoutParams2.width = -1;
            layoutParams2.height = UIUtils.getScreenHeight(this.context) / 2;
            View view2 = this.contentView;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
            }
        }
        long id = 0;
        IMessageManager iMessageManager = null;
        if (new SSettingKey<Boolean>() { // from class: X.0OoI
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) this.dataCenter.get("data_in_room_banner_manager", (String) null);
            if (inRoomBannerManager != null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                IRoom room = DataCenterExtensionsKt.common(dataCenter).getRoom();
                if (room != null) {
                    id = room.getId();
                }
                ((InterfaceC918970Zue) inRoomBannerManager.LJFF(1, Long.valueOf(id)).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(inRoomBannerManager, this, 54), 125));
            }
        } else {
            InRoomBannerManager inRoomBannerManager2 = (InRoomBannerManager) this.dataCenter.get("data_in_room_banner_manager", (String) null);
            if (inRoomBannerManager2 != null) {
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                IRoom room2 = DataCenterExtensionsKt.common(dataCenter2).getRoom();
                if (room2 != null) {
                    id = room2.getId();
                }
                ((InterfaceC918970Zue) inRoomBannerManager2.LJFF(1, Long.valueOf(id)).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(inRoomBannerManager2, this, 55), 125));
            } else {
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
        }
        DataCenter dataCenter3 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
        if (DataCenterExtensionsKt.common(dataCenter3).isPortrait()) {
            DataCenter dataCenter4 = this.dataCenter;
            dataCenter4.observeForever("cmd_gift_dialog_switch", this);
            dataCenter4.observe("data_pre_show_keyboard", this);
            dataCenter4.observe("data_keyboard_status", this);
            dataCenter4.observe("data_right_bottom_banner_show", this);
        }
        DataCenter dataCenter5 = this.dataCenter;
        dataCenter5.observe("data_bottom_right_state", this);
        dataCenter5.observe("cmd_video_talkroom_state_change", this);
        dataCenter5.observe("data_is_blind_box_banner_present", this);
        enableSubWidgetManager();
        C1615380s1t c1615380s1t = this.a;
        if (c1615380s1t == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomRightBannerHolder");
            c1615380s1t = null;
        }
        BottomRightBannerWidget bottomRightBannerWidget = new BottomRightBannerWidget();
        bottomRightBannerWidget.h = true;
        WidgetManager subWidgetManager = this.subWidgetManager;
        Intrinsics.checkNotNullExpressionValue(subWidgetManager, "subWidgetManager");
        c1615380s1t.getClass();
        if (c1615380s1t.LJ == 0) {
            c1615380s1t.LIZ.addView(c1615380s1t.LIZJ());
            c1615380s1t.LJ = bottomRightBannerWidget;
            subWidgetManager.load(c1615380s1t.LIZIZ, bottomRightBannerWidget);
            c1615380s1t.LJI = subWidgetManager;
            BottomRightBannerWidget bottomRightBannerWidget2 = (BottomRightBannerWidget) c1615380s1t.LJ;
            if (bottomRightBannerWidget2 != null) {
                bottomRightBannerWidget2.g = c1615380s1t;
            }
            if (C1615380s1t.LJIILLIIL) {
                c1615380s1t.LIZ();
            } else {
                c1615380s1t.LIZIZ();
            }
            if (c06ny.getValue().booleanValue() && (layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1615380s1t.LIZJ(), R.id.vu2).getLayoutParams()) != null) {
                layoutParams.width = -1;
                layoutParams.height = UIUtils.getScreenHeight(c1615380s1t.LIZJ().getContext()) / 2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1615380s1t.LIZJ(), R.id.vu2), layoutParams);
            }
            c1615380s1t.LIZJ.e3(c1615380s1t);
        }
        C1615380s1t c1615380s1t2 = this.a;
        if (c1615380s1t2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomRightBannerHolder");
            c1615380s1t2 = null;
        }
        BottomRightBannerWidget bottomRightBannerWidget3 = (BottomRightBannerWidget) c1615380s1t2.LJ;
        if (bottomRightBannerWidget3 != null && (propertyOwner = bottomRightBannerWidget3.o) != null && (interfaceC918970Zue = (InterfaceC918970Zue) propertyOwner.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.subscribe(this.e);
        }
        IMessageManager iMessageManager2 = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.BANNER_UPDATE.getIntType(), this);
            iMessageManager = iMessageManager2;
        }
        this.b = iMessageManager;
    }
}
