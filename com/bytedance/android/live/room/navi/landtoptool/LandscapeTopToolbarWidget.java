package com.bytedance.android.live.room.navi.landtoptool;

import X.C06RT;
import X.C078V;
import X.C1621630sBy;
import X.C1625106Hu;
import X.C1673506aA;
import X.C1673606aB;
import X.C1673706aC;
import X.C1689206ch;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1671306Zo;
import X.InterfaceC1671406Zp;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.LandscapeTopToolBar, type = PlayerViewControl.Type.TOP)
/* loaded from: classes34.dex */
public final class LandscapeTopToolbarWidget extends MiddlewareRoomRecyclableWidget implements Observer<KVData> {
    public ViewGroup b;
    public C078V d;
    public final String a = "LandscapeTopToolbarWidget";
    public final CompositeDisposable c = new CompositeDisposable();
    public final List<ToolbarButton> e = new ArrayList();
    public Map<ExtendedToolbarButton, View> f = new LinkedHashMap();
    public final Map<ExtendedToolbarButton, View> g = new LinkedHashMap();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4293;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a266";
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        this.c.clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.c.clear();
        this.dataCenter.removeObserver(this);
        Iterator it = ((ArrayList) this.e).iterator();
        while (it.hasNext()) {
            ToolbarButton toolbarButton = (ToolbarButton) it.next();
            Map<ExtendedToolbarButton, View> map = this.g;
            C1673706aC c1673706aC = ExtendedToolbarButton.g;
            c1673706aC.getClass();
            View view = (View) ((LinkedHashMap) map).get(C1673706aC.LIZ(toolbarButton));
            if (view != null) {
                ViewGroup viewGroup = this.b;
                C078V c078v = null;
                if (viewGroup == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                    viewGroup = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                C078V c078v2 = this.d;
                if (c078v2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
                } else {
                    c078v = c078v2;
                }
                c078v.getClass();
                c1673706aC.getClass();
                c078v.LJJIFFI(view, C1673706aC.LIZ(toolbarButton));
            }
        }
        ((ArrayList) this.e).clear();
        ((LinkedHashMap) this.g).clear();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.b = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.n8__res_0x7f0a5f04);
    }

    public final void onEvent(C1625106Hu c1625106Hu) {
        ViewGroup viewGroup = this.b;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
            viewGroup = null;
        }
        UIUtils.updateLayoutMargin(viewGroup, -3, -3, C1621630sBy.LIZJ(0.0f), -3);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null) {
            int iHashCode = key.hashCode();
            int i = 4;
            if (iHashCode != 309908432) {
                if (iHashCode == 1939188655 && key.equals("data_screen_record_is_open")) {
                    Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
                    if (bool == null || !bool.booleanValue()) {
                        i = 0;
                    }
                    this.contentView.setVisibility(i);
                    return;
                }
                return;
            }
            if (!key.equals("data_media_introduction_showing")) {
                return;
            }
            Boolean bool2 = (Boolean) kVData.getData(Boolean.FALSE);
            if (bool2 != null) {
                zBooleanValue = bool2.booleanValue();
            } else {
                zBooleanValue = false;
            }
            View view = this.contentView;
            if (!zBooleanValue) {
                i = 0;
            }
            view.setVisibility(i);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) throws Throwable {
        INavigationProxyService iNavigationProxyService;
        InterfaceC1671406Zp livePlatformPlayerManager;
        ILivePlayerClient currentClient;
        ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
        int i;
        InterfaceC1591810rPs interfaceC1591810rPsLJFF;
        InterfaceC1162204Zt<C1625106Hu> interfaceC1162204ZtOb;
        if (!isScreenPortrait()) {
            ViewGroup viewGroup = this.b;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                viewGroup = null;
            }
            UIUtils.updateLayoutMargin(viewGroup, -3, -3, 0, 0);
        }
        C06RT c06rtLIZLLL = C1673506aA.LIZLLL();
        Intrinsics.checkNotNull(c06rtLIZLLL, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        this.d = c06rtLIZLLL;
        if (c06rtLIZLLL == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
            c06rtLIZLLL = null;
        }
        c06rtLIZLLL.LJJIII(this.dataCenter);
        C078V c078v = this.d;
        if (c078v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
            c078v = null;
        }
        Map<ExtendedToolbarButton, View> map = c078v.LIZJ;
        Intrinsics.checkNotNullExpressionValue(map, "getViewMap(...)");
        this.f = map;
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_screen_record_is_open", this);
        dataCenter.observe("data_media_introduction_showing", this);
        if ((!isScreenPortrait()) && (interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.dataCenter)) != null && (interfaceC1162204ZtOb = interfaceC1591810rPsLJFF.Ob()) != null) {
            onEvent(interfaceC1162204ZtOb.getValue());
            ((InterfaceC918970Zue) interfaceC1162204ZtOb.onValueChanged().observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS91S0100000_3((Function1) new LandscapeTopToolbarWidget$onLoad$1$1(this), 55));
        }
        C078V c078v2 = this.d;
        if (c078v2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
            c078v2 = null;
        }
        this.c.add(c078v2.LJIIIIZZ.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 112), 55), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(49), 55)));
        InterfaceC1671306Zo toolbarConfig = ((INavigationProxyService) ServiceManager.LJIIJ(INavigationProxyService.class)).getToolbarConfig();
        if (toolbarConfig != null) {
            toolbarConfig.LIZ(this.dataCenter, this.e);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        if (layoutInflaterFrom != null) {
            Iterator it = ((ArrayList) this.e).iterator();
            while (it.hasNext()) {
                ToolbarButton toolbarButton = (ToolbarButton) it.next();
                if ((toolbarButton != ToolbarButton.SWITCH_VIDEO_QUALITY && toolbarButton != ToolbarButton.RECORD_LANDSCAPE) || (iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class)) == null || (livePlatformPlayerManager = iNavigationProxyService.getLivePlatformPlayerManager()) == null || (currentClient = livePlatformPlayerManager.getCurrentClient()) == null || (iLivePlayerExtraRenderControllerExtraRenderController = currentClient.extraRenderController()) == null || !iLivePlayerExtraRenderControllerExtraRenderController.LJIJJ()) {
                    ExtendedToolbarButton.g.getClass();
                    C1673606aB c1673606aBLIZ = C1673706aC.LIZ(toolbarButton);
                    ViewGroup viewGroup2 = this.b;
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                        viewGroup2 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, toolbarButton.getLayoutId(), viewGroup2, false);
                    if (toolbarButton.getLayoutId() == R.layout.__res_0x7f0d42ef) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(toolbarButton.getDrawableUnfolded());
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag(toolbarButton);
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setVisibility(8);
                    if (!isScreenPortrait()) {
                        i = 0;
                    } else {
                        i = -3;
                    }
                    UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (int) UtilityKotlinExtentionsKt.LJIIIZ(14.0f), -3, -3, i);
                    LiveAccessibilityHelper.LJI(toolbarButton, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    this.f.put(c1673606aBLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    this.g.put(c1673606aBLIZ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getParent();
                    if (parent instanceof ViewGroup) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    ViewGroup viewGroup3 = this.b;
                    if (viewGroup3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarContainer");
                        viewGroup3 = null;
                    }
                    viewGroup3.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    C078V c078v3 = this.d;
                    if (c078v3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("toolbarManager");
                        c078v3 = null;
                    }
                    c078v3.LJJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c1673606aBLIZ);
                }
            }
        }
        View view = this.contentView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.06Hz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float fDip2Px;
                    InterfaceC1162304Zu interfaceC1162304Zu;
                    if (this.a.contentView.getWidth() > 0) {
                        fDip2Px = this.a.contentView.getWidth() - UIUtils.dip2Px(this.a.context, 14.0f);
                    } else {
                        fDip2Px = UIUtils.dip2Px(this.a.context, 14.0f);
                    }
                    MiddlewareRoomContext middlewareRoomContext = this.a.getMiddlewareRoomContext();
                    if (middlewareRoomContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) middlewareRoomContext.a8.LIZ(middlewareRoomContext, MiddlewareRoomContext.z8[280])) != null) {
                        interfaceC1162304Zu.setValue(Float.valueOf(fDip2Px));
                    }
                }
            });
        }
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LandscapeTopToolbarWidget = ");
        sb.append(System.currentTimeMillis());
        ALogger.d(str, StringBuilderCache.release(sb));
    }
}
