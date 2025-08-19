package X;

import Y.ACListenerS39S0300000_42;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import Y.AObserverS271S0100000_42;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.LinearLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseUserInfo;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListService;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionComponent;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUIContainer;
import com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.CouponPublishModel;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* renamed from: X.16Yy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20836916Yy extends AbsAVPublishAnchorMobCommonExtension<CouponPublishModel> {
    public boolean a;
    public C16Z7 b;
    public AnchorPublishStruct c;
    public AVPublishContentType d;

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final String getName() {
        return "CouponPublishExtension";
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onBackPressed(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveDraft(PublishOutput publishOutput) {
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final Object provideExtensionData() {
        return new CouponPublishModel();
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final boolean shouldShowAnchorExtension() {
        List<AnchorPublishStruct> listLJ;
        if (!IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().isPublishAnchorsPolymerizeV1Open(this.d) && !C20837016Yz.LJ(getExtensionMisc()) && !C20837016Yz.LIZLLL(getExtensionMisc()) && !C20837016Yz.LIZJ(getExtensionMisc()) && (listLJ = AnchorListService.LJIIIIZZ().LJ(getExtensionMisc())) != null && listLJ.size() == 1) {
            if ((listLJ instanceof Collection) && listLJ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                if (((AnchorPublishStruct) it.next()).getType() == AnchorBusinessType.COUPON.getTYPE()) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.publish.IAnchorExtension
    public final void refreshAnchorShow() {
        int i;
        String eRoleKey;
        boolean z;
        boolean zShouldShowAnchorExtension = shouldShowAnchorExtension();
        getExtensionMisc().getExtensionDataRepo().getCouponExtension().setValue(Boolean.valueOf(zShouldShowAnchorExtension));
        C16Z7 c16z7 = this.b;
        Integer numValueOf = null;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        if (zShouldShowAnchorExtension) {
            i = 0;
        } else {
            i = 8;
        }
        c16z7.setVisibility(i);
        if (zShouldShowAnchorExtension && !this.a) {
            this.a = true;
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser != null) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "publish_video");
                EnterpriseUserInfo enterpriseUserInfo = curUser.getEnterpriseUserInfo();
                if (enterpriseUserInfo != null) {
                    eRoleKey = enterpriseUserInfo.getERoleKey();
                } else {
                    eRoleKey = null;
                }
                eventMapBuilder.appendParam("identity", eRoleKey);
                eventMapBuilder.appendParam("is_star", !C20834716Yc.LIZ() ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_company_coupon", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.shortvideo.ui.CouponPublishExtension", "com.ss.android.ugc.aweme.shortvideo.ui.CouponPublishExtension", "logShowEvent", "()V", "0");
                if (getExtensionMisc().getExtensionDataRepo().getUpdateAnchor().getValue() != null) {
                    z = true;
                } else {
                    z = false;
                }
                AnchorPublishStruct anchorPublishStruct = this.c;
                if (anchorPublishStruct != null) {
                    numValueOf = Integer.valueOf(anchorPublishStruct.getType());
                }
                AbsAVPublishAnchorMobCommonExtension.mobShow$default(this, z, numValueOf, false, null, 12, null);
            }
        }
    }

    public final void LIZ(ExtensionMisc extensionMisc) {
        C20837016Yz.LIZ(extensionMisc);
        C16Z7 c16z7 = this.b;
        if (c16z7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z7 = null;
        }
        c16z7.LJI();
        LIZIZ(true);
        MutableLiveData<Boolean> locationState = extensionMisc.getExtensionDataRepo().getLocationState();
        Boolean bool = Boolean.TRUE;
        locationState.setValue(bool);
        extensionMisc.getExtensionDataRepo().getEnterpriseMarketingToolState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getLinkState().setValue(bool);
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().setValue(null);
    }

    public final void LIZIZ(boolean z) {
        C16Z7 c16z7 = null;
        if (z) {
            C16Z7 c16z72 = this.b;
            if (c16z72 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z72 = null;
            }
            c16z72.setAlpha(1.0f);
            C16Z7 c16z73 = this.b;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                c16z73 = null;
            }
            c16z73.setEnable(true);
            C16Z7 c16z74 = this.b;
            if (c16z74 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z74;
            }
            c16z7.getLeftDrawableView().setEnabled(true);
            return;
        }
        C16Z7 c16z75 = this.b;
        if (c16z75 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z75 = null;
        }
        c16z75.setAlpha(0.5f);
        C16Z7 c16z76 = this.b;
        if (c16z76 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
            c16z76 = null;
        }
        c16z76.setEnable(false);
        C16Z7 c16z77 = this.b;
        if (c16z77 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("delegate");
        } else {
            c16z7 = c16z77;
        }
        c16z7.getLeftDrawableView().setEnabled(false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAsyncCouponInfoEvent(C895903Vi broadCastEvent) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(broadCastEvent, "broadCastEvent");
        JSONObject jSONObject = broadCastEvent.LIZIZ;
        if (jSONObject != null && TextUtils.equals(jSONObject.optString("eventName"), "pick_coupon_anchor_content") && broadCastEvent.LIZIZ.has("data")) {
            String strOptString = null;
            if (1 != 0) {
                JSONObject jSONObjectOptJSONObject = broadCastEvent.LIZIZ.optJSONObject("data").optJSONObject("anchor_content");
                if (jSONObjectOptJSONObject != null) {
                    strOptString = jSONObjectOptJSONObject.optString(MiPushMessage.KEY_TITLE);
                }
                if (TextUtils.isEmpty(strOptString)) {
                    LIZ(getExtensionMisc());
                    return;
                }
                AnchorUpdater updateAnchor = getExtensionMisc().getExtensionDataRepo().getUpdateAnchor();
                int type = AnchorBusinessType.COUPON.getTYPE();
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                updateAnchor.setValue(new AnchorTransData("user_click", type, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strOptString, "", 1, "", null, null));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.services.publish.AbsAVPublishAnchorMobCommonExtension, com.ss.android.ugc.aweme.services.publish.IAVPublishExtension
    public final void onCreate(AVPublishExtensionComponent component, AVPublishExtensionUIContainer uiContainer, Bundle bundle, AVPublishContentType contentType, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        AnchorPublishStruct anchorPublishStruct;
        Object next;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(uiContainer, "uiContainer");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.onCreate(component, uiContainer, bundle, contentType, publishOutput, extensionMisc, callback);
        EventBusWrapper.register(this);
        setExtensionMisc(extensionMisc);
        this.d = contentType;
        List<AnchorPublishStruct> anchorList = C20846016b1.LIZIZ.getAnchorList();
        C16Z7 c16z7 = null;
        if (anchorList != null) {
            Iterator<T> it = anchorList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((AnchorPublishStruct) next).getType() == AnchorBusinessType.COUPON.getTYPE()) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            anchorPublishStruct = (AnchorPublishStruct) next;
        } else {
            anchorPublishStruct = null;
        }
        this.c = anchorPublishStruct;
        LinearLayout extensionWidgetContainer = uiContainer.getExtensionWidgetContainer();
        Intrinsics.checkNotNull(extensionWidgetContainer);
        C16Z7 c16z72 = new C16Z7(extensionWidgetContainer.getContext());
        extensionWidgetContainer.addView(c16z72, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(extensionWidgetContainer.getContext(), 52.0f)));
        c16z72.setGravity(16);
        c16z72.setOrientation(0);
        c16z72.setVisibility(8);
        c16z72.LJII(this.c);
        this.b = c16z72;
        refreshAnchorShow();
        extensionMisc.getExtensionDataRepo().getUpdateAnchor().LIZ(component, new AObjectS93S0200000_42(this, extensionMisc, 14));
        extensionMisc.getExtensionDataRepo().getAnchorState().observe(component, new AObjectS179S0100000_42(this, 144));
        AnchorPublishStruct anchorPublishStruct2 = this.c;
        if (anchorPublishStruct2 != null) {
            C16Z7 c16z73 = this.b;
            if (c16z73 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("delegate");
            } else {
                c16z7 = c16z73;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c16z7, new ACListenerS39S0300000_42(anchorPublishStruct2, this, extensionMisc, 8));
        }
        extensionMisc.getExtensionDataRepo().getAnchorListChange().observe(component, new AObserverS271S0100000_42(this, 50));
    }
}
