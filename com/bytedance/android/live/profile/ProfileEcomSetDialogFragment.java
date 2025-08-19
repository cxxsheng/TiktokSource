package com.bytedance.android.live.profile;

import X.C0BZY;
import X.C1673506aA;
import X.C1952207e1;
import X.C957550aus;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.EcomInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileSetting;
import com.bytedance.android.live.base.model.user.ProfileStyleParams;
import com.bytedance.android.live.base.model.user.ProfileStyleTemplate;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.profile.ProfileEcomSetDialogFragment;
import com.bytedance.android.live.profile.ui.component.view.anchorsettingpanel.ProfileSettingListView;
import com.bytedance.android.live.profile.ui.component.view.anchorsettingpanel.SwitchButton;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.SetProfileModeEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class ProfileEcomSetDialogFragment extends LiveDialogFragment {
    public static final C957550aus Companion = new Object() { // from class: X.0aus
    };
    public long currentCheckedType;
    public DataCenter datacenter;
    public boolean isSmartSwitch;
    public TextView modeDesc;
    public ProfileSettingListView modeSettingList;
    public NewProfileUser profileUser;
    public View rootView;
    public SwitchButton smartSwitchButton;
    public ImageView smartSwitchDescIcon;
    public HSImageView templateView;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/profile/ProfileEcomSetDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEcomSetDialogFragment";
    }

    private final void logPanelShow() {
        MiddlewareLiveLogger.inst().sendLog("livesdk_personal_card_setting_show", C1952207e1.LIZ(this.datacenter), new Object[0]);
    }

    private final long getCheckedTypeWhenSmartSwitch() {
        if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.COMMERCE)) {
            return ProfileStyleTemplate.TEMPLATE_ECOM;
        }
        if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.GROUP_PURCHASE) && hasGroupPurchaseTemplate()) {
            return ProfileStyleTemplate.TEMPLATE_LOCAL_LIFE;
        }
        return ProfileStyleTemplate.TEMPLATE_HONOUR;
    }

    private final boolean hasGroupPurchaseTemplate() {
        ProfileSetting profileSetting;
        List<ProfileStyleTemplate> styleTemplates;
        NewProfileUser newProfileUser = this.profileUser;
        if (newProfileUser != null && (profileSetting = newProfileUser.profileSetting) != null && (styleTemplates = profileSetting.getStyleTemplates()) != null) {
            for (ProfileStyleTemplate profileStyleTemplate : styleTemplates) {
                if (profileStyleTemplate != null && profileStyleTemplate.getTemplateId() == ProfileStyleTemplate.TEMPLATE_LOCAL_LIFE) {
                    ALogger.i("ProfileEcomSetDialogFragment", "hasGroupPurchaseTemplate: true");
                    return true;
                }
            }
        }
        ALogger.i("ProfileEcomSetDialogFragment", "hasGroupPurchaseTemplate: false");
        return false;
    }

    private final void showAnchorProfile() {
        IRoom iRoom;
        IBaseUser owner;
        ALogger.i("ProfileEcomSetDialogFragment", "showAnchorProfile on dismiss");
        DataCenter dataCenter = this.datacenter;
        if (dataCenter == null || (iRoom = (IRoom) dataCenter.get("data_room")) == null || (owner = iRoom.getOwner()) == null) {
            return;
        }
        UserProfileEvent userProfileEvent = new UserProfileEvent(owner.getIdString());
        userProfileEvent.mSource = "livestore_setting";
        userProfileEvent.setClickUserPosition("live_open_top_left_anchor");
        userProfileEvent.setReportType("data_card_anchor");
        RxBus.LIZJ().LIZ(userProfileEvent);
        C0BZY.LIZIZ(null, 3).userInfoAutoAntiDeterioration();
    }

    private final void initView() {
        boolean zIsSmartSwitch;
        long profileStyle;
        ProfileSetting profileSetting;
        List<ProfileStyleTemplate> styleTemplates;
        ProfileStyleParams profileStyleParams;
        ProfileStyleParams profileStyleParams2;
        NewProfileUser newProfileUser = this.profileUser;
        if (newProfileUser != null && (profileStyleParams2 = newProfileUser.getProfileStyleParams()) != null) {
            zIsSmartSwitch = profileStyleParams2.isSmartSwitch();
        } else {
            zIsSmartSwitch = false;
        }
        this.isSmartSwitch = zIsSmartSwitch;
        SwitchButton switchButton = this.smartSwitchButton;
        if (switchButton != null) {
            switchButton.c = zIsSmartSwitch;
            switchButton.LIZ(zIsSmartSwitch);
            switchButton.LIZIZ(zIsSmartSwitch, false);
        }
        NewProfileUser newProfileUser2 = this.profileUser;
        if (newProfileUser2 != null && (profileStyleParams = newProfileUser2.getProfileStyleParams()) != null) {
            profileStyle = profileStyleParams.getProfileStyle();
        } else {
            profileStyle = 0;
        }
        this.currentCheckedType = profileStyle;
        NewProfileUser newProfileUser3 = this.profileUser;
        if (newProfileUser3 != null && (profileSetting = newProfileUser3.profileSetting) != null && (styleTemplates = profileSetting.getStyleTemplates()) != null) {
            for (ProfileStyleTemplate profileStyleTemplate : styleTemplates) {
                if (profileStyleTemplate != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create item, id: ");
                    sb.append(profileStyleTemplate.getTemplateId());
                    sb.append(", name: ");
                    sb.append(profileStyleTemplate.getTemplateName());
                    ALogger.i("ProfileEcomSetDialogFragment", StringBuilderCache.release(sb));
                    String str = "";
                    if (profileStyleTemplate.getTemplateId() == this.currentCheckedType) {
                        ImageLoader.LJFF(this.templateView, profileStyleTemplate.getTemplateUrl());
                        TextView textView = this.modeDesc;
                        if (textView != null) {
                            textView.setText(profileStyleTemplate.getTemplateDescription());
                        }
                        ProfileSettingListView profileSettingListView = this.modeSettingList;
                        if (profileSettingListView != null) {
                            long templateId = profileStyleTemplate.getTemplateId();
                            String templateName = profileStyleTemplate.getTemplateName();
                            if (templateName != null) {
                                str = templateName;
                            }
                            profileSettingListView.createItem(templateId, str, true);
                        }
                    } else {
                        ProfileSettingListView profileSettingListView2 = this.modeSettingList;
                        if (profileSettingListView2 != null) {
                            long templateId2 = profileStyleTemplate.getTemplateId();
                            String templateName2 = profileStyleTemplate.getTemplateName();
                            if (templateName2 != null) {
                                str = templateName2;
                            }
                            profileSettingListView2.createItem(templateId2, str, false);
                        }
                    }
                }
            }
        }
        ProfileSettingListView profileSettingListView3 = this.modeSettingList;
        if (profileSettingListView3 != null) {
            profileSettingListView3.layout();
        }
        logPanelShow();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init state, isSmartSwitch: ");
        sb2.append(this.isSmartSwitch);
        sb2.append(", checkedType: ");
        sb2.append(this.currentCheckedType);
        ALogger.i("ProfileEcomSetDialogFragment", StringBuilderCache.release(sb2));
    }

    /* renamed from: com.bytedance.android.live.profile.ProfileEcomSetDialogFragment$onCreateView$1, reason: invalid class name */
    /* loaded from: classes14.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, ProfileEcomSetDialogFragment.class, "onSettingItemClick", "onSettingItemClick(J)V", 0);
        }

        public final void invoke(long j) {
            ((ProfileEcomSetDialogFragment) this.receiver).onSettingItemClick(j);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
            invoke(l.longValue());
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.live.profile.ProfileEcomSetDialogFragment$onCreateView$4, reason: invalid class name */
    /* loaded from: classes14.dex */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, ProfileEcomSetDialogFragment.class, "onSmartSwitchButtonClick", "onSmartSwitchButtonClick(Z)V", 0);
        }

        public final void invoke(boolean z) {
            ((ProfileEcomSetDialogFragment) this.receiver).onSmartSwitchButtonClick(z);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        showAnchorProfile();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (isVertical()) {
            i = R.style.__res_0x7f120b78;
        } else {
            i = R.style.__res_0x7f120c94;
        }
        setStyle(1, i);
    }

    public final void onSmartSwitchDescIconClick(final View view) {
        ALogger.i("ProfileEcomSetDialogFragment", "onSmartSwitchDescIconClick");
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0BZk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context context;
                    View view2 = this.a.rootView;
                    if (view2 != null) {
                        context = view2.getContext();
                    } else {
                        context = null;
                    }
                    Activity activityLIZ = C1295704vQ.LIZ(context);
                    if (activityLIZ == null) {
                        return;
                    }
                    LiveBubbleView.Builder builder = new LiveBubbleView.Builder(activityLIZ);
                    builder.LJI = false;
                    TextView textView = new TextView(view.getContext());
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11abf7));
                    textView.setTextSize(1, 12.0f);
                    textView.setTextColor(-1);
                    builder.LJII = textView;
                    builder.LIZLLL = UtilityKotlinExtentionsKt.LJIIJ(-16);
                    builder.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44");
                    LiveBubbleView liveBubbleView = new LiveBubbleView(builder);
                    ProfileEcomSetDialogFragment profileEcomSetDialogFragment = this.a;
                    liveBubbleView.LJII();
                    liveBubbleView.LJIIJJI(profileEcomSetDialogFragment.smartSwitchDescIcon, 48, false);
                }
            });
        }
    }

    private final void logItemClick(long j) {
        String str;
        if (j == ProfileStyleTemplate.TEMPLATE_LOCAL_LIFE) {
            str = "3";
        } else if (j == ProfileStyleTemplate.TEMPLATE_ECOM) {
            str = "2";
        } else {
            str = ProfileManager.VERSION;
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_showcase_choose_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status_type", str)), IRoom.class);
    }

    private final void logSmartSwitchButtonClick(boolean z) {
        String str;
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_showcase_auto_choose_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("status", str)), IRoom.class);
    }

    private final void changeModeTo(long j) {
        ProfileSetting profileSetting;
        List<ProfileStyleTemplate> styleTemplates;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeModeTo: ");
        sb.append(j);
        ALogger.i("ProfileEcomSetDialogFragment", StringBuilderCache.release(sb));
        NewProfileUser newProfileUser = this.profileUser;
        if (newProfileUser != null && (profileSetting = newProfileUser.profileSetting) != null && (styleTemplates = profileSetting.getStyleTemplates()) != null) {
            for (ProfileStyleTemplate profileStyleTemplate : styleTemplates) {
                if (profileStyleTemplate != null && profileStyleTemplate.getTemplateId() == j) {
                    ImageLoader.LJFF(this.templateView, profileStyleTemplate.getTemplateUrl());
                    TextView textView = this.modeDesc;
                    if (textView != null) {
                        textView.setText(profileStyleTemplate.getTemplateDescription());
                        return;
                    }
                    return;
                }
            }
        }
        ALogger.e("ProfileEcomSetDialogFragment", "error: don't find templateId in styleTemplates");
    }

    private final void logShopClick(long j) {
        String str;
        EcomInfo ecomInfo;
        EcomInfo ecomInfo2;
        HashMap<String, String> mapLIZ = C1952207e1.LIZ(this.datacenter);
        Intrinsics.checkNotNull(mapLIZ);
        if (j == ProfileStyleTemplate.TEMPLATE_LOCAL_LIFE) {
            str = "展示团购";
        } else {
            str = "展示直播荣誉";
            if (j != ProfileStyleTemplate.TEMPLATE_HONOUR) {
                NewProfileUser newProfileUser = this.profileUser;
                if (newProfileUser != null && (ecomInfo2 = newProfileUser.ecomInfo) != null && ecomInfo2.getEcomType() == EcomInfo.ECOM_TYPE_WINDOW) {
                    str = "展示橱窗";
                } else {
                    NewProfileUser newProfileUser2 = this.profileUser;
                    if (newProfileUser2 != null && (ecomInfo = newProfileUser2.ecomInfo) != null && ecomInfo.getEcomType() == EcomInfo.ECOM_TYPE_SHOP) {
                        str = "展示店铺";
                    }
                }
            }
        }
        mapLIZ.put("click_area", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_personal_card_setting_click", mapLIZ, new Object[0]);
    }

    public final void onSettingItemClick(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSettingItemClick: ");
        sb.append(j);
        sb.append(", isSmartSwitch: ");
        sb.append(this.isSmartSwitch);
        ALogger.i("ProfileEcomSetDialogFragment", StringBuilderCache.release(sb));
        this.currentCheckedType = j;
        changeModeTo(j);
        if (this.isSmartSwitch) {
            this.isSmartSwitch = false;
            SwitchButton switchButton = this.smartSwitchButton;
            if (switchButton != null) {
                switchButton.setState(false);
            }
            reportModeChange(j, 1L, 0L);
        } else {
            reportModeChange(j, 0L, 0L);
        }
        logItemClick(j);
        logShopClick(j);
    }

    public final void onSmartSwitchButtonClick(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSmartSwitchButtonClick: ");
        sb.append(z);
        ALogger.i("ProfileEcomSetDialogFragment", StringBuilderCache.release(sb));
        this.isSmartSwitch = z;
        if (z) {
            long checkedTypeWhenSmartSwitch = getCheckedTypeWhenSmartSwitch();
            this.currentCheckedType = checkedTypeWhenSmartSwitch;
            changeModeTo(checkedTypeWhenSmartSwitch);
            ProfileSettingListView profileSettingListView = this.modeSettingList;
            if (profileSettingListView != null) {
                profileSettingListView.setItemChecked(this.currentCheckedType);
            }
            reportModeChange(this.currentCheckedType, 1L, 1L);
        } else {
            reportModeChange(this.currentCheckedType, 1L, 0L);
        }
        logSmartSwitchButtonClick(z);
    }

    private final void reportModeChange(long j, long j2, long j3) {
        String idStr;
        BaseProfileInfo baseProfileInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportModeChange, checkProfileStyle: ");
        sb.append(j);
        sb.append(", hasProfileStyleSmartSwitch: ");
        sb.append(j2);
        sb.append(", profileStyleSmartSwitch: ");
        sb.append(j3);
        ALogger.i("ProfileEcomSetDialogFragment", StringBuilderCache.release(sb));
        RxBus rxBusLIZJ = RxBus.LIZJ();
        NewProfileUser newProfileUser = this.profileUser;
        if (newProfileUser != null && (baseProfileInfo = newProfileUser.baseProfileInfo) != null) {
            idStr = baseProfileInfo.getIdStr();
        } else {
            idStr = null;
        }
        rxBusLIZJ.LIZ(new SetProfileModeEvent(String.valueOf(idStr), j, j2, j3));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        HSImageView hSImageView;
        TextView textView;
        ProfileSettingListView profileSettingListView;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a06, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        SwitchButton switchButton = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ndr);
        } else {
            hSImageView = null;
        }
        this.templateView = hSImageView;
        View view = this.rootView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uzl);
        } else {
            textView = null;
        }
        this.modeDesc = textView;
        View view2 = this.rootView;
        if (view2 != null) {
            profileSettingListView = (ProfileSettingListView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xyn);
        } else {
            profileSettingListView = null;
        }
        this.modeSettingList = profileSettingListView;
        if (profileSettingListView != null) {
            profileSettingListView.setItemClickListener(new AnonymousClass1(this));
        }
        View view3 = this.rootView;
        if (view3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.ymr);
        } else {
            imageView = null;
        }
        this.smartSwitchDescIcon = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 479));
        }
        ImageView imageView2 = this.smartSwitchDescIcon;
        if (imageView2 != null) {
            TimonTransmit.android_view_View_post(imageView2, new Runnable() { // from class: X.0WlU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ImageView imageView3 = this.a.smartSwitchDescIcon;
                    if (imageView3 != null) {
                        C836820WlR.LIZ(UtilityKotlinExtentionsKt.LJIIJ(4), UtilityKotlinExtentionsKt.LJIIJ(4), UtilityKotlinExtentionsKt.LJIIJ(4), UtilityKotlinExtentionsKt.LJIIJ(4), imageView3, UtilityKotlinExtentionsKt.LJIILLIIL(imageView3));
                    }
                }
            });
        }
        View view4 = this.rootView;
        if (view4 != null) {
            switchButton = (SwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.zny);
        }
        this.smartSwitchButton = switchButton;
        if (switchButton != null) {
            switchButton.setSwitchListener(new AnonymousClass4(this));
        }
        initView();
        return this.rootView;
    }
}
