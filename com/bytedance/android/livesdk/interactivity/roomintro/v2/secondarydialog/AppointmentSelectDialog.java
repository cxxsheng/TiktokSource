package com.bytedance.android.livesdk.interactivity.roomintro.v2.secondarydialog;

import X.C1442250nWe;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C920310Zwo;
import X.InterfaceC1621510sBm;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.service.com.bytedance.android.livesdkapi.message.AppointmentInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AppointmentSelectDialog extends LiveDialogFragment {
    public static final C1442250nWe Companion = new Object() { // from class: X.0nWe
    };
    public View backButton;
    public RoomIntroDataSource dataSource;
    public boolean initChecked;
    public HSImageView introImage;
    public TextView introText;
    public Integer roomIntroDialogHeight;
    public View root;
    public TextView scheduledTimeText;
    public LiveSwitchButton switchButton;

    private final void initIntroText() {
        AppointmentInfo appointmentInfoLIZIZ;
        String strLJ;
        TextView textView = this.introText;
        String scheduledTimeText = null;
        if (textView != null) {
            RoomIntroDataSource roomIntroDataSource = this.dataSource;
            if (roomIntroDataSource != null) {
                strLJ = roomIntroDataSource.LIZ().LJ();
                if (strLJ == null) {
                    strLJ = "开启后，当前设置的预告会展示在直播间介绍，观众可点击预约你的直播";
                }
            } else {
                strLJ = null;
            }
            textView.setText(strLJ);
        }
        TextView textView2 = this.scheduledTimeText;
        if (textView2 != null) {
            RoomIntroDataSource roomIntroDataSource2 = this.dataSource;
            if (roomIntroDataSource2 != null && ((appointmentInfoLIZIZ = roomIntroDataSource2.LIZIZ.LIZIZ()) == null || (scheduledTimeText = appointmentInfoLIZIZ.getScheduledTimeText()) == null)) {
                scheduledTimeText = "";
            }
            textView2.setText(scheduledTimeText);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void initSwitchButton() {
        boolean zBooleanValue;
        boolean zIsChecked;
        LiveSwitchButton liveSwitchButton;
        PropertyOwner propertyOwner;
        LiveSwitchButton liveSwitchButton2 = this.switchButton;
        if (liveSwitchButton2 != null) {
            liveSwitchButton2.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0nWf
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton3, boolean z) {
                    RoomIntroDataSource roomIntroDataSource = this.a.dataSource;
                    if (roomIntroDataSource != null) {
                        PropertyOwner<Boolean> propertyOwner2 = roomIntroDataSource.LJIIIIZZ;
                        if (propertyOwner2 == null) {
                            ALogger.e("RoomIntroDialogV2", "appointment is not useable");
                        } else {
                            propertyOwner2.LIZJ(Boolean.valueOf(z));
                        }
                    }
                }
            });
        }
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (propertyOwner = roomIntroDataSource.LJIJJLI) != null) {
            zBooleanValue = ((Boolean) propertyOwner.c).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.initChecked = zBooleanValue;
        LiveSwitchButton liveSwitchButton3 = this.switchButton;
        if (liveSwitchButton3 != null) {
            zIsChecked = liveSwitchButton3.isChecked();
        } else {
            zIsChecked = false;
        }
        if (zBooleanValue != zIsChecked && (liveSwitchButton = this.switchButton) != null) {
            liveSwitchButton.LJ(false, false);
        }
    }

    private final void initIntroImage() {
        double dLIZIZ;
        String strLIZJ;
        int iLJJI = C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(40);
        if (this.dataSource != null) {
            dLIZIZ = r1.LIZ().LIZIZ() / r1.LIZ().LIZLLL();
        } else {
            dLIZIZ = 0.5283582089552239d;
        }
        int i = (int) (dLIZIZ * iLJJI);
        HSImageView hSImageView = this.introImage;
        if (hSImageView != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView, i);
        }
        HSImageView hSImageView2 = this.introImage;
        if (hSImageView2 != null) {
            LayoutParamExtensionsKt.LJIILL(hSImageView2, iLJJI);
        }
        HSImageView hSImageView3 = this.introImage;
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null) {
            strLIZJ = roomIntroDataSource.LIZ().LIZJ();
            if (strLIZJ == null) {
                strLIZJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/webcast/webcast_room_intro_appointment_preview.png";
            }
        } else {
            strLIZJ = null;
        }
        ImageLoader.LJIIJ(hSImageView3, strLIZJ);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120bb6);
        setShouldUseNewPanel(true);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    public final void logAnnounceInfo(String str) {
        String strLIZJ;
        String str2;
        String str3;
        C920310Zwo c920310Zwo;
        RoomIntroDataSource roomIntroDataSource;
        C920310Zwo c920310Zwo2;
        Long lLIZLLL;
        C920310Zwo c920310Zwo3;
        String strLIZ;
        C920310Zwo c920310Zwo4;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[4];
        RoomIntroDataSource roomIntroDataSource2 = this.dataSource;
        String str4 = "";
        if (roomIntroDataSource2 == null || (c920310Zwo4 = roomIntroDataSource2.LIZ) == null) {
            strLIZJ = "";
        } else {
            strLIZJ = c920310Zwo4.LIZJ();
        }
        pairArr[0] = TuplesKt.to("live_type", strLIZJ);
        RoomIntroDataSource roomIntroDataSource3 = this.dataSource;
        if (roomIntroDataSource3 != null && (c920310Zwo3 = roomIntroDataSource3.LIZ) != null && (strLIZ = c920310Zwo3.LIZ()) != null) {
            str4 = strLIZ;
        }
        pairArr[1] = TuplesKt.to("anchor_id", str4);
        LiveSwitchButton liveSwitchButton = this.switchButton;
        if (liveSwitchButton != null && liveSwitchButton.isChecked()) {
            str2 = "open";
        } else {
            str2 = "close";
        }
        pairArr[2] = TuplesKt.to("status", str2);
        RoomIntroDataSource roomIntroDataSource4 = this.dataSource;
        if (roomIntroDataSource4 == null || (c920310Zwo = roomIntroDataSource4.LIZ) == null || c920310Zwo.LIZLLL() == null || ((roomIntroDataSource = this.dataSource) != null && (c920310Zwo2 = roomIntroDataSource.LIZ) != null && (lLIZLLL = c920310Zwo2.LIZLLL()) != null && lLIZLLL.longValue() == 0)) {
            str3 = "live_take_page";
        } else {
            str3 = "live_take_detail";
        }
        pairArr[3] = TuplesKt.to("event_page", str3);
        iLiveLoggerLIZLLL.sendLog(str, MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.root;
        if (view2 != null) {
            Integer num = this.roomIntroDialogHeight;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            LayoutParamExtensionsKt.LJIIJ(view2, Math.max(466, iIntValue));
        }
        initSwitchButton();
        initIntroImage();
        initIntroText();
        View view3 = this.backButton;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 783));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d392f, viewGroup, false);
        this.root = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.switchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a3f);
        this.scheduledTimeText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a2__res_0x7f0a0b2c);
        this.introText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a3b);
        this.introImage = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a3a);
        this.backButton = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.a2__res_0x7f0a0b2d);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
