package com.bytedance.android.livesdk.interactivity.barrage.setting.vs;

import X.AbstractC1603240riJ;
import X.C06AH;
import X.C07F3;
import X.C07FE;
import X.C1408090mdY;
import X.C1602250rgi;
import X.C1603180riD;
import X.C1603250riK;
import X.C1603280riN;
import X.C1603520ril;
import X.C1603530rim;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1584170rDY;
import X.InterfaceC1603220riH;
import X.InterfaceC1674906aO;
import X.InterfaceC918970Zue;
import X.ViewOnClickListenerC1603230riI;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS69S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.matchroom.MatchLandFullShadowLinearLayout;
import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class VSLiveLandscapeBarrageSettingDialog extends AdaptiveDialogFragment implements C07FE, InterfaceC1674906aO, InterfaceC1603220riH {
    public static final C1603180riD Companion = new C1603180riD();
    public boolean isVertical;
    public Context mContext;
    public DataCenter mDataCenter;
    public View mDefaultBtn;
    public BarrageSetting mHistorySetting;
    public String mRequestPage;
    public BarrageSetting mSetting;
    public BarrageSettingArea tmpArea;
    public WidgetManager widgetManager;

    public final Context getMContext() {
        return this.mContext;
    }

    public final DataCenter getMDataCenter() {
        return this.mDataCenter;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public boolean isVertical() {
        return this.isVertical;
    }

    @Override // X.C07FE
    public int getActualContentWidth() {
        return UtilityKotlinExtentionsKt.LJIIJ(375);
    }

    public boolean isDialogShowing() {
        return isShowing();
    }

    public final BarrageSetting getDefaultSetting() {
        BarrageSetting defaultVSLiveSetting = BarrageSetting.getDefaultVSLiveSetting();
        Intrinsics.checkNotNullExpressionValue(defaultVSLiveSetting, "getDefaultVSLiveSetting(...)");
        return defaultVSLiveSetting;
    }

    public Window getWindow() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            return dialog.getWindow();
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        C07F3.LIZLLL().LIZLLL = false;
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        C07F3.LIZLLL().LIZLLL = true;
        super.onResume();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        View view = this.mDefaultBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
        this.widgetManager = null;
        MatchRoomLandScapeAnimUtil.LIZ.LJI("VSLandscapeBarrageSettingDialog");
        super.dismiss();
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        View view = this.mDefaultBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, null);
        }
        this.widgetManager = null;
        MatchRoomLandScapeAnimUtil.LIZ.LJI("VSLandscapeBarrageSettingDialog");
        super.dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        BarrageSetting barrageSetting = this.mSetting;
        if (barrageSetting != null) {
            sendBarrageSettingChangeInfo(barrageSetting);
            storeLocal(barrageSetting);
        }
        this.tmpArea = null;
        super.onStop();
    }

    public final void sendBarrageSettingDefaultClick() {
        String str = this.mRequestPage;
        if (str == null) {
            str = "";
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_barrage_settings_default_setting_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("request_page", str)), new C274780Aj3(), IRoom.class);
    }

    public final void setBlock() {
        List<Widget> list;
        Boolean boolLIZ = InterfaceC1584170rDY.LJI.LIZ();
        WidgetManager widgetManager = this.widgetManager;
        if (widgetManager != null && (list = widgetManager.widgets) != null) {
            for (Widget widget : list) {
                if (widget instanceof AbstractC1603240riJ) {
                    Intrinsics.checkNotNull(boolLIZ);
                    ((AbstractC1603240riJ) widget).Kg(boolLIZ.booleanValue());
                }
            }
        }
    }

    private final void initBarrageSetting() {
        BarrageSetting barrageSetting;
        BarrageSetting barrageSetting2;
        BarrageSetting barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ();
        this.mSetting = barrageSettingLIZ;
        BarrageSettingArea barrageArea = null;
        if (barrageSettingLIZ == null || barrageSettingLIZ.getBarrageArea() == null || (barrageSetting2 = this.mSetting) == null || barrageSetting2.getFontSize() == null) {
            this.mSetting = getDefaultSetting();
        }
        BarrageSetting barrageSetting3 = this.mSetting;
        if (barrageSetting3 != null) {
            this.mHistorySetting = copy(barrageSetting3);
        }
        if (InterfaceC1584170rDY.LJI.LIZ().booleanValue()) {
            BarrageSetting barrageSetting4 = this.mSetting;
            if (barrageSetting4 != null) {
                barrageArea = barrageSetting4.getBarrageArea();
            }
            this.tmpArea = barrageArea;
            BarrageSetting barrageSetting5 = this.mSetting;
            if (barrageSetting5 != null) {
                barrageSetting5.setBarrageArea(BarrageSettingArea.CLOSE);
                return;
            }
            return;
        }
        BarrageSetting barrageSetting6 = this.mSetting;
        if (barrageSetting6 != null) {
            barrageArea = barrageSetting6.getBarrageArea();
        }
        if (barrageArea != BarrageSettingArea.CLOSE || (barrageSetting = this.mSetting) == null) {
            return;
        }
        barrageSetting.setBarrageArea(BarrageSettingArea.TOP);
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    public final void setMContext(Context context) {
        this.mContext = context;
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.mDataCenter = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment
    public void setVertical(boolean z) {
        this.isVertical = z;
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        dismiss();
    }

    public void showDialog(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1408090mdY.LIZ(context, this);
    }

    public final void handleDefaultBtn(boolean z) {
        float f;
        View view = this.mDefaultBtn;
        if (view != null) {
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            view.setAlpha(f);
        }
        View view2 = this.mDefaultBtn;
        if (view2 != null) {
            view2.setClickable(!z);
        }
    }

    @Override // X.InterfaceC1603220riH
    public void storeLocal(BarrageSetting barrageSetting) {
        BarrageSettingArea barrageSettingArea;
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        if (barrageSetting.isNeedRollback() && (barrageSettingArea = this.tmpArea) != null) {
            barrageSetting.setBarrageArea(barrageSettingArea);
        }
        PluginProperty<BarrageSetting> pluginProperty = InterfaceC1584170rDY.LIZLLL;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, barrageSetting);
    }

    private final BarrageSetting copy(BarrageSetting barrageSetting) {
        BarrageSetting barrageSetting2 = new BarrageSetting();
        barrageSetting2.setBarrageArea(barrageSetting.getBarrageArea());
        barrageSetting2.setFontSize(barrageSetting.getFontSize());
        barrageSetting2.setAlpha(barrageSetting.getAlpha());
        barrageSetting2.setGiftOpen(barrageSetting.isGiftOpen());
        barrageSetting2.setNeedRollback(barrageSetting.isNeedRollback());
        return barrageSetting2;
    }

    @Override // com.bytedance.android.livesdk.castscreen.AdaptiveDialogFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        View bottomSheetView;
        CoordinatorLayout.LayoutParams layoutParams3;
        LiveBottomSheetDialog liveBottomSheetDialog;
        super.onActivityCreated(bundle);
        View view = getView();
        ViewGroup.LayoutParams layoutParams4 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            layoutParams2.width = UtilityKotlinExtentionsKt.LJIIJ(600);
            layoutParams2.gravity = 8388613;
            layoutParams2.height = C1621630sBy.LJIIZILJ(getActivity());
            View view2 = getView();
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
            }
        }
        Dialog dialog = getDialog();
        if ((dialog instanceof LiveBottomSheetDialog) && (liveBottomSheetDialog = (LiveBottomSheetDialog) dialog) != null) {
            bottomSheetView = liveBottomSheetDialog.getBottomSheetView();
            if (bottomSheetView != null) {
                layoutParams4 = bottomSheetView.getLayoutParams();
            }
        } else {
            bottomSheetView = null;
        }
        if ((layoutParams4 instanceof CoordinatorLayout.LayoutParams) && (layoutParams3 = (CoordinatorLayout.LayoutParams) layoutParams4) != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).width = UtilityKotlinExtentionsKt.LJIIJ(600);
            layoutParams3.gravity = 8388613;
            ((ViewGroup.MarginLayoutParams) layoutParams3).height = C1621630sBy.LJIIZILJ(getActivity());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bottomSheetView, layoutParams3);
        }
    }

    private final void initView(View view) {
        MatchLandFullShadowLinearLayout matchLandFullShadowLinearLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (view instanceof MatchLandFullShadowLinearLayout) {
            matchLandFullShadowLinearLayout = (MatchLandFullShadowLinearLayout) view;
        } else {
            matchLandFullShadowLinearLayout = null;
        }
        if (matchLandFullShadowLinearLayout != null) {
            matchLandFullShadowLinearLayout.setEnableShader(false);
        }
        view.setBackgroundResource(R.drawable.__res_0x7f086599);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185), new ACListenerS40S0100000_2(this, 721));
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        this.widgetManager = widgetManagerOf;
        if (widgetManagerOf != null) {
            widgetManagerOf.setDataCenter(this.mDataCenter);
        }
        BarrageSetting barrageSetting = this.mSetting;
        if (barrageSetting != null) {
            WidgetManager widgetManager = this.widgetManager;
            if (widgetManager != null) {
                widgetManager.load(R.id.jfz, (Widget) new C1603520ril(barrageSetting, this), false);
            }
            WidgetManager widgetManager2 = this.widgetManager;
            if (widgetManager2 != null) {
                widgetManager2.load(R.id.akr, (Widget) new C1603530rim(barrageSetting, this), false);
            }
            WidgetManager widgetManager3 = this.widgetManager;
            if (widgetManager3 != null) {
                widgetManager3.load(R.id.a3s, (Widget) new C1603250riK(barrageSetting, this), false);
            }
            WidgetManager widgetManager4 = this.widgetManager;
            if (widgetManager4 != null) {
                widgetManager4.load(R.id.b06, (Widget) new ViewOnClickListenerC1603230riI(barrageSetting, this), false);
            }
        }
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.o1__res_0x7f0a6438);
        }
        this.mDefaultBtn = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS69S0100000_32(this, 8));
        }
        handleDefaultBtn(barrageSettingEqual(this.mSetting, getDefaultSetting()));
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(C1603280riN.class).as(C1634230sWI.LIZLLL(this))).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 519), 270));
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0riX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.setBlock();
            }
        });
    }

    private final void sendBarrageSettingChangeInfo(BarrageSetting barrageSetting) {
        int i;
        String str;
        Object obj;
        String str2;
        HashMap map = new HashMap();
        BarrageSettingArea barrageArea = barrageSetting.getBarrageArea();
        if (barrageArea == null) {
            i = -1;
        } else {
            i = C1602250rgi.LIZ[barrageArea.ordinal()];
        }
        String str3 = "null";
        String str4 = "close";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        str = "null";
                    } else {
                        str = "close";
                    }
                } else {
                    str = "top";
                }
            } else {
                str = "half";
            }
        } else {
            str = "full_screen";
        }
        map.put("barrage_position", str);
        BarrageSettingFont fontSize = barrageSetting.getFontSize();
        if (fontSize != null) {
            int i2 = C1602250rgi.LIZIZ[fontSize.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        str3 = "small";
                    }
                } else {
                    str3 = "medium";
                }
            } else {
                str3 = "big";
            }
        }
        map.put("barrage_size", str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append((int) barrageSetting.getAlpha());
        String str5 = "";
        sb.append("");
        map.put("opacity", StringBuilderCache.release(sb));
        if (!barrageSetting.isGiftOpen()) {
            obj = "close";
        } else {
            obj = "open";
        }
        map.put("gift_message", obj);
        if (C06AH.LIZ().LIZLLL()) {
            if (barrageSetting.isCarnivalBarrageOpen()) {
                str4 = "open";
            }
            map.put("carnival_message", str4);
        }
        if (!barrageSettingEqual(barrageSetting, this.mHistorySetting)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_change", str2);
        String str6 = this.mRequestPage;
        if (str6 != null) {
            str5 = str6;
        }
        map.put("request_page", str5);
        MiddlewareLiveLogger.inst().sendLog("livesdk_landscape_barrage_settings_change", map, new C274780Aj3(), IRoom.class);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        MatchRoomLandScapeAnimUtil.LIZ.getClass();
        MatchRoomLandScapeAnimUtil.LJIJJ("VSLandscapeBarrageSettingDialog", this, -1);
        super.onViewCreated(view, bundle);
        initBarrageSetting();
        initView(view);
    }

    public final boolean barrageSettingEqual(BarrageSetting barrageSetting, BarrageSetting barrageSetting2) {
        if (barrageSetting == null || barrageSetting2 == null || barrageSetting.getBarrageArea() != barrageSetting2.getBarrageArea() || barrageSetting.getFontSize() != barrageSetting2.getFontSize() || barrageSetting.getAlpha() != barrageSetting2.getAlpha() || barrageSetting.isGiftOpen() != barrageSetting2.isGiftOpen() || barrageSetting.isCarnivalBarrageOpen() != barrageSetting2.isCarnivalBarrageOpen()) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ee5, viewGroup, false);
    }
}
