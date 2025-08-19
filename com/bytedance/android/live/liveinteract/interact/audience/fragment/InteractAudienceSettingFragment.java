package com.bytedance.android.live.liveinteract.interact.audience.fragment;

import X.AbstractC19783912Ly;
import X.C0C07;
import X.C0Q6W;
import X.C1472005il;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C274780Aj3;
import X.C289910BHu;
import X.C294890BaO;
import X.C294900BaP;
import X.C294920BaR;
import X.C945080aal;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS31S0110000_6;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LinkPaymentConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class InteractAudienceSettingFragment extends CommonBottomDialog {
    public CompositeDisposable mCompositeDisposable;
    public boolean mIsVertical;
    public Switch mNeedVerifySwitch;
    public Switch mOnlyAcceptFollower;
    public Switch mOnlyInviteSwitch;
    public final LinkPaymentConfig mPaymentConfig;
    public View mPaymentContainer;
    public View mPaymentGuideDot;
    public View mPaymentOption;
    public TextView mPaymentState;
    public View mSendGiftContainer;
    public Switch mSendGiftSwitch;
    public View mSupportAdminOperateContainer;
    public IRoom room;

    public static /* synthetic */ void lambda$onCreate$2(Throwable th) {
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d39a0;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.mCompositeDisposable.dispose();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getWindow() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 2);
            getWindow().setDimAmount(0.6f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$4(View view) {
        if (TTLiveServiceMiddleware.getLiveService() != null) {
            TTLiveServiceMiddleware.getLiveService().showLiveProfileManagerDialog(getContext());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPaidLinkConfigChange(C294900BaP c294900BaP) {
        String strLJJIII;
        if (C294890BaO.LJII()) {
            if (C294890BaO.LJIIIIZZ()) {
                strLJJIII = C294890BaO.LIZJ();
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119f3d);
            }
            this.mPaymentState.setText(strLJJIII);
            return;
        }
        this.mPaymentContainer.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$5(View view) {
        String str = this.mPaymentConfig.paymentConfigSchema;
        if (!TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put("paid_count", String.valueOf(C294920BaR.LIZLLL()));
            map.put("limit_time", String.valueOf(C294920BaR.LIZJ()));
            map.put("height", "483");
            ((IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class)).handle(getContext(), C1472005il.LIZIZ(str, map));
        }
        this.mPaymentGuideDot.setVisibility(8);
        PluginProperty<Boolean> pluginProperty = C0C07.LJLJL;
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x020b  */
    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCreate(android.os.Bundle r9) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.fragment.InteractAudienceSettingFragment.onCreate(android.os.Bundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(Map map, View view) {
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_profit_info_click", map, IRoom.class);
        ((IMiddlewareRoomService) ServiceManager.getService(IMiddlewareRoomService.class)).actionHandler().handle(getContext(), C0Q6W.LJJIZ());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$1(boolean z, AbstractC19783912Ly abstractC19783912Ly) {
        String str;
        String str2;
        PluginProperty<Boolean> pluginProperty = C0C07.LJLJJI;
        Boolean boolValueOf = Boolean.valueOf(z);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        HashMap map = new HashMap();
        IRoom iRoom = this.room;
        if (iRoom != null) {
            map.put("anchor_id", String.valueOf(iRoom.getOwnerUserIdString()));
            map.put("room_id", String.valueOf(this.room.getId()));
        }
        map.put("send_gift_scene", ((IInteractService) ServiceManager.getService(IInteractService.class)).changeMode2String(2));
        if (this.mIsVertical) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        if (z) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("gift_guest_switch_type", str2);
        MiddlewareLiveLogger.inst().sendLog("gift_guest_switch", map, C274780Aj3.class, IRoom.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$3(CompoundButton compoundButton, boolean z) throws JSONException {
        int i;
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", 13);
            if (z) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("value", i);
            jSONArray.put(jSONObject);
            map.put("incremental_update", jSONArray);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.int3.aud14.fra.int133", "lamcre4", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        CompositeDisposable compositeDisposable = this.mCompositeDisposable;
        Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.room.getId(), map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS31S0110000_6(this, z, 4), new AConsumerS176S0000000_6(5)));
    }

    public InteractAudienceSettingFragment(IRoom iRoom, Context context, boolean z) {
        super(context);
        this.mCompositeDisposable = new CompositeDisposable();
        this.mPaymentConfig = C0Q6W.LJIILIIL();
        this.room = iRoom;
        this.mIsVertical = z;
    }
}
