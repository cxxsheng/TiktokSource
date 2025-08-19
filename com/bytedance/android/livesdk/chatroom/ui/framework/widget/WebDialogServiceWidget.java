package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.AbstractC1816306xC;
import X.C13472058x;
import X.C1519305qO;
import X.C1529605s3;
import X.C1572805z1;
import X.C1633706Lc;
import X.C1634230sWI;
import X.C2359291HGy;
import X.C274770Aj2;
import X.C274780Aj3;
import X.C921690Zz2;
import X.InterfaceC1540405tn;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.fragment.BaseWebDialogFragment;
import com.bytedance.android.live.browser.webview.fragment.IWebDialogBuilder;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.AnchorCommonDialogMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Locale;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class WebDialogServiceWidget extends MiddlewareRoomWidget implements Observer<KVData>, OnMessageListener {
    public InterfaceC1540405tn a;
    public BaseWebDialogFragment b;
    public HybridDialog c;
    public final CompositeDisposable d = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        if (!SettingKeyUtils.LIZ()) {
            BaseWebDialogFragment baseWebDialogFragment = this.b;
            if (baseWebDialogFragment != null) {
                baseWebDialogFragment.dismissAllowingStateLoss();
                return;
            }
            return;
        }
        HybridDialog hybridDialog = this.c;
        if (hybridDialog == null) {
            return;
        }
        hybridDialog.dismissAllowingStateLoss();
    }

    public final boolean isPortraitView() {
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.isAudiencePortrait()) {
            return true;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IMessageManager iMessageManager;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        this.d.dispose();
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null && (iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null)) != null) {
            iMessageManager.removeMessageListener(this);
        }
        Ig();
        this.b = null;
        this.c = null;
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        PropertyOwner propertyOwnerIL;
        Disposable disposableSubscribe;
        IMessageManager iMessageManager;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        registerRxBus(C1529605s3.class, new AConsumerS91S0100000_3(this, 284));
        registerRxBus(C1519305qO.class, new AConsumerS91S0100000_3(this, 285));
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_COMMON_DIALOG_MESSAGE.getIntType(), this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_close_h5_dialog", this);
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && (propertyOwnerIL = interfaceC1540405tn.IL()) != null && (disposableSubscribe = propertyOwnerIL.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 518), 286))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.d);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null && interfaceC1540405tn.Qj0() && kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -797556114 && key.equals("cmd_close_h5_dialog")) {
            Ig();
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage instanceof AnchorCommonDialogMessage) {
            AnchorCommonDialogMessage anchorCommonDialogMessage = (AnchorCommonDialogMessage) iMessage;
            UrlBuilder urlBuilder = new UrlBuilder(anchorCommonDialogMessage.c);
            urlBuilder.addParam("mega_object", anchorCommonDialogMessage.b);
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null) {
                iHostBusiness.ecOpenSchema(getContext(), urlBuilder.toString(), new Bundle());
            }
        }
    }

    public final void onEvent(C1529605s3 c1529605s3) {
        int i;
        c1529605s3.getClass();
        if (TextUtils.isEmpty(null)) {
            return;
        }
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        float f = displayMetrics.widthPixels;
        float f2 = displayMetrics.density;
        int i2 = (int) (f / f2);
        int i3 = (int) (displayMetrics.heightPixels / f2);
        if (isPortraitView()) {
            i3 /= 2;
        } else {
            i2 = i3;
        }
        if (isPortraitView()) {
            i = 80;
        } else {
            i = 8388613;
        }
        onEvent(new C1519305qO(null, "", i, i2, i3, 0));
    }

    public final void onEvent(C1519305qO c1519305qO) {
        FragmentActivity fragmentActivityIi;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        if (c1519305qO != null && !TextUtils.isEmpty(c1519305qO.LIZ)) {
            IBrowserService iBrowserService = (IBrowserService) ServiceManager.getService(IBrowserService.class);
            InterfaceC1540405tn interfaceC1540405tn = this.a;
            if (interfaceC1540405tn != null) {
                fragmentActivityIi = interfaceC1540405tn.ii();
            } else {
                fragmentActivityIi = null;
            }
            if (iBrowserService != null && fragmentActivityIi != null) {
                int i = c1519305qO.LIZLLL;
                if (i <= 0) {
                    if (isPortraitView()) {
                        i = 300;
                    } else {
                        i = ReportExperiment.MASK_REPORT;
                    }
                }
                int i2 = c1519305qO.LJ;
                if (i2 <= 0) {
                    if (isPortraitView()) {
                        i2 = 400;
                    } else {
                        i2 = 320;
                    }
                }
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                if (filter == null || !(filter instanceof C274770Aj2)) {
                    str = "";
                    str2 = "";
                    str3 = "";
                } else {
                    AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
                    if (!abstractC1816306xC.LIZ.containsKey("enter_from") || (str2 = abstractC1816306xC.LIZ.get("enter_from")) == null) {
                        str2 = "";
                    }
                    if (!abstractC1816306xC.LIZ.containsKey("source") || (str3 = abstractC1816306xC.LIZ.get("source")) == null) {
                        str3 = "";
                    }
                    if (!abstractC1816306xC.LIZ.containsKey("event_page") || (str = abstractC1816306xC.LIZ.get("event_page")) == null) {
                        str = "";
                    }
                }
                ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
                if (filter2 == null || !(filter2 instanceof C921690Zz2)) {
                    str4 = "";
                    str5 = "";
                    str6 = str4;
                } else {
                    AbstractC1816306xC abstractC1816306xC2 = (AbstractC1816306xC) filter2;
                    if (!abstractC1816306xC2.LIZ.containsKey("anchor_id") || (str4 = abstractC1816306xC2.LIZ.get("anchor_id")) == null) {
                        str4 = "";
                    }
                    if (!abstractC1816306xC2.LIZ.containsKey("log_pb") || (str5 = abstractC1816306xC2.LIZ.get("log_pb")) == null) {
                        str5 = "";
                    }
                    if (!abstractC1816306xC2.LIZ.containsKey("request_id") || (str6 = abstractC1816306xC2.LIZ.get("request_id")) == null) {
                        str6 = "";
                    }
                }
                UrlBuilder urlBuilder = new UrlBuilder(c1519305qO.LIZ);
                urlBuilder.addParam("language", Locale.CHINA.getLanguage());
                urlBuilder.addParam("enter_from", str2);
                urlBuilder.addParam("source_v3", str3);
                urlBuilder.addParam("anchor_id", str4);
                urlBuilder.addParam("log_pb", str5);
                urlBuilder.addParam("request_id", str6);
                urlBuilder.addParam("event_page", str);
                urlBuilder.addParam("event_belong", "live_interact");
                if (!SettingKeyUtils.LIZ()) {
                    String strBuild = urlBuilder.build();
                    Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
                    IWebDialogBuilder background = iBrowserService.buildWebDialog(strBuild).setWidth(i).setHeight(i2).setRadius(c1519305qO.LJFF).setMargin(c1519305qO.LJI).setGravity(c1519305qO.LIZJ).setBackground(c1519305qO.LJIIIIZZ);
                    String str9 = c1519305qO.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(str9, "getFromLabel(...)");
                    BaseWebDialogFragment baseWebDialogFragmentBuild = background.setFromLabel(str9).setShowDim(c1519305qO.LJIIIZ).setUseBottomClose(c1519305qO.LJII).build();
                    this.b = baseWebDialogFragmentBuild;
                    LiveDialogFragment.Companion.getClass();
                    C13472058x.LIZ(fragmentActivityIi, baseWebDialogFragmentBuild);
                    return;
                }
                String strBuild2 = urlBuilder.build();
                Intrinsics.checkNotNull(strBuild2);
                Uri.Builder builderAppendQueryParameter = AnnieHelper.createH5SchemeBuilderByUrl(strBuild2).appendQueryParameter("type", "popup").appendQueryParameter("width", String.valueOf(i)).appendQueryParameter("height", String.valueOf(i2)).appendQueryParameter("radius", String.valueOf(c1519305qO.LJFF)).appendQueryParameter("margin", String.valueOf(c1519305qO.LJI));
                if (c1519305qO.LIZJ == 80) {
                    str7 = "bottom";
                } else {
                    str7 = "other";
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("gravity", str7);
                boolean z = c1519305qO.LJIIIZ;
                String str10 = ProfileManager.VERSION;
                if (!z) {
                    str8 = "0";
                } else {
                    str8 = ProfileManager.VERSION;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("show_dim", str8);
                if (!c1519305qO.LJII) {
                    str10 = "0";
                }
                Uri uriBuild = builderAppendQueryParameter3.appendQueryParameter("use_bottom_close", str10).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                this.c = iBrowserService.showHybridDialog(fragmentActivityIi, uriBuild, null);
            }
        }
    }

    public final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        ((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer);
    }
}
