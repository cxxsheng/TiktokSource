package com.bytedance.android.live.liveinteract.widget.widget;

import X.AbstractC19783912Ly;
import X.C0BP5;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1683806bp;
import X.C309360Bxj;
import X.C310720Bzv;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.os.Bundle;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSettingResponse;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS17S0010000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class ChatRoomGuestSettingDialog extends CommonBottomDialog {
    public static final C1683806bp Companion = new C1683806bp();
    public CompositeDisposable compositeDisposable;
    public DataCenter dataCenter;
    public String requestPage;
    public boolean showExtraButton;
    public int showFrom;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3950;
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    public final String getRequestPage() {
        return this.requestPage;
    }

    public final boolean getShowExtraButton() {
        return this.showExtraButton;
    }

    public final int getShowFrom() {
        return this.showFrom;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        CompositeDisposable compositeDisposable = this.compositeDisposable;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    private final void initSwitchLisenter() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) findViewById(R.id.zoo), new CompoundButton.OnCheckedChangeListener() { // from class: com.bytedance.android.live.liveinteract.widget.widget.ChatRoomGuestSettingDialog.initSwitchLisenter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                IRoom value;
                int iOrdinal;
                Intrinsics.checkNotNullParameter(compoundButton, "<unused var>");
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (z) {
                        iOrdinal = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                    } else {
                        iOrdinal = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal();
                    }
                    jSONObject2.put("status", iOrdinal);
                    jSONObject.put("key", ILinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_DELEGATED_TO_FRIENDS.getValue());
                    jSONObject.put("value", jSONObject2);
                    jSONArray.put(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.w.w.ChatRoomGuestSettingDialog$initSwitchLisenter$1", "onCheckedChanged", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null) {
                    ChatRoomGuestSettingDialog chatRoomGuestSettingDialog = ChatRoomGuestSettingDialog.this;
                    Single<AbstractC19783912Ly> singleUpdateAudienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).updateAudienceSettings(value.getId(), jSONArray.toString());
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    chatRoomGuestSettingDialog.compositeDisposable.add(singleUpdateAudienceSettings.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS17S0010000_6(z, 8), 212), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(150), 212)));
                }
            }
        });
    }

    private final void initLisenter() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.iv_back), new ACListenerS43S0100000_6(this, 194));
        int iLIZ = C310720Bzv.LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.fga), new ACListenerS43S0100000_6(this, 195));
                return;
            }
            return;
        }
        initSwitchLisenter();
    }

    private final void initView() {
        int iLIZ = C310720Bzv.LIZ();
        if (iLIZ != 1) {
            if (iLIZ == 2) {
                showNewDistribution();
                updateNewDistributionStatus(LiveInfraPluginProperties.CHATROOM_DISTRIBUTE_RANGE.LIZ().getValue());
                return;
            }
            return;
        }
        showOldDistribution();
    }

    private final void showNewDistribution() {
        findViewById(R.id.plb).setVisibility(0);
        findViewById(R.id.syl).setVisibility(0);
        ((TextView) findViewById(R.id._2k1_res_0x7f0ab9c8)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11936a));
        findViewById(R.id.tv_tips).setVisibility(8);
        findViewById(R.id.zoo).setVisibility(8);
    }

    private final void showOldDistribution() {
        findViewById(R.id.tv_tips).setVisibility(0);
        ((TextView) findViewById(R.id._2k1_res_0x7f0ab9c8)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119368));
        findViewById(R.id.zoo).setVisibility(0);
        Switch r2 = (Switch) findViewById(R.id.zoo);
        Boolean boolLIZ = LiveInfraPluginProperties.ENABLE_CHATROOM_DISTRIBUTE_TO_FRIEND.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        r2.setChecked(boolLIZ.booleanValue());
        findViewById(R.id.plb).setVisibility(8);
        findViewById(R.id.syl).setVisibility(8);
    }

    public final void setShowExtraButton(boolean z) {
        this.showExtraButton = z;
    }

    public final void setShowFrom(int i) {
        this.showFrom = i;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "<set-?>");
        this.dataCenter = dataCenter;
    }

    public final void setRequestPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.requestPage = str;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        IRoom value;
        long id;
        super.onCreate(bundle);
        C0BP5.LIZIZ(getWindow(), 0, 14);
        setCanceledOnTouchOutside(true);
        initView();
        initLisenter();
        JSONArray jSONArray = new JSONArray();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        LinkAudienceApi linkAudienceApi = (LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class);
        String string = jSONArray.toString();
        if (value != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        Single<C12M5<ILinkmicAudienceSettingResponse>> audienceSettings = linkAudienceApi.getAudienceSettings(string, id);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.compositeDisposable.add(audienceSettings.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 440), 212), new AConsumerS94S0100000_6(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.liveinteract.widget.widget.ChatRoomGuestSettingDialog.onCreate.2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable throwable = th;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
                ALogger.e("ChatRoomGuestSettingDialog", "onCreate getAudienceSettings error");
                return Unit.INSTANCE;
            }
        }, 212)));
    }

    public final void updateNewDistributionStatus(int i) {
        if (i == ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.getValue()) {
            ((TextView) findViewById(R.id._2k0_res_0x7f0ab9c7)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2d4));
        } else if (i == ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_DELEGATED_TO_EVERYONE.getValue()) {
            ((TextView) findViewById(R.id._2k0_res_0x7f0ab9c7)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2d3));
        } else {
            if (i != ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.getValue()) {
                return;
            }
            ((TextView) findViewById(R.id._2k0_res_0x7f0ab9c7)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a2d6));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomGuestSettingDialog(Context context, DataCenter dataCenter, boolean z, String requestPage, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        this.dataCenter = dataCenter;
        this.showExtraButton = z;
        this.requestPage = requestPage;
        this.showFrom = i;
        this.compositeDisposable = new CompositeDisposable();
    }
}
