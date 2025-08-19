package com.bytedance.android.live.broadcastgame.opengame.behavior;

import X.AbstractC1128204Mr;
import X.C04YG;
import X.C07BP;
import X.C07LQ;
import X.C0XNL;
import X.C1467560oBT;
import X.C1471990oIc;
import X.C1472000oId;
import X.C1673506aA;
import X.C1859907Ac;
import X.C1888507Lc;
import X.C2500909kK;
import X.InterfaceC1162204Zt;
import X.InterfaceC1460840o0d;
import X.InterfaceC1772006q3;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.network.AudienceGameNetApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public final class MiniGameToolbarBehavior implements InterfaceC1772006q3 {
    public HSImageView a;
    public DataCenter b;
    public HSImageView c;
    public HSImageView d;
    public final CompositeDisposable e = new CompositeDisposable();

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.InterfaceC1772006q3
    public final void fA() {
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.InterfaceC1772006q3
    public final void onShow() {
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    @Override // X.InterfaceC1772006q3
    public final boolean Mu() {
        return C1673506aA.LJFF().LJIJJLI(ToolbarButton.OPEN_PLATFORM_MINI_GAME);
    }

    public final void LIZIZ() {
        ALogger.d("MiniGameToolbarAnim", "runDefaultIconAnim");
        String strLIZIZ = C1467560oBT.LIZIZ(XplayScene.Video, false, true);
        if (strLIZIZ != null) {
            LIZJ(this.d, strLIZIZ, AFLambdaS328S0000000_30.get$arr$(199));
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, MiniGameToolbarBehavior.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.jvm.internal.ALambdaS861S0100000_30] */
    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Boolean bool;
        String str;
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (command instanceof C07BP) {
            Object obj = ((C07BP) command).LIZ;
            if (obj instanceof Pair) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Pair<*, *>");
                Object first = ((Pair) obj).getFirst();
                if ((first instanceof Boolean) && (bool = (Boolean) first) != null) {
                    if (bool.booleanValue()) {
                        str = "https://p1-webcast.douyinpic.com/obj/live-android/ttlive_card_small_card_anim_show.webp";
                    } else {
                        str = "https://p1-webcast.douyinpic.com/obj/live-android/ttlive_card_small_card_anim_hide.webp";
                    }
                    ?? aLambdaS861S0100000_30 = new ALambdaS861S0100000_30(command, 338);
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = aLambdaS861S0100000_30;
                    HSImageView hSImageView = this.a;
                    if (hSImageView != null) {
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C07LQ(new ALambdaS835S0100000_4(objectRef, (Ref.ObjectRef<Dialog>) 34), AFLambdaS328S0000000_30.get$arr$(197), new ALambdaS835S0100000_4(objectRef, (Ref.ObjectRef<Dialog>) 33), new Function2<Integer, Integer, Unit>() { // from class: com.bytedance.android.live.broadcastgame.opengame.behavior.MiniGameToolbarBehavior$runAnimation$3
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
                                if (num.intValue() / num2.intValue() >= 0.5d) {
                                    Function0<Unit> function0 = objectRef.element;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    objectRef.element = null;
                                }
                                return Unit.INSTANCE;
                            }
                        }, false));
                        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                }
            }
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        String str;
        Object objCreateFailure;
        Object objCreateFailure2;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String str2;
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        ALogger.d("MiniGameToolbarAnim", "toolbar on show ");
        if (c1888507Lc != null && (str = c1888507Lc.LIZLLL) != null) {
            try {
                Object objFromJson = GsonHelper.get().fromJson(str, new TypeToken<List<? extends C1471990oIc>>() { // from class: X.089B
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                C1471990oIc c1471990oIc = (C1471990oIc) CollectionsKt___CollectionsKt.firstOrNull((List) objFromJson);
                Gson gson = GsonHelper.get();
                if (c1471990oIc == null || (str2 = c1471990oIc.LIZIZ) == null) {
                    str2 = "";
                }
                objCreateFailure = (C2500909kK) gson.fromJson(str2, C2500909kK.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.ope.beh.MiniGameToolbarBehavior", "os", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Object obj = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            C2500909kK c2500909kK = (C2500909kK) objCreateFailure;
            if (c2500909kK == null) {
                try {
                    List<C2500909kK> list = ((C1472000oId) GsonHelper.get().fromJson(str, C1472000oId.class)).LIZ;
                    if (list != null) {
                        objCreateFailure2 = (C2500909kK) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.bro2.ope.beh.MiniGameToolbarBehavior", "os", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                    obj = objCreateFailure2;
                }
                c2500909kK = (C2500909kK) obj;
                if (c2500909kK == null) {
                    ALogger.d("MiniGameToolbarAnim", "entranceVisionInfo is null");
                    LIZIZ();
                    return;
                }
            }
            ALogger.d("MiniGameToolbarAnim", "entranceVisionInfo visionType:" + c2500909kK.LIZLLL);
            int i = c2500909kK.LIZLLL;
            if (i == 1) {
                if (c2500909kK.LJ.length() == 0) {
                    ALogger.d("MiniGameToolbarAnim", "entranceVisionInfo visionType is DIRECT but visionIcon is empty");
                    LIZIZ();
                    return;
                } else {
                    ALogger.d("MiniGameToolbarAnim", "entranceVisionInfo visionType is DIRECT and visionIcon is not empty");
                    LIZJ(this.d, c2500909kK.LJ, AFLambdaS328S0000000_30.get$arr$(196));
                    return;
                }
            }
            if (i == 2) {
                ALogger.d("MiniGameToolbarAnim", "entranceVisionInfo visionType is REQUEST");
                long id = 0;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
                    id = value.getId();
                }
                String str3 = c2500909kK.LIZIZ;
                if (str3.length() == 0) {
                    str3 = c2500909kK.LJFF;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("runConfigIconAnim appId: ");
                sb.append(str3);
                sb.append(", roomId: ");
                sb.append(id);
                ALogger.d("MiniGameToolbarAnim", StringBuilderCache.release(sb));
                DisposableKt.bind(((AudienceGameNetApi) LiveClient.get().getService(AudienceGameNetApi.class)).getEntranceVision(str3, id).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 521), 234), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 522), 234)), this.e);
                return;
            }
            ALogger.d("MiniGameToolbarAnim", "entranceVisionInfo is unknown");
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.e.dispose();
    }

    public static void LIZ(MiniGameToolbarBehavior miniGameToolbarBehavior, View view) {
        String simpleName;
        InterfaceC1460840o0d controlService;
        miniGameToolbarBehavior.getClass();
        RxBus.LIZJ().LIZ(new C1859907Ac("from_toolbar"));
        DataCenter dataCenter = miniGameToolbarBehavior.b;
        if (dataCenter != null && Intrinsics.areEqual(dataCenter.get("revenue_interact", (String) Boolean.FALSE), Boolean.TRUE)) {
            HashMap<String, String> map = new HashMap<>();
            map.put("user_type", "user");
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null && (controlService = iLinkServiceExternal.getControlService()) != null) {
                controlService.LIZ("livesdk_cohost_game_operate_icon_click", map);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(miniGameToolbarBehavior.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.beh.MiniGameToolbarBehavior", "com_bytedance_android_live_broadcastgame_opengame_behavior_MiniGameToolbarBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1460840o0d controlService;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.b = dataCenter;
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk8);
        HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk2);
        this.c = hSImageView;
        this.d = hSImageView2;
        Pair pair = TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f086a78), C1467560oBT.LIZIZ(XplayScene.Video, false, false));
        int iIntValue = ((Number) pair.getFirst()).intValue();
        String str = (String) pair.getSecond();
        if (str != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
            LiveImageUtils.loadImage(hSImageView, str);
        } else if (hSImageView != null) {
            hSImageView.setActualImageResource(iIntValue);
        }
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk7);
        if (((Boolean) dataCenter.get("revenue_interact", (String) Boolean.FALSE)).booleanValue()) {
            HashMap<String, String> map = new HashMap<>();
            map.put("user_type", "user");
            ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
            if (iLinkServiceExternal != null && (controlService = iLinkServiceExternal.getControlService()) != null) {
                controlService.LIZ("livesdk_cohost_game_operate_icon_show", map);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(HSImageView hSImageView, String str, Function0 function0) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = function0;
        if (hSImageView != null) {
            hSImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f086a78);
            hSImageView.getHierarchy().setFailureImage(R.drawable.__res_0x7f086a78);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(str);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(false);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setImageOriginListener(new ImageOriginListener() { // from class: com.bytedance.android.live.broadcastgame.opengame.behavior.MiniGameToolbarBehavior$runEnterAnimation$2
                @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
                public final void onImageLoaded(String str2, int i, boolean z) {
                    if (new SSettingKey<Boolean>() { // from class: X.0OlE
                        {
                            Boolean bool = Boolean.TRUE;
                        }
                    }.getValue().booleanValue()) {
                        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS861S0100000_30(this.LIZ, 339));
                        return;
                    }
                    HSImageView hSImageView2 = this.LIZ.c;
                    if (hSImageView2 == null) {
                        return;
                    }
                    hSImageView2.setVisibility(8);
                }
            });
            pipelineDraweeControllerBuilder.setControllerListener(new C07LQ(new ALambdaS835S0100000_4(objectRef, (Ref.ObjectRef<Dialog>) 35), AFLambdaS328S0000000_30.get$arr$(CameraPositionSearchWaitTime.DEFAULT), AFLambdaS328S0000000_30.get$arr$(201), AFLambdaS417S0000000_4.get$arr$(4), true));
            hSImageView.setController(pipelineDraweeControllerBuilder.build());
        }
    }
}
