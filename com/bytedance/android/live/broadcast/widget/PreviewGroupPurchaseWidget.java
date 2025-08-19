package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1441520nVT;
import X.C1441540nVV;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1923507Yo;
import X.C2359291HGy;
import X.C289910BHu;
import X.C492001p5;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS117S0100000_30;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.PreviewStatusInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

@ToolAreaItem(key = "GROUP_PURCHASE")
/* loaded from: classes25.dex */
public final class PreviewGroupPurchaseWidget extends AbsPreviewWidget {
    public int p;
    public final Lazy q = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 292));
    public final Lazy r = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 291));
    public final IUser s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f5684t;
    public LiveLoadingDialog u;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewGroupPurchaseWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3883;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.f5684t;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final void Ah() {
        View view = (View) this.q.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, false);
        }
    }

    public final String Bh() {
        Integer numValueOf;
        View view = (View) this.q.getValue();
        if (view != null && (numValueOf = Integer.valueOf(view.getVisibility())) != null && numValueOf.intValue() == 0) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public PreviewGroupPurchaseWidget() {
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        this.s = currentUser;
    }

    public final void Ch() {
        Disposable disposableSubscribe = Jg().dl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 391), BuildConfig.VERSION_CODE));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
    }

    public final void Fh() {
        ((InterfaceC918970Zue) ((IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerJsEventSubscriber("local_life_update_goods_count").observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 396), BuildConfig.VERSION_CODE));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> pc() {
        Pair[] pairArr = new Pair[2];
        boolean z = false;
        pairArr[0] = TuplesKt.to("goods_num", String.valueOf(this.p));
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            z = c1441490nVQ.w;
        }
        pairArr[1] = TuplesKt.to("is_dot_show", String.valueOf(z));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final Map<String, String> qc() {
        Pair[] pairArr = new Pair[2];
        boolean z = false;
        pairArr[0] = TuplesKt.to("goods_num", String.valueOf(this.p));
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            z = c1441490nVQ.w;
        }
        pairArr[1] = TuplesKt.to("is_dot_show", String.valueOf(z));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void zh() {
        Disposable disposable = this.f5684t;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f5684t = ((GroupPurchaseApi) LiveClient.get().getService(GroupPurchaseApi.class)).getSelectedCard(0, 0, 0, "app-panel").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 389), BuildConfig.VERSION_CODE), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 390), BuildConfig.VERSION_CODE), new Action() { // from class: X.0nTH
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        if (C1441540nVV.LIZIZ()) {
            DataContextExtensionKt.LIZ(Jg().ol1(), new ALambdaS914S0100000_30(this, 392));
        } else {
            dc();
            DataContextExtensionKt.LIZ(Jg().ol1(), new ALambdaS914S0100000_30(this, 393));
        }
        final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(this, 394);
        ((GroupPurchaseApi) LiveClient.get().getService(GroupPurchaseApi.class)).checkShowPermission().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new Function1<C941030aUE<List<? extends C492001p5>>, Unit>() { // from class: com.bytedance.android.live.broadcast.widget.PreviewGroupPurchaseWidget$checkPermission$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C941030aUE<List<? extends C492001p5>> c941030aUE) {
                Object next;
                Function1<Boolean, Unit> function1 = aLambdaS914S0100000_30;
                List<? extends C492001p5> list = c941030aUE.data;
                boolean z = false;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C492001p5) next).LIZ() == 7) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C492001p5 c492001p5 = (C492001p5) next;
                    if (c492001p5 != null && c492001p5.LIZJ() == 1) {
                        z = true;
                    }
                }
                function1.invoke(Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        }, BuildConfig.VERSION_CODE), new AConsumerS117S0100000_30((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.widget.PreviewGroupPurchaseWidget$checkPermission$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                aLambdaS914S0100000_30.invoke(Boolean.FALSE);
                return Unit.INSTANCE;
            }
        }, BuildConfig.VERSION_CODE), new Action() { // from class: X.0nTI
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        });
        wh(new ALambdaS914S0100000_30(this, 395));
        vh(new ALambdaS861S0100000_30(this, 294));
    }

    public final void Dh() {
        PreviewStatusInfo value = Jg().dl1().getValue();
        int iStatus = value.status();
        if (iStatus != 0 && iStatus != 5) {
            C1923507Yo.LIZ(null, "icon_conflict", false, 2);
            String string = this.context.getString(R.string.__res_0x7f11a4c7, C1621630sBy.LJJIII(R.string.__res_0x7f1199a4), value.currentStatusName());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            ToastUtil.centerToast(string);
        } else {
            if (this.u == null) {
                Context context = this.context;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                this.u = new LiveLoadingDialog((Activity) context);
            }
            LiveLoadingDialog liveLoadingDialog = this.u;
            if (liveLoadingDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveLoadingDialog);
            }
            ((GroupPurchaseApi) LiveClient.get().getService(GroupPurchaseApi.class)).getGrouponEntry().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(this, 38), BuildConfig.VERSION_CODE), new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(this, 39), BuildConfig.VERSION_CODE), new Action() { // from class: X.0nTJ
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        }
        if (C1441540nVV.LIZ().booleanValue()) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            HashMap map = new HashMap();
            map.put("goods_num", String.valueOf(this.p));
            map.put("is_dot_show", Bh());
            map.putAll(C1441520nVT.LJFF(this.g, "live_take_page", Jg().gl1().getValue()));
            iLiveLoggerLIZLLL.sendLog("livesdk_takepage_groupbuy_icon_click", map, new Object[0]);
        }
        Ah();
        PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_START_GROUP_PURCHASE_DOT_SHOW_COUNT_NEW;
        HashMap<String, String> mapLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNull(mapLIZ);
        String secUid = this.s.getSecUid();
        if (secUid == null) {
            secUid = "";
        }
        mapLIZ.put(secUid, "2");
        C289910BHu.LJ(pluginProperty, mapLIZ);
    }

    public final void Eh(int i) {
        this.p = i;
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.u = i;
            c1441490nVQ.LJIJ(false);
        }
        if (i == 0) {
            View view = (View) this.r.getValue();
            if (view != null) {
                view.setVisibility(8);
            }
            C1441490nVQ c1441490nVQ2 = this.h;
            if (c1441490nVQ2 != null) {
                c1441490nVQ2.LJIJJ();
            }
            C1441490nVQ c1441490nVQ3 = this.h;
            if (c1441490nVQ3 != null) {
                c1441490nVQ3.LJIIIZ();
            }
        } else {
            C1441490nVQ c1441490nVQ4 = this.h;
            if (c1441490nVQ4 != null) {
                c1441490nVQ4.LJIJI();
            }
            C1441490nVQ c1441490nVQ5 = this.h;
            if (c1441490nVQ5 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已添加");
                sb.append(i);
                sb.append("件商品");
                c1441490nVQ5.LJIIJ(StringBuilderCache.release(sb), false);
            }
            View view2 = (View) this.r.getValue();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            TextView textView = (TextView) this.r.getValue();
            if (textView != null) {
                textView.setText(String.valueOf(Math.min(i, 99)));
            }
            Ah();
        }
        InterfaceC1162204Zt<PreviewStatusInfo> interfaceC1162204ZtDl1 = Jg().dl1();
        PreviewStatusInfo value = Jg().dl1().getValue();
        value.setGroupPurchaseCount(i);
        interfaceC1162204ZtDl1.setValue(value);
        ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class).getValue()).pl1().setValue(Integer.valueOf(this.p));
    }
}
