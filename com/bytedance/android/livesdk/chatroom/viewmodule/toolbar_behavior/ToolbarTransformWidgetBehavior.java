package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C078V;
import X.C078W;
import X.C0XNL;
import X.C13472058x;
import X.C1426830n7m;
import X.C1438100nPx;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1673506aA;
import X.C1817306xM;
import X.C1888507Lc;
import X.C277080Aml;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1419010mvA;
import X.InterfaceC1427060n89;
import X.InterfaceC1460300nzl;
import Y.ACListenerS41S0100000_3;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS714S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.platform.IHostLog;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ToolbarTransformWidgetBehavior implements C078W, OnMessageListener, Observer<KVData> {
    public final Context a;
    public final boolean b;
    public DataCenter c;
    public Room d;
    public View e;
    public View f;
    public C1438100nPx g;
    public CompositeDisposable h;
    public final C1426830n7m i;
    public IMessageManager j;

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
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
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

    public final C078V LIZJ() {
        C078V c078vLJFF;
        String str;
        if (this.b) {
            c078vLJFF = C1673506aA.LIZJ();
            str = "folded(...)";
        } else {
            c078vLJFF = C1673506aA.LJFF();
            str = "unfolded(...)";
        }
        Intrinsics.checkNotNullExpressionValue(c078vLJFF, str);
        return c078vLJFF;
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        C1460190nza c1460190nza;
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            c1460190nza = (C1460190nza) dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza());
        } else {
            c1460190nza = null;
        }
        String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
        if (NewCommonSlotOpt.LIZIZ()) {
            Boolean boolLIZ = C277080Aml.LJI(secUid).LIZ();
            if (boolLIZ == null) {
                return false;
            }
            return boolLIZ.booleanValue();
        }
        Boolean boolLIZ2 = C277080Aml.LJI(secUid).LIZ();
        if (boolLIZ2 == null || !boolLIZ2.booleanValue() || c1460190nza == null || !c1460190nza.LJ) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        String value = new SSettingKey<String>() { // from class: X.0nzi
        }.getValue();
        if ((((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getCurrentActivity() instanceof FragmentActivity) && value != null && value.length() > 0) {
            Object value2 = SettingKeyUtils.LJFF.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            if (!((Boolean) value2).booleanValue()) {
                BaseWebDialogFragment baseWebDialogFragmentBuild = ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).buildWebDialog(value).setWidth((int) C1621630sBy.LJJIJ(C1621630sBy.LJJI())).setHeight(484).setRadius(8).setMargin(0).setGravity(80).setBackground(-1).setCanceledOnTouchOutside(true).build();
                Context context = this.a;
                if (context instanceof FragmentActivity) {
                    C13472058x c13472058x = LiveDialogFragment.Companion;
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    c13472058x.getClass();
                    C13472058x.LIZ((FragmentActivity) context, baseWebDialogFragmentBuild);
                }
                baseWebDialogFragmentBuild.setOnDismissListener(new ADListenerS714S0100000_30(this, 22));
            } else {
                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                Context context2 = this.a;
                Uri uriBuild = AnnieHelper.createH5SchemeBuilderByUrl(value).appendQueryParameter("type", "popup").appendQueryParameter("width", String.valueOf((int) C1621630sBy.LJJIJ(C1621630sBy.LJJI()))).appendQueryParameter("height", "484").appendQueryParameter("radius", "8").appendQueryParameter("margin", "0").appendQueryParameter("gravity", "bottom").appendQueryParameter("mask_click_disable", "0").build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                iBaseBrowserService.showHybridDialogWithListener(context2, uriBuild, null, new ADListenerS714S0100000_30(this, 23));
            }
            LIZLLL("live_icon_click");
        }
    }

    public final void LJI() {
        String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
        Boolean boolLIZ = C277080Aml.LJIIJ(secUid).LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool) && !Intrinsics.areEqual(C277080Aml.LJFF(secUid).LIZ(), bool)) {
            C289910BHu.LJ(C277080Aml.LJIIJ(secUid), bool);
            View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d4315, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS41S0100000_3(this, 155));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.tv_content);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setText(R.string.__res_0x7f119a70);
            C1438100nPx c1438100nPx = new C1438100nPx(this.a);
            c1438100nPx.d = viewInflate;
            c1438100nPx.e = 0;
            c1438100nPx.f6901m = 5L;
            c1438100nPx.n = true;
            c1438100nPx.l = true;
            c1438100nPx.g = true;
            c1438100nPx.LIZ();
            this.g = c1438100nPx;
            View view = this.e;
            Intrinsics.checkNotNull(view);
            c1438100nPx.LJIIIIZZ(view, 1, 0, 0, -4);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ToolbarTransformWidgetBehavior.class.getName());
            LIZ(this, view);
        }
    }

    public final void LJFF(int i) {
        ToolbarButton toolbarButton;
        ToolbarButton toolbarButton2;
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        if (i != 0) {
            if (i == 8) {
                C078V c078vLIZJ = LIZJ();
                if (this.b) {
                    toolbarButton2 = ToolbarButton.TRANSFORM_WIDGET_MORE;
                } else {
                    toolbarButton2 = ToolbarButton.TRANSFORM_WIDGET;
                }
                c078vLIZJ.LJ(toolbarButton2.extended());
                return;
            }
            return;
        }
        C078V c078vLIZJ2 = LIZJ();
        if (this.b) {
            toolbarButton = ToolbarButton.TRANSFORM_WIDGET_MORE;
        } else {
            toolbarButton = ToolbarButton.TRANSFORM_WIDGET;
        }
        c078vLIZJ2.LIZ(toolbarButton.extended());
    }

    public final void onEvent(C1426830n7m c1426830n7m) {
        DataCenter dataCenter = this.c;
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) {
            this.i.LIZ = c1426830n7m.LIZ;
            if (c1426830n7m.LIZ == 3) {
                C289910BHu.LJ(C277080Aml.LJFF(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid()), Boolean.TRUE);
            }
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) throws JSONException {
        ToolbarButton toolbarButton;
        if (!this.b) {
            C078V c078vLIZJ = LIZJ();
            if (this.b) {
                toolbarButton = ToolbarButton.TRANSFORM_WIDGET_MORE;
            } else {
                toolbarButton = ToolbarButton.TRANSFORM_WIDGET;
            }
            if (!c078vLIZJ.LJIJJLI(toolbarButton)) {
                LIZLLL("live_icon_show");
            }
            CompositeDisposable compositeDisposable = this.h;
            if (compositeDisposable != null) {
                compositeDisposable.add(((InterfaceC1419010mvA) Single.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.a))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1091), 483)));
            }
        }
        View view = this.e;
        if (view != null) {
            view.setAlpha(1.0f);
        }
    }

    public final void LIZIZ(InterfaceC1427060n89 interfaceC1427060n89) {
        DataCenter dataCenter;
        DataCenter dataCenter2;
        C1460190nza c1460190nza;
        long messageType = interfaceC1427060n89.getMessageType();
        C1460190nza c1460190nza2 = null;
        if (messageType == 3) {
            DataCenter dataCenter3 = this.c;
            if (dataCenter3 != null && Intrinsics.areEqual(dataCenter3.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) {
                DataCenter dataCenter4 = this.c;
                if (dataCenter4 != null && (c1460190nza2 = (C1460190nza) dataCenter4.get("data_live_mini_app_commerce_status", (String) new C1460190nza())) != null) {
                    c1460190nza2.LJ = true;
                }
                DataCenter dataCenter5 = this.c;
                if (dataCenter5 != null) {
                    dataCenter5.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza2);
                    return;
                }
                return;
            }
            return;
        }
        if (messageType == 5) {
            DataCenter dataCenter6 = this.c;
            if (dataCenter6 == null || !Intrinsics.areEqual(dataCenter6.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) {
                return;
            }
            DataCenter dataCenter7 = this.c;
            if (dataCenter7 != null && (c1460190nza2 = (C1460190nza) dataCenter7.get("data_live_mini_app_commerce_status", (String) new C1460190nza())) != null) {
                c1460190nza2.LJ = false;
                c1460190nza2.LJIILIIL = false;
            }
            DataCenter dataCenter8 = this.c;
            if (dataCenter8 == null) {
                return;
            }
            dataCenter8.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza2);
            return;
        }
        if (messageType == 1) {
            DataCenter dataCenter9 = this.c;
            if (dataCenter9 == null || !Intrinsics.areEqual(dataCenter9.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) {
                return;
            }
            DataCenter dataCenter10 = this.c;
            if (dataCenter10 != null && (c1460190nza2 = (C1460190nza) dataCenter10.get("data_live_mini_app_commerce_status", (String) new C1460190nza())) != null) {
                if (c1460190nza2.LJIILIIL) {
                    return;
                }
                c1460190nza2.LJIILIIL = true;
                c1460190nza2.LJIIJ(ToolbarBroadcastFunction.TRANSFORM_WIDGET);
            }
            DataCenter dataCenter11 = this.c;
            if (dataCenter11 == null) {
                return;
            }
            dataCenter11.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza2);
            return;
        }
        if (messageType != 2 || (dataCenter = this.c) == null || !Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE) || (dataCenter2 = this.c) == null || (c1460190nza = (C1460190nza) dataCenter2.get("data_live_mini_app_commerce_status", (String) new C1460190nza())) == null || !c1460190nza.LJIILIIL) {
            return;
        }
        c1460190nza.LJIILIIL = false;
        DataCenter dataCenter12 = this.c;
        if (dataCenter12 == null) {
            return;
        }
        dataCenter12.lambda$put$1("data_live_mini_app_commerce_status", c1460190nza);
    }

    public final void LIZLLL(String str) throws JSONException {
        String ownerUserIdString;
        Long lValueOf;
        String str2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to("tag", "live_ad");
        pairArr[1] = TuplesKt.to("refer", "icon");
        JSONObject jSONObject = new JSONObject();
        Room room = this.d;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        jSONObject.put("anchor_id", ownerUserIdString);
        Room room2 = this.d;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        jSONObject.put("room_id", lValueOf);
        jSONObject.put("room_type", "anchor");
        if (this.b) {
            str2 = "more_buttons";
        } else {
            str2 = "toolbar";
        }
        jSONObject.put("live_position", str2);
        pairArr[2] = TuplesKt.to("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        String str3 = ProfileManager.VERSION;
        pairArr[3] = TuplesKt.to("is_ad_live_event", ProfileManager.VERSION);
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162204ZtLJI = roomContextLIZLLL.LJI()) == null || !interfaceC1162204ZtLJI.getValue().booleanValue()) {
            str3 = "0";
        }
        pairArr[4] = TuplesKt.to("if_clear_mode", str3);
        ((IHostLog) ServiceManager.LJIIJ(IHostLog.class)).logV3(str, MapsKt__MapsKt.mapOf(pairArr));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        String key;
        C1460190nza c1460190nza;
        DataCenter dataCenter;
        CompositeDisposable compositeDisposable;
        ToolbarButton toolbarButton;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == 919040494 && key.equals("data_live_mini_app_commerce_status") && !NewCommonSlotOpt.LIZIZ() && (c1460190nza = (C1460190nza) kVData.getData()) != null && (dataCenter = this.c) != null && Intrinsics.areEqual(dataCenter.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) {
            if (c1460190nza.LJ) {
                if (this.b) {
                    if (LiveFlavorUtils.isDouyin && c1460190nza.LJII() == 0) {
                        LJFF(0);
                        View view = this.e;
                        if (view != null) {
                            view.setAlpha(1.0f);
                            return;
                        }
                        return;
                    }
                    LJFF(0);
                    View view2 = this.e;
                    if (view2 == null) {
                        return;
                    }
                    view2.setAlpha(0.5f);
                    return;
                }
                if (c1460190nza.LJII() == 1) {
                    if (!this.b && c1460190nza.LJIILIIL) {
                        C078V c078vLIZJ = LIZJ();
                        if (this.b) {
                            toolbarButton = ToolbarButton.TRANSFORM_WIDGET_MORE;
                        } else {
                            toolbarButton = ToolbarButton.TRANSFORM_WIDGET;
                        }
                        if (!c078vLIZJ.LJIJJLI(toolbarButton)) {
                            LIZLLL("live_icon_show");
                        }
                    }
                    if (!this.b && (compositeDisposable = this.h) != null) {
                        compositeDisposable.add(((InterfaceC1419010mvA) Single.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.a))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1090), 483)));
                    }
                    View view3 = this.e;
                    if (view3 != null) {
                        view3.setAlpha(1.0f);
                    }
                    LJFF(0);
                    return;
                }
                LJFF(8);
                return;
            }
            LJFF(8);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (!NewCommonSlotOpt.LIZIZ() && iMessage != null && iMessage.getIntType() == 2001 && (iMessage instanceof InterfaceC1427060n89) && 1 != 0) {
            InterfaceC1427060n89 interfaceC1427060n89 = (InterfaceC1427060n89) iMessage;
            if ((interfaceC1427060n89.getMessageType() == 3 || interfaceC1427060n89.getMessageType() == 5 || interfaceC1427060n89.getMessageType() == 1 || interfaceC1427060n89.getMessageType() == 2) && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                ((GetUsingCardApi) LiveClient.get().getService(GetUsingCardApi.class)).checkUsingGroup(value.getRoomId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, interfaceC1427060n89, 134), 483), new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, interfaceC1427060n89, 135), 483), new Action() { // from class: X.0nzj
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                });
            }
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        IMessageManager iMessageManager = this.j;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        CompositeDisposable compositeDisposable = this.h;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) throws JSONException {
        int i;
        View view2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.e = view;
        if (((C1460190nza) dataCenter.get("data_live_mini_app_commerce_status", (String) new C1460190nza())).LJ) {
            i = 0;
        } else {
            i = 8;
        }
        LJFF(i);
        this.h = new CompositeDisposable();
        if (!this.b) {
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4p__res_0x7f0ac739);
            String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            if (Intrinsics.areEqual(C277080Aml.LJII(secUid).LIZ(), Boolean.TRUE) && (view2 = this.f) != null) {
                view2.setVisibility(0);
            }
        }
        this.d = (Room) dataCenter.get("data_room", (String) null);
        this.c = dataCenter;
        dataCenter.observe("data_live_mini_app_commerce_status", this, true);
        CompositeDisposable compositeDisposable = this.h;
        if (compositeDisposable != null) {
            compositeDisposable.add(RxBus.LIZJ().LIZIZ(C1426830n7m.class).subscribe(new AConsumerS117S0100000_30((Function1) new ToolbarTransformWidgetBehavior$onLoad$1(this), 483)));
        }
        if (this.b) {
            LIZLLL("live_icon_show");
        }
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.j = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(2001, this);
        }
    }

    public static void LIZ(final ToolbarTransformWidgetBehavior toolbarTransformWidgetBehavior, View v) {
        long id;
        ToolbarBroadcastFunction toolbarBroadcastFunction;
        toolbarTransformWidgetBehavior.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        String secUid = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid();
        if (toolbarTransformWidgetBehavior.b) {
            Room room = toolbarTransformWidgetBehavior.d;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            ToolbarBroadcastFunction toolbarBroadcastFunction2 = ToolbarBroadcastFunction.TRANSFORM_WIDGET;
            if (NewCommonSlotOpt.LIZIZ()) {
                BottomToolbarViewModel bottomToolbarViewModelLIZ = C1817306xM.LIZ(toolbarTransformWidgetBehavior.c);
                if (bottomToolbarViewModelLIZ != null) {
                    bottomToolbarViewModelLIZ.Zk1(toolbarTransformWidgetBehavior.a, id, toolbarBroadcastFunction2, new InterfaceC1460300nzl() { // from class: X.0nzh
                        @Override // X.InterfaceC1460300nzl
                        public final /* synthetic */ void LIZ() {
                        }

                        @Override // X.InterfaceC1460300nzl
                        public final /* synthetic */ void onCancelClick() {
                        }

                        @Override // X.InterfaceC1460300nzl
                        public final /* synthetic */ void onConfirmClick() {
                        }

                        @Override // X.InterfaceC1460300nzl
                        public final void LIZIZ(C1888507Lc from, C1888507Lc to, boolean z) {
                            Intrinsics.checkNotNullParameter(from, "from");
                            Intrinsics.checkNotNullParameter(to, "to");
                            if (z) {
                                this.LIZ.LJ();
                            }
                        }
                    });
                }
            } else {
                C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(toolbarTransformWidgetBehavior.c);
                if (c1460190nzaLIZ.LJII() == 1) {
                    toolbarBroadcastFunction = toolbarBroadcastFunction2;
                } else if (c1460190nzaLIZ.LJFF() == 1) {
                    toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_APP;
                } else if (c1460190nzaLIZ.LIZIZ() == 1) {
                    toolbarBroadcastFunction = ToolbarBroadcastFunction.COMMERCE;
                } else if (c1460190nzaLIZ.LIZJ() == 1) {
                    toolbarBroadcastFunction = ToolbarBroadcastFunction.GAME_PROMOTE;
                } else if (c1460190nzaLIZ.LJIIIZ() == 1) {
                    toolbarBroadcastFunction = ToolbarBroadcastFunction.WELFARE;
                } else if (c1460190nzaLIZ.LIZLLL() == 1) {
                    toolbarBroadcastFunction = ToolbarBroadcastFunction.GROUP_PURCHASE;
                } else if (c1460190nzaLIZ.LJ() == 1) {
                    toolbarBroadcastFunction = ToolbarBroadcastFunction.MIX_MINI_APP;
                } else {
                    boolean z = LiveFlavorUtils.isDouyin;
                    if (c1460190nzaLIZ.LJI() == 1) {
                        toolbarBroadcastFunction = ToolbarBroadcastFunction.MINI_GAME;
                    } else {
                        toolbarBroadcastFunction = ToolbarBroadcastFunction.COMMERCE;
                    }
                }
                C1460160nzX.LIZLLL(toolbarTransformWidgetBehavior.a, c1460190nzaLIZ, id, toolbarBroadcastFunction, toolbarBroadcastFunction2, new ALambdaS861S0100000_30(toolbarTransformWidgetBehavior, 678), new ALambdaS503S0200000_30(toolbarTransformWidgetBehavior, toolbarBroadcastFunction2, 136), AFLambdaS328S0000000_30.get$arr$(385));
            }
            C289910BHu.LJ(C277080Aml.LJI(secUid), Boolean.FALSE);
            View view = toolbarTransformWidgetBehavior.f;
            if (view != null) {
                view.setVisibility(8);
            }
        } else {
            toolbarTransformWidgetBehavior.LJ();
            C289910BHu.LJ(C277080Aml.LJII(secUid), Boolean.FALSE);
            View view2 = toolbarTransformWidgetBehavior.f;
            if (view2 != null) {
                view2.setVisibility(8);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + toolbarTransformWidgetBehavior.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarTransformWidgetBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarTransformWidgetBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ToolbarTransformWidgetBehavior(Context context, DataCenter dataCenter, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = z;
        this.c = dataCenter;
        this.i = new C1426830n7m(0);
    }
}
