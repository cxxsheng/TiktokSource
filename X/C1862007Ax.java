package X;

import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS174S0000000_3;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS102S0000000_3;
import Y.AObjectS13S0000000_3;
import Y.AObjectS143S0100000_3;
import Y.AObjectS183S0200000_3;
import Y.ARunnableS342S0100000_3;
import Y.ARunnableS76S0300000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.data.RevPkState;
import com.bytedance.android.live.room.api.login.ILoginGuideService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.interact.GiftIcon;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleController;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.bubble.BubbleEnv;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.AudienceMoreShareGuider;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.ASSET_ANIM_ID_MAP;
import com.bytedance.android.livesdk.config.LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.skin.SkinHelper;
import com.bytedance.android.livesdk.utils.IDataCenterInject;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.07Ax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1862007Ax extends AbstractC18572079b {
    public final CompositeDisposable H0;
    public View I;

    /* renamed from: J, reason: collision with root package name */
    public LottieAnimationView f1242J;
    public TextView K;
    public boolean L;
    public String L0;
    public C1438100nPx M;
    public final float N;

    /* renamed from: O, reason: collision with root package name */
    public final float f1243O;
    public Disposable P;
    public final C07B5 P0;
    public boolean Q;
    public RevPkState R;
    public int S;
    public boolean T;
    public boolean U;
    public Disposable V;
    public final AObjectS143S0100000_3 V0;
    public SimpleDraweeView W;

    /* renamed from: X, reason: collision with root package name */
    public AudienceMoreShareGuider f1244X;

    /* renamed from: Y, reason: collision with root package name */
    public boolean f1245Y;
    public BubbleController Z;
    public final AObjectS143S0100000_3 b1;

    private void LJIJJ() {
        String str;
        HashMap map = new HashMap();
        if (this.l) {
            str = "anchor";
        } else {
            str = "user";
        }
        map.put("user_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_show_more_function_button", map, new Object[0]);
    }

    public final void LJIIZILJ() {
        C1438100nPx c1438100nPx = this.M;
        if (c1438100nPx != null && c1438100nPx.LJII()) {
            this.M.LIZLLL();
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.f;
            c04yg.getClass();
            RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
            if (roomContextLIZ != null) {
                roomContextLIZ.bn1().LIZ(new AObjectS102S0000000_3(3));
            }
        }
    }

    public final void LJIJ() {
        if (this.W == null) {
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(OfflineImageUtils.getWebpUri("/share/fansgroup/fast_share_end_animation.webp"));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C079U(this));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.W.getController());
        this.W.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public final void LJIILL() {
        C07BE c07be;
        if (SkinHelper.shouldChangeSkin(this.p, 8)) {
            this.f1242J.setImageResource(0);
            SkinHelper.renderView(8, this.p, this.I);
        }
        if (this.p != null && C1888807Lf.LIZIZ()) {
            SkinLoader skinLoaderLIZJ = C1888807Lf.LIZJ(24, this.p, true);
            ResKeyEnum resKeyEnum = ResKeyEnum.STATIC_ICON;
            C07B8 resKey = C07B7.LIZIZ(resKeyEnum);
            Intrinsics.checkNotNullParameter(resKey, "resKey");
            Map<String, C07BE> map = skinLoaderLIZJ.LIZ;
            if (map == null || (c07be = map.get(resKey.LIZ.getKey())) == null) {
                c07be = resKey.LIZIZ;
            }
            C07BF c07bfLIZ = SkinLoader.LIZ(c07be);
            if (c07bfLIZ != null && c07bfLIZ.LIZIZ() != null) {
                skinLoaderLIZJ.LIZJ(C07B7.LIZIZ(resKeyEnum), this.I, new C07BH() { // from class: X.07B4
                    @Override // X.C07BH
                    public final void LIZ(Disposable disposable) {
                    }

                    @Override // X.C07BH
                    public final void LIZIZ(SkinLoadResultType skinLoadResultType, String str) {
                        if (skinLoadResultType == SkinLoadResultType.START) {
                            this.LIZ.f1242J.setImageResource(0);
                        } else {
                            if (skinLoadResultType != SkinLoadResultType.ERROR) {
                                return;
                            }
                            C1862007Ax c1862007Ax = this.LIZ;
                            c1862007Ax.f1242J.setImageResource(c1862007Ax.LJIJI());
                        }
                    }
                });
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x008e A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIJI() {
        /*
            r6 = this;
            com.bytedance.android.livesdkapi.depend.model.live.Room r2 = r6.p
            boolean r0 = r6.l
            if (r0 != 0) goto L9e
            X.07B9 r0 = new com.bytedance.android.live.core.setting.SettingKey<java.lang.Boolean>() { // from class: X.07B9
                static {
                    /*
                        X.07B9 r0 = new X.07B9
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.07B9) X.07B9.LIZ X.07B9
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C07B9.<clinit>():void");
                }

                {
                    /*
                        r3 = this;
                        java.lang.String r2 = "是否允许更换更多按钮icon"
                        java.lang.Boolean r1 = java.lang.Boolean.TRUE
                        java.lang.String r0 = "live_share_in_more_panel_mode_change_more_icon"
                        r3.<init>(r0, r2, r1, r1)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C07B9.<init>():void");
                }
            }
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            if (r0 == 0) goto L9e
            if (r2 == 0) goto L9e
            com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData r0 = r2.toolbarData
            if (r0 == 0) goto L9e
            java.util.List r0 = r0.getToolbarDataList()
            if (r0 == 0) goto L9e
            java.util.Iterator r5 = r0.iterator()
        L29:
            boolean r0 = r5.hasNext()
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L45
            java.lang.Object r2 = r5.next()
            r0 = r2
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r0 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r0
            int r1 = r0.getId()
            r0 = 24
            if (r1 != r0) goto L29
        L40:
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r2 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r2
            if (r2 == 0) goto L9e
            goto L47
        L45:
            r2 = r4
            goto L40
        L47:
            com.google.gson.JsonParser r1 = X.C0E5W.LIZLLL     // Catch: java.lang.Exception -> L92
            java.lang.String r0 = r2.getExtraData()     // Catch: java.lang.Exception -> L92
            com.google.gson.JsonElement r0 = r1.parse(r0)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L9e
            com.google.gson.JsonObject r2 = r0.getAsJsonObject()     // Catch: java.lang.Exception -> L92
            if (r2 == 0) goto L9e
            java.lang.String r0 = "version"
            com.google.gson.JsonElement r0 = r2.get(r0)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L7a
            int r0 = r0.getAsInt()     // Catch: java.lang.Exception -> L92
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L92
        L69:
            java.lang.String r0 = "share_icon"
            com.google.gson.JsonElement r0 = r2.get(r0)     // Catch: java.lang.Exception -> L92
            if (r0 == 0) goto L7e
            int r0 = r0.getAsInt()     // Catch: java.lang.Exception -> L92
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L92
            goto L7e
        L7a:
            r1 = r4
            if (r2 == 0) goto L7e
            goto L69
        L7e:
            if (r1 == 0) goto L9e
            int r0 = r1.intValue()     // Catch: java.lang.Exception -> L92
            if (r0 != r3) goto L9e
            if (r4 == 0) goto L9e
            int r0 = r4.intValue()     // Catch: java.lang.Exception -> L92
            if (r0 != r3) goto L9e
            r0 = 2131259800(0x7f087198, float:1.8136482E38)
            return r0
        L92:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.ch.vie2.too.h.too26"
            java.lang.String r0 = "isMoreShareMode"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L9e:
            boolean r0 = r6.l
            if (r0 != 0) goto Lb4
            X.06yn r0 = X.C1826206yn.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lb4
            r0 = 2131248035(0x7f0843a3, float:1.811262E38)
            return r0
        Lb4:
            boolean r0 = r6.l
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = X.C1808706vy.LIZIZ(r0)
            if (r0 == 0) goto Lc4
            r0 = 2131257986(0x7f086a82, float:1.8132803E38)
            return r0
        Lc4:
            r0 = 2131257982(0x7f086a7e, float:1.8132795E38)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1862007Ax.LJIJI():int");
    }

    public final void LJIJJLI(boolean z) {
        if (((HashSet) this.b).contains(ToolbarButton.BROADCAST_GIFT)) {
            C1673506aA.LIZJ().LIZLLL(ToolbarButton.BROADCAST_GIFT, new C07BA(z, this.l));
        }
    }

    @Override // X.AbstractC18572079b, android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJIILLIIL(this, view);
        } else {
            OperateMonitor.onClick(view, C1862007Ax.class.getName());
            LJIILLIIL(this, view);
        }
    }

    public final void LJIILJJIL(ToolbarButton toolbarButton) {
        if (this.f1242J != null && this.W != null) {
            this.f1242J.setImageResource(toolbarButton.getBroadcastDrawableFolded());
            this.W.setBackgroundResource(R.drawable.__res_0x7f086565);
            AnimatorSet duration = AnimatorUtilsKt.scaleAnimatorOf(this.f1242J, 0.1f).setDuration(500L);
            duration.setStartDelay(1000L);
            TimonTransmit.android_animation_Animator_addListener(duration, new AnimatorListenerAdapter() { // from class: X.079V
                public DelegateAnimatorListener _d_p;
                public final /* synthetic */ long a = 500;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    this.b.f1242J.clearAnimation();
                    this.b.W.setBackgroundResource(0);
                    C1862007Ax c1862007Ax = this.b;
                    c1862007Ax.f1242J.setImageResource(c1862007Ax.LJIJI());
                    this.b.f1242J.removeAllAnimatorListeners();
                    AnimatorUtilsKt.scaleAnimatorOf(this.b.f1242J, 1.0f).setDuration(this.a).start();
                }
            });
            duration.start();
        }
    }

    public final void LJJ(IconBubbleCommand iconBubbleCommand) {
        if (RoomContext.xo1(this.f) != null && RoomContext.xo1(this.f).bn1().getValue() != null) {
            RoomContext.xo1(this.f).bn1().getValue().ZN0(iconBubbleCommand, iconBubbleCommand.LJIIIZ, new ToolbarBubble(this.k, this.I), new AObjectS13S0000000_3(0));
        }
    }

    public final void LJIL(Integer num) {
        if (this.f1242J == null) {
            return;
        }
        if (!((Boolean) this.f.get("data_more_dialog_is_show_interact_more", (String) Boolean.FALSE)).booleanValue()) {
            this.f1242J.setBackgroundResource(0);
            this.f1242J.setImageResource(LJIJI());
            LJIILL();
            return;
        }
        if (num.intValue() == 1) {
            long j = ASSET_ANIM_ID_MAP.INSTANCE.getValue().interactIcWaitingId;
            final LottieAnimationView lottieAnimationView = this.f1242J;
            final FragmentActivity fragmentActivity = (FragmentActivity) lottieAnimationView.getContext();
            ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager().Kg0(j, new C1580330r7M() { // from class: X.07BJ
                @Override // X.C1580330r7M
                public final String LIZIZ() {
                    return "PortraitToolbarMoreBehavior.loadLottie";
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void onFailed(Throwable th) {
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZLLL(long j2, final String str) {
                    super.LIZLLL(j2, str);
                    this.LIZJ.P = ((InterfaceC1419010mvA) Single.create(new SingleOnSubscribe() { // from class: X.0rkh
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter singleEmitter) throws Throwable {
                            String strLIZ;
                            C1603950rjS c1603950rjSLIZ = C1606720rnv.LIZ(str);
                            if (c1603950rjSLIZ != null) {
                                strLIZ = c1603950rjSLIZ.LIZ(C1606010rmm.LIZ);
                            } else {
                                strLIZ = null;
                            }
                            singleEmitter.onSuccess(new JSONObject(FileUtils.readFromFile(new File(strLIZ))));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(fragmentActivity))).LIZ(new AConsumerS117S0100000_30(lottieAnimationView, 487));
                }
            }, 2);
            this.f1242J.setBackgroundResource(R.drawable.__res_0x7f086565);
        } else if (num.intValue() == 2) {
            long j2 = ASSET_ANIM_ID_MAP.INSTANCE.getValue().interactIcCallingId;
            final LottieAnimationView lottieAnimationView2 = this.f1242J;
            final FragmentActivity fragmentActivity2 = (FragmentActivity) lottieAnimationView2.getContext();
            ((IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class)).getAssetsManager().Kg0(j2, new C1580330r7M() { // from class: X.07BJ
                @Override // X.C1580330r7M
                public final String LIZIZ() {
                    return "PortraitToolbarMoreBehavior.loadLottie";
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void onFailed(Throwable th) {
                }

                @Override // X.C1580330r7M, X.InterfaceC21212917t6
                public final void LIZLLL(long j22, final String str) {
                    super.LIZLLL(j22, str);
                    this.LIZJ.P = ((InterfaceC1419010mvA) Single.create(new SingleOnSubscribe() { // from class: X.0rkh
                        @Override // io.reactivex.SingleOnSubscribe
                        public final void subscribe(SingleEmitter singleEmitter) throws Throwable {
                            String strLIZ;
                            C1603950rjS c1603950rjSLIZ = C1606720rnv.LIZ(str);
                            if (c1603950rjSLIZ != null) {
                                strLIZ = c1603950rjSLIZ.LIZ(C1606010rmm.LIZ);
                            } else {
                                strLIZ = null;
                            }
                            singleEmitter.onSuccess(new JSONObject(FileUtils.readFromFile(new File(strLIZ))));
                        }
                    }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(fragmentActivity2))).LIZ(new AConsumerS117S0100000_30(lottieAnimationView2, 487));
                }
            }, 2);
            this.f1242J.setBackgroundResource(R.drawable.__res_0x7f086565);
        } else {
            Disposable disposable = this.P;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f1242J.clearAnimation();
            this.f1242J.setBackgroundResource(0);
            this.f1242J.setImageResource(LJIJI());
        }
        LJIILL();
    }

    @Override // X.AbstractC18572079b, X.AbstractC1799506uU, X.C078W
    public final void qd(AbstractC1128204Mr abstractC1128204Mr) {
        super.qd(abstractC1128204Mr);
        if ((abstractC1128204Mr instanceof C1797306u8) && this.j != null) {
            abstractC1128204Mr.getClass();
            LJIILIIL();
        }
        if (abstractC1128204Mr instanceof IconBubbleCommand) {
            Map<String, String> map = ((IconBubbleCommand) abstractC1128204Mr).LJIIIIZZ;
            if (map == null || map.isEmpty() || !"new_task".equals(map.get("from"))) {
                return;
            }
            String str = map.get("button");
            ToolbarButton toolbarButton = ToolbarButton.BROADCAST_SHARE;
            if (toolbarButton.name().equals(str)) {
                LJIILJJIL(toolbarButton);
            } else {
                ToolbarButton toolbarButton2 = ToolbarButton.BGM;
                if (toolbarButton2.name().equals(str)) {
                    LJIILJJIL(toolbarButton2);
                }
            }
        }
        if ((abstractC1128204Mr instanceof C07B3) && this.Z != null) {
            C07B3 c07b3 = (C07B3) abstractC1128204Mr;
            if (!C06KL.LIZJ(this.f)) {
                InterfaceC1865507Cg bubble = c07b3.LIZ;
                this.L0 = "null";
                BubbleController bubbleController = this.Z;
                bubbleController.getClass();
                Intrinsics.checkNotNullParameter(bubble, "bubble");
                if (!C07BK.LIZ()) {
                    List list = (List) bubbleController.LIZLLL.getValue();
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            if (((C07BD) it.next()).LIZ(bubble)) {
                                return;
                            }
                        }
                    }
                }
                AObjectS183S0200000_3 aObjectS183S0200000_3 = new AObjectS183S0200000_3(this, bubble, 4);
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenter = this.f;
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                if (roomContextLIZ != null) {
                    roomContextLIZ.bn1().LIZ(aObjectS183S0200000_3);
                }
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        super.LJIIIZ(kVData);
        if (kVData != null) {
            String key = kVData.getKey();
            key.getClass();
            switch (key.hashCode()) {
                case 170235087:
                    if (key.equals("data_more_dialog_is_show_interact_more")) {
                        LJIL((Integer) C0C7H.LJIIJ().LIZIZ);
                        break;
                    }
                    break;
                case 220810209:
                    if (key.equals("cmd_dismiss_apply_popup")) {
                        LJIIZILJ();
                        break;
                    }
                    break;
                case 774252942:
                    if (key.equals("cmd_apply_tips") && !LiveFlavorUtils.isDylite && this.I != null) {
                        String str = C1534205sn.LIZ;
                        C2359291HGy.LIZLLL().sendLog("livesdk_guest_connection_guide_show", new HashMap(), C274780Aj3.class, Room.class);
                        LJIIZILJ();
                        View viewInflate = LayoutInflater.from(this.f1242J.getContext()).inflate(R.layout.__res_0x7f0d42c6, (ViewGroup) null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewInflate, new ViewGroup.LayoutParams(-2, -2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.a2u), new ACListenerS40S0100000_2(this, 656));
                        C1438100nPx c1438100nPx = new C1438100nPx(this.f1242J.getContext());
                        c1438100nPx.d = viewInflate;
                        c1438100nPx.e = 0;
                        c1438100nPx.f6901m = 5L;
                        c1438100nPx.l = true;
                        c1438100nPx.b = new C1FXX() { // from class: X.07BB
                            @Override // X.C1FXX
                            public final void LIZ() {
                            }

                            @Override // X.C1FXX
                            public final void LIZJ() {
                            }

                            @Override // X.C1FXX
                            public final void LIZIZ() {
                                this.LIZ.LJIIZILJ();
                            }
                        };
                        c1438100nPx.LIZ();
                        this.M = c1438100nPx;
                        try {
                            TimonTransmit.android_view_View_post(this.I, new Runnable() { // from class: X.07B1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1862007Ax c1862007Ax = this.a;
                                    C1438100nPx c1438100nPx2 = c1862007Ax.M;
                                    if (c1438100nPx2 != null) {
                                        c1438100nPx2.LJIIIIZZ(c1862007Ax.I, 1, 0, C1621630sBy.LIZJ(c1862007Ax.N), C1621630sBy.LIZJ(this.a.f1243O));
                                    }
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.por9", "sapp1pop", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        this.f.lambda$put$1("cmd_send_show_apply_popup_success", Boolean.TRUE);
                        C04YG c04yg = RoomContext.R9;
                        DataCenter dataCenter = this.f;
                        c04yg.getClass();
                        RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                        if (roomContextLIZ != null) {
                            roomContextLIZ.bn1().LIZ(new AObjectS102S0000000_3(4));
                            break;
                        }
                    }
                    break;
                case 860779896:
                    if (key.equals("cmd_show_self_bubble_on_more")) {
                        LJJ((IconBubbleCommand) kVData.getData());
                        break;
                    }
                    break;
                case 1120089041:
                    if (key.equals("cmd_show_self_bubble_on_openplatform_behavior") && !this.l) {
                        LJJ((IconBubbleCommand) kVData.getData());
                        break;
                    }
                    break;
            }
        }
    }

    @Override // X.AbstractC18572079b, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        long giftId;
        ImageModel imageModel;
        TextView textView;
        if (iMessage instanceof C2454709cs) {
            if (this.p.getOwner().getSecret() != 1 && ((C2454709cs) iMessage).a.LIZLLL == 1 && !this.T && this.f1242J != null) {
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenter = this.f;
                long id = this.p.getId();
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(id, dataCenter);
                if (roomContextLIZ != null && roomContextLIZ.in1().getValue().LJJIII().LIZ == 10) {
                    return;
                }
                this.f1242J.setRepeatCount(0);
                this.f1242J.setAnimation("share/guide.json");
                this.f1242J.setBackgroundResource(R.drawable.__res_0x7f086565);
                this.f1242J.playAnimation();
                this.f1242J.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.079W
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        TextView textView2;
                        LottieAnimationView lottieAnimationView = this.a.f1242J;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.clearAnimation();
                            this.a.f1242J.setBackgroundResource(0);
                            C1862007Ax c1862007Ax = this.a;
                            c1862007Ax.f1242J.setImageResource(c1862007Ax.LJIJI());
                            this.a.f1242J.removeAllAnimatorListeners();
                        }
                        C1862007Ax c1862007Ax2 = this.a;
                        c1862007Ax2.Q = false;
                        if (c1862007Ax2.L && (textView2 = c1862007Ax2.K) != null) {
                            textView2.setText(R.string.__res_0x7f118f76);
                        }
                        this.a.LJIILIIL();
                    }
                });
                this.Q = true;
                if (this.L && (textView = this.K) != null) {
                    textView.setText(R.string.__res_0x7f11af33);
                }
                LJIIJ(8);
                C2359291HGy.LIZLLL().sendLog("livesdk_share_guide_show", Room.class);
                return;
            }
            return;
        }
        if (iMessage instanceof C07JJ) {
            C07JJ c07jj = (C07JJ) iMessage;
            if (C07C6.LIZIZ(this.l)) {
                this.h = c07jj.LJIILLIIL();
                PluginProperty<Long> pluginProperty = C07B0.LIZ;
                Long lValueOf = Long.valueOf(c07jj.LJIILLIIL());
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, lValueOf);
                GiftIcon giftIconLJIILJJIL = c07jj.LJIILJJIL();
                PluginProperty<Long> pluginProperty2 = C07B0.LIZIZ;
                if (giftIconLJIILJJIL != null) {
                    giftId = giftIconLJIILJJIL.getGiftId();
                } else {
                    giftId = -1;
                }
                Long lValueOf2 = Long.valueOf(giftId);
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, lValueOf2);
                PluginProperty<ImageModel> pluginProperty3 = C07B0.LIZJ;
                if (giftIconLJIILJJIL != null) {
                    imageModel = giftIconLJIILJJIL.getIcon();
                } else {
                    imageModel = new ImageModel();
                }
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, imageModel);
                PluginProperty<List<Long>> pluginProperty4 = C07B0.LIZLLL;
                List<Long> giftIds = c07jj.getGiftIds();
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, giftIds);
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                PluginProperty<Long> pluginProperty5 = C07B0.LJ;
                Long lValueOf3 = Long.valueOf(jCurrentTimeMillis);
                pluginProperty5.getClass();
                C289910BHu.LJ(pluginProperty5, lValueOf3);
                LJIJJLI(true);
                LJIILIIL();
                LJIJJ();
                return;
            }
            return;
        }
        super.onMessage(iMessage);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.07B5] */
    public C1862007Ax(Context context, DataCenter dataCenter) {
        super(context, dataCenter);
        this.N = 2.0f;
        this.f1243O = 5.0f;
        this.H0 = new CompositeDisposable();
        this.L0 = "null";
        this.P0 = new InterfaceC1698806eF<Integer>() { // from class: X.07B5
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Integer num) {
                Integer num2 = num;
                C1862007Ax c1862007Ax = this.a;
                if (c1862007Ax.f1242J != null) {
                    c1862007Ax.LJIL(num2);
                }
            }
        };
        this.V0 = new AObjectS143S0100000_3(this, 94);
        this.b1 = new AObjectS143S0100000_3(this, 95);
    }

    @Override // X.AbstractC18572079b, X.AbstractC1799506uU, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        super.j0(view, dataCenter);
        LJIIZILJ();
        C0C7H.LJIIJ().LJIIIZ(this.P0);
        this.f.removeObserver(this);
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null) {
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJIIIIZZ(this.V0);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LIZJ(this.b1);
        }
        AudienceMoreShareGuider audienceMoreShareGuider = this.f1244X;
        if (audienceMoreShareGuider != null) {
            audienceMoreShareGuider.LJI = false;
            audienceMoreShareGuider.LJ.clear();
        }
        Disposable disposable = this.P;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        if (this.f1242J != null && ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
            this.f1242J.removeAllAnimatorListeners();
        }
        BubbleController bubbleController = this.Z;
        if (bubbleController != null) {
            Iterator it = ((List) bubbleController.LIZJ.getValue()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1865607Ch) it.next()).onUnload();
            }
            bubbleController.LJ.clear();
            this.Z = null;
        }
        this.H0.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJIILLIIL(C1862007Ax c1862007Ax, View view) {
        TextView textView;
        AudienceMoreShareGuider audienceMoreShareGuider;
        C078W c078wLJIILIIL;
        c1862007Ax.getClass();
        ILoginGuideService iLoginGuideServiceIns = ILoginGuideService.CC.ins();
        C1803906vC c1803906vC = new C1803906vC(C1861407Ar.LIZJ);
        c1803906vC.LIZ("bubble_type", c1862007Ax.L0);
        String simpleName = null;
        if (!iLoginGuideServiceIns.intercept(new C1803806vB(c1803906vC))) {
            if (!c1862007Ax.l && (audienceMoreShareGuider = c1862007Ax.f1244X) != null && audienceMoreShareGuider.LJI) {
                if (c1862007Ax.f1244X != null) {
                    C078W c078wLJIILIIL2 = C1673506aA.LIZJ().LJIILIIL(ToolbarButton.SHARE);
                    C078V c078vLJFF = C1673506aA.LJFF();
                    if ((c078vLJFF instanceof C078V) && c078vLJFF != null) {
                        c078wLJIILIIL = c078vLJFF.LJIILIIL(ToolbarButton.SHARE);
                    } else {
                        c078wLJIILIIL = null;
                    }
                    if (c078wLJIILIIL2 != null) {
                        c078wLJIILIIL2.onClick(null);
                    } else if (c078wLJIILIIL != null) {
                        c078wLJIILIIL.onClick(null);
                    }
                }
            } else if (c1862007Ax.Q) {
                C06RT c06rtLIZJ = C1673506aA.LIZJ();
                if (c06rtLIZJ instanceof C078V) {
                    c06rtLIZJ.LJIIL(ExtendedToolbarButton.LIZ(ToolbarButton.SHARE)).onClick(null);
                    C2359291HGy.LIZLLL().sendLog("livesdk_share_guide_click", Room.class);
                }
            } else if (c1862007Ax.T) {
                C2359291HGy.LIZLLL().sendLog("livesdk_live_quickshareicon_click");
                C06RT c06rtLIZJ2 = C1673506aA.LIZJ();
                if (c06rtLIZJ2 instanceof C078V) {
                    DataCenter dataCenter = c1862007Ax.f;
                    Boolean bool = Boolean.TRUE;
                    dataCenter.lambda$put$1("data_is_fans_group_share", bool);
                    C078W c078wLJIIL = c06rtLIZJ2.LJIIL(ExtendedToolbarButton.LIZ(ToolbarButton.SHARE));
                    if (c078wLJIIL != null) {
                        c078wLJIIL.onClick(null);
                    } else {
                        ALogger.d("PortraitToolbarMoreBehavior", "fans_group_share_behavior_is_null");
                    }
                    PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_FANS_GROUP_SHARE_BUBBLE_IS_EVER_CLICKED;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                    SimpleDraweeView simpleDraweeView = c1862007Ax.W;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(8);
                    }
                    LottieAnimationView lottieAnimationView = c1862007Ax.f1242J;
                    if (lottieAnimationView != null) {
                        lottieAnimationView.setVisibility(0);
                    }
                    c1862007Ax.LJIIJ(0);
                    Disposable disposable = c1862007Ax.V;
                    if (disposable != null) {
                        disposable.dispose();
                        c1862007Ax.V = null;
                    }
                    c1862007Ax.V = Observable.timer(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(c1862007Ax, 411), new AConsumerS174S0000000_3(20));
                    c1862007Ax.T = false;
                    if (c1862007Ax.L && (textView = c1862007Ax.K) != null) {
                        textView.setText(R.string.__res_0x7f118f76);
                    }
                }
            } else {
                if (c1862007Ax.g == null) {
                    C1862207Az c1862207Az = new C1862207Az(c1862007Ax.k, ((Boolean) c1862007Ax.f.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue(), false);
                    c1862207Az.LIZLLL = c1862007Ax.e;
                    List<ToolbarButton> stableAreaStateConfigList = c1862007Ax.c;
                    Intrinsics.checkNotNullParameter(stableAreaStateConfigList, "stableAreaStateConfigList");
                    c1862207Az.LJ = stableAreaStateConfigList;
                    List<ToolbarButton> interactConfigList = c1862007Ax.d;
                    Intrinsics.checkNotNullParameter(interactConfigList, "interactConfigList");
                    c1862207Az.LJFF = interactConfigList;
                    Dialog dialogLIZ = c1862207Az.LIZ();
                    c1862007Ax.g = dialogLIZ;
                    ((IDataCenterInject) dialogLIZ).setDataCenter(c1862007Ax.f);
                }
                super.onClick(view);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1862007Ax.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.por9", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_PortraitToolbarMoreBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC18572079b, X.AbstractC1799506uU, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        View view2;
        super.LLLLLLIL(view, dataCenter);
        this.S = 0;
        boolean zBooleanValue = ((Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue();
        if (C07C6.LIZIZ(zBooleanValue)) {
            long jLongValue = C07B0.LIZ.LIZ().longValue();
            this.h = jLongValue;
            if (jLongValue >= 0) {
                LJIJJLI(true);
                LJIJJ();
            } else {
                LJIJJLI(false);
            }
        }
        if (C07C6.LIZIZ(zBooleanValue)) {
            long jLongValue2 = C07B0.LJ.LIZ().longValue();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (jLongValue2 > 0 && jCurrentTimeMillis - jLongValue2 >= 604800 && this.h >= 0) {
                PluginProperty<Long> pluginProperty = C07B0.LIZ;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, -1L);
            }
        }
        C1862207Az c1862207Az = new C1862207Az(this.k, zBooleanValue, false);
        c1862207Az.LIZLLL = this.e;
        List<ToolbarButton> stableAreaStateConfigList = this.c;
        Intrinsics.checkNotNullParameter(stableAreaStateConfigList, "stableAreaStateConfigList");
        c1862207Az.LJ = stableAreaStateConfigList;
        List<ToolbarButton> interactConfigList = this.d;
        Intrinsics.checkNotNullParameter(interactConfigList, "interactConfigList");
        c1862207Az.LJFF = interactConfigList;
        Dialog dialogLIZ = c1862207Az.LIZ();
        this.g = dialogLIZ;
        ((IDataCenterInject) dialogLIZ).setDataCenter(this.f);
        this.I = view;
        this.f1242J = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rk6);
        this.W = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rk7);
        LJIILL();
        if (!zBooleanValue && C1789106so.LIZIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rkr);
            if (this.f1242J != null && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ARunnableS76S0300000_3(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, dataCenter, 5));
            }
        }
        C0C7H.LJIIJ().LJI(this.P0);
        this.f.observe("cmd_apply_tips", this);
        this.f.observe("cmd_dismiss_apply_popup", this);
        this.f.observe("data_more_dialog_is_show_interact_more", this);
        this.f.observe("cmd_show_self_bubble_on_more", this);
        IMessageManager iMessageManager = (IMessageManager) this.f.get("data_message_manager");
        if (iMessageManager != null && zBooleanValue) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_BOOST_MESSAGE.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.GIFT_CYCLE_RELEASE_MESSAGE.getIntType(), this);
        }
        if (((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal() != null) {
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LJI(this.V0);
            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getPkServiceExternal().LIZLLL(this.b1);
        }
        if (!zBooleanValue) {
            dataCenter.observe("cmd_show_self_bubble_on_openplatform_behavior", this);
        }
        boolean zBooleanValue2 = LIVE_ANCHOR_NEW_TOOLBAR_UI_OPT.INSTANCE.getValue().booleanValue();
        this.L = zBooleanValue2;
        if (zBooleanValue2 && (view2 = this.I) != null) {
            this.K = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0ty_res_0x7f0aae99);
        }
        BubbleController bubbleController = new BubbleController(new BubbleEnv(RoomContext.R9.LIZIZ(dataCenter), dataCenter));
        this.Z = bubbleController;
        bubbleController.LIZIZ();
        TimonTransmit.android_view_View_post(this.I, new ARunnableS342S0100000_3(this, 36));
    }
}
