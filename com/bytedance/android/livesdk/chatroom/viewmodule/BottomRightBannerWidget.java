package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C06FN;
import X.C07Y1;
import X.C1426590n7O;
import X.C1486590ogA;
import X.C1615230s1e;
import X.C1615270s1i;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1684706by;
import X.C1776106qi;
import X.C267390ATe;
import X.C274780Aj3;
import X.InterfaceC1419010mvA;
import X.InterfaceC1615320s1n;
import X.InterfaceC1647906Qo;
import X.InterfaceC267400ATf;
import X.InterfaceC918970Zue;
import X.RunnableC1615280s1j;
import Y.AConsumerS119S0100000_32;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS231S0000000_6;
import Y.AFunctionS439S0100000_3;
import Y.AObjectS323S0100000_32;
import Y.ATListenerS638S0100000_32;
import android.app.Activity;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.activity.BannerFullMonitor;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.event.VisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareRoomFilter;
import com.bytedance.android.livesdk.message.model.IProjectDModifyH5Message;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class BottomRightBannerWidget extends MiddlewareRoomRecyclableWidget implements InterfaceC267400ATf, Observer<KVData>, C06FN {
    public C267390ATe a;
    public C1486590ogA b;
    public IRoom c;
    public boolean d;
    public BannerInRoomCollection e;
    public boolean f;
    public InterfaceC1615320s1n g;
    public boolean h;
    public String i;
    public RunnableC1615280s1j k;
    public C1615230s1e l;
    public final PropertyOwner<Boolean> o;
    public final CompositeDisposable j = new CompositeDisposable();

    /* renamed from: m, reason: collision with root package name */
    public final GestureDetector f6376m = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0s1h
        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
            String strValueOf;
            String string;
            IRoom iRoom = this.a.c;
            if (iRoom != null) {
                strValueOf = String.valueOf(iRoom.getId());
            } else {
                strValueOf = "0";
            }
            BottomRightBannerWidget bottomRightBannerWidget = this.a;
            String str = bottomRightBannerWidget.i;
            BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.BOTTOM_RIGHT;
            BannerInRoomCollection bannerInRoomCollection = bottomRightBannerWidget.e;
            if (bannerInRoomCollection != null) {
                string = bannerInRoomCollection.toString();
            } else {
                string = "";
            }
            BannerFullMonitor.LIZ("ttlive_activity_banner_on_click", 0, strValueOf, str, null, bannerType, string);
            return false;
        }
    });
    public final C1615270s1i<VisibilitySource, Integer> n = new C1615270s1i<>(new AObjectS323S0100000_32(this, 4));

    public enum VisibilitySource {
        UNCLASSIFIED,
        HIDE_BEFORE_LOADED,
        LANDSCAPE_SWITCH_CONTROLLER,
        URL_PARAMETER
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d437f;
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ String getLogTag() {
        return getClass().getName();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a213";
    }

    @Override // com.bytedance.android.livesdk.chatroom.viewmodule.IWidget
    public final /* synthetic */ void logThrowable(Throwable th) {
        ALogger.stacktrace(6, getLogTag(), th.getStackTrace());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C06FN
    public final boolean u8() {
        return this.f;
    }

    @Override // X.C06FN
    public final PropertyOwner we() {
        return this.o;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onClear() {
        super.onClear();
        C1486590ogA c1486590ogA = this.b;
        if (c1486590ogA != null) {
            c1486590ogA.release();
        }
        this.b = null;
    }

    public BottomRightBannerWidget() {
        Boolean initialValue = new SSettingKey<Boolean>() { // from class: X.0s1l
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        this.o = new PropertyOwner<>(initialValue);
    }

    public final void Kg() {
        if (this.c.getRoomAuthStatus() != null && !this.c.getRoomAuthStatus().enableBanner()) {
            UIUtils.setViewVisibility(this.containerView, 8);
        } else {
            UIUtils.setViewVisibility(this.containerView, 0);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() throws JSONException {
        super.onPause();
        if (this.b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("foreground", false);
                jSONObject.put("type", "app");
                jSONObject.put("args", jSONObject2);
                this.b.sendJsEvent("H5_appStateChange", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.bot3", "opau", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() throws JSONException {
        super.onResume();
        if (this.b != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("foreground", true);
                jSONObject.put("type", "app");
                jSONObject.put("args", jSONObject2);
                this.b.sendJsEvent("H5_appStateChange", jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.bot3", "ores3", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        QmiHandler.removeCallbacks2(GlobalHandler.LIZIZ(), this.k);
        this.a.detachView();
        this.dataCenter.removeObserver(this);
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        this.f = false;
        this.g = null;
        this.k = null;
        this.l = null;
    }

    public final void Jg(C07Y1 c07y1) {
        if (ProfileManager.VERSION.equals(c07y1.LIZ("bottom_right_banner_hide"))) {
            this.n.LIZ(VisibilitySource.URL_PARAMETER, 8);
        } else {
            this.n.LIZIZ(VisibilitySource.URL_PARAMETER);
        }
        C1486590ogA c1486590ogA = this.b;
        if (c1486590ogA != null) {
            c1486590ogA.loadUrl(c07y1.toString());
        }
    }

    @Override // X.InterfaceC267400ATf
    public final void ve(IInRoomBannerMessage iInRoomBannerMessage) {
        if (isViewValid() && iInRoomBannerMessage != null && this.b != null && iInRoomBannerMessage.getExtra() != null) {
            ((InterfaceC1419010mvA) Single.just(iInRoomBannerMessage.getExtra()).observeOn(Schedulers.io()).map(new AFunctionS231S0000000_6(4)).map(new AFunctionS439S0100000_3(this, 24)).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZ(new AConsumerS119S0100000_32(this, 157));
        }
    }

    public final void Ig(String str) {
        if (this.b != null) {
            return;
        }
        try {
            C1486590ogA c1486590ogA = new C1486590ogA();
            this.b = c1486590ogA;
            c1486590ogA.LJII((Activity) this.context, str, new IBaseBrowserService.PageFinishedListener() { // from class: X.0s1d
                @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageFinishedListener
                public final void onPageFinished(WebView webView, String str2) throws JSONException {
                    String strValueOf;
                    String url;
                    JSONObject jSONObject;
                    BannerInRoomCollection bannerInRoomCollection;
                    Object obj;
                    BottomRightBannerWidget bottomRightBannerWidget = this.LIZ;
                    IRoom iRoom = bottomRightBannerWidget.c;
                    if (iRoom == null) {
                        strValueOf = "0";
                    } else {
                        strValueOf = String.valueOf(iRoom.getId());
                    }
                    BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.BOTTOM_RIGHT;
                    if (webView != null) {
                        url = webView.getUrl();
                    } else {
                        url = "";
                    }
                    BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_finish", 0, strValueOf, str2, null, bannerType, url);
                    C1615230s1e c1615230s1e = bottomRightBannerWidget.l;
                    if (c1615230s1e != null) {
                        c1615230s1e.LIZLLL("ON_PAGE_FINISHED");
                        c1615230s1e.LJI();
                    }
                    if (bottomRightBannerWidget.isViewValid() && webView != null) {
                        webView.setVisibility(0);
                        bottomRightBannerWidget.Kg();
                        try {
                            jSONObject = new JSONObject();
                            bannerInRoomCollection = bottomRightBannerWidget.e;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.bot3", "owevpagfin2", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        if (bannerInRoomCollection != null) {
                            jSONObject.put("data", JsonUtil.toJSONString(bannerInRoomCollection.getBottomRightBanner().getBannerList()));
                            jSONObject.put("type", "init");
                            C1486590ogA c1486590ogA2 = bottomRightBannerWidget.b;
                            if (c1486590ogA2 != null) {
                                c1486590ogA2.sendJsEvent("H5_roomStatusChange", jSONObject);
                            }
                            HashMap map = new HashMap();
                            Iterator<IBannerInRoom> it = bottomRightBannerWidget.e.getBottomRightBanner().getBannerList().iterator();
                            while (it.hasNext()) {
                                map.put("banner_id", String.valueOf(it.next().getId()));
                                map.put("request_page", "bottomright");
                                if (bottomRightBannerWidget.isScreenPortrait()) {
                                    obj = "0";
                                } else {
                                    obj = ProfileManager.VERSION;
                                }
                                map.put("room_orientation", obj);
                                C04QF c04qfLJI = C936980aNh.LJI();
                                String str3 = "live_take_detail";
                                if (c04qfLJI != null) {
                                    Object[] objArr = new Object[2];
                                    C274780Aj3 c274780Aj3 = new C274780Aj3();
                                    if (!bottomRightBannerWidget.d) {
                                        str3 = "live_detail";
                                    }
                                    c274780Aj3.LIZIZ = str3;
                                    objArr[0] = c274780Aj3;
                                    objArr[1] = Room.class;
                                    c04qfLJI.sendLog("livesdk_live_banner_show", map, objArr);
                                } else {
                                    MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                                    Object[] objArr2 = new Object[2];
                                    C274780Aj3 c274780Aj32 = new C274780Aj3();
                                    if (!bottomRightBannerWidget.d) {
                                        str3 = "live_detail";
                                    }
                                    c274780Aj32.LIZIZ = str3;
                                    objArr2[0] = c274780Aj32;
                                    objArr2[1] = Room.class;
                                    middlewareLiveLoggerInst.sendLog("livesdk_live_banner_show", map, objArr2);
                                }
                            }
                            bottomRightBannerWidget.n.LIZIZ(BottomRightBannerWidget.VisibilitySource.HIDE_BEFORE_LOADED);
                        }
                    }
                }
            }, new IBaseBrowserService.PageErrorListener() { // from class: X.0s1g
                @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageErrorListener
                public final void onReceiveError(WebView webView, String str2, String str3) {
                    String strValueOf;
                    BottomRightBannerWidget bottomRightBannerWidget = this.LIZ;
                    bottomRightBannerWidget.n.LIZ(BottomRightBannerWidget.VisibilitySource.UNCLASSIFIED, 4);
                    IRoom iRoom = bottomRightBannerWidget.c;
                    if (iRoom != null) {
                        strValueOf = String.valueOf(iRoom.getId());
                    } else {
                        strValueOf = "0";
                    }
                    BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_error", 0, strValueOf, str2, str3, BannerFullMonitor.BannerType.BOTTOM_RIGHT, "");
                }
            }, "a100.a100.a213");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.bot3", "enswevrecrea2", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("BottomRightBannerWidget", th);
        }
        C1486590ogA c1486590ogA2 = this.b;
        if (c1486590ogA2 != null && c1486590ogA2.LJIIIZ() == IHybridComponent.HybridType.H5 && c1486590ogA2.LIZLLL() != null && this.b.LIZ() != null) {
            this.b.LIZ().setBackgroundColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b.LIZ(), new FrameLayout.LayoutParams(-1, -1));
            ((ViewGroup) this.contentView).addView(this.b.LIZ());
            C1486590ogA c1486590ogA3 = this.b;
            if (c1486590ogA3 != null && c1486590ogA3.LIZ() != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b.LIZ(), new ATListenerS638S0100000_32(this, 1));
            }
        }
        C1486590ogA c1486590ogA4 = this.b;
        if (c1486590ogA4 != null) {
            this.contentView.setFocusable(true);
            this.contentView.setClickable(true);
            c1486590ogA4.registerMethod("setContentDescription", new BaseStatefulMethod.Provider() { // from class: X.0s1U
                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                public final BaseStatefulMethod provideMethod() {
                    BottomRightBannerWidget bottomRightBannerWidget = this.a;
                    bottomRightBannerWidget.getClass();
                    return new C1439180nRh(bottomRightBannerWidget.contentView, null);
                }
            });
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r8) {
        /*
            r7 = this;
            com.bytedance.ies.sdk.widgets.KVData r8 = (com.bytedance.ies.sdk.widgets.KVData) r8
            if (r8 == 0) goto L27
            java.lang.String r0 = r8.getKey()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L27
            java.lang.Object r0 = r8.getData()
            if (r0 == 0) goto L27
            java.lang.String r3 = r8.getKey()
            r3.getClass()
            int r0 = r3.hashCode()
            r6 = 4
            r5 = 3
            r2 = 2
            r1 = 1
            r4 = 0
            switch(r0) {
                case -2104158356: goto L28;
                case -1902389100: goto Lb5;
                case -1357019912: goto L32;
                case 1060055221: goto L3b;
                case 1911516212: goto L44;
                default: goto L27;
            }
        L27:
            return
        L28:
            java.lang.String r0 = "data_xt_landscape_tab_change"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = 0
            goto L4d
        L32:
            java.lang.String r0 = "data_pre_show_keyboard"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L77
            return
        L3b:
            java.lang.String r0 = "data_keyboard_status"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L77
            return
        L44:
            java.lang.String r0 = "data_landscape_left_bottom_banner_visible"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L27
            r0 = 4
        L4d:
            r3 = 8
            if (r0 == 0) goto L97
            if (r0 == r1) goto Lca
            if (r0 == r2) goto L77
            if (r0 == r5) goto L77
            if (r0 != r6) goto L27
            java.lang.Object r0 = r8.getData()
            if (r0 == 0) goto L27
            X.0s1i<com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource, java.lang.Integer> r0 = r7.n
            if (r0 == 0) goto L27
            java.lang.Object r0 = r8.getData()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbe
            X.0s1i<com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource, java.lang.Integer> r1 = r7.n
            com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource r0 = com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget.VisibilitySource.LANDSCAPE_SWITCH_CONTROLLER
            r1.LIZIZ(r0)
            return
        L77:
            java.lang.Object r0 = r8.getData()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r2 = r0.booleanValue()
            X.0ogA r0 = r7.b
            if (r0 == 0) goto L27
            android.view.View r0 = r0.LIZ()
            if (r0 == 0) goto L27
            X.0ogA r0 = r7.b
            android.view.View r1 = r0.LIZ()
            r0 = r2 ^ 1
            r1.setFocusable(r0)
            return
        L97:
            java.lang.Object r0 = r8.getData()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r8.getData()
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto Lce
            X.0s1i<com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource, java.lang.Integer> r2 = r7.n
            com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource r1 = com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget.VisibilitySource.UNCLASSIFIED
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.LIZ(r1, r0)
            return
        Lb5:
            java.lang.String r0 = "cmd_refresh_bottom_right_banner_content"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto Lca
            return
        Lbe:
            X.0s1i<com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource, java.lang.Integer> r2 = r7.n
            com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource r1 = com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget.VisibilitySource.LANDSCAPE_SWITCH_CONTROLLER
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r2.LIZ(r1, r0)
            return
        Lca:
            r7.Kg()
            return
        Lce:
            X.0s1i<com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource, java.lang.Integer> r2 = r7.n
            com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget$VisibilitySource r1 = com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget.VisibilitySource.UNCLASSIFIED
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r2.LIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.BottomRightBannerWidget.onChanged(java.lang.Object):void");
    }

    @Override // X.InterfaceC267400ATf
    public final void V60(IProjectDModifyH5Message iProjectDModifyH5Message) {
        String strValueOf;
        String strValueOf2;
        String strValueOf3 = "0";
        if (iProjectDModifyH5Message != null) {
            IRoom iRoom = this.c;
            if (iRoom == null) {
                strValueOf2 = "0";
            } else {
                strValueOf2 = String.valueOf(iRoom.getId());
            }
            BannerFullMonitor.LIZIZ(0, "", strValueOf2, BannerFullMonitor.BannerType.BOTTOM_RIGHT, iProjectDModifyH5Message.toString());
        } else {
            IRoom iRoom2 = this.c;
            if (iRoom2 == null) {
                strValueOf = "0";
            } else {
                strValueOf = String.valueOf(iRoom2.getId());
            }
            BannerFullMonitor.LIZIZ(-1, "ProjectDModifyH5Message message is null", strValueOf, BannerFullMonitor.BannerType.BOTTOM_RIGHT, "");
        }
        Ig("");
        if (!this.f) {
            Kg();
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_right_bottom_banner_show", new VisibilityChangeEvent(0, true));
            }
            C1486590ogA c1486590ogA = this.b;
            if (c1486590ogA != null && c1486590ogA.LIZ() != null) {
                this.b.LIZ().setVisibility(4);
                this.containerView.setVisibility(4);
                this.n.LIZ(VisibilitySource.HIDE_BEFORE_LOADED, 4);
            }
            this.f = true;
        }
        if (iProjectDModifyH5Message == null) {
            return;
        }
        Uri uri = Uri.parse(iProjectDModifyH5Message.getMBottomRightUrl());
        if (this.b != null && uri != null) {
            C07Y1 c07y1 = new C07Y1(uri);
            c07y1.LIZIZ("request_page", "bottomright");
            c07y1.LIZIZ("room_id", String.valueOf(this.c.getId()));
            c07y1.LIZIZ("anchor_id", String.valueOf(this.c.getOwner().getIdString()));
            c07y1.LIZIZ("user_id", String.valueOf(C1684706by.LIZ().getCurrentUserIdStr()));
            Jg(c07y1);
            this.i = c07y1.toString();
            IRoom iRoom3 = this.c;
            if (iRoom3 != null) {
                strValueOf3 = String.valueOf(iRoom3.getId());
            }
            String str = this.i;
            BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.BOTTOM_RIGHT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("url:");
            sb.append(this.i);
            BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_start", 0, strValueOf3, str, null, bannerType, StringBuilderCache.release(sb));
            return;
        }
        IRoom iRoom4 = this.c;
        if (iRoom4 != null) {
            strValueOf3 = String.valueOf(iRoom4.getId());
        }
        BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_start", -1, strValueOf3, iProjectDModifyH5Message.getMBottomRightUrl(), null, BannerFullMonitor.BannerType.BOTTOM_RIGHT, "");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        long id;
        C1615230s1e c1615230s1e;
        this.n.LIZ(VisibilitySource.HIDE_BEFORE_LOADED, 8);
        ViewGroup.LayoutParams layoutParams = this.contentView.getLayoutParams();
        if (this.dataContext != null) {
            ((Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE)).booleanValue();
        }
        if (this.h) {
            layoutParams.width = -1;
            layoutParams.height = -1;
        } else {
            layoutParams.width = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dc3);
            layoutParams.height = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070dc1);
        }
        if (new SSettingKey<Boolean>() { // from class: X.06NZ
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            layoutParams.width = -1;
            layoutParams.height = UIUtils.getScreenHeight(this.context) / 2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.contentView, layoutParams);
        C1486590ogA c1486590ogA = this.b;
        if (c1486590ogA != null && c1486590ogA.LIZ() != null) {
            this.b.LIZ().setVisibility(4);
        }
        this.containerView.setVisibility(4);
        if (this.dataCenter.get("data_is_anchor") != null) {
            this.d = ((Boolean) this.dataCenter.get("data_is_anchor")).booleanValue();
        }
        if (this.dataCenter.get("data_room") == null) {
            return;
        }
        IRoom iRoom = (IRoom) this.dataCenter.get("data_room");
        this.c = iRoom;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        if (LiveInfraSettingKeys.LIVE_ACTIVIY_TIME_MONITOR_SWITCH.getValue().booleanValue()) {
            c1615230s1e = new C1615230s1e(id, true);
        } else {
            c1615230s1e = null;
        }
        this.l = c1615230s1e;
        if (c1615230s1e != null) {
            c1615230s1e.LJII = "H5";
            this.l.LIZLLL("BANNER_WIDGET_ONLOAD");
        }
        CompositeDisposable compositeDisposable = this.j;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
        C267390ATe c267390ATe = new C267390ATe(this.c, this.d);
        this.a = c267390ATe;
        c267390ATe.attachView(this);
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) this.dataCenter.get("data_in_room_banner_manager", (String) null);
        if (inRoomBannerManager != null) {
            C1615230s1e c1615230s1e2 = this.l;
            if (c1615230s1e2 != null) {
                c1615230s1e2.LIZLLL("FETCH_BANNER_DATA_START");
            }
            ((InterfaceC918970Zue) inRoomBannerManager.LJFF(1, Long.valueOf(this.c.getId())).as(autoDispose())).LIZJ(new AConsumerS119S0100000_32(this, 133), new AConsumerS119S0100000_32(this, 134));
        }
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("data_pre_show_keyboard", this);
        dataCenter.observe("data_xt_landscape_tab_change", this);
        dataCenter.observe("cmd_refresh_bottom_right_banner_content", this);
        dataCenter.observe("data_keyboard_status", this);
        dataCenter.observe("data_landscape_left_bottom_banner_visible", this);
        this.j.add(RxBus.LIZJ().LIZIZ(C1776106qi.class).subscribe(new AConsumerS91S0100000_3(this, 370)));
        this.j.add(RxBus.LIZJ().LIZIZ(C1426590n7O.class).subscribe(new AConsumerS119S0100000_32(this, 136)));
        IMiddlewareUserCenter iMiddlewareUserCenterLIZ = C1684706by.LIZ();
        if (iMiddlewareUserCenterLIZ != null) {
            ((InterfaceC1647906Qo) iMiddlewareUserCenterLIZ.currentUserStateChange().LJJI().LJIILJJIL(new Predicate() { // from class: X.0s1k
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj) {
                    if (((C1485580oeX) obj).LIZ == IBaseUser.Status.Login) {
                        return true;
                    }
                    return false;
                }
            }).LIZ(C1634230sWI.LJFF(this))).LIZ(new AConsumerS119S0100000_32(this, 156));
        }
    }

    @Override // X.InterfaceC267400ATf
    public final void E81(BannerInRoomCollection bannerInRoomCollection) {
        String string;
        String strValueOf;
        String str;
        String str2;
        String string2;
        String string3;
        String string4;
        String str3;
        String str4;
        String str5;
        String str6;
        C1615230s1e c1615230s1e = this.l;
        if (c1615230s1e != null) {
            c1615230s1e.LIZLLL("PROCESS_BANNER_DATA_START");
        }
        if (bannerInRoomCollection == null || bannerInRoomCollection.getBottomRightBanner() == null) {
            string = "";
        } else {
            string = bannerInRoomCollection.getBottomRightBanner().toString();
        }
        IRoom iRoom = this.c;
        String strValueOf2 = "0";
        if (iRoom == null) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(iRoom.getId());
        }
        BannerFullMonitor.BannerType bannerType = BannerFullMonitor.BannerType.BOTTOM_RIGHT;
        BannerFullMonitor.LIZIZ(0, "", strValueOf, bannerType, string);
        if (isViewValid() && bannerInRoomCollection != null && bannerInRoomCollection.getBottomRightBanner() != null && !Lists.isEmpty(bannerInRoomCollection.getBottomRightBanner().getBannerList())) {
            this.f = true;
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_right_bottom_banner_show", new VisibilityChangeEvent(0, true));
            }
            C1486590ogA c1486590ogA = this.b;
            if (c1486590ogA != null && c1486590ogA.LIZ() != null) {
                this.b.LIZ().setVisibility(4);
                this.containerView.setVisibility(4);
            }
            this.e = bannerInRoomCollection;
            C267390ATe c267390ATe = this.a;
            String url = bannerInRoomCollection.getBottomRightBanner().getUrl();
            c267390ATe.getClass();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (!(filter instanceof IMiddlewarePageFilter)) {
                str = "";
                str2 = "";
            } else {
                if (!filter.getMap().containsKey("enter_from")) {
                    str2 = "";
                } else {
                    str2 = filter.getMap().get("enter_from");
                }
                str = filter.getMap().containsKey("source") ? filter.getMap().get("source") : "";
            }
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
            if (!(filter2 instanceof IMiddlewareRoomFilter)) {
                string2 = "";
                string3 = "";
                string4 = "";
            } else {
                if (!filter2.getMap().containsKey("anchor_id") || (str6 = filter2.getMap().get("anchor_id")) == null || !(str6 instanceof String)) {
                    string4 = "";
                } else {
                    string4 = str6.toString();
                }
                if (!filter2.getMap().containsKey("log_pb") || (str5 = filter2.getMap().get("log_pb")) == null || !(str5 instanceof String)) {
                    string2 = "";
                } else {
                    string2 = str5.toString();
                }
                string3 = (filter2.getMap().containsKey("request_id") && (str4 = filter2.getMap().get("request_id")) != null && (str4 instanceof String)) ? str4.toString() : "";
            }
            C07Y1 c07y1 = new C07Y1(url);
            c07y1.LIZIZ("room_id", String.valueOf(c267390ATe.d.getId()));
            c07y1.LIZIZ("mode", "live_room");
            c07y1.LIZIZ("anchor_id", String.valueOf(c267390ATe.d.getOwner().getIdString()));
            c07y1.LIZIZ("is_anchor", String.valueOf(c267390ATe.c));
            c07y1.LIZIZ("enter_from", str2);
            c07y1.LIZIZ("source_v3", str);
            c07y1.LIZIZ("anchor_id", string4);
            c07y1.LIZIZ("log_pb", string2);
            c07y1.LIZIZ("request_id", string3);
            if (c267390ATe.c) {
                str3 = "live_take_detail";
            } else {
                str3 = "live_detail";
            }
            c07y1.LIZIZ("event_page", str3);
            c07y1.LIZIZ("event_belong", "live_interact");
            c07y1.LIZIZ("request_page", "bottomright");
            c07y1.LIZIZ("user_id", String.valueOf(C1684706by.LIZ().getCurrentUserIdStr()));
            this.i = c07y1.toString();
            C1615230s1e c1615230s1e2 = this.l;
            if (c1615230s1e2 != null) {
                c1615230s1e2.LIZLLL("PROCESS_BANNER_DATA_END");
            }
            C1615230s1e c1615230s1e3 = this.l;
            if (c1615230s1e3 != null) {
                c1615230s1e3.LIZLLL("CREATE_HYBRID_VIEW_START");
            }
            Ig(c07y1.toString());
            C1615230s1e c1615230s1e4 = this.l;
            if (c1615230s1e4 != null) {
                c1615230s1e4.LIZLLL("CREATE_HYBRID_VIEW_END");
            }
            C1615230s1e c1615230s1e5 = this.l;
            if (c1615230s1e5 != null) {
                c1615230s1e5.LIZLLL("LOAD_URL_START");
            }
            Jg(c07y1);
            C1615230s1e c1615230s1e6 = this.l;
            if (c1615230s1e6 != null) {
                c1615230s1e6.LIZLLL("LOAD_URL_END");
            }
            IRoom iRoom2 = this.c;
            if (iRoom2 != null) {
                strValueOf2 = String.valueOf(iRoom2.getId());
            }
            BannerFullMonitor.LIZ("ttlive_activity_banner_on_load_start", 0, strValueOf2, this.i, null, bannerType, "");
            this.n.LIZ(VisibilitySource.HIDE_BEFORE_LOADED, 4);
            Kg();
            return;
        }
        this.f = false;
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_right_bottom_banner_show", new VisibilityChangeEvent(0, false));
        }
        UIUtils.setViewVisibility(this.containerView, 8);
    }
}
