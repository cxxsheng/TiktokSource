package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.AbstractC19783912Ly;
import X.C04YG;
import X.C078W;
import X.C07BA;
import X.C0XNL;
import X.C1637570sbg;
import X.C1673506aA;
import X.C1770006pj;
import X.C18561078q;
import X.C1888507Lc;
import X.C289910BHu;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS91S0100000_3;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.LinkmicAudienceSetting;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class ToolbarShakeMatchBehavior implements C078W {
    public boolean a;
    public final CompositeDisposable b = new CompositeDisposable();
    public View c;
    public ImageView d;
    public boolean e;
    public DataCenter f;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LJJII;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        Boolean boolLIZ = LivePluginProperties.LIVE_SHAKE_MATCH_SETTING_RED_DOT.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        return boolLIZ.booleanValue();
    }

    public final void LIZ() {
        if (C18561078q.LIZ(this.f) && C18561078q.LIZIZ()) {
            if (this.e) {
                View view = this.c;
                if (view != null) {
                    view.setBackgroundResource(R.drawable.__res_0x7f086b87);
                    return;
                }
                return;
            }
            View view2 = this.c;
            if (view2 == null) {
                return;
            }
            view2.setBackgroundResource(R.drawable.__res_0x7f086b85);
            return;
        }
        if (this.e) {
            View view3 = this.c;
            if (view3 == null) {
                return;
            }
            view3.setBackgroundResource(R.drawable.__res_0x7f086b86);
            return;
        }
        View view4 = this.c;
        if (view4 == null) {
            return;
        }
        view4.setBackgroundResource(R.drawable.__res_0x7f086b84);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarShakeMatchBehavior.class.getName());
            LIZIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        CompositeDisposable compositeDisposable = this.b;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.f = dataCenter;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        Boolean boolLIZ = LivePluginProperties.ENABLE_SHAKE_FAST_MATCH.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        this.e = boolLIZ.booleanValue();
        LIZ();
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SHAKE_MATCH_SETTING_RED_DOT;
        if (pluginProperty.LIZ().booleanValue()) {
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
        }
    }

    public static void LIZIZ(ToolbarShakeMatchBehavior toolbarShakeMatchBehavior, View view) throws JSONException {
        InterfaceC1162204Zt<Room> room;
        Room value;
        CompositeDisposable compositeDisposable;
        int iOrdinal;
        String simpleName = null;
        if (!toolbarShakeMatchBehavior.a) {
            toolbarShakeMatchBehavior.a = true;
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_SHAKE_MATCH_SETTING_RED_DOT;
            Boolean bool = Boolean.FALSE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, new C07BA(false));
            ALambdaS940S0100000_3 aLambdaS940S0100000_3 = new ALambdaS940S0100000_3(toolbarShakeMatchBehavior, 14);
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                if (!toolbarShakeMatchBehavior.e) {
                    iOrdinal = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OPEN.ordinal();
                } else {
                    iOrdinal = ILinkmicAudienceSetting.LinkmicSettingStatus.SETTING_OFF.ordinal();
                }
                jSONObject2.put("status", iOrdinal);
                jSONObject.put("key", LinkmicAudienceSetting.LinkmicAudienceSettingKey.ENABLE_FASTMATCH_SHAKE.getValue());
                jSONObject.put("value", jSONObject2);
                jSONArray.put(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.too43", "uaudset1", "org/json/JSONException", ProfileManager.VERSION);
                ALogger.e("ToolbarShakeMatchBehavior", e);
            }
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (compositeDisposable = toolbarShakeMatchBehavior.b) != null) {
                Single<AbstractC19783912Ly> singleUpdateAudienceSettings = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).updateAudienceSettings(value.getId(), jSONArray.toString());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                RxUtilKt.LIZIZ(singleUpdateAudienceSettings.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(aLambdaS940S0100000_3, (Function2<? super String, Object, Unit>) 645), 404), new AConsumerS91S0100000_3((Function1) new ALambdaS886S0100000_2(aLambdaS940S0100000_3, (Function2<? super String, Object, Unit>) 103), 404)), compositeDisposable);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(toolbarShakeMatchBehavior.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.too.too43", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarShakeMatchBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
