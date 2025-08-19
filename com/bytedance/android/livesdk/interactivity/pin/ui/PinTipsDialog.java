package com.bytedance.android.livesdk.interactivity.pin.ui;

import X.C04YG;
import X.C1595150rVG;
import X.C289910BHu;
import X.InterfaceC1702306eo;
import Y.ACListenerS10S0110000_32;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.pin.container.PinType;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.utils.PinContainerAppLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PinTipsDialog extends CommonStandardBottomDialog {
    public Button closeButton;
    public final C1595150rVG<?> event;
    public final String imagePath;
    public HSImageView imageView;
    public Button pinButton;

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3e93;
    }

    public final C1595150rVG<?> getEvent() {
        return this.event;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        super.onCreate(bundle);
        this.closeButton = (Button) findViewById(R.id.bex);
        this.pinButton = (Button) findViewById(R.id.sma);
        this.imageView = (HSImageView) findViewById(R.id.liz);
        ImageModel imageModel = new ImageModel();
        boolean zBooleanValue = false;
        imageModel.setUrls(CollectionsKt__CollectionsKt.mutableListOf(this.imagePath));
        ImageUtil.LJ(this.imageView, imageModel, 0);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
            zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
        }
        PinContainerAppLogger pinContainerAppLogger = PinContainerAppLogger.LIZ;
        PinType pinType = this.event.LIZ;
        pinContainerAppLogger.getClass();
        PinContainerAppLogger.LJ(zBooleanValue, pinType);
        Button button = this.closeButton;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 764));
        }
        Button button2 = this.pinButton;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS10S0110000_32(this, zBooleanValue, 0));
        }
        C289910BHu.LJ(new PluginProperty("has_show_pin_tips_dialog", Boolean.FALSE), Boolean.TRUE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinTipsDialog(Context context, C1595150rVG<?> event) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.imagePath = new SSettingKey<String>() { // from class: X.0ZMq
        }.getValue();
    }
}
