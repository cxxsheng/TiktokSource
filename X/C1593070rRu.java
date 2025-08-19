package X;

import Y.AConsumerS109S0100000_22;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS323S0100000_32;
import Y.AObserverS237S0100000_3;
import Y.ARunnableS164S0200000_32;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdk.config.PerformanceTestSettings;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.monitorV2.business.HighlevelNoMessageMonitorEnum;
import com.bytedance.android.livesdk.interactivity.enteranim.view.EnterAnimationView;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.android.livesdk.interactivity.service.monitor.MonitorEvent;
import com.bytedance.android.livesdk.interactivity.service.monitor.UploadMode;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.jato.views.JatoOptDrawableCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.msg.replay.IReplayMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0rRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593070rRu extends MiddlewareRoomRecyclableWidget implements InterfaceC1593230rSA, Observer<KVData>, OnMessageListener, InterfaceC1593270rSE {
    public EnterAnimationView b;
    public C1603040rhz c;
    public InterfaceC1591810rPs e;
    public InteractivityPlatformContext f;
    public C1593530rSe g;
    public C1593120rRz k;
    public Boolean a = Boolean.FALSE;
    public final CompositeDisposable d = new CompositeDisposable();
    public final C04T3 h = new C04T3();
    public final C1593090rRw i = new C1593090rRw(GlobalHandler.LIZIZ(), new AObjectS323S0100000_32(this, 41), new AObjectS323S0100000_32(this, 42));
    public boolean j = false;
    public boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public final C1593180rS5 f3474m = new C1593180rS5(this);

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4389;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a249";
    }

    @Override // X.InterfaceC1593270rSE
    public final String na() {
        return "EnterAnimWidget";
    }

    @Override // X.InterfaceC1593270rSE
    public final /* synthetic */ boolean o7() {
        return C1593260rSD.LIZ();
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 1333;
    }

    @Override // X.InterfaceC1593270rSE
    public final Boolean f5() {
        return this.a;
    }

    @Override // X.InterfaceC1593270rSE
    public final View getContentView() {
        return this.containerView;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    public void onLinkCrossRoomEvent() {
        ViewOnClickListenerC1603730rj6 viewOnClickListenerC1603730rj6;
        EnterAnimationView enterAnimationView = this.b;
        if (enterAnimationView != null && (viewOnClickListenerC1603730rj6 = enterAnimationView.a) != null) {
            viewOnClickListenerC1603730rj6.o = true;
            viewOnClickListenerC1603730rj6.LJ();
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final String Bc() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && C1593260rSD.LIZ() && viewGroup.getVisibility() != 8 && viewGroup.getVisibility() != 4) {
            this.h.LIZ(6, viewGroup, true);
            this.a = Boolean.TRUE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnterAnimWidget");
            sb.append(" GONE");
            ALogger.i("CleanScreenManager", StringBuilderCache.release(sb));
            return "EnterAnimWidget";
        }
        return null;
    }

    @Override // X.InterfaceC1593270rSE
    public final String Wb() {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null && C1593260rSD.LIZ() && this.a.booleanValue()) {
            this.h.LIZ(6, viewGroup, false);
            this.a = Boolean.FALSE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnterAnimWidget");
            sb.append(" SHOW");
            ALogger.i("CleanScreenManager", StringBuilderCache.release(sb));
            return "EnterAnimWidget";
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1702506eq interfaceC1702506eq;
        Map map;
        String strValueOf;
        String strValueOf2;
        String currentUserIdStr;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String string;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        ALogger.i("EnterAnimWidget", "onUnload");
        if (C1593080rRv.LIZ.booleanValue()) {
            if (C1593080rRv.LIZJ > 0 || C1593080rRv.LJ > 0) {
                HashMap map2 = new HashMap();
                map2.put("on_change_cnt", String.valueOf(C1593080rRv.LIZJ));
                int i = C1593080rRv.LIZJ;
                String str = "0";
                if (i <= 0) {
                    strValueOf = "0";
                } else {
                    strValueOf = String.valueOf(C1593080rRv.LIZIZ / i);
                }
                map2.put("on_change_cost", strValueOf);
                map2.put("play_anim_cnt", String.valueOf(C1593080rRv.LJ));
                int i2 = C1593080rRv.LJ;
                if (i2 <= 0) {
                    strValueOf2 = "0";
                } else {
                    strValueOf2 = String.valueOf(C1593080rRv.LIZLLL / i2);
                }
                map2.put("play_anim_cost", strValueOf2);
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                map2.put("user_id", currentUserIdStr);
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null && (string = Long.valueOf(value.getRoomId()).toString()) != null) {
                    str = string;
                }
                map2.put("room_id", str);
                MiddlewareLiveLogger.inst().sendLog("ttlive_high_level_message_performance", map2, new Object[0]);
            }
            C1593080rRv.LIZIZ = 0L;
            C1593080rRv.LIZJ = 0;
            C1593080rRv.LIZLLL = 0L;
            C1593080rRv.LJ = 0;
        }
        this.dataCenter.removeObserver(this);
        EnterAnimationView enterAnimationView = this.b;
        if (enterAnimationView != null && enterAnimationView.getEntryController() != null) {
            ((ViewOnClickListenerC1603730rj6) this.b.getEntryController()).u = null;
        }
        if (this.k != null) {
            IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
            C1593120rRz c1593120rRz = this.k;
            if (iMessageManager != null && (iMessageManager instanceof IReplayMessageManager)) {
                ((IReplayMessageManager) iMessageManager).removeReplayMessageListener(c1593120rRz);
                ALogger.i("LiveMessageTracer", "removeReplayMessageListener");
            }
            this.k = null;
        }
        this.a = Boolean.FALSE;
        this.d.clear();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
            this.containerView.setAlpha(1.0f);
        }
        UIUtils.setViewVisibility(findViewById(R.id.hq9), 0);
        C04T3 c04t3 = this.h;
        InteractivityPlatformContext interactivityPlatformContext = this.f;
        c04t3.getClass();
        if (interactivityPlatformContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) interactivityPlatformContext.i.LIZ(interactivityPlatformContext, InteractivityPlatformContext.f6564O[7])) != null && (map = (Map) interfaceC1702506eq.getValue()) != null) {
            map.clear();
            for (Map.Entry<Integer, Boolean> entry : c04t3.LIZIZ.entrySet()) {
                if (entry.getKey().intValue() == 5) {
                    map.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Iterator<Map.Entry<Integer, Boolean>> it = this.h.LIZIZ.entrySet().iterator();
        while (it.hasNext()) {
            it.next().setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1593270rSE
    public final void Xf(Boolean bool) {
        this.a = bool;
    }

    public final void Ig(int i) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.containerView, R.id.hq9);
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof EnterAnimationView)) {
            return;
        }
        ((EnterAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setChildMarginBottom(i);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0rkr] */
    public final void Jg(BaseEnterUserMessage baseEnterUserMessage) {
        final IImageModel textIcon;
        IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
        if (iEffectConfigBean != null && (textIcon = iEffectConfigBean.getTextIcon()) != null) {
            final C1593190rS6 c1593190rS6 = new C1593190rS6(this, baseEnterUserMessage);
            new BaseDataSubscriber<Void>(textIcon, c1593190rS6) { // from class: X.0rkr
                public final IImageModel LIZ;
                public final InterfaceC1593210rS8 LIZIZ;
                public final List<String> LIZJ;

                public final void LIZ() {
                    if (this.LIZJ.isEmpty()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Failed to fetch resource ");
                        sb.append(this.LIZ.getUri());
                        ALogger.e("LocalImageProvider", StringBuilderCache.release(sb));
                        this.LIZIZ.getClass();
                        return;
                    }
                    String strRemove = this.LIZJ.remove(0);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Trying alternative ");
                    sb2.append(strRemove);
                    sb2.append(" of resource ");
                    sb2.append(this.LIZ.getUri());
                    ALogger.i("LocalImageProvider", StringBuilderCache.release(sb2));
                    Fresco.getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(strRemove), null).subscribe(this, UiThreadImmediateExecutorService.getInstance());
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<Void> dataSource) {
                    if (dataSource != null && dataSource.getFailureCause() != null) {
                        ALogger.w("LocalImageProvider", "Alternative failed", dataSource.getFailureCause());
                    } else {
                        ALogger.w("LocalImageProvider", "Alternative failed");
                    }
                    LIZ();
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<Void> dataSource) {
                    Intrinsics.checkNotNull(dataSource);
                    if (dataSource.isFinished()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Resource ");
                        sb.append(this.LIZ.getUri());
                        sb.append(" fetched from network");
                        ALogger.i("LocalImageProvider", StringBuilderCache.release(sb));
                        C1593190rS6 c1593190rS62 = (C1593190rS6) this.LIZIZ;
                        if (c1593190rS62.LIZIZ.isViewValid()) {
                            c1593190rS62.LIZIZ.b.LIZIZ(c1593190rS62.LIZ);
                        }
                    }
                }

                {
                    List<String> mutableList;
                    Intrinsics.checkNotNullParameter(textIcon, "imageModel");
                    Intrinsics.checkNotNullParameter(c1593190rS6, "callback");
                    this.LIZ = textIcon;
                    this.LIZIZ = c1593190rS6;
                    List<String> urls = textIcon.getUrls();
                    this.LIZJ = (urls == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) urls)) == null) ? new ArrayList<>() : mutableList;
                }
            }.LIZ();
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey())) {
            C1593080rRv.LIZ(new ARunnableS164S0200000_32(this, kVData, 4));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (isViewValid() && this.b != null) {
            C1593080rRv.LIZ(new ARunnableS164S0200000_32(this, iMessage, 3));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        View viewFindViewById;
        if ((i == 1 || i == 4 || i == 16 || i == 32 || i == 256 || i == 1024) && (viewFindViewById = findViewById(R.id.hq9)) != null) {
            this.h.LIZ(3, viewFindViewById, true);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        View viewFindViewById;
        if ((i == 1 || i == 4 || i == 16 || i == 32 || i == 256) && (viewFindViewById = findViewById(R.id.hq9)) != null) {
            this.h.LIZ(3, viewFindViewById, false);
        }
    }

    public final boolean Kg(IMemberMessage iMemberMessage) {
        IBaseUser user = iMemberMessage.getUser();
        if (user == null) {
            return true;
        }
        if (!TextUtils.isEmpty(user.getIdString()) && TextUtils.equals(user.getIdString(), ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr()) && ((Boolean) this.dataCenter.get("data_is_need_to_filter_self_enter_msg", (String) Boolean.FALSE)).booleanValue()) {
            return true;
        }
        return false;
    }

    public final void Lg(IMemberMessage iMemberMessage) {
        C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberReceiveCount);
        if (!isScreenPortrait()) {
            C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberDropCount);
            return;
        }
        if (iMemberMessage != null && isViewValid() && this.b != null) {
            if (iMemberMessage.getAction() != 1) {
                C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberDropCount);
                return;
            }
            if (Kg(iMemberMessage)) {
                C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberDropCount);
                return;
            }
            C1603040rhz c1603040rhz = this.c;
            boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
            c1603040rhz.getClass();
            BaseEnterUserMessage baseEnterUserMessageLIZ = C1603040rhz.LIZ(iMemberMessage, zBooleanValue);
            if (iMemberMessage.getEffectConfig() == null && iMemberMessage.getEnterType() == 0) {
                C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberFilterCount);
                return;
            } else if (C1593110rRy.LIZ(baseEnterUserMessageLIZ)) {
                Jg(baseEnterUserMessageLIZ);
                return;
            } else {
                this.b.LIZIZ(baseEnterUserMessageLIZ);
                return;
            }
        }
        C1592200rQV.LIZ(HighlevelNoMessageMonitorEnum.MemberDropCount);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        this.c = new C1603040rhz();
        EnterAnimationView enterAnimationView = (EnterAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.hq9);
        this.b = enterAnimationView;
        enterAnimationView.setUserEventListener(this);
        if (LiveInfraSettingKeys.LIVE_XML_AND_DRAWABLE_CACHE_CONFIG.getValue().LIZ()) {
            try {
                JatoOptDrawableCache.preloadDrawableCache(this.context.getResources(), new int[]{R.drawable.__res_0x7f086571, R.drawable.__res_0x7f086572, R.drawable.__res_0x7f086570, R.drawable.__res_0x7f086bb4, R.drawable.__res_0x7f086bb2, R.drawable.__res_0x7f086bb4, R.drawable.__res_0x7f086c02, R.drawable.__res_0x7f086c03});
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.ent10.ent80", "chandpredra1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.0638, X.0rRz] */
    /* JADX WARN: Type inference failed for: r8v1, types: [X.0rS2] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object... objArr) {
        boolean zHasFuncId;
        boolean z;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        InterfaceC1702506eq interfaceC1702506eq;
        Map map;
        int iLJIIIIZZ;
        boolean z2;
        boolean z3;
        InterfaceC1591810rPs interfaceC1591810rPs;
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value2;
        ViewGroup viewGroup;
        if (PerformanceTestSettings.TEST_DISABLE_ENTER_ANIM.getValue().booleanValue()) {
            return;
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            this.h.LIZ = dataCenter;
        }
        ALogger.i("EnterAnimWidget", "onLoad");
        if (LiveInfraSettingKeys.LIVE_ENTER_DIRTY_REGION_OPT.getValue().booleanValue() && (viewGroup = (ViewGroup) this.b.getParent()) != null && !viewGroup.getClipChildren()) {
            viewGroup.setClipChildren(true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enter parent=");
            sb.append(viewGroup);
            sb.append(" clipChildren=true");
            ALogger.i("DirtyRegion", StringBuilderCache.release(sb));
        }
        int userCount = 0;
        if (C1593080rRv.LIZ.booleanValue()) {
            C1593080rRv.LIZIZ = 0L;
            C1593080rRv.LIZJ = 0;
            C1593080rRv.LIZLLL = 0L;
            C1593080rRv.LJ = 0;
        }
        this.e = ((IRoomContextService) ServiceManager.getService(IRoomContextService.class)).getRoomDataContext(this.dataCenter, 0L);
        this.g = C1593530rSe.ll1();
        if (isScreenPortrait() && (interfaceC1591810rPs = this.e) != null && (templateContext = interfaceC1591810rPs.getTemplateContext()) != null && (value2 = templateContext.getValue()) != null && value2.isTemplateComponentSwitchOpen("public_screen")) {
            zHasFuncId = value2.hasFuncId("public_screen");
        } else {
            zHasFuncId = true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("canLoadPublicScreen is ");
        sb2.append(zHasFuncId);
        ALogger.i("EnterAnimWidget", StringBuilderCache.release(sb2));
        if (zHasFuncId) {
            C1593530rSe c1593530rSe = this.g;
            if (c1593530rSe != null) {
                C04T3 c04t3 = this.h;
                ViewGroup viewGroup2 = this.containerView;
                if (c1593530rSe.jl1().getValue().intValue() == 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c04t3.LIZ(0, viewGroup2, z3);
                this.d.add(this.g.jl1().onValueChanged().subscribe(new AConsumerS119S0100000_32(this, 449)));
            }
        } else {
            this.h.LIZ(0, this.containerView, false);
        }
        InterfaceC1591810rPs interfaceC1591810rPs2 = this.e;
        if (interfaceC1591810rPs2 != null && interfaceC1591810rPs2.getCleanMode() != null && this.g != null) {
            C04T3 c04t32 = this.h;
            ViewGroup viewGroup3 = this.containerView;
            if (this.e.getCleanMode().getValue().intValue() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c04t32.LIZ(3, viewGroup3, z2);
            this.d.add(this.e.getCleanMode().onValueChanged().subscribe(new AConsumerS119S0100000_32(this, 450)));
        }
        this.f = C0ZPQ.LIZ(this.dataCenter);
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        if ((C1593170rS4.LIZ.getValue().booleanValue() || C787400Unv.LIZ.getValue().booleanValue()) && (iMessageManager instanceof IReplayMessageManager)) {
            final ?? r8 = new OnMessageListener() { // from class: X.0rS2
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    C1593070rRu c1593070rRu = this.a;
                    c1593070rRu.getClass();
                    if (iMessage instanceof IMemberMessage) {
                        c1593070rRu.Lg((IMemberMessage) iMessage);
                    }
                }
            };
            final Set setEmptySet = SetsKt__SetsKt.emptySet();
            final LinkedHashSet linkedHashSetLinkedSetOf = SetsKt__SetsKt.linkedSetOf("WebcastMemberMessage");
            ?? r1 = new AnonymousClass0638(setEmptySet, linkedHashSetLinkedSetOf) { // from class: X.0rRz
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    r8.onMessage(iMessage);
                }
            };
            this.k = r1;
            if (iMessageManager != null && (iMessageManager instanceof IReplayMessageManager)) {
                ((IReplayMessageManager) iMessageManager).LJI(r1);
                ALogger.i("LiveMessageTracer", "addReplayMessageListener");
            }
        } else {
            this.dataCenter.observe("data_member_message", this);
        }
        this.dataCenter.observe("data_game_download_message", this);
        this.dataCenter.observe("data_live_ecom_message", this);
        this.dataCenter.observe("mock_open_asset_message", this);
        this.dataCenter.observeForever("cmd_pk_state_change", this);
        this.dataCenter.observe("cmd_enter_widget_layout_change", this, true);
        this.dataCenter.observeForever("cmd_enter_widget_visible_change", this);
        this.dataCenter.observeForever("data_keyboard_status", this);
        this.dataCenter.observeForever("data_keyboard_status_douyin", this);
        this.dataCenter.observe("cmd_hide_enter_anim_until_next_anim", this);
        this.j = ((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        InterfaceC1162204Zt<Object> interfaceC1162204ZtLJ = getRoomContextService().getRoomInteractivityService(this.dataContext).LJ();
        if (interfaceC1162204ZtLJ != null) {
            this.d.add(interfaceC1162204ZtLJ.onValueChanged().subscribe(new AConsumerS119S0100000_32(this, 451)));
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mockOpenAssetMessage#");
            sb3.append(getRoomContextService().getRoomInteractivityService(this.dataContext));
            sb3.append("dataContext:");
            sb3.append(this.dataContext);
            ALogger.e("EnterAnimWidget", StringBuilderCache.release(sb3));
        }
        this.dataCenter.observe("data_member_count", this);
        if (this.b != null) {
            if (isScreenPortrait()) {
                iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cd6);
            } else {
                iLJIIIIZZ = 0;
            }
            this.b.setChildMarginBottom(iLJIIIIZZ);
        }
        EnterAnimationView enterAnimationView = this.b;
        if (enterAnimationView != null) {
            enterAnimationView.setDataCenter(this.dataCenter);
            this.b.setInteractivityContext(this.f);
            if (this.b.getEntryController() != null) {
                ((ViewOnClickListenerC1603730rj6) this.b.getEntryController()).u = this.f3474m;
            }
        }
        this.dataCenter.observe("cmd_data_interact_public_screen_height_change", this, true);
        InterfaceC1591810rPs interfaceC1591810rPs3 = this.e;
        if (interfaceC1591810rPs3 != null && interfaceC1591810rPs3.LJIIL() != null && this.e.LJIIL().getValue() != null) {
            this.e.LJIIL().getValue().addMessageListener("WebcastNotifyEffectMessage", this);
        }
        boolean zBooleanValue = ((Boolean) this.dataCenter.get("data_is_anchor")).booleanValue();
        C04T3 c04t33 = this.h;
        InteractivityPlatformContext interactivityPlatformContext = this.f;
        c04t33.getClass();
        if (interactivityPlatformContext != null && (interfaceC1702506eq = (InterfaceC1702506eq) interactivityPlatformContext.i.LIZ(interactivityPlatformContext, InteractivityPlatformContext.f6564O[7])) != null && (map = (Map) interfaceC1702506eq.getValue()) != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (((Number) entry.getKey()).intValue() == 5) {
                    c04t33.LIZIZ.put(entry.getKey(), entry.getValue());
                }
            }
            map.clear();
        }
        C04T3 c04t34 = this.h;
        ViewGroup viewGroup4 = this.containerView;
        if (!zBooleanValue && !isScreenPortrait()) {
            z = true;
        } else {
            z = false;
        }
        c04t34.LIZ(4, viewGroup4, z);
        InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
        if (interfaceC1604640rkZLJII != null) {
            this.d.add(interfaceC1604640rkZLJII.so0().subscribe(new AConsumerS109S0100000_22(this, 265)));
        }
        Widget.WidgetCallback widgetCallback = this.widgetCallback;
        if (widgetCallback != null) {
            ((C15837061w) widgetCallback.getViewModel(C15837061w.class)).b.observe(this, new AObserverS237S0100000_3(this, 29));
        }
        if (C787370Uns.LIZ.getValue().LIZJ()) {
            C1592200rQV c1592200rQV = C1592200rQV.LIZIZ;
            EventName eventName = EventName.HighLevelNoMessageShowEvent;
            c1592200rQV.getClass();
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            c1592200rQV.LIZ = eventName;
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
                userCount = value.getUserCount();
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("room enter acu: ");
            sb4.append(userCount);
            ALogger.i("HighlevelNoMessageMonitorHelper", StringBuilderCache.release(sb4));
            long j = userCount;
            C780440Uch c780440Uch = C1592200rQV.LIZJ;
            if (j > c780440Uch.LIZ()) {
                C1591790rPq c1591790rPq = new C1591790rPq(eventName, UploadMode.TIMER, c780440Uch.LIZIZ());
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.MemberReceiveCount.getValueNodeName(), true);
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.MemberDropCount.getValueNodeName(), true);
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.MemberFilterCount.getValueNodeName(), true);
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.MemberShowCount.getValueNodeName(), true);
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.NotifyReceiveCount.getValueNodeName(), true);
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.NotifyDropCount.getValueNodeName(), true);
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.NotifyFilterCount.getValueNodeName(), true);
                c1591790rPq.LJ(HighlevelNoMessageMonitorEnum.NotifyShowCount.getValueNodeName(), true);
                final float fLJ = c780440Uch.LJ();
                c1591790rPq.LIZ(new AbstractC1591800rPr(fLJ) { // from class: X.0rQU
                    public final float LIZ;

                    {
                        this.LIZ = fLJ;
                    }

                    @Override // X.AbstractC1591800rPr
                    public final void LIZ(MonitorEvent event) throws JSONException {
                        long jLongValue;
                        long jLongValue2;
                        long jLongValue3;
                        long jLongValue4;
                        long jLongValue5;
                        long jLongValue6;
                        long jLongValue7;
                        long jLongValue8;
                        InterfaceC1591810rPs roomDataContext2;
                        InterfaceC1162204Zt<IRoom> room2;
                        IRoom value3;
                        String currentUserIdStr;
                        String str;
                        Long lValueOf;
                        String str2;
                        InterfaceC1162704Zy<RoomStatsMessage> interfaceC1162704ZySl1;
                        RoomStatsMessage value4;
                        IMiddlewareUserCenter iMiddlewareUserCenterUser;
                        Intrinsics.checkNotNullParameter(event, "event");
                        Long lLIZJ = event.LIZJ(HighlevelNoMessageMonitorEnum.MemberReceiveCount.getValueNodeName());
                        if (lLIZJ != null) {
                            jLongValue = lLIZJ.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        Long lLIZJ2 = event.LIZJ(HighlevelNoMessageMonitorEnum.MemberDropCount.getValueNodeName());
                        if (lLIZJ2 != null) {
                            jLongValue2 = lLIZJ2.longValue();
                        } else {
                            jLongValue2 = 0;
                        }
                        Long lLIZJ3 = event.LIZJ(HighlevelNoMessageMonitorEnum.MemberFilterCount.getValueNodeName());
                        if (lLIZJ3 != null) {
                            jLongValue3 = lLIZJ3.longValue();
                        } else {
                            jLongValue3 = 0;
                        }
                        Long lLIZJ4 = event.LIZJ(HighlevelNoMessageMonitorEnum.MemberShowCount.getValueNodeName());
                        if (lLIZJ4 != null) {
                            jLongValue4 = lLIZJ4.longValue();
                        } else {
                            jLongValue4 = 0;
                        }
                        Long lLIZJ5 = event.LIZJ(HighlevelNoMessageMonitorEnum.NotifyReceiveCount.getValueNodeName());
                        if (lLIZJ5 != null) {
                            jLongValue5 = lLIZJ5.longValue();
                        } else {
                            jLongValue5 = 0;
                        }
                        Long lLIZJ6 = event.LIZJ(HighlevelNoMessageMonitorEnum.NotifyDropCount.getValueNodeName());
                        if (lLIZJ6 != null) {
                            jLongValue6 = lLIZJ6.longValue();
                        } else {
                            jLongValue6 = 0;
                        }
                        Long lLIZJ7 = event.LIZJ(HighlevelNoMessageMonitorEnum.NotifyFilterCount.getValueNodeName());
                        if (lLIZJ7 != null) {
                            jLongValue7 = lLIZJ7.longValue();
                        } else {
                            jLongValue7 = 0;
                        }
                        Long lLIZJ8 = event.LIZJ(HighlevelNoMessageMonitorEnum.NotifyShowCount.getValueNodeName());
                        if (lLIZJ8 != null) {
                            jLongValue8 = lLIZJ8.longValue();
                        } else {
                            jLongValue8 = 0;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("mr:");
                        sb5.append(jLongValue);
                        sb5.append(",md:");
                        sb5.append(jLongValue2);
                        sb5.append(",mf:");
                        sb5.append(jLongValue3);
                        sb5.append(",ms:");
                        sb5.append(jLongValue4);
                        ALogger.i("HighlevelNoMessageMonitorHelper", StringBuilderCache.release(sb5));
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("nr:");
                        sb6.append(jLongValue5);
                        sb6.append(",nd:");
                        sb6.append(jLongValue6);
                        sb6.append(",nf:");
                        sb6.append(jLongValue7);
                        sb6.append(",ns:");
                        sb6.append(jLongValue8);
                        ALogger.i("HighlevelNoMessageMonitorHelper", StringBuilderCache.release(sb6));
                        float f = 0.0f;
                        if (jLongValue != 0 || jLongValue5 != 0) {
                            long j2 = ((jLongValue + jLongValue5) - (jLongValue2 + jLongValue6)) - (jLongValue3 + jLongValue7);
                            long j3 = jLongValue4 + jLongValue8;
                            if (j2 != 0) {
                                f = j3 / j2;
                                if (f > this.LIZ) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        }
                        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                        if (iRoomContextService2 != null && (roomDataContext2 = iRoomContextService2.getRoomDataContext(null, 0L)) != null && (room2 = roomDataContext2.getRoom()) != null && (value3 = room2.getValue()) != null) {
                            String anchorId = value3.getAnchorId();
                            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                                currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                            } else {
                                currentUserIdStr = null;
                            }
                            if (Intrinsics.areEqual(anchorId, currentUserIdStr)) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            MiddlewareRoomContext.y8.getClass();
                            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, null);
                            if (middlewareRoomContextLIZ != null && (interfaceC1162704ZySl1 = middlewareRoomContextLIZ.sl1()) != null && (value4 = interfaceC1162704ZySl1.getValue()) != null) {
                                lValueOf = Long.valueOf(value4.getTotal());
                            } else {
                                lValueOf = null;
                            }
                            if (TextUtils.equals(ProfileManager.VERSION, value3.isEcomCart())) {
                                str2 = "ecom";
                            } else {
                                str2 = LiveAudienceAvatarConfig.DEFAULT;
                            }
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("show_rate", Float.valueOf(f));
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("is_anchor", str);
                            jSONObject2.put("user_id", currentUserIdStr);
                            jSONObject2.put("acu", lValueOf);
                            jSONObject2.put("member_receive_count", jLongValue);
                            jSONObject2.put("member_drop_count", jLongValue2);
                            jSONObject2.put("member_filter_count", jLongValue3);
                            jSONObject2.put("member_show_count", jLongValue4);
                            jSONObject2.put("notify_receive_count", jLongValue5);
                            jSONObject2.put("notify_filter_count", jLongValue7);
                            jSONObject2.put("notify_drop_count", jLongValue6);
                            jSONObject2.put("notify_show_count", jLongValue8);
                            C944720aaB c944720aaBLIZ = InteractivityMonitor.LIZ(InteractivityMonitor.Event.HighLevelNoMessageShowError, value3, null);
                            c944720aaBLIZ.LIZJ(str2);
                            c944720aaBLIZ.LIZLLL(str);
                            c944720aaBLIZ.LJ("room_type", str2);
                            c944720aaBLIZ.LJIIJ(jSONObject);
                            c944720aaBLIZ.LJ = jSONObject2;
                            c944720aaBLIZ.LIZ().LIZ();
                        }
                    }
                });
                C1591820rPt.LJI(c1591790rPq.LJFF());
            }
        }
    }
}
