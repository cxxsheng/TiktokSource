package com.bytedance.android.livesdk.chatroom.viewmodule.welfare;

import X.AbstractC1419370mvk;
import X.C06TQ;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1673506aA;
import X.C2493909jC;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.IWelfareApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.WelfareAnchorServiceWidget;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.utils.WelfareAppLogger;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.config.setting.NewCommonSlotOpt;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.WelfareProjectInfo;
import com.bytedance.android.uicomponent.actionsheet.ActionItem;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS56S0100100_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class WelfareAnchorServiceWidget extends RoomRecyclableWidget implements OnMessageListener, Observer<KVData> {
    public long c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(225));
    public final CompositeDisposable b = new CompositeDisposable();
    public long d = 15;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final JSONObject Ig() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        return jSONObject;
    }

    public final void Kg() {
        WelfarePermissionInfo welfarePermissionInfo;
        String str;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (welfarePermissionInfo = (WelfarePermissionInfo) dataCenter.get("data_welfare_permission_info")) != null && welfarePermissionInfo.available && C06TQ.LIZ().booleanValue() && (str = welfarePermissionInfo.settingPageUrl) != null && str.length() != 0) {
            Uri uriBuild = Uri.parse(welfarePermissionInfo.settingPageUrl);
            String queryParameter = uriBuild.getQueryParameter("url");
            if (queryParameter != null && queryParameter.length() != 0) {
                String string = Uri.parse(queryParameter).buildUpon().appendQueryParameter("is_living", ProfileManager.VERSION).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Intrinsics.checkNotNull(uriBuild);
                Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
                Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                for (String str2 : queryParameterNames) {
                    if (!Intrinsics.areEqual(str2, "url")) {
                        builderClearQuery.appendQueryParameter(str2, uriBuild.getQueryParameter(str2));
                    }
                }
                builderClearQuery.appendQueryParameter("url", string);
                uriBuild = builderClearQuery.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
            }
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(this.context, uriBuild);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1460190nza c1460190nza;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            String key = kVData.getKey();
            if (key.hashCode() == 919040494 && key.equals("data_live_mini_app_commerce_status") && (c1460190nza = (C1460190nza) kVData.getData()) != null) {
                Jg(c1460190nza);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && (iMessage instanceof C2493909jC)) {
            C2493909jC c2493909jC = (C2493909jC) iMessage;
            int i = c2493909jC.a;
            if (i != 1) {
                if (i == 3) {
                    this.c = 0L;
                    Jg(C1460160nzX.LIZ(this.dataCenter));
                    return;
                }
                return;
            }
            WelfareProjectInfo welfareProjectInfo = c2493909jC.b;
            if (welfareProjectInfo == null || !welfareProjectInfo.isValid()) {
                return;
            }
            this.c = c2493909jC.b.projectId;
            Jg(C1460160nzX.LIZ(this.dataCenter));
        }
    }

    public final void Jg(C1460190nza c1460190nza) {
        if (NewCommonSlotOpt.LIZIZ()) {
            return;
        }
        if (c1460190nza.LJIIIIZZ() == 1) {
            C1673506aA.LIZJ().LIZ(ToolbarButton.WELFARE_FOLD.extended());
        } else {
            C1673506aA.LIZJ().LJ(ToolbarButton.WELFARE_FOLD.extended());
        }
        if (c1460190nza.LJIIIZ() == 1) {
            C1673506aA.LJFF().LIZ(ToolbarButton.WELFARE.extended());
            WelfareAppLogger.LJIIIIZZ();
        } else {
            C1673506aA.LJFF().LJ(ToolbarButton.WELFARE.extended());
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        WelfareProjectInfo welfareProjectInfo;
        Observable<Unit> observableRegisterExternalMethodFactory;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null && (value = room.getValue()) != null) {
            welfareProjectInfo = value.welfareProjectInfo;
        } else {
            welfareProjectInfo = null;
        }
        if (welfareProjectInfo != null && welfareProjectInfo.isValid()) {
            this.c = welfareProjectInfo.projectId;
            this.d = welfareProjectInfo.showFrequency;
        } else {
            Object obj = this.dataCenter.get("data_anchor_welfare_id", (String) 0L);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            this.c = ((Number) obj).longValue();
            Object obj2 = this.dataCenter.get("data_anchor_welfare_frequency", (String) Long.valueOf(LIVE_WELFARE_CONFIG.INSTANCE.getValue().getWelfareCardDefaultFrequency()));
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            this.d = ((Number) obj2).longValue();
        }
        if (!NewCommonSlotOpt.LIZIZ()) {
            C1673506aA.LJFF().LIZJ(new ToolbarAnchorWelfareBehavior(false), ToolbarButton.WELFARE);
        }
        RoomContext dataContext2 = getDataContext();
        if (dataContext2 != null && (interfaceC1702406epLJIIL = dataContext2.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS914S0100000_30(this, 1096));
        }
        IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBrowserService != null && (observableRegisterExternalMethodFactory = iBrowserService.registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0nTv
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                HashMap map = new HashMap();
                final WelfareAnchorServiceWidget welfareAnchorServiceWidget = this.LIZ;
                map.put("getDonationActivity", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTw
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                        String strValueOf;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getDonationActivity, id: ");
                        sb.append(welfareAnchorServiceWidget.c);
                        C06TQ.LIZIZ(StringBuilderCache.release(sb));
                        JSONObject jSONObjectIg = welfareAnchorServiceWidget.Ig();
                        long j = welfareAnchorServiceWidget.c;
                        if (j > 0) {
                            strValueOf = String.valueOf(j);
                        } else {
                            strValueOf = "";
                        }
                        jSONObjectIg.put("value", strValueOf);
                        return jSONObjectIg;
                    }
                });
                final WelfareAnchorServiceWidget welfareAnchorServiceWidget2 = this.LIZ;
                map.put("setDonationActivity", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTs
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject jSONObject, CallContext context) {
                        long jLongValue;
                        JSONObject params = jSONObject;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        String strOptString = params.optString("id", "0");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
                        if (longOrNull != null) {
                            jLongValue = longOrNull.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        String strOptString2 = params.optString("from");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setDonationActivity, id: ");
                        sb.append(jLongValue);
                        C06TQ.LIZIZ(StringBuilderCache.release(sb));
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0mpJ
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ToastUtil.centerToast(R.string.__res_0x7f11aedb);
                            }
                        });
                        WelfareAnchorServiceWidget welfareAnchorServiceWidget3 = welfareAnchorServiceWidget2;
                        if (jLongValue > 0) {
                            if (welfareAnchorServiceWidget3.c > 0) {
                                RoomContext dataContext3 = welfareAnchorServiceWidget3.getDataContext();
                                if (dataContext3 != null) {
                                    IWelfareApi iWelfareApi = (IWelfareApi) welfareAnchorServiceWidget3.a.getValue();
                                    long id = dataContext3.getRoom().getValue().getId();
                                    String ownerUserIdString = dataContext3.getRoom().getValue().getOwnerUserIdString();
                                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                                    Observable<C941030aUE<Unit>> observableOperateWelfareProject = iWelfareApi.operateWelfareProject(2L, id, ownerUserIdString, jLongValue, welfareAnchorServiceWidget3.d);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    welfareAnchorServiceWidget3.b.add(observableOperateWelfareProject.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(welfareAnchorServiceWidget3, jLongValue, 30), 492), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(291), 492)));
                                }
                            } else {
                                RoomContext dataContext4 = welfareAnchorServiceWidget3.getDataContext();
                                if (dataContext4 != null) {
                                    IWelfareApi iWelfareApi2 = (IWelfareApi) welfareAnchorServiceWidget3.a.getValue();
                                    long id2 = dataContext4.getRoom().getValue().getId();
                                    String ownerUserIdString2 = dataContext4.getRoom().getValue().getOwnerUserIdString();
                                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
                                    Observable<C941030aUE<Unit>> observableOperateWelfareProject2 = iWelfareApi2.operateWelfareProject(1L, id2, ownerUserIdString2, jLongValue, welfareAnchorServiceWidget3.d);
                                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                                    welfareAnchorServiceWidget3.b.add(observableOperateWelfareProject2.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS56S0100100_30(welfareAnchorServiceWidget3, jLongValue, 29), 492), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(290), 492)));
                                }
                            }
                        } else {
                            welfareAnchorServiceWidget3.getClass();
                        }
                        Intrinsics.checkNotNull(strOptString2);
                        WelfareAppLogger.LJ(jLongValue, strOptString2);
                        return welfareAnchorServiceWidget2.Ig();
                    }
                });
                final WelfareAnchorServiceWidget welfareAnchorServiceWidget3 = this.LIZ;
                map.put("removeDonationActivity", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTx
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        WelfareAppLogger.LJFF(welfareAnchorServiceWidget3.c);
                        final WelfareAnchorServiceWidget welfareAnchorServiceWidget4 = welfareAnchorServiceWidget3;
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.06xc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final WelfareAnchorServiceWidget welfareAnchorServiceWidget5 = welfareAnchorServiceWidget4;
                                Context context2 = welfareAnchorServiceWidget5.context;
                                if (context2 != null) {
                                    C1872707Fa c1872707Fa = new C1872707Fa(context2);
                                    c1872707Fa.LIZJ = context2.getString(R.string.__res_0x7f11ad7a);
                                    C1263404qD c1263404qD = new C1263404qD();
                                    c1263404qD.LIZIZ = context2.getString(R.string.__res_0x7f11921e);
                                    c1263404qD.LIZJ = InterfaceC1818706xa.LIZ;
                                    C1263404qD c1263404qD2 = new C1263404qD();
                                    c1263404qD2.LIZIZ = context2.getString(R.string.__res_0x7f11ad79);
                                    c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.0nTu
                                        @Override // X.InterfaceC1818706xa
                                        public final void LIZ(CommonAlertDialog commonAlertDialog) {
                                            WelfareAnchorServiceWidget welfareAnchorServiceWidget6 = welfareAnchorServiceWidget5;
                                            RoomContext dataContext3 = welfareAnchorServiceWidget6.getDataContext();
                                            if (dataContext3 != null) {
                                                IWelfareApi iWelfareApi = (IWelfareApi) welfareAnchorServiceWidget6.a.getValue();
                                                long id = dataContext3.getRoom().getValue().getId();
                                                String ownerUserIdString = dataContext3.getRoom().getValue().getOwnerUserIdString();
                                                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                                                Observable<C941030aUE<Unit>> observableOperateWelfareProject = iWelfareApi.operateWelfareProject(3L, id, ownerUserIdString, welfareAnchorServiceWidget6.c, welfareAnchorServiceWidget6.d);
                                                C1637570sbg c1637570sbg = RxUtil.LIZ;
                                                welfareAnchorServiceWidget6.b.add(observableOperateWelfareProject.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(welfareAnchorServiceWidget6, 1097), 492), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(292), 492)));
                                            }
                                        }
                                    };
                                    c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
                                    c1872707Fa.LIZ();
                                }
                            }
                        });
                        C06TQ.LIZIZ("removeDonationActivity");
                        return welfareAnchorServiceWidget3.Ig();
                    }
                });
                final WelfareAnchorServiceWidget welfareAnchorServiceWidget4 = this.LIZ;
                map.put("openDonationFrequencySetting", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTy
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        final WelfareAnchorServiceWidget welfareAnchorServiceWidget5 = welfareAnchorServiceWidget4;
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.1Cf3
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final WelfareAnchorServiceWidget welfareAnchorServiceWidget6 = welfareAnchorServiceWidget5;
                                Context context2 = welfareAnchorServiceWidget6.context;
                                if (context2 != null) {
                                    List<Integer> welfareCardFrequency = LIVE_WELFARE_CONFIG.INSTANCE.getValue().getWelfareCardFrequency();
                                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(welfareCardFrequency, 10));
                                    Iterator<T> it = welfareCardFrequency.iterator();
                                    while (it.hasNext()) {
                                        int iIntValue = ((Number) it.next()).intValue();
                                        String string = context2.getString(R.string.__res_0x7f11aed9, String.valueOf(iIntValue));
                                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                        arrayList.add(new ActionItem(iIntValue, string, true));
                                    }
                                    C2239941Cez c2239941Cez = new C2239941Cez();
                                    c2239941Cez.LIZ = context2;
                                    String string2 = context2.getString(R.string.__res_0x7f11aed8);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    c2239941Cez.LJFF = string2;
                                    String string3 = context2.getString(R.string.__res_0x7f11921e);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    c2239941Cez.LIZLLL = string3;
                                    c2239941Cez.LJ = arrayList;
                                    c2239941Cez.LIZJ = new InterfaceC290680BKt() { // from class: X.1Cf5
                                        @Override // X.InterfaceC290680BKt
                                        public final void onCancel() {
                                            welfareAnchorServiceWidget6.Kg();
                                        }
                                    };
                                    c2239941Cez.LIZIZ = new InterfaceC290700BKv() { // from class: X.0nTt
                                        @Override // X.InterfaceC290700BKv
                                        public final void LIZ(ActionItem item) {
                                            Intrinsics.checkNotNullParameter(item, "item");
                                            WelfareAnchorServiceWidget welfareAnchorServiceWidget7 = welfareAnchorServiceWidget6;
                                            RoomContext dataContext3 = welfareAnchorServiceWidget7.getDataContext();
                                            if (dataContext3 != null) {
                                                long j = item.LIZ;
                                                if (j > 0) {
                                                    WelfareAppLogger.LJI(j);
                                                    IWelfareApi iWelfareApi = (IWelfareApi) welfareAnchorServiceWidget7.a.getValue();
                                                    long id = dataContext3.getRoom().getValue().getId();
                                                    String ownerUserIdString = dataContext3.getRoom().getValue().getOwnerUserIdString();
                                                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                                                    Observable<C941030aUE<Unit>> observableOperateWelfareProject = iWelfareApi.operateWelfareProject(2L, id, ownerUserIdString, welfareAnchorServiceWidget7.c, j);
                                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                                    welfareAnchorServiceWidget7.b.add(observableOperateWelfareProject.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(welfareAnchorServiceWidget7, item, 139), 492), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(293), 492)));
                                                }
                                            }
                                        }
                                    };
                                    c2239941Cez.LIZ().LIZ();
                                }
                            }
                        });
                        C06TQ.LIZIZ("openDonationFrequencySetting");
                        return welfareAnchorServiceWidget4.Ig();
                    }
                });
                final WelfareAnchorServiceWidget welfareAnchorServiceWidget5 = this.LIZ;
                map.put("getDonationPanelFrequency", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTz
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        JSONObject jSONObjectIg = welfareAnchorServiceWidget5.Ig();
                        jSONObjectIg.put("value", String.valueOf(welfareAnchorServiceWidget5.d));
                        return jSONObjectIg;
                    }
                });
                return map;
            }
        })) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableRegisterExternalMethodFactory.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZIZ();
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("data_live_mini_app_commerce_status", this);
        }
        Jg(C1460160nzX.LIZ(this.dataCenter));
    }
}
