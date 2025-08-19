package com.bytedance.android.livesdk.interactivity.item;

import X.C06R7;
import X.C0BVU;
import X.C0BVX;
import X.C0XNL;
import X.C1430760nE7;
import X.C1578470r4M;
import X.C2359291HGy;
import X.C2443509b4;
import X.C2503909ko;
import X.C289910BHu;
import X.C941030aUE;
import Y.ACListenerS5S0300000_3;
import Y.AConsumerS94S0100000_6;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.api.MarkUserApi;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MarkUserItem extends C0BVX {
    public final RoomContext LJ;
    public LiveSwitchButton LJFF;
    public ImageView LJI;
    public TextView LJII;
    public boolean LJIIIIZZ;
    public final String LJIIIZ;
    public int LJIIJ;
    public boolean LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public final String LJIILJJIL;
    public final PluginProperty<Boolean> LJIILL;
    public final Long LJIILLIIL;
    public final long LJIIZILJ;
    public CompositeDisposable LJIJ;

    @Override // X.C0BVX
    public final int LJ() {
        return R.layout.__res_0x7f0d407d;
    }

    public final void LJFF() {
        Long clickInterval = this.LJIILLIIL;
        Intrinsics.checkNotNullExpressionValue(clickInterval, "clickInterval");
        Observable<Long> observableTimer = Observable.timer(clickInterval.longValue(), TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
        RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 573), 337)), this.LJIJ);
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void onDestroyView() {
        String str;
        IBaseLiveMessage iBaseLiveMessage;
        IBaseUser userInMessage;
        String idString;
        IPublicScreenMessage iPublicScreenMessage;
        CompositeDisposable compositeDisposable = this.LJIJ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.LJIJ = null;
        if (this.LJIIIIZZ) {
            str = "on";
        } else {
            str = "off";
        }
        this.LJIILIIL = str;
        if (this.LJIIJJI) {
            C1578470r4M c1578470r4M = this.LIZJ;
            if (c1578470r4M != null) {
                iBaseLiveMessage = c1578470r4M.LIZ;
            } else {
                iBaseLiveMessage = null;
            }
            if ((iBaseLiveMessage instanceof IPublicScreenMessage) && (iPublicScreenMessage = (IPublicScreenMessage) iBaseLiveMessage) != null) {
                userInMessage = iPublicScreenMessage.getUserInMessage();
            } else {
                userInMessage = null;
            }
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("status_before", this.LJIIL);
            pairArr[1] = TuplesKt.to("status_after", this.LJIILIIL);
            pairArr[2] = TuplesKt.to("page_from", "comment_operate_panel");
            if (userInMessage != null) {
                idString = userInMessage.getIdString();
            } else {
                idString = null;
            }
            pairArr[3] = TuplesKt.to("user_id", idString);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_tag_priority_display_user_click", MapsKt__MapsKt.mapOf(pairArr), Room.class);
        }
        this.LIZIZ = null;
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void onClick(View view) {
        TextView textView = this.LJII;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIJI(textView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MarkUserItem(RoomContext roomContext) {
        super(PanelItemSymbol.MARK_USER);
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LJ = roomContext;
        this.LJIIIZ = new SettingKey<String>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PS_PANEL_MARK_USER_TIP_SCHEMA
        }.getValue();
        this.LJIIL = "off";
        this.LJIILIIL = "off";
        this.LJIILJJIL = new SettingKey<String>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PS_PANEL_MARK_USER_BUBBLE_TEXT
        }.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mark_user_bubble_");
        sb.append(roomContext.getUser().getValue().getIdString());
        this.LJIILL = new PluginProperty<>(StringBuilderCache.release(sb), Boolean.FALSE);
        this.LJIILLIIL = new SettingKey<Long>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_MARK_USER_BUTTON_CLICK_INTERVAL
            {
                Long.valueOf(PageSessionHandleDelay.DEFAULT);
            }
        }.getValue();
        this.LJIIZILJ = 5000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0099  */
    @Override // X.InterfaceC300900Bk5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(X.C1578470r4M r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.LJ
            X.04Zt r0 = r0.getRoom()
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus r0 = r0.getRoomAuthStatus()
            r3 = 1
            if (r0 == 0) goto La1
            boolean r0 = r0.isEnableMarkUser()
            if (r0 != r3) goto La1
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.LJ
            X.06eo r0 = r0.isAnchor()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto La1
            r4 = 1
        L31:
            com.bytedance.android.live.base.model.message.IBaseLiveMessage r2 = r6.LIZ
            boolean r0 = r2 instanceof com.bytedance.android.live.base.model.message.IPublicScreenMessage
            r1 = 0
            if (r0 == 0) goto L9f
            com.bytedance.android.live.base.model.message.IPublicScreenMessage r2 = (com.bytedance.android.live.base.model.message.IPublicScreenMessage) r2
            if (r2 == 0) goto L9f
            com.bytedance.android.live.base.model.user.IBaseUser r2 = r2.getUserInMessage()
        L40:
            boolean r0 = r2 instanceof com.bytedance.android.live.base.model.user.User
            if (r0 == 0) goto L9d
            com.bytedance.android.live.base.model.user.User r2 = (com.bytedance.android.live.base.model.user.User) r2
        L46:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            if (r0 == 0) goto L5c
            X.0oe3 r0 = r0.user()
            if (r0 == 0) goto L5c
            java.lang.String r1 = r0.getCurrentUserIdStr()
            if (r1 != 0) goto L5e
        L5c:
            java.lang.String r1 = "0"
        L5e:
            if (r2 == 0) goto L9b
            boolean r0 = r2.isMysteryMan()
            if (r0 != 0) goto L9b
            java.lang.String r0 = r2.getIdString()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L9b
            r2 = 1
        L71:
            com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r6.LIZ
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.ICommonChatMessage
            if (r0 == 0) goto L99
            com.bytedance.android.live.base.model.message.ICommonChatMessage r1 = (com.bytedance.android.live.base.model.message.ICommonChatMessage) r1
            if (r1 == 0) goto L99
            boolean r0 = r1.isFromOtherIntercomRoom()
            if (r0 != r3) goto L99
            com.bytedance.android.live.base.model.message.IBaseLiveMessage r1 = r6.LIZ
            boolean r0 = r1 instanceof com.bytedance.android.live.base.model.message.ICommonChatMessage
            if (r0 == 0) goto L99
            com.bytedance.android.live.base.model.message.ICommonChatMessage r1 = (com.bytedance.android.live.base.model.message.ICommonChatMessage) r1
            if (r1 == 0) goto L99
            boolean r0 = r1.intercomHideUserCard()
            if (r0 != r3) goto L99
            r0 = 0
        L92:
            if (r4 == 0) goto La3
            if (r2 == 0) goto La3
            if (r0 == 0) goto La3
            return r3
        L99:
            r0 = 1
            goto L92
        L9b:
            r2 = 0
            goto L71
        L9d:
            r2 = r1
            goto L46
        L9f:
            r2 = r1
            goto L40
        La1:
            r4 = 0
            goto L31
        La3:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.item.MarkUserItem.LIZJ(X.0r4M):boolean");
    }

    @Override // X.C0BVX, X.InterfaceC300900Bk5
    public final void LIZIZ(C1578470r4M event, C06R7 bridge) {
        ImageView imageView;
        LiveSwitchButton liveSwitchButton;
        TextView textView;
        final IBaseUser userInMessage;
        String idString;
        Observable<C941030aUE<C2443509b4>> observableObserveOn;
        Disposable disposableSubscribe;
        IPublicScreenMessage iPublicScreenMessage;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        super.LIZIZ(event, bridge);
        View view = getView(event.LIZIZ);
        String idString2 = null;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qid);
        } else {
            imageView = null;
        }
        this.LJI = imageView;
        View view2 = getView(event.LIZIZ);
        if (view2 != null) {
            liveSwitchButton = (LiveSwitchButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ckj);
        } else {
            liveSwitchButton = null;
        }
        this.LJFF = liveSwitchButton;
        View view3 = getView(event.LIZIZ);
        if (view3 != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._0k0_res_0x7f0aad20);
        } else {
            textView = null;
        }
        this.LJII = textView;
        IBaseLiveMessage iBaseLiveMessage = event.LIZ;
        if ((iBaseLiveMessage instanceof IPublicScreenMessage) && (iPublicScreenMessage = (IPublicScreenMessage) iBaseLiveMessage) != null) {
            userInMessage = iPublicScreenMessage.getUserInMessage();
        } else {
            userInMessage = null;
        }
        this.LJIJ = new CompositeDisposable();
        Boolean boolLIZ = this.LJIILL.LIZ();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(boolLIZ, bool)) {
            TextView textView2 = this.LJII;
            if (textView2 != null) {
                textView2.setText(this.LJIILJJIL);
            }
            TextView textView3 = this.LJII;
            if (textView3 != null) {
                UtilityKotlinExtentionsKt.LJIL(textView3);
            }
            Observable<Long> observableTimer = Observable.timer(this.LJIIZILJ, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS887S0100000_3(this, 791), 337)), this.LJIJ);
            PluginProperty<Boolean> pluginProperty = this.LJIILL;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_tag_priority_display_user_bubble_show", Room.class);
        } else {
            TextView textView4 = this.LJII;
            if (textView4 != null) {
                UtilityKotlinExtentionsKt.LJIJI(textView4);
            }
        }
        MarkUserApi.LIZ.getClass();
        MarkUserApi markUserApi = (MarkUserApi) LiveClient.get().getService(MarkUserApi.class);
        if (markUserApi != null) {
            if (userInMessage != null) {
                idString2 = userInMessage.getIdString();
            }
            long j = KtExtFunsKt.parseLong(idString2);
            if (userInMessage == null || (idString = userInMessage.getIdString()) == null) {
                idString = "";
            }
            Observable<C941030aUE<C2443509b4>> userMarked = markUserApi.getUserMarked(j, idString, "mark");
            if (userMarked != null && (observableObserveOn = userMarked.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 570), 337), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(228), 337))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.LJIJ);
            }
        }
        LiveSwitchButton liveSwitchButton2 = this.LJFF;
        if (liveSwitchButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveSwitchButton2, new View.OnClickListener() { // from class: com.bytedance.android.livesdk.interactivity.item.MarkUserItem$onShow$4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view4) {
                    ViewEventTracker.onViewClick(view4);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view4);
                    } else {
                        OperateMonitor.onClick(view4, MarkUserItem$onShow$4.class.getName());
                        LIZ(this, view4);
                    }
                }

                public static void LIZ(MarkUserItem$onShow$4 markUserItem$onShow$4, View view4) {
                    long j2;
                    String idString3;
                    String idString4;
                    Disposable disposableSubscribe2;
                    if (markUserItem$onShow$4.a.LJIIIIZZ) {
                        j2 = 2;
                    } else {
                        j2 = 1;
                    }
                    MarkUserApi.LIZ.getClass();
                    MarkUserApi markUserApi2 = (MarkUserApi) LiveClient.get().getService(MarkUserApi.class);
                    String simpleName = null;
                    if (markUserApi2 != null) {
                        IBaseUser iBaseUser = userInMessage;
                        if (iBaseUser != null) {
                            idString3 = iBaseUser.getIdString();
                        } else {
                            idString3 = null;
                        }
                        long j3 = KtExtFunsKt.parseLong(idString3);
                        IBaseUser iBaseUser2 = userInMessage;
                        if (iBaseUser2 == null || (idString4 = iBaseUser2.getIdString()) == null) {
                            idString4 = "";
                        }
                        Observable<C1430760nE7<C2503909ko, C0BVU>> observableMarkUser = markUserApi2.markUser(j3, idString4, j2);
                        if (observableMarkUser != null && (disposableSubscribe2 = observableMarkUser.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(markUserItem$onShow$4.a, 571), 337), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(markUserItem$onShow$4.a, 572), 337))) != null) {
                            RxUtilKt.LIZIZ(disposableSubscribe2, markUserItem$onShow$4.a.LJIJ);
                        }
                    }
                    TextView textView5 = markUserItem$onShow$4.a.LJII;
                    if (textView5 != null) {
                        UtilityKotlinExtentionsKt.LJIJI(textView5);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(markUserItem$onShow$4.toString());
                            sb.append(',');
                            if (view4 != null) {
                                simpleName = view4.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.int.it.MarkUserItem$onShow$4", "com_bytedance_android_livesdk_interactivity_item_MarkUserItem$onShow$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ImageView imageView2 = this.LJI;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS5S0300000_3(this, bridge, event, 9));
        }
    }
}
