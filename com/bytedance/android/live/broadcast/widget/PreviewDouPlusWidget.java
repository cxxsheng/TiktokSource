package com.bytedance.android.live.broadcast.widget;

import X.C1441490nVQ;
import X.C1621630sBy;
import X.C289910BHu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1698806eF;
import Y.AConsumerS117S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.commerce.DouPlusEntry;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.tools.ToolAreaItem;
import com.bytedance.android.live.broadcast.widget.PreviewDouPlusWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.widget.LiveLoadingDialog;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS174S0101000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@ToolAreaItem(key = "DOU_PLUS")
/* loaded from: classes25.dex */
public final class PreviewDouPlusWidget extends AbsPreviewWidget {
    public int r;
    public LiveLoadingDialog w;
    public final int p = 2;
    public DouPlusEntry q = DouPlusEntry.defaultOne();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(18));

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5681t = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 287));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 289));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 288));

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewDouPlusWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3880;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a226";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
    }

    public final String Bh() {
        return (String) this.s.getValue();
    }

    public final ImageView Ch() {
        return (ImageView) this.u.getValue();
    }

    public static boolean Ah() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Ope
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public final void Dh() {
        View view = (View) this.f5681t.getValue();
        if (view != null) {
            view.setVisibility(4);
        }
        C1441490nVQ c1441490nVQ = this.h;
        if (c1441490nVQ != null) {
            c1441490nVQ.LJIILL(false, false);
        }
    }

    public final void Ih() {
        int iIntValue;
        Integer intOrNull;
        String str = LivePluginProperties.LIVE_START_DOU_PLUS_DOT_SHOW_COUNT.LIZ().get(Bh());
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue < 1) {
            View view = (View) this.f5681t.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIILL(true, false);
                return;
            }
            return;
        }
        Dh();
    }

    public static void Eh() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService != null) {
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("entrance_type", "live_before");
            extraObtain.put("room_id", "");
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            extraObtain.put("anchor_id", String.valueOf(currentUserIdStr));
            extraObtain.put("enter_from", "live");
            iLiveDouPlusService.logEvent(false, "local_ads_show", "", extraObtain.map());
        }
    }

    public static void Fh() {
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService != null) {
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("entrance_type", "live_before");
            extraObtain.put("pay_mode", "dou_not_iap");
            extraObtain.put("serving_type", "my_group");
            extraObtain.put("room_id", "");
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            extraObtain.put("anchor_id", String.valueOf(currentUserIdStr));
            extraObtain.put("enter_from", "live");
            iLiveDouPlusService.logEvent(false, "show_live_shop_promote", "", extraObtain.map());
        }
    }

    public final void Jh() {
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        Integer intOrNull2;
        PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_START_DOU_PLUS_QIANCHUAN_DOT_SHOW_COUNT;
        String str = pluginProperty.LIZ().get(Bh());
        if (str != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue < this.p) {
            String str2 = pluginProperty.LIZ().get(Bh());
            if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                iIntValue2 = intOrNull.intValue();
            } else {
                iIntValue2 = 0;
            }
            HashMap<String, String> mapLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            mapLIZ.put(Bh(), String.valueOf(iIntValue2 + 1));
            C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
            View view = (View) this.f5681t.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIILL(true, false);
                return;
            }
            return;
        }
        Dh();
    }

    public final void Kh() {
        int iIntValue;
        int iIntValue2;
        Integer intOrNull;
        Integer intOrNull2;
        PluginProperty<HashMap<String, String>> pluginProperty = LivePluginProperties.LIVE_START_DOU_PLUS_LOCAL_ADS_DOT_SHOW_COUNT;
        String str = pluginProperty.LIZ().get(Bh());
        if (str != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue < this.p) {
            String str2 = pluginProperty.LIZ().get(Bh());
            if (str2 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) != null) {
                iIntValue2 = intOrNull.intValue();
            } else {
                iIntValue2 = 0;
            }
            HashMap<String, String> mapLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
            mapLIZ.put(Bh(), String.valueOf(iIntValue2 + 1));
            C289910BHu.LJ(pluginProperty, pluginProperty.LIZ());
            View view = (View) this.f5681t.getValue();
            if (view != null) {
                view.setVisibility(0);
            }
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIILL(true, false);
                return;
            }
            return;
        }
        Dh();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws Throwable {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Single<IUser> singleUpdateCurrentUser;
        ImageView imageView;
        ImageView imageView2;
        Single<? extends IBaseUser> singleUpdateCurrentUser2;
        super.onCreate();
        dc();
        if (UserSetting.LIZIZ()) {
            IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
            if (iUserServiceV2 != null && (singleUpdateCurrentUser2 = iUserServiceV2.updateCurrentUser(null, "PreviewDouPlusWidget")) != null) {
                singleUpdateCurrentUser2.subscribe(new LiveEmptyObserver());
            }
        } else {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && (singleUpdateCurrentUser = interfaceC1485280oe3User.updateCurrentUser()) != null) {
                singleUpdateCurrentUser.subscribe(new LiveEmptyObserver());
            }
        }
        View view = this.contentView;
        if (view != null && (imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ga4)) != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f08660a);
        }
        ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.getService(ILiveDouPlusService.class);
        if (iLiveDouPlusService == null) {
            return;
        }
        RoomCreateInfo value = Jg().kl1().getValue();
        if (value != null && Intrinsics.areEqual(value.B, Boolean.TRUE)) {
            C1441490nVQ c1441490nVQ = this.h;
            if (c1441490nVQ != null) {
                c1441490nVQ.LJIIL(null, R.drawable.__res_0x7f086af5, null, true);
                BasePreviewToolbarItem.LJIILLIIL(c1441490nVQ, C1621630sBy.LJJIII(R.string.__res_0x7f11afed));
                c1441490nVQ.F = "local_ads";
            }
            Kh();
            Eh();
        } else {
            int douPlusPreviewLogoResId = iLiveDouPlusService.getDouPlusPreviewLogoResId();
            if (douPlusPreviewLogoResId != 0) {
                View view2 = this.contentView;
                if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ga4)) != null) {
                    imageView.setImageResource(douPlusPreviewLogoResId);
                }
                IPreviewWidget.DefaultImpls.LJ(this, new ALambdaS174S0101000_30(this, douPlusPreviewLogoResId, 12));
            }
        }
        iLiveDouPlusService.showDouPlusLiveEntry(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getSecUid(), 0L, "live_before", new InterfaceC1698806eF() { // from class: X.0ngR
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                DouPlusEntry douPlusEntry = (DouPlusEntry) obj;
                if (douPlusEntry != null) {
                    PreviewDouPlusWidget previewDouPlusWidget = this.a;
                    previewDouPlusWidget.q = douPlusEntry;
                    PreviewWidgetContext previewWidgetContextJg = previewDouPlusWidget.Jg();
                    ((InterfaceC1162304Zu) previewWidgetContextJg.p.LIZ(previewWidgetContextJg, PreviewWidgetContext.I[12])).setValue(this.a.q);
                    if (this.a.isViewValid()) {
                        this.a.Jg().ol1().getValue().hasLastRoomInfo();
                        if (!C1441540nVV.LIZIZ()) {
                            PreviewDouPlusWidget previewDouPlusWidget2 = this.a;
                            if (previewDouPlusWidget2.q.hasDouPlusEntry) {
                                previewDouPlusWidget2.xh();
                            } else {
                                previewDouPlusWidget2.dc();
                            }
                        }
                        ViewGroup viewGroup = this.a.containerView;
                        if (viewGroup != null && viewGroup.getVisibility() == 0) {
                            ILiveDouPlusService iLiveDouPlusService2 = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                            Mob.Extra extraObtain = Mob.Extra.obtain();
                            extraObtain.put("entrance_type", "live_before");
                            extraObtain.put("pay_mode", "dou_not_iap");
                            extraObtain.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
                            extraObtain.put("target_step", ProfileManager.VERSION);
                            extraObtain.put("dou_plus_medium", "live_before");
                            extraObtain.put("dou_plus_serving_type", "my_group");
                            extraObtain.put("dou_plus_entrance_type", ProfileManager.VERSION);
                            extraObtain.put("dou_plus_entrance_level", ProfileManager.VERSION);
                            extraObtain.put("dou_plus_referer", "live_before");
                            extraObtain.put("dou_plus_order_type", "live");
                            iLiveDouPlusService2.logEvent(false, "show_dou_plus", "", extraObtain.map());
                        }
                    }
                }
            }
        });
        this.k = new ALambdaS914S0100000_30(this, 385);
        this.l = new ALambdaS861S0100000_30(this, 290);
        Disposable disposableSubscribe = Jg().ol1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS887S0100000_3(this, 36), 215));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
        Disposable disposableSubscribe2 = Jg().dl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 386), 215));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x02ab  */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0ngS, X.15w6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Hh() {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PreviewDouPlusWidget.Hh():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zh(int r12) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.PreviewDouPlusWidget.zh(int):void");
    }
}
