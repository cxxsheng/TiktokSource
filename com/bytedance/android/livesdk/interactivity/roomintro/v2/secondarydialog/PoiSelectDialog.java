package com.bytedance.android.livesdk.interactivity.roomintro.v2.secondarydialog;

import X.C1442280nWh;
import X.C1442420nWv;
import X.C1621630sBy;
import X.InterfaceC1621510sBm;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.DialogInterface;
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
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.interactivity.api.roomintro.api.PoiInfo;
import com.bytedance.android.livesdk.interactivity.roomintro.v2.RoomIntroDataSource;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PoiSelectDialog extends LiveDialogFragment {
    public static final C1442280nWh Companion = new Object() { // from class: X.0nWh
    };
    public View backButton;
    public RoomIntroDataSource dataSource;
    public boolean initPoiChecked;
    public HSImageView introImage;
    public TextView introText;
    public Integer roomIntroDialogHeight;
    public View root;
    public LiveSwitchButton switchButton;

    private final void initIntroText() {
        String str;
        TextView textView = this.introText;
        if (textView != null) {
            if (this.dataSource != null) {
                String value = new SettingKey<String>() { // from class: X.0nWj
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                str = value;
            } else {
                str = null;
            }
            textView.setText(str);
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
            liveSwitchButton2.setOnCheckedChangeListener(new InterfaceC1621510sBm() { // from class: X.0nWi
                @Override // X.InterfaceC1621510sBm
                public final void onCheckedChanged(LiveSwitchButton liveSwitchButton3, boolean z) {
                    RoomIntroDataSource roomIntroDataSource = this.a.dataSource;
                    if (roomIntroDataSource != null) {
                        PropertyOwner<Boolean> propertyOwner2 = roomIntroDataSource.LJII;
                        if (propertyOwner2 == null) {
                            ALogger.e("RoomIntroDialogV2", "poi is not useable");
                        } else {
                            propertyOwner2.LIZJ(Boolean.valueOf(z));
                        }
                    }
                }
            });
        }
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null && (propertyOwner = roomIntroDataSource.LJIJJ) != null) {
            zBooleanValue = ((Boolean) propertyOwner.c).booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.initPoiChecked = zBooleanValue;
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
            dLIZIZ = r1.LIZIZ().LIZIZ() / r1.LIZIZ().LIZLLL();
        } else {
            dLIZIZ = 0.5313432835820896d;
        }
        int i = (int) (dLIZIZ * iLJJI);
        HSImageView hSImageView = this.introImage;
        if (hSImageView != null) {
            LayoutParamExtensionsKt.LJIIJ(hSImageView, i);
        }
        HSImageView hSImageView2 = this.introImage;
        RoomIntroDataSource roomIntroDataSource = this.dataSource;
        if (roomIntroDataSource != null) {
            strLIZJ = roomIntroDataSource.LIZIZ().LIZJ();
        } else {
            strLIZJ = null;
        }
        ImageLoader.LJIIJ(hSImageView2, strLIZJ);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        boolean zBooleanValue;
        RoomIntroDataSource roomIntroDataSource;
        RoomIntroDataSource roomIntroDataSource2;
        PoiInfo poiInfoLJI;
        String defaultIntro;
        RoomIntroDataSource roomIntroDataSource3;
        C1442420nWv c1442420nWv;
        PropertyOwner propertyOwner;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        RoomIntroDataSource roomIntroDataSource4 = this.dataSource;
        if (roomIntroDataSource4 != null && (propertyOwner = roomIntroDataSource4.LJIJJ) != null) {
            zBooleanValue = ((Boolean) propertyOwner.c).booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!this.initPoiChecked && zBooleanValue && (roomIntroDataSource = this.dataSource) != null) {
            String strLIZJ = roomIntroDataSource.LIZJ();
            if ((strLIZJ == null || strLIZJ.length() == 0) && (roomIntroDataSource2 = this.dataSource) != null && (poiInfoLJI = roomIntroDataSource2.LIZIZ.LJI()) != null && (defaultIntro = poiInfoLJI.getDefaultIntro()) != null && (roomIntroDataSource3 = this.dataSource) != null && (c1442420nWv = roomIntroDataSource3.LJIIL) != null) {
                c1442420nWv.LIZ(defaultIntro);
            }
        }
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 784));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a68, viewGroup, false);
        this.root = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.switchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_v_res_0x7f0a84de);
        this.introText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_q_res_0x7f0a84d9);
        this.introImage = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_p_res_0x7f0a84d8);
        this.backButton = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_o_res_0x7f0a84d7);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
