package X;

import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.utils.image.ImageTag;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.message.model.OpenPlatformCardMessage;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdk.utils.DouPlusUtil;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.fresco.animation.drawable.BaseAnimationListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0oGG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470530oGG implements C078W {
    public final Context a;
    public final String b;
    public Room c;
    public DataCenter d;
    public IMessageManager e;
    public HSImageView f;
    public Disposable g;
    public HSImageView h;
    public HSImageView i;
    public Disposable j;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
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

    public C1470530oGG(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "ToolbarOpenPlatformMiniAppBehavior";
        new OpenPlatformCardMessage();
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        HSImageView hSImageView = this.h;
        if (hSImageView != null) {
            TimonTransmit.android_view_View_post(hSImageView, new Runnable() { // from class: X.0mpK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).recordSnowFlakeShown();
                }
            });
        }
        ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).onSnowFlakeShow(c1888507Lc);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1470530oGG.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (command instanceof C07BP) {
            Object obj = ((C07BP) command).LIZ;
            if (obj instanceof OpenPlatformCardMessage) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.OpenPlatformCardMessage");
            }
        }
    }

    @Override // X.C078W
    public final void onHide(boolean z) {
        DraweeController controller;
        Animatable animatable;
        DraweeController controller2;
        Animatable animatable2;
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
        ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).onSnowFlakeHide(z);
        ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).deleteMiniAppMountInfo();
        HSImageView hSImageView = this.f;
        if (hSImageView != null && (controller2 = hSImageView.getController()) != null && (animatable2 = controller2.getAnimatable()) != null) {
            animatable2.stop();
        }
        HSImageView hSImageView2 = this.i;
        if (hSImageView2 != null && (controller = hSImageView2.getController()) != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).setAudienceMiniAppReady(false);
        Disposable disposable = this.j;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.g;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static void LIZ(C1470530oGG c1470530oGG, View v) throws JSONException {
        Room room;
        String idString;
        Map<String, String> mapLJFF;
        IUser iUserAuthor;
        c1470530oGG.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        Context context = c1470530oGG.a;
        Long lValueOf = null;
        if ((context instanceof FragmentActivity) && context != null) {
            if ((DouPlusUtil.LIZJ(c1470530oGG.d) || DouPlusUtil.LIZLLL(c1470530oGG.d)) && (room = c1470530oGG.c) != null && room.author() != null) {
                JSONObject jSONObject = new JSONObject();
                Room room2 = c1470530oGG.c;
                if (room2 != null && (iUserAuthor = room2.author()) != null) {
                    idString = iUserAuthor.getIdString();
                } else {
                    idString = null;
                }
                jSONObject.put("anchor_id", String.valueOf(idString));
                Room room3 = c1470530oGG.c;
                if (room3 != null) {
                    lValueOf = Long.valueOf(room3.getId());
                }
                jSONObject.put("room_id", String.valueOf(lValueOf));
                if (DouPlusUtil.LIZJ(c1470530oGG.d)) {
                    mapLJFF = DouPlusUtil.LJ(c1470530oGG.d);
                } else {
                    mapLJFF = DouPlusUtil.LJFF(c1470530oGG.d);
                }
                Intrinsics.checkNotNull(mapLJFF);
                ILiveDouPlusService iLiveDouPlusService = (ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class);
                Mob.Extra extraObtain = Mob.Extra.obtain();
                extraObtain.put("refer", "link");
                extraObtain.putAdExtra(jSONObject);
                extraObtain.putAll(mapLJFF);
                iLiveDouPlusService.logEvent(true, "live_ad", "applet_click", extraObtain.map());
            }
            ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).reportMpLiveLinkClick();
            ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).openSnowFlake();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c1470530oGG.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.ToolbarOpenPlatformMiniAppBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarOpenPlatformMiniAppBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        int i;
        boolean z;
        InterfaceC1162704Zy interfaceC1162704Zy;
        Observable observableOnValueChanged;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk7);
        this.h = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk8);
        C07NY c07ny = C07NY.LIZ;
        if (c07ny.getValue().booleanValue()) {
            i = R.drawable.__res_0x7f0843a2;
        } else {
            i = R.drawable.__res_0x7f086a76;
        }
        InterfaceC1470560oGJ openPlatformImageLoader = ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).getOpenPlatformImageLoader();
        if (openPlatformImageLoader != null) {
            openPlatformImageLoader.LIZIZ(this.h, i, new C1471890oIS(ImageTag.SNOW_FLAKE, null, false, false, 30));
        }
        this.i = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk0);
        if (c07ny.getValue().booleanValue()) {
            HSImageView hSImageView = this.i;
            if (hSImageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(hSImageView);
            }
            HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sk1);
            this.i = hSImageView2;
            if (hSImageView2 != null) {
                UtilityKotlinExtentionsKt.LJIL(hSImageView2);
            }
        }
        String strLJII = C1470200oFj.LIZ.getValue().LJII();
        if (C1470190oFi.LIZIZ() && strLJII != null && strLJII.length() != 0) {
            z = true;
        } else {
            z = false;
        }
        Disposable disposableSubscribe = null;
        if (z && strLJII != null) {
            HSImageView hSImageView3 = this.i;
            if (hSImageView3 != null && (hierarchy = hSImageView3.getHierarchy()) != null) {
                hierarchy.setFadeDuration(0);
            }
            InterfaceC1470560oGJ openPlatformImageLoader2 = ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).getOpenPlatformImageLoader();
            if (openPlatformImageLoader2 != null) {
                openPlatformImageLoader2.LIZ(this.i, strLJII, new C1471890oIS(ImageTag.SPREAD_FLOWERS, new BaseControllerListener<ImageInfo>() { // from class: X.0oGI
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                        HSImageView hSImageView4 = this.LIZ.h;
                        if (hSImageView4 != null) {
                            hSImageView4.setVisibility(8);
                        }
                    }
                }, false, true, 10));
            }
        }
        C1808706vy.LIZ(this.h);
        C1808706vy.LIZ(view);
        Room room = (Room) dataCenter.get("data_room", (String) null);
        this.c = room;
        this.d = dataCenter;
        if (SkinHelper.shouldChangeSkin(room, 6)) {
            SkinHelper.renderView(6, this.c, null);
        }
        this.e = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).setAudienceMiniAppReady(true);
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162704Zy = (InterfaceC1162704Zy) c1469760oF1LIZ.i.LIZ(c1469760oF1LIZ, C1469760oF1.k[3])) != null && (observableOnValueChanged = interfaceC1162704Zy.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1085), 490));
        }
        this.j = disposableSubscribe;
    }

    public static void LIZJ(C1470530oGG c1470530oGG, final Animatable animatable, final Function0 function0, final Function0 function02) {
        c1470530oGG.getClass();
        if (animatable instanceof AnimatedDrawable2) {
            final Function2 function2 = null;
            ((AnimatedDrawable2) animatable).setAnimationListener(new BaseAnimationListener() { // from class: X.06wn
                public int a = -1;

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStart(AnimatedDrawable2 drawable2) {
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    Function0<Unit> function03 = function0;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationStop(AnimatedDrawable2 drawable2) {
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    Function0<Unit> function03 = function02;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // com.facebook.fresco.animation.drawable.BaseAnimationListener, com.facebook.fresco.animation.drawable.AnimationListener
                public final void onAnimationFrame(AnimatedDrawable2 drawable2, int i) {
                    Intrinsics.checkNotNullParameter(drawable2, "drawable2");
                    if (i < this.a) {
                        ((AnimatedDrawable2) animatable).stop();
                    }
                    Function2<Integer, Integer, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(Integer.valueOf(i), Integer.valueOf(drawable2.getFrameCount()));
                    }
                    this.a = i;
                }
            });
        }
    }

    public final void LIZIZ(ImageTag imageTag, HSImageView hSImageView, String str, final Function2<? super ImageInfo, ? super Animatable, Boolean> function2, final Function0<Unit> function0, final Function0<Unit> function02) {
        InterfaceC1470560oGJ openPlatformImageLoader;
        if (hSImageView != null && (openPlatformImageLoader = ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).getOpenPlatformImageLoader()) != null) {
            openPlatformImageLoader.LIZ(hSImageView, str, new C1471890oIS(imageTag, new BaseControllerListener<ImageInfo>() { // from class: X.0oGH
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str2, Throwable th) {
                    Function0<Unit> function03 = function02;
                    if (function03 != null) {
                        function03.invoke();
                    }
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                    boolean zBooleanValue;
                    Function2<ImageInfo, Animatable, Boolean> function22 = function2;
                    if (function22 != null) {
                        zBooleanValue = function22.invoke(obj, animatable).booleanValue();
                    } else {
                        zBooleanValue = true;
                    }
                    C1470530oGG.LIZJ(this, animatable, function0, function02);
                    if (zBooleanValue && animatable != null) {
                        animatable.start();
                    }
                }
            }, true, true, 2));
        }
    }
}
