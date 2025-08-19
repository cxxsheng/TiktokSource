package X;

import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoadResultType;
import com.bytedance.android.livesdk.chatroom.utils.SkinLoader;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChannelMemberManagerDialog;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.078z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18570078z implements C078W {
    public final DataCenter a;
    public final RoomContext b;
    public final InterfaceC1579000r5D c;
    public final boolean d;
    public View e;
    public final CompositeDisposable f;
    public DataCenter g;
    public C18570078z h;
    public boolean i;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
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
    public final boolean showRedDot() {
        return true;
    }

    @Override // X.C078W
    public final RedDot q() {
        return C1770006pj.LJIIIIZZ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C18570078z.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, command);
        if (ToolbarDynamicConfig.isRoomChannelDynamic() && !this.d && (command instanceof C1815506x4)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("move to more = ");
            C1815506x4 c1815506x4 = (C1815506x4) command;
            sb.append(c1815506x4.LIZ);
            ALogger.e("ToolbarRoomChannelBehavior", StringBuilderCache.release(sb));
            DataCenter dataCenter = this.g;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_room_channel_move_to_more", Boolean.valueOf(c1815506x4.LIZ));
            }
            if (c1815506x4.LIZ) {
                if (this.h == null) {
                    this.h = new C18570078z(this.a, this.b, this.c, true);
                }
                C1673506aA.LIZJ().LIZJ(this.h, ToolbarButton.ROOM_CHANNEL);
                return;
            }
            C1673506aA.LIZJ().LJFF(this.h, ToolbarButton.ROOM_CHANNEL);
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        if (ToolbarDynamicConfig.isRoomChannelDynamic() && c1888507Lc != null) {
            IImageModel iImageModel = c1888507Lc.LIZJ;
            if (C1673506aA.LJFF().LJIJJLI(ToolbarButton.ROOM_CHANNEL)) {
                if (C1888807Lf.LIZIZ() && !this.d) {
                    SkinLoader skinLoaderLIZLLL = C1888807Lf.LIZLLL(c1888507Lc);
                    View view = this.e;
                    if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon)) != null) {
                        ResKeyEnum resKeyEnum = ResKeyEnum.STATIC_ICON;
                        if (skinLoaderLIZLLL.LIZIZ(C07B7.LIZIZ(resKeyEnum)) != null) {
                            skinLoaderLIZLLL.LIZJ(C07B7.LIZ(resKeyEnum, Integer.valueOf(R.drawable.__res_0x7f086b64)), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new C07BH() { // from class: X.0791
                                @Override // X.C07BH
                                public final void LIZ(Disposable disposable) {
                                    RxUtilKt.LIZIZ(disposable, this.LIZ.f);
                                }

                                @Override // X.C07BH
                                public final void LIZIZ(SkinLoadResultType result, String str) {
                                    Intrinsics.checkNotNullParameter(result, "result");
                                }
                            });
                            return;
                        }
                    }
                }
                if (iImageModel == null) {
                    return;
                }
                Observable<Bitmap> observableLoadFirstAvailableImageBitmap = LiveImageUtils.loadFirstAvailableImageBitmap(iImageModel, C1621630sBy.LIZJ(38.0f), C1621630sBy.LIZJ(38.0f), false, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableLoadFirstAvailableImageBitmap.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3(this, 508), new Consumer() { // from class: X.078y
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        ALogger.e("ToolbarRoomChannelBehavior", "load remote img error");
                    }
                });
                if (disposableSubscribe == null) {
                    return;
                }
                RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            }
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        this.i = false;
        this.f.clear();
        this.e = null;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.e = view;
        this.g = dataCenter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility();
        }
        if (!this.i) {
            this.i = true;
            if (this.d) {
                str = "more";
            } else {
                str = "toolbar";
            }
            C1578730r4m.LIZIZ(str, false);
        }
        if (!this.d && Intrinsics.areEqual(LivePluginProperties.ROOM_CHANNEL_TOOLBAR_GUIDE_SHOWED.LIZ(), Boolean.FALSE)) {
            MainThreadPostUtils.LIZJ(new Runnable() { // from class: X.0790
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2;
                    Context context;
                    View view3;
                    InterfaceC1473450oKy<IconBubbleCommand> value;
                    C18570078z c18570078z = this.a;
                    c18570078z.getClass();
                    C04YG c04yg = RoomContext.R9;
                    DataCenter dataCenter2 = c18570078z.g;
                    c04yg.getClass();
                    RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter2);
                    if (roomContextLIZ != null && (view2 = c18570078z.e) != null && (context = view2.getContext()) != null && (view3 = c18570078z.e) != null && (value = roomContextLIZ.bn1().getValue()) != null) {
                        IconBubbleCommand.LJIILJJIL.getClass();
                        IconBubbleCommand iconBubbleCommandLIZ = IconBubbleCommand.Companion.LIZ("邀请朋友边看边聊");
                        value.cf0(iconBubbleCommandLIZ, iconBubbleCommandLIZ.LJIIIZ, new ToolbarBubble(context, view3), new ALambdaS834S0100000_3(c18570078z, 348));
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.ROOM_CHANNEL_TOOLBAR_GUIDE_SHOWED;
                        Boolean bool = Boolean.TRUE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                    }
                }
            }, 500L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C18570078z c18570078z, View view) {
        Context context;
        String str;
        Context context2;
        c18570078z.getClass();
        String simpleName = null;
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = AnonymousClass0792.LIZ().user();
            if (view != null) {
                context2 = view.getContext();
            } else {
                context2 = null;
            }
            interfaceC1485280oe3User.login(context2, MiddlewareLoginParams.builder().build()).subscribe(new LiveEmptyObserver());
        } else if (view != null && (context = view.getContext()) != null) {
            InterfaceC1579180r5V interfaceC1579180r5V = (InterfaceC1579180r5V) C1579790r6U.LIZIZ((AbstractC1443570nYm) c18570078z.c.x3().c);
            if (interfaceC1579180r5V != null) {
                DataCenter dataCenter = c18570078z.g;
                if (dataCenter != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ChannelMemberManagerDialog(context, dataCenter, c18570078z.b.getRoom().getValue().getId(), interfaceC1579180r5V, c18570078z.c));
                }
            } else {
                if (c18570078z.d) {
                    str = "more";
                } else {
                    str = "toolbar";
                }
                C1578720r4l c1578720r4l = new C1578720r4l(str);
                C1578620r4b.LIZ(context, c18570078z.b, c18570078z.c, new C1578630r4c(true, 200L, true, c1578720r4l), c18570078z.a).LIZJ(c18570078z.f);
                C1578730r4m.LIZ(c1578720r4l);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c18570078z.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.to.ChatChannelToolbarBehavior", "com_bytedance_android_livesdk_interactivity_chatchannel_toolbar_ChatChannelToolbarBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public C18570078z(DataCenter dataCenter, RoomContext roomContext, InterfaceC1579000r5D chatChannelManager, boolean z) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(chatChannelManager, "chatChannelManager");
        this.a = dataCenter;
        this.b = roomContext;
        this.c = chatChannelManager;
        this.d = z;
        this.f = new CompositeDisposable();
    }
}
