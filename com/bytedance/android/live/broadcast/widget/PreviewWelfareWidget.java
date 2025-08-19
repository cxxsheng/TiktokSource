package com.bytedance.android.live.broadcast.widget;

import X.AbstractC1419370mvk;
import X.AnonymousClass0284;
import X.C06TQ;
import X.C1440510nTq;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1444670naY;
import X.C1621630sBy;
import X.C2359291HGy;
import X.InterfaceC1485280oe3;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.broadcast.api.model.WelfarePermissionInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcast.utils.WelfareAppLogger;
import com.bytedance.android.live.broadcast.widget.PreviewWelfareWidget;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.uicomponent.actionsheet.ActionItem;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

@ToolAreaItem(key = "WELFARE_V2")
/* loaded from: classes25.dex */
public final class PreviewWelfareWidget extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] r;
    public TextView p;
    public final Lazy q = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewWelfareWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d388b;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    public final StartLiveViewModel Ah() {
        return (StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.q, this, r[0]);
    }

    public final JSONObject zh() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        return jSONObject;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PreviewWelfareWidget.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        r = new KProperty[]{propertyReference1Impl};
    }

    public final void Bh() {
        if (C1441540nVV.LIZ().booleanValue()) {
            WelfareAppLogger.LIZLLL(C1441520nVT.LJFF(this.g, "live_take_page", Jg().gl1().getValue()));
        }
        PreviewStatusInfo value = Jg().dl1().getValue();
        int iStatus = value.status();
        if (iStatus != 0 && iStatus != 4) {
            String string = this.context.getString(R.string.__res_0x7f11a4c7, C1621630sBy.LJJIII(R.string.__res_0x7f11b00d), value.currentStatusName());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtil.centerToast(string);
            return;
        }
        Ch();
    }

    public final void Ch() {
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        WelfarePermissionInfo welfarePermissionInfo = Jg().ol1().getValue().welfarePermissionInfo;
        if (welfarePermissionInfo != null && welfarePermissionInfo.available && C06TQ.LIZ().booleanValue() && (str = welfarePermissionInfo.settingPageUrl) != null && str.length() != 0) {
            Uri uriLIZ = Uri.parse(welfarePermissionInfo.settingPageUrl);
            String queryParameter = uriLIZ.getQueryParameter("url");
            if (queryParameter != null && queryParameter.length() != 0) {
                String str2 = "0";
                Uri.Builder builderAppendQueryParameter = Uri.parse(queryParameter).buildUpon().appendQueryParameter("is_living", "0");
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                    str2 = currentUserIdStr;
                }
                String string = builderAppendQueryParameter.appendQueryParameter("anchor_id", str2).appendQueryParameter("live_type", C1444670naY.LIZJ(Jg().gl1().getValue())).build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Intrinsics.checkNotNull(uriLIZ);
                uriLIZ = AnonymousClass0284.LIZ(uriLIZ, string);
            }
            IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
            if (iBaseLiveActionHandler != null) {
                iBaseLiveActionHandler.handle(this.context, uriLIZ);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        TextView textView;
        Observable<Unit> observableRegisterExternalMethodFactory;
        InterfaceC918970Zue interfaceC918970Zue;
        super.onCreate();
        View view = this.contentView;
        if (view != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._24r_res_0x7f0abce3);
        } else {
            textView = null;
        }
        this.p = textView;
        C1440510nTq c1440510nTq = C1440510nTq.a;
        LiveMode value = Jg().gl1().getValue();
        Intrinsics.checkNotNullParameter(value, "<set-?>");
        C1440510nTq.b = value;
        DataContextExtensionKt.LIZ(Jg().gl1(), AFLambdaS388S0000000_30.get$arr$(90));
        C2359291HGy.LIZLLL().addSendLogFilter("PreviewWelfareWidget", c1440510nTq);
        DataContextExtensionKt.LIZ(Jg().ol1(), new ALambdaS914S0100000_30(this, 477));
        IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBrowserService != null && (observableRegisterExternalMethodFactory = iBrowserService.registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0nTm
            @Override // X.AbstractC1419370mvk
            public final Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                HashMap map = new HashMap();
                final PreviewWelfareWidget previewWelfareWidget = this.LIZ;
                map.put("getDonationActivity", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTl
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                        String strValueOf;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        long jLongValue = previewWelfareWidget.Ah().km1().getValue().longValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getDonationActivity, id: ");
                        sb.append(jLongValue);
                        C06TQ.LIZIZ(StringBuilderCache.release(sb));
                        JSONObject jSONObjectZh = previewWelfareWidget.zh();
                        if (jLongValue > 0) {
                            strValueOf = String.valueOf(jLongValue);
                        } else {
                            strValueOf = "";
                        }
                        jSONObjectZh.put("value", strValueOf);
                        return jSONObjectZh;
                    }
                });
                final PreviewWelfareWidget previewWelfareWidget2 = this.LIZ;
                map.put("setDonationActivity", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTi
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
                        String strOptString2 = params.optString("from", "");
                        previewWelfareWidget2.Ah().km1().setValue(Long.valueOf(jLongValue));
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0mpE
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ToastUtil.centerToast(R.string.__res_0x7f11aeda);
                            }
                        });
                        Intrinsics.checkNotNull(strOptString2);
                        WelfareAppLogger.LIZ(jLongValue, strOptString2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setDonationActivity, id: ");
                        sb.append(jLongValue);
                        C06TQ.LIZIZ(StringBuilderCache.release(sb));
                        return previewWelfareWidget2.zh();
                    }
                });
                final PreviewWelfareWidget previewWelfareWidget3 = this.LIZ;
                map.put("removeDonationActivity", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTn
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        WelfareAppLogger.LIZIZ(previewWelfareWidget3.Ah().km1().getValue().longValue());
                        final PreviewWelfareWidget previewWelfareWidget4 = previewWelfareWidget3;
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.0njL
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final PreviewWelfareWidget previewWelfareWidget5 = previewWelfareWidget4;
                                Context context2 = previewWelfareWidget5.context;
                                if (context2 != null) {
                                    C1872707Fa c1872707Fa = new C1872707Fa(context2);
                                    c1872707Fa.LIZJ = context2.getString(R.string.__res_0x7f11ad7a);
                                    C1263404qD c1263404qD = new C1263404qD();
                                    c1263404qD.LIZIZ = context2.getString(R.string.__res_0x7f11921e);
                                    c1263404qD.LIZJ = InterfaceC1818706xa.LIZ;
                                    C1263404qD c1263404qD2 = new C1263404qD();
                                    c1263404qD2.LIZIZ = context2.getString(R.string.__res_0x7f11ad79);
                                    c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.0nU0
                                        @Override // X.InterfaceC1818706xa
                                        public final void LIZ(CommonAlertDialog commonAlertDialog) {
                                            previewWelfareWidget5.Ah().km1().setValue(0L);
                                            ToastUtil.centerToast(R.string.__res_0x7f11ad7b);
                                        }
                                    };
                                    c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
                                    c1872707Fa.LIZ();
                                }
                            }
                        });
                        C06TQ.LIZIZ("removeDonationActivity");
                        return previewWelfareWidget3.zh();
                    }
                });
                final PreviewWelfareWidget previewWelfareWidget4 = this.LIZ;
                map.put("openDonationFrequencySetting", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTp
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        final PreviewWelfareWidget previewWelfareWidget5 = previewWelfareWidget4;
                        MainThreadPostUtils.LJ(new Runnable() { // from class: X.1Cf2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                final PreviewWelfareWidget previewWelfareWidget6 = previewWelfareWidget5;
                                Context context2 = previewWelfareWidget6.context;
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
                                    Context context3 = previewWelfareWidget6.context;
                                    Intrinsics.checkNotNullExpressionValue(context3, "context");
                                    c2239941Cez.LIZ = context3;
                                    String string2 = context2.getString(R.string.__res_0x7f11aed8);
                                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                                    c2239941Cez.LJFF = string2;
                                    String string3 = context2.getString(R.string.__res_0x7f11921e);
                                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                    c2239941Cez.LIZLLL = string3;
                                    c2239941Cez.LJ = arrayList;
                                    c2239941Cez.LIZJ = new InterfaceC290680BKt() { // from class: X.1Cf4
                                        @Override // X.InterfaceC290680BKt
                                        public final void onCancel() {
                                            previewWelfareWidget6.Ch();
                                        }
                                    };
                                    c2239941Cez.LIZIZ = new InterfaceC290700BKv() { // from class: X.0nTr
                                        @Override // X.InterfaceC290700BKv
                                        public final void LIZ(ActionItem item) {
                                            Intrinsics.checkNotNullParameter(item, "item");
                                            PreviewWelfareWidget previewWelfareWidget7 = previewWelfareWidget6;
                                            previewWelfareWidget7.getClass();
                                            if (item.LIZ > 0) {
                                                previewWelfareWidget7.Ah().jm1().setValue(Long.valueOf(item.LIZ));
                                                WelfareAppLogger.LIZJ(item.LIZ);
                                            }
                                            previewWelfareWidget6.Ch();
                                        }
                                    };
                                    c2239941Cez.LIZ().LIZ();
                                }
                            }
                        });
                        C06TQ.LIZIZ("openDonationFrequencySetting");
                        return previewWelfareWidget4.zh();
                    }
                });
                final PreviewWelfareWidget previewWelfareWidget5 = this.LIZ;
                map.put("getDonationPanelFrequency", new BaseStatelessMethod<JSONObject, JSONObject>() { // from class: X.0nTo
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
                    public final JSONObject invoke(JSONObject params, CallContext context) throws JSONException {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        JSONObject jSONObjectZh = previewWelfareWidget5.zh();
                        jSONObjectZh.put("value", String.valueOf(previewWelfareWidget5.Ah().jm1().getValue().longValue()));
                        return jSONObjectZh;
                    }
                });
                return map;
            }
        })) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableRegisterExternalMethodFactory.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZIZ();
        }
        this.k = new ALambdaS914S0100000_30(this, 478);
        this.l = new ALambdaS861S0100000_30(this, 322);
        IPreviewWidget.DefaultImpls.LIZ(this, DataContextExtensionKt.LIZ(Ah().km1(), new ALambdaS914S0100000_30(this, 479)));
        Disposable disposableSubscribe = Jg().dl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 480), 208));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }
}
