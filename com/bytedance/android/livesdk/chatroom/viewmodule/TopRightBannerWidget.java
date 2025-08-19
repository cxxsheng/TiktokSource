package com.bytedance.android.livesdk.chatroom.viewmodule;

import X.C04QF;
import X.C079C;
import X.C07GC;
import X.C07GL;
import X.C1439190nRi;
import X.C1479200oUF;
import X.C1486500og1;
import X.C1486590ogA;
import X.C1486650ogG;
import X.C1614440s0N;
import X.C1614450s0O;
import X.C1614510s0U;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1684906c0;
import X.C1689206ch;
import X.C1873007Fd;
import X.C1922007Xz;
import X.C1GQ6;
import X.C274780Aj3;
import X.C313670CBe;
import X.C632640Okt;
import X.C632660Okv;
import X.C632780Ol7;
import X.C936980aNh;
import X.C944750aaE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1613830rzO;
import X.InterfaceC1636390sZm;
import X.InterfaceC1668106Yi;
import X.InterfaceC1702406ep;
import X.InterfaceC918970Zue;
import X.RunnableC1614560s0Z;
import Y.ACListenerS17S0200000_3;
import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IInRoomBannerMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.LynxThreadStrategy;
import com.bytedance.android.live.core.activity.ActivityHybridMonitor$ContainerType;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.arch.mvvm.Property;
import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.banner.InRoomBannerManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.LinkCrossRoomEvent;
import com.bytedance.android.livesdk.chatroom.event.TopRightBannerAdjustEvent;
import com.bytedance.android.livesdk.chatroom.event.VisibilityChangeEvent;
import com.bytedance.android.livesdk.chatroom.event.VrLandscapeEnterImmersedMode;
import com.bytedance.android.livesdk.chatroom.model.BannerInRoomCollection;
import com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.AnchorRoomLoadOptConfig;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.message.model.GiftMessage;
import com.bytedance.android.livesdk.message.model.IAnchorTaskMessage;
import com.bytedance.android.livesdk.message.model.TaskRecord;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.vs.model.VSBannerInfo;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.TopRightWidget, needDynamicControl = true, type = PlayerViewControl.Type.TOP)
/* loaded from: classes27.dex */
public final class TopRightBannerWidget extends MiddlewareRoomRecyclableWidget implements OnMessageListener, Observer<KVData>, InterfaceC1668106Yi {
    public C1486590ogA a;
    public LinearLayout b;
    public IMessageManager c;
    public Room d;
    public boolean e;
    public ImageView f;
    public AnimatorSet g;
    public View h;
    public boolean i;
    public long j;
    public boolean k;
    public C1614440s0N l;

    /* renamed from: m, reason: collision with root package name */
    public RunnableC1614560s0Z f6378m;
    public C1614450s0O n;
    public final C944750aaE o = new C944750aaE();
    public Disposable p;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a186";
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 280;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (!DataCenterExtensionsKt.isBroadcastVideo(this.dataCenter) && !DataCenterExtensionsKt.isBroadcastAudio(this.dataCenter)) {
            return R.layout.__res_0x7f0d43ad;
        }
        return R.layout.__res_0x7f0d43ae;
    }

    public final View Ig() {
        int width;
        int height;
        ViewGroup viewGroup;
        View view = new View(getContext());
        C1486590ogA c1486590ogA = this.a;
        View viewLIZ = null;
        if (c1486590ogA != null) {
            viewLIZ = c1486590ogA.LIZ();
        }
        if (viewLIZ != null) {
            width = viewLIZ.getWidth();
            height = viewLIZ.getHeight();
        } else {
            width = 0;
            height = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(width, height));
        view.setBackground(new ColorDrawable(0));
        this.h = view;
        View view2 = this.contentView;
        if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
            viewGroup.addView(view);
        }
        return view;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        ViewGroup viewGroup;
        View viewLIZ;
        ALogger.i("TopRightBannerWidget", "onUnload");
        this.i = false;
        this.k = false;
        GlobalHandler.removeCallbacks(CMCIdentifyGen.genRoomIdentify(this.dataCenter), this.f6378m);
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        C1486590ogA c1486590ogA = this.a;
        if (c1486590ogA != null && (viewLIZ = c1486590ogA.LIZ()) != null) {
            LinearLayout linearLayout = this.b;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(linearLayout, viewLIZ);
        }
        View view = this.h;
        if (view != null) {
            View view2 = this.contentView;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            this.h = null;
        }
        C1486590ogA c1486590ogA2 = this.a;
        if (c1486590ogA2 != null) {
            c1486590ogA2.release();
        }
        this.a = null;
        this.l = null;
        this.f6378m = null;
        AnimatorSet animatorSet = this.g;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            animatorSet.end();
        }
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final Animator startShowAnimation() {
        if (new SSettingKey<Boolean>() { // from class: X.0s0V
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 0.0f).setDuration(500L);
            Intrinsics.checkNotNullExpressionValue(duration, "setDuration(...)");
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f).setDuration(300L);
            Intrinsics.checkNotNullExpressionValue(duration2, "setDuration(...)");
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playSequentially(duration, duration2);
            animatorSet.start();
            return animatorSet;
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View view;
        if ((i != 8 && i != 16 && i != 256) || (view = this.contentView) == null) {
            return;
        }
        view.setVisibility(8);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View view;
        if ((i != 8 && i != 16 && i != 256) || (view = this.contentView) == null) {
            return;
        }
        view.setVisibility(0);
    }

    @Override // X.InterfaceC1668106Yi
    public final boolean canControlByPlayer(PlayerViewControl.KEY key) {
        C1627510sLS c1627510sLS;
        Intrinsics.checkNotNullParameter(key, "key");
        if (PadConfigUtils.LIZJ() || (c1627510sLS = this.dataContext) == null) {
            return false;
        }
        Intrinsics.checkNotNull(c1627510sLS);
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1627510sLS);
        if (interfaceC1613830rzOLIZLLL == null) {
            return false;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (!interfaceC1613830rzOLIZLLL.LJJIJLIJ(dataCenter)) {
            return false;
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        if (DataCenterExtensionsKt.isPortrait(dataCenter2, true)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ALogger.i("TopRightBannerWidget", "onInit");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.yz3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.mki);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    public final void Jg(final BannerInRoomCollection.BannerInfo bannerInfo) throws Throwable {
        boolean z;
        wh("load banner check", false);
        String url = bannerInfo.getUrl();
        if (url != null && url.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1479200oUF.LIZ.startRecord("top_right_banner_show_native");
            List<IBannerInRoom> bannerList = bannerInfo.getBannerList();
            if (bannerList == null) {
                ALogger.i("TopRightBannerWidget", "loadStaticBanners failed: no banner data");
                this.i = true;
            } else {
                LinearLayout linearLayout = this.b;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                    linearLayout = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                for (IBannerInRoom iBannerInRoom : bannerList) {
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
                    LinearLayout linearLayout2 = this.b;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                        linearLayout2 = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3d49, linearLayout2, false);
                    ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon), iBannerInRoom.getImage(), 0);
                    LinearLayout linearLayout3 = this.b;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                        linearLayout3 = null;
                    }
                    linearLayout3.setVisibility(0);
                    LinearLayout linearLayout4 = this.b;
                    if (linearLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                        linearLayout4 = null;
                    }
                    linearLayout4.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS17S0200000_3(this, iBannerInRoom, 32));
                    uh(String.valueOf(iBannerInRoom.getId()), "live_banner_show");
                }
                this.i = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadStaticBanners success. number=");
                sb.append(bannerList.size());
                ALogger.i("TopRightBannerWidget", StringBuilderCache.release(sb));
            }
            C1922007Xz.LIZIZ(bannerInfo.getBannerList().size(), this.dataCenter);
        } else {
            C1479200oUF.LIZ.startRecord("top_right_banner_show_front");
            if (AnchorRoomLoadOptConfig.openOpt()) {
                AnchorMainPostOptUtils.postAfterAllWidgetLoad("loadDynamicBanner", this.dataCenter, this, new Runnable() { // from class: X.0s0R
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.Kg(bannerInfo);
                    }
                });
            } else {
                Kg(bannerInfo);
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_top_right_banner_load_url", Boolean.TRUE);
        }
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        c1479200oUF.LIZ("top_right_banner_show_native");
        c1479200oUF.LIZ("top_right_banner_show_front");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        boolean z;
        VisibilityChangeEvent visibilityChangeEvent;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            int i = 0;
            if (iHashCode != -1540323875) {
                if (iHashCode != -1143848920) {
                    if (iHashCode == 294674590 && key.equals("data_keyboard_status_douyin")) {
                        Object data = kVData.getData();
                        ViewGroup viewGroup = this.containerView;
                        if (Intrinsics.areEqual(data, Boolean.TRUE) || ((Boolean) this.dataCenter.get("data_is_hiding_landscape_buttons", (String) Boolean.FALSE)).booleanValue() || InterfaceC1584170rDY.LJI.LIZ().booleanValue() || (!isScreenPortrait() && !(!isScreenPortrait()))) {
                            i = 8;
                        }
                        UIUtils.setViewVisibility(viewGroup, i);
                        return;
                    }
                    return;
                }
                if (!key.equals("data_activity_top_right_banner_show") || isScreenPortrait() || (visibilityChangeEvent = (VisibilityChangeEvent) kVData.getData()) == null || visibilityChangeEvent.fromWho != 1) {
                    return;
                }
                if (!visibilityChangeEvent.show) {
                    UIUtils.updateLayoutMargin(this.containerView, -3, -3, 0, -3);
                    return;
                } else if (!(!isScreenPortrait())) {
                    UIUtils.updateLayoutMargin(this.containerView, -3, -3, C1621630sBy.LIZJ(4.0f), -3);
                    return;
                } else {
                    UIUtils.updateLayoutMargin(this.containerView, -3, -3, 0, -3);
                    return;
                }
            }
            if (!key.equals("cmd_pk_state_change")) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            LinkCrossRoomEvent linkCrossRoomEvent = (LinkCrossRoomEvent) kVData.getData();
            if (linkCrossRoomEvent != null && linkCrossRoomEvent.LIZ == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONObject.put("is_pk", 1);
                C1486590ogA c1486590ogA = this.a;
                if (c1486590ogA == null) {
                    return;
                }
                c1486590ogA.sendJsEvent("H5_PKStatusChange", jSONObject);
                return;
            }
            if (linkCrossRoomEvent == null || linkCrossRoomEvent.LIZ != 1) {
                return;
            }
            jSONObject.put("is_pk", 0);
            C1486590ogA c1486590ogA2 = this.a;
            if (c1486590ogA2 == null) {
                return;
            }
            c1486590ogA2.sendJsEvent("H5_PKStatusChange", jSONObject);
        }
    }

    public final void vh(BannerInRoomCollection.BannerInfo bannerInfo) {
        C1614450s0O c1614450s0O = this.n;
        if (c1614450s0O != null) {
            c1614450s0O.LIZLLL("lt_fetch_data");
        }
        ALogger.i("TopRightBannerWidget", "showBannerAnimation: enter");
        ImageView imageView = null;
        LinearLayout linearLayout = null;
        if (bannerInfo == null) {
            ALogger.i("TopRightBannerWidget", "showBannerAnimation: empty data");
            ImageView imageView2 = this.f;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                imageView2 = null;
            }
            imageView2.setVisibility(8);
            LinearLayout linearLayout2 = this.b;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                linearLayout2 = null;
            }
            linearLayout2.setVisibility(8);
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
            } else {
                linearLayout = linearLayout3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            this.i = true;
            wh("no banner info", false);
            C1922007Xz.LIZIZ(0, this.dataCenter);
            return;
        }
        if (bannerInfo.getAnimationImage() != null) {
            Room room = this.d;
            if (room == null) {
                Intrinsics.throwUninitializedPropertyAccessException("room");
                room = null;
            }
            if (room.getStreamType() == LiveMode.VIDEO) {
                ImageView imageView3 = this.f;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                    imageView3 = null;
                }
                imageView3.setVisibility(0);
                LinearLayout linearLayout4 = this.b;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                    linearLayout4 = null;
                }
                linearLayout4.setVisibility(8);
                Jg(bannerInfo);
                ImageView imageView4 = this.f;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                } else {
                    imageView = imageView4;
                }
                LiveImageUtils.LJIILIIL(imageView, bannerInfo.getAnimationImage(), new ImageLoadListenerAdapter() { // from class: X.0rzp
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadFailed(IImageModel iImageModel, Exception exc) {
                        LinearLayout linearLayout5 = this.LIZ.b;
                        ImageView imageView5 = null;
                        if (linearLayout5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                            linearLayout5 = null;
                        }
                        linearLayout5.setVisibility(0);
                        ImageView imageView6 = this.LIZ.f;
                        if (imageView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                        } else {
                            imageView5 = imageView6;
                        }
                        imageView5.setVisibility(8);
                    }

                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) {
                        final TopRightBannerWidget topRightBannerWidget = this.LIZ;
                        ImageView imageView5 = topRightBannerWidget.f;
                        ImageView imageView6 = null;
                        if (imageView5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                            imageView5 = null;
                        }
                        Object parent = imageView5.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
                        int width = ((View) parent).getWidth();
                        ImageView imageView7 = topRightBannerWidget.f;
                        if (imageView7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                            imageView7 = null;
                        }
                        float width2 = ((width - imageView7.getWidth()) * 0.5f) + C1621630sBy.LIZJ(10.0f);
                        ImageView imageView8 = topRightBannerWidget.f;
                        if (imageView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                            imageView8 = null;
                        }
                        float height = (imageView8.getHeight() * 0.8f) + C1621630sBy.LIZJ(10.0f);
                        ImageView imageView9 = topRightBannerWidget.f;
                        if (imageView9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                            imageView9 = null;
                        }
                        Intrinsics.checkNotNull(imageView9.getParent(), "null cannot be cast to non-null type android.view.View");
                        float height2 = height - ((View) r0).getHeight();
                        AnimatorSet animatorSet = topRightBannerWidget.g;
                        if (animatorSet != null) {
                            animatorSet.removeAllListeners();
                            animatorSet.end();
                        }
                        ImageView imageView10 = topRightBannerWidget.f;
                        if (imageView10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                        } else {
                            imageView6 = imageView10;
                        }
                        Animator.AnimatorListener animatorListener = new Animator.AnimatorListener() { // from class: X.0rzo
                            public DelegateAnimatorListener _d_p;

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationRepeat(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                ImageView imageView11 = topRightBannerWidget.f;
                                LinearLayout linearLayout5 = null;
                                if (imageView11 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mAnimateView");
                                    imageView11 = null;
                                }
                                imageView11.setVisibility(8);
                                LinearLayout linearLayout6 = topRightBannerWidget.b;
                                if (linearLayout6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                                } else {
                                    linearLayout5 = linearLayout6;
                                }
                                linearLayout5.setVisibility(0);
                            }
                        };
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        AnimatorSet animatorSet3 = new AnimatorSet();
                        animatorSet3.playTogether(ObjectAnimator.ofFloat(imageView6, "scaleX", 0.0f, 1.1f).setDuration(400L), ObjectAnimator.ofFloat(imageView6, "scaleY", 0.0f, 1.1f).setDuration(400L), ObjectAnimator.ofFloat(imageView6, "alpha", 0.0f, 1.0f).setDuration(400L));
                        AnimatorSet animatorSet4 = new AnimatorSet();
                        animatorSet4.playTogether(ObjectAnimator.ofFloat(imageView6, "scaleX", 1.1f, 1.0f).setDuration(400L), ObjectAnimator.ofFloat(imageView6, "scaleY", 1.1f, 1.0f).setDuration(400L));
                        animatorSet2.playSequentially(animatorSet3, animatorSet4);
                        AnimatorSet animatorSet5 = new AnimatorSet();
                        AnimatorSet animatorSet6 = new AnimatorSet();
                        animatorSet6.playTogether(ObjectAnimator.ofFloat(imageView6, "scaleX", 1.0f, 0.6f).setDuration(800L), ObjectAnimator.ofFloat(imageView6, "scaleY", 1.0f, 0.6f).setDuration(800L), ObjectAnimator.ofFloat(imageView6, "translationX", 0.0f, width2).setDuration(800L), ObjectAnimator.ofFloat(imageView6, "translationY", 0.0f, height2).setDuration(800L));
                        AnimatorSet animatorSet7 = new AnimatorSet();
                        ObjectAnimator duration = ObjectAnimator.ofFloat(imageView6, "rotation", 0.0f, 8.0f).setDuration(120L);
                        ObjectAnimator duration2 = ObjectAnimator.ofFloat(imageView6, "rotation", 8.0f, -8.0f).setDuration(120L);
                        ObjectAnimator duration3 = ObjectAnimator.ofFloat(imageView6, "rotation", -8.0f, 0.0f).setDuration(120L);
                        animatorSet7.setStartDelay(1000L);
                        animatorSet7.playSequentially(duration, duration2, duration3);
                        AnimatorSet animatorSet8 = new AnimatorSet();
                        animatorSet8.playTogether(ObjectAnimator.ofFloat(imageView6, "scaleX", 0.6f, 0.5f).setDuration(400L), ObjectAnimator.ofFloat(imageView6, "scaleY", 0.6f, 0.5f).setDuration(400L), ObjectAnimator.ofFloat(imageView6, "alpha", 1.0f, 0.0f).setDuration(400L));
                        animatorSet8.setStartDelay(2200L);
                        animatorSet5.playTogether(animatorSet6, animatorSet7, animatorSet8);
                        AnimatorSet animatorSet9 = new AnimatorSet();
                        animatorSet9.playSequentially(animatorSet2, animatorSet5);
                        TimonTransmit.android_animation_Animator_addListener(animatorSet9, animatorListener);
                        topRightBannerWidget.g = animatorSet9;
                        animatorSet9.start();
                    }
                });
                return;
            }
        }
        ALogger.i("TopRightBannerWidget", "showBannerAnimation: load data");
        Jg(bannerInfo);
    }

    public final void Kg(final BannerInRoomCollection.BannerInfo bannerInfo) {
        final String url;
        View viewLIZ;
        View viewLIZ2;
        boolean zIsLynxContainerEnabled;
        C1486590ogA c1486590ogA;
        String string = null;
        if (!(this.context instanceof Activity)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadDynamicBanner: context = ");
            Context context = this.context;
            if (context != null) {
                string = context.toString();
            }
            sb.append(string);
            ALogger.e("TopRightBannerWidget", StringBuilderCache.release(sb));
            this.i = true;
            return;
        }
        C1922007Xz.LIZIZ(1, this.dataCenter);
        if (C632780Ol7.LIZ.getValue().booleanValue() && (c1486590ogA = this.a) != null) {
            ALogger.i("TopRightBannerWidget", "release old component");
            c1486590ogA.release();
            this.a = null;
        }
        if (this.a == null) {
            this.a = new C1486590ogA();
            VSBannerInfo vSBannerInfo = (VSBannerInfo) bannerInfo.castToOrNull(VSBannerInfo.class);
            if (vSBannerInfo != null) {
                zIsLynxContainerEnabled = vSBannerInfo.isLynxContainerEnabled();
            } else {
                zIsLynxContainerEnabled = false;
            }
            if (zIsLynxContainerEnabled && new SSettingKey<Boolean>() { // from class: X.0OlA
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                C1614450s0O c1614450s0O = this.n;
                if (c1614450s0O != null) {
                    c1614450s0O.LIZLLL("lt_load_start");
                }
                C1486590ogA c1486590ogA2 = this.a;
                if (c1486590ogA2 != null) {
                    final String str = bannerInfo.lynxUrl;
                    Context context2 = this.context;
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    Intrinsics.checkNotNull(str);
                    c1486590ogA2.LIZJ((Activity) context2, str, LynxThreadStrategy.ALL_ON_UI, new C1486500og1() { // from class: X.0s0P
                        @Override // X.C1486500og1
                        public final void LIZ() {
                            this.LIZ.getClass();
                            ALogger.e("TopRightBannerWidget", "onLynxFallback");
                        }

                        @Override // X.C1486500og1
                        public final void LJFF(View lynxView) throws JSONException {
                            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                            TopRightBannerWidget topRightBannerWidget = this.LIZ;
                            BannerInRoomCollection.BannerInfo bannerInfo2 = bannerInfo;
                            String str2 = str;
                            Intrinsics.checkNotNull(str2);
                            topRightBannerWidget.Lg(bannerInfo2, str2, jCurrentTimeMillis, false);
                        }

                        @Override // X.C1486500og1
                        public final void LJ(View lynxView, String str2) {
                            Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                            String str3 = str;
                            Intrinsics.checkNotNull(str3);
                            this.LIZ.th(str3, str2, false);
                        }
                    });
                    ALogger.i("TopRightBannerWidget", "create Container success");
                }
                url = bannerInfo.lynxUrl;
            } else {
                final long jCurrentTimeMillis2 = System.currentTimeMillis();
                C1614450s0O c1614450s0O2 = this.n;
                if (c1614450s0O2 != null) {
                    c1614450s0O2.LIZLLL("lt_load_start");
                }
                C1486590ogA c1486590ogA3 = this.a;
                if (c1486590ogA3 != null) {
                    Context context3 = this.context;
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                    String url2 = bannerInfo.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url2, "getUrl(...)");
                    c1486590ogA3.LJII((Activity) context3, url2, new IBaseBrowserService.PageFinishedListener() { // from class: X.0s0S
                        @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageFinishedListener
                        public final void onPageFinished(WebView webView, String url3) throws JSONException {
                            Intrinsics.checkNotNullParameter(webView, "webView");
                            Intrinsics.checkNotNullParameter(url3, "url");
                            this.LIZ.Lg(bannerInfo, url3, jCurrentTimeMillis2, true);
                        }
                    }, new IBaseBrowserService.PageErrorListener() { // from class: X.0s0T
                        @Override // com.bytedance.android.live.browser.IBaseBrowserService.PageErrorListener
                        public final void onReceiveError(WebView webView, String url3, String msg) {
                            Intrinsics.checkNotNullParameter(webView, "webView");
                            Intrinsics.checkNotNullParameter(url3, "url");
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            this.LIZ.th(url3, msg, true);
                        }
                    }, "");
                    ALogger.i("TopRightBannerWidget", "create Container success");
                }
                url = bannerInfo.getUrl();
            }
            Intrinsics.checkNotNull(url);
        } else {
            this.i = true;
            url = "";
        }
        C1486590ogA c1486590ogA4 = this.a;
        if (c1486590ogA4 != null && (viewLIZ2 = c1486590ogA4.LIZ()) != null) {
            viewLIZ2.setBackgroundColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ2, new FrameLayout.LayoutParams(C1621630sBy.LIZJ(112.0f), C1621630sBy.LIZJ(36.0f)));
            LinearLayout linearLayout = this.b;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                linearLayout = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
            LinearLayout linearLayout2 = this.b;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                linearLayout2 = null;
            }
            linearLayout2.addView(viewLIZ2);
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("staticContainer");
                linearLayout3 = null;
            }
            linearLayout3.setVisibility(0);
        }
        if (C632640Okt.LIZ.getValue().booleanValue()) {
            C1486590ogA c1486590ogA5 = this.a;
            if (c1486590ogA5 != null) {
                viewLIZ = c1486590ogA5.LIZ();
            } else {
                viewLIZ = null;
            }
            LiveAccessibilityHelper.LJIIIIZZ(viewLIZ);
            Ig();
            View view = this.contentView;
            if (view != null) {
                view.setFocusable(true);
                view.setFocusableInTouchMode(true);
                if (C1439190nRi.LIZ.getValue().booleanValue()) {
                    view.setOnHoverListener(new View.OnHoverListener() { // from class: X.0s0W
                        @Override // android.view.View.OnHoverListener
                        public final boolean onHover(View view2, MotionEvent motionEvent) {
                            return true;
                        }
                    });
                }
            }
            LiveAccessibilityHelper.LIZIZ(this.contentView, "长触", true);
            C1486590ogA c1486590ogA6 = this.a;
            if (c1486590ogA6 != null) {
                c1486590ogA6.registerMethod("setContentDescription", new BaseStatefulMethod.Provider() { // from class: X.0och
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                    public final BaseStatefulMethod provideMethod() {
                        return new C1439180nRh(this.a.contentView, "长触");
                    }
                });
            }
        }
        if (url != null) {
            if (C1614510s0U.LIZ.getValue().booleanValue()) {
                GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.dataCenter), new Runnable() { // from class: X.0s0Q
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TopRightBannerWidget topRightBannerWidget = this.a;
                        topRightBannerWidget.k = false;
                        C1486590ogA c1486590ogA7 = topRightBannerWidget.a;
                        if (c1486590ogA7 != null) {
                            c1486590ogA7.loadUrl(url);
                        }
                    }
                });
                return;
            }
            this.k = false;
            C1486590ogA c1486590ogA7 = this.a;
            if (c1486590ogA7 == null) {
                return;
            }
            c1486590ogA7.loadUrl(url);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v85, types: [X.0s0O] */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.0s0N] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1614450s0O c1614450s0O;
        Boolean boolValueOf;
        InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> interfaceC1702406epLb;
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL;
        Boolean value;
        int i;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtI5;
        long id;
        InterfaceC918970Zue interfaceC918970Zue;
        this.i = false;
        this.k = false;
        if (PerformanceTestSettings.TEST_DISABLE_LONG_TOUCH.getValue().booleanValue()) {
            return;
        }
        ALogger.i("TopRightBannerWidget", "onLoad");
        wh("onLoad check", false);
        Object obj = this.dataCenter.get("data_room", (String) new Room());
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        Room room = (Room) obj;
        this.d = room;
        Disposable disposableLJII = null;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        final long id2 = room.getId();
        if (LiveInfraSettingKeys.LIVE_ACTIVIY_TIME_MONITOR_SWITCH.getValue().booleanValue()) {
            c1614450s0O = new ActivityBaseTimeMonitor(id2) { // from class: X.0s0O
                public final long LIZJ;
                public boolean LIZLLL;

                @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
                public final String LIZIZ() {
                    return "ttlive_long_touch_full_link_duration";
                }

                @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
                public final JSONObject LIZJ() {
                    JSONObject jSONObject = new JSONObject();
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "roomId", Long.valueOf(this.LIZJ));
                    ActivityBaseTimeMonitor.LJFF(jSONObject, "startStep", null);
                    return jSONObject;
                }

                {
                    this.LIZJ = id2;
                }

                @Override // com.bytedance.android.livesdk.chatroom.monitor.ActivityBaseTimeMonitor
                public final JSONObject LJ(Map<String, Long> timeEventMap) {
                    Intrinsics.checkNotNullParameter(timeEventMap, "timeEventMap");
                    if (this.LIZLLL) {
                        return null;
                    }
                    this.LIZLLL = true;
                    JSONObject jSONObject = new JSONObject();
                    Long l = timeEventMap.get("lt_fetch_data");
                    Long l2 = timeEventMap.get("lt_load_start");
                    if (l != null && l2 != null) {
                        long jLongValue = l2.longValue();
                        long jLongValue2 = l.longValue();
                        if (jLongValue2 > 0 && jLongValue > 0 && jLongValue >= jLongValue2) {
                            long j = jLongValue - jLongValue2;
                            ActivityBaseTimeMonitor.LJFF(jSONObject, "cost_time_fd_2_lu", Long.valueOf(j));
                            Long lValueOf = Long.valueOf(j);
                            if (lValueOf != null) {
                                lValueOf.longValue();
                                Long l3 = timeEventMap.get("lt_load_start");
                                Long l4 = timeEventMap.get("lt_load_finish");
                                if (l3 != null && l4 != null) {
                                    long jLongValue3 = l4.longValue();
                                    long jLongValue4 = l3.longValue();
                                    if (jLongValue4 > 0 && jLongValue3 > 0 && jLongValue3 >= jLongValue4) {
                                        long j2 = jLongValue3 - jLongValue4;
                                        ActivityBaseTimeMonitor.LJFF(jSONObject, "cost_time_lus_2_luf", Long.valueOf(j2));
                                        Long lValueOf2 = Long.valueOf(j2);
                                        if (lValueOf2 != null) {
                                            lValueOf2.longValue();
                                            return jSONObject;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return null;
                }
            };
        } else {
            c1614450s0O = null;
        }
        this.n = c1614450s0O;
        this.e = C079C.LIZ(this.dataCenter, false);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.ANCHOR_TASK_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.GIFT.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.DOODLE_GIFT.getIntType(), this);
        } else {
            iMessageManager = null;
        }
        this.c = iMessageManager;
        this.e = C079C.LIZ(this.dataCenter, false);
        IMessageManager iMessageManager2 = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.IN_ROOM_BANNER_MESSAGE.getIntType(), this);
            iMessageManager2.addMessageListener(MessageType.ANCHOR_TASK_MESSAGE.getIntType(), this);
            iMessageManager2.addMessageListener(MessageType.GIFT.getIntType(), this);
            iMessageManager2.addMessageListener(MessageType.DOODLE_GIFT.getIntType(), this);
        } else {
            iMessageManager2 = null;
        }
        this.c = iMessageManager2;
        InRoomBannerManager inRoomBannerManager = (InRoomBannerManager) this.dataCenter.get("data_in_room_banner_manager", (String) null);
        if (inRoomBannerManager != null) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            IRoom iRoomLJ = C079C.LJ(dataCenter);
            if (iRoomLJ != null) {
                id = iRoomLJ.getId();
            } else {
                id = 0;
            }
            Observable observableLJFF = inRoomBannerManager.LJFF(2, Long.valueOf(id));
            if (observableLJFF != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJFF.as(autoDispose())) != null) {
                interfaceC918970Zue.LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 188), 129), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 189), 129));
            }
        }
        this.dataCenter.observeForever("data_keyboard_status_douyin", this);
        this.dataCenter.observeForever("cmd_pk_state_change", this);
        this.dataCenter.observeForever("data_activity_top_right_banner_show", this);
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(TopRightBannerAdjustEvent.class);
        Intrinsics.checkNotNullExpressionValue(observableLIZIZ, "register(...)");
        ((InterfaceC918970Zue) RxUtilKt.LJ(observableLIZIZ).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, BuildConfig.VERSION_CODE), 129));
        if (VrUtils.LJIILLIIL(this.dataCenter, false)) {
            Observable observableLIZIZ2 = RxBus.LIZJ().LIZIZ(VrLandscapeEnterImmersedMode.class);
            Intrinsics.checkNotNullExpressionValue(observableLIZIZ2, "register(...)");
            ((InterfaceC918970Zue) RxUtilKt.LJ(observableLIZIZ2).as(autoDispose())).LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 191), 129));
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.dataCenter, 0L)) != null && (interfaceC1162204ZtI5 = roomDataContext.i5()) != null) {
                value = interfaceC1162204ZtI5.getValue();
            } else {
                value = null;
            }
            View view = this.contentView;
            if (view != null) {
                if (Intrinsics.areEqual(value, Boolean.TRUE)) {
                    i = 8;
                } else {
                    i = 0;
                }
                view.setVisibility(i);
            }
        }
        ?? r5 = new C1GQ6() { // from class: X.0s0N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LIZIZ(true);
            }
        };
        this.l = r5;
        C1627510sLS c1627510sLS = this.dataContext;
        if (c1627510sLS != null && (interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1627510sLS)) != null) {
            interfaceC1613830rzOLIZLLL.canTemplateElementLoad("public_screen");
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1702406epLb = interfaceC1591810rPsLJ.Lb()) != null) {
            interfaceC1702406epLb.LIZ(new ALambdaS505S0200000_32((C1614440s0N) r5, this, 56));
        }
        Room room2 = this.d;
        if (room2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room2 = null;
        }
        if (!room2.isMergeVSRoom()) {
            C1627510sLS c1627510sLS2 = this.dataContext;
            if (c1627510sLS2 != null) {
                InterfaceC1613830rzO interfaceC1613830rzOLIZLLL2 = C1689206ch.LIZLLL(c1627510sLS2);
                if (interfaceC1613830rzOLIZLLL2 != null) {
                    boolValueOf = Boolean.valueOf(interfaceC1613830rzOLIZLLL2.canUseTemplate());
                } else {
                    boolValueOf = null;
                }
                if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    return;
                }
            } else {
                return;
            }
        }
        C07GL c07gl = C07GC.B2;
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        c07gl.getClass();
        Property<C1873007Fd> propertyDB = C07GL.LIZ(dataCenter2).dB("room_auth_long_touch");
        if (propertyDB != null) {
            disposableLJII = RxUtilKt.LJII(propertyDB, new ALambdaS887S0100000_3(this, 549));
        }
        this.p = disposableLJII;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        ILiteGiftProtocol gift;
        Object obj;
        Object obj2;
        String str;
        String lynxUrl;
        String str2;
        InterfaceC1613830rzO interfaceC1613830rzOLIZLLL;
        String str3 = "";
        String idString = null;
        bannerInfo = null;
        BannerInRoomCollection.BannerInfo bannerInfo = null;
        if (iMessage instanceof IInRoomBannerMessage) {
            IInRoomBannerMessage iInRoomBannerMessage = (IInRoomBannerMessage) iMessage;
            if (iInRoomBannerMessage.getPosition() == 2) {
                C632660Okv c632660Okv = C632660Okv.LIZ;
                if (c632660Okv.getValue().booleanValue() && !this.i) {
                    ALogger.i("TopRightBannerWidget", "discard InRoomBannerMessage");
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "refresh");
                jSONObject.put("data", GsonProtectorUtils.toJson(GsonHelper.get(), (JsonElement) iInRoomBannerMessage.getExtra()));
                JSONObject jSONObject2 = new JSONObject();
                ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                if (!(filter instanceof IMiddlewarePageFilter)) {
                    obj = "";
                    obj2 = str3;
                } else {
                    if (!filter.getMap().containsKey("enter_from") || (str2 = filter.getMap().get("enter_from")) == null) {
                        str2 = "";
                    }
                    String str4 = str3;
                    if (filter.getMap().containsKey("source")) {
                        String str5 = filter.getMap().get("source");
                        str4 = str3;
                        if (str5 != null) {
                            str4 = str5;
                        }
                    }
                    HashMap map = new HashMap();
                    C1627510sLS c1627510sLS = this.dataContext;
                    if (c1627510sLS != null && (interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1627510sLS)) != null) {
                        interfaceC1613830rzOLIZLLL.dataMapping(str2, str4, map);
                    }
                    Object obj3 = map.get("enter_from_merge");
                    obj = map.get("enter_method");
                    obj2 = obj3;
                }
                JSONObject jSONObjectPut = jSONObject2.put("enter_from_merge", obj2).put("enter_method", obj);
                if (this.e) {
                    str = "live_take_detail";
                } else {
                    str = "live_detail";
                }
                JSONObject jSONObjectPut2 = jSONObjectPut.put("event_page", str);
                Room room = this.d;
                if (room == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room = null;
                }
                JSONObject jSONObjectPut3 = jSONObjectPut2.put("room_id", String.valueOf(room.getId()));
                Room room2 = this.d;
                if (room2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room2 = null;
                }
                JSONObject jSONObjectPut4 = jSONObjectPut3.put("anchor_id", room2.getOwnerUserIdString());
                Room room3 = this.d;
                if (room3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room3 = null;
                }
                JSONObject jSONObjectPut5 = jSONObjectPut4.put("request_id", room3.getRequestId());
                Room room4 = this.d;
                if (room4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    room4 = null;
                }
                jSONObjectPut5.put("log_pb", room4.getLog_pb());
                jSONObject.put("log", jSONObject2);
                if (C632780Ol7.LIZ.getValue().booleanValue() && (this.a == null || (c632660Okv.getValue().booleanValue() && this.k))) {
                    if (iInRoomBannerMessage.getOperationType() != 1) {
                        return;
                    }
                    ALogger.i("TopRightBannerWidget", "load banner using InRoomBannerMessage");
                    String h5Url = iInRoomBannerMessage.getH5Url();
                    if ((h5Url != null && h5Url.length() != 0) || ((lynxUrl = iInRoomBannerMessage.getLynxUrl()) != null && lynxUrl.length() != 0)) {
                        BannerInRoomCollection.BannerInfo bannerInfo2 = new BannerInRoomCollection.BannerInfo();
                        bannerInfo2.setH5Url(iInRoomBannerMessage.getH5Url());
                        bannerInfo2.lynxUrl = iInRoomBannerMessage.getLynxUrl();
                        bannerInfo2.setContainerType(iInRoomBannerMessage.getContainerType());
                        bannerInfo2.setBannerList(null);
                        bannerInfo2.isLoadMessageBanner = true;
                        bannerInfo2.loadMessageBannerJson = jSONObject;
                        bannerInfo = bannerInfo2;
                    }
                    this.i = false;
                    vh(bannerInfo);
                    return;
                }
                ALogger.i("TopRightBannerWidget", "update banner status");
                C1486590ogA c1486590ogA = this.a;
                if (c1486590ogA == null) {
                    return;
                }
                c1486590ogA.sendJsEvent("H5_roomStatusChange", jSONObject);
                return;
            }
        }
        if (iMessage instanceof IAnchorTaskMessage) {
            HashMap map2 = new HashMap();
            IAnchorTaskMessage iAnchorTaskMessage = (IAnchorTaskMessage) iMessage;
            map2.put("action", Integer.valueOf(iAnchorTaskMessage.getAction()));
            List<TaskRecord> taskRecords = iAnchorTaskMessage.getTaskRecords();
            String str6 = str3;
            if (taskRecords != null) {
                String string = taskRecords.toString();
                str6 = str3;
                if (string != null) {
                    str6 = string;
                }
            }
            map2.put("task_records", str6);
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), map2);
            json.toString();
            C1486590ogA c1486590ogA2 = this.a;
            if (c1486590ogA2 == null) {
                return;
            }
            c1486590ogA2.sendJsEvent("H5_refreshTaskInfo", json);
            return;
        }
        if (!(iMessage instanceof GiftMessage)) {
            return;
        }
        GiftMessage giftMessage = (GiftMessage) iMessage;
        if (giftMessage.getFromUser() == null || ServiceManager.getService(IMiddlewareUserService.class) == null || (iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user()) == null) {
            return;
        }
        String currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        IBaseUser fromUser = giftMessage.getFromUser();
        if (fromUser != null) {
            idString = fromUser.getIdString();
        }
        if (!Intrinsics.areEqual(currentUserIdStr, idString)) {
            return;
        }
        if (giftMessage.getClientGiftSource() == 1 || (giftMessage.getClientGiftSource() == 0 && giftMessage.getGift() != null)) {
            gift = giftMessage.getGift();
        } else {
            gift = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).findLiteGiftById(giftMessage.getGiftId());
        }
        if (gift == null) {
            return;
        }
        if (((gift.getType() != 1 && gift.getType() != 15) || giftMessage.getRepeatEnd() != 1) && gift.getType() == 1) {
            return;
        }
        HashMap map3 = new HashMap();
        ArrayList arrayList = new ArrayList();
        if ((gift.getType() == 1 || gift.getType() == 15) && giftMessage.getRepeatEnd() == 1) {
            arrayList.add(new C1684906c0(giftMessage.getGiftId(), giftMessage.getRepeatCount()));
        } else {
            arrayList.add(new C1684906c0(giftMessage.getGiftId(), giftMessage.getGroupCount()));
        }
        map3.put("gift_list", arrayList);
        String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), map3);
        json2.toString();
        ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).sendEventToAllJsBridges("H5_sendGiftStatusChange", json2);
    }

    public final void xh(Integer num, Integer num2) {
        C1486590ogA c1486590ogA;
        View viewLIZ;
        int width;
        int height;
        if (C632640Okt.LIZ.getValue().booleanValue() && (c1486590ogA = this.a) != null && (viewLIZ = c1486590ogA.LIZ()) != null) {
            View viewIg = this.h;
            if (viewIg == null) {
                viewIg = Ig();
            }
            if (num != null) {
                width = num.intValue();
            } else {
                width = viewLIZ.getWidth();
            }
            if (num2 != null) {
                height = num2.intValue();
            } else {
                height = viewLIZ.getHeight();
            }
            UIUtils.updateLayout(viewIg, width, height);
        }
    }

    public final void uh(String str, String str2) {
        String str3;
        HashMap map = new HashMap();
        map.put("banner_id", str);
        map.put("request_page", "topright");
        if (isScreenPortrait()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        map.put("room_orientation", str3);
        C04QF c04qfLJI = C936980aNh.LJI();
        String str4 = "live_take_detail";
        if (c04qfLJI != null) {
            Object[] objArr = new Object[3];
            objArr[0] = Room.class;
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live_function";
            if (!this.e) {
                str4 = "live_detail";
            }
            c274780Aj3.LIZIZ = str4;
            objArr[1] = c274780Aj3;
            objArr[2] = new RemoveStagingFlagLog();
            c04qfLJI.sendLog(str2, map, objArr);
            return;
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Object[] objArr2 = new Object[3];
        objArr2[0] = Room.class;
        C274780Aj3 c274780Aj32 = new C274780Aj3();
        c274780Aj32.LIZ = "live_function";
        if (!this.e) {
            str4 = "live_detail";
        }
        c274780Aj32.LIZIZ = str4;
        objArr2[1] = c274780Aj32;
        objArr2[2] = new RemoveStagingFlagLog();
        middlewareLiveLoggerInst.sendLog(str2, map, objArr2);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wh(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            boolean r0 = r4.isScreenLandscape()
            r3 = 1
            if (r0 == 0) goto L4d
            boolean r0 = r4.isScreenPortrait()
            r0 = r0 ^ 1
            if (r0 == 0) goto L4f
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r4.dataCenter
            if (r2 == 0) goto L23
            java.lang.String r1 = "data_is_hiding_landscape_buttons"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L4f
        L23:
            X.0sLS r0 = r4.dataContext
            if (r0 == 0) goto L4f
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = X.InterfaceC1584170rDY.LJI
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4d
            X.0sLS r0 = r4.dataContext
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            X.0rzO r2 = X.C1689206ch.LIZLLL(r0)
            if (r2 == 0) goto L4f
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r4.dataCenter
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LJJIJLIJ(r1)
            if (r0 != r3) goto L4f
        L4d:
            if (r6 == 0) goto L6b
        L4f:
            android.view.ViewGroup r0 = r4.containerView
            if (r0 == 0) goto L56
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJI(r0)
        L56:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hide. reason="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "TopRightBannerWidget"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.TopRightBannerWidget.wh(java.lang.String, boolean):void");
    }

    public final void th(String str, String str2, boolean z) {
        ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveError, url=");
        sb.append(str);
        sb.append(", msg=");
        sb.append(str2);
        ALogger.e("TopRightBannerWidget", StringBuilderCache.release(sb));
        this.k = true;
        C1614440s0N c1614440s0N = this.l;
        if (c1614440s0N != null) {
            c1614440s0N.LIZIZ(false);
        }
        View view = this.contentView;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJIJJ(view);
        }
        this.i = true;
        Room room = this.d;
        if (room != null) {
            this.j = room.getId();
        }
        C944750aaE c944750aaE = this.o;
        int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
        if (z) {
            activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.WEB;
        } else {
            activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.LYNX;
        }
        String strValueOf = String.valueOf(this.j);
        c944750aaE.getClass();
        C944750aaE.LIZ(code, "onReceiveError", activityHybridMonitor$ContainerType, GeckoXAdapter.INVALID_BUCKET_ID, strValueOf, str, null, 0L);
    }

    public final void Lg(BannerInRoomCollection.BannerInfo bannerInfo, String str, long j, boolean z) throws JSONException {
        ActivityHybridMonitor$ContainerType activityHybridMonitor$ContainerType;
        View view;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageFinished. url=");
        sb.append(str);
        ALogger.i("TopRightBannerWidget", StringBuilderCache.release(sb));
        C1614450s0O c1614450s0O = this.n;
        if (c1614450s0O != null) {
            c1614450s0O.LIZLLL("lt_load_finish");
            c1614450s0O.LJI();
        }
        xh(null, null);
        if (C632780Ol7.LIZ.getValue().booleanValue() && bannerInfo.isLoadMessageBanner && bannerInfo.loadMessageBannerJson != null) {
            if (C632660Okv.LIZ.getValue().booleanValue()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", "init");
                jSONObject.put("data", "[]");
                C1486590ogA c1486590ogA = this.a;
                if (c1486590ogA != null) {
                    c1486590ogA.sendJsEvent("H5_roomStatusChange", jSONObject);
                }
            }
            C1486590ogA c1486590ogA2 = this.a;
            if (c1486590ogA2 != null) {
                JSONObject loadMessageBannerJson = bannerInfo.loadMessageBannerJson;
                Intrinsics.checkNotNullExpressionValue(loadMessageBannerJson, "loadMessageBannerJson");
                c1486590ogA2.sendJsEvent("H5_roomStatusChange", loadMessageBannerJson);
            }
        } else {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("data", JsonUtil.toJSONString(bannerInfo.getBannerList()));
            jSONObject2.put("type", "init");
            C1486590ogA c1486590ogA3 = this.a;
            if (c1486590ogA3 != null) {
                c1486590ogA3.sendJsEvent("H5_roomStatusChange", jSONObject2);
            }
        }
        C1614440s0N c1614440s0N = this.l;
        if (c1614440s0N != null) {
            c1614440s0N.LIZIZ(true);
        }
        if (C632660Okv.LIZ.getValue().booleanValue() && !this.k) {
            View contentView = this.contentView;
            Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
            UtilityKotlinExtentionsKt.LJIL(contentView);
        }
        if (VrUtils.LJIILLIIL(this.dataCenter, false)) {
            C1627510sLS c1627510sLS = this.dataContext;
            Intrinsics.checkNotNull(c1627510sLS);
            InterfaceC1613830rzO interfaceC1613830rzOLIZLLL = C1689206ch.LIZLLL(c1627510sLS);
            if (interfaceC1613830rzOLIZLLL != null && interfaceC1613830rzOLIZLLL.i5() && (view = this.contentView) != null) {
                view.setVisibility(8);
            }
        }
        this.i = true;
        Room room = this.d;
        if (room != null) {
            this.j = room.getId();
        }
        C944750aaE c944750aaE = this.o;
        int code = ActivityMonitor.ActivityStatusCode.SUCCESS.getCode();
        if (z) {
            activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.WEB;
        } else {
            activityHybridMonitor$ContainerType = ActivityHybridMonitor$ContainerType.LYNX;
        }
        String strValueOf = String.valueOf(this.j);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        c944750aaE.getClass();
        C944750aaE.LIZ(code, "onLoadSuccess", activityHybridMonitor$ContainerType, ProfileManager.VERSION, strValueOf, str, null, jCurrentTimeMillis);
    }
}
