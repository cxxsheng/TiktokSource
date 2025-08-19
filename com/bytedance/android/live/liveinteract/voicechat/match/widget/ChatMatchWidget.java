package com.bytedance.android.live.liveinteract.voicechat.match.widget;

import X.C0C8C;
import X.C0C8G;
import X.C0CLA;
import X.C0Q6W;
import X.C1627510sLS;
import X.C183P;
import X.C183Q;
import X.C2278991E2c;
import X.C274780Aj3;
import X.C286760B5r;
import X.C302720Bn1;
import X.C302880BnH;
import X.C302900BnJ;
import X.C302910BnK;
import X.C302930BnM;
import X.C309430Bxq;
import X.C312800C7v;
import X.C312950C8k;
import X.C313820CBt;
import X.C668970Q5s;
import X.InterfaceC287240B7n;
import X.InterfaceC309940Byf;
import X.InterfaceC313400CAd;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.voicechat.match.view.ChatMatchDialog;
import com.bytedance.android.live.liveinteract.voicechat.match.viewmodel.ChatMatchViewModel;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.chatroom.bl.IMessageConstructHelper;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.ktvapi.KtvRoomUserLabel;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class ChatMatchWidget extends LiveWidget {
    public static String q = "pop_panel";
    public static boolean r;
    public final boolean a;
    public final C0C8C b;
    public ChatMatchViewModel c;
    public ChatMatchDialog d;
    public Disposable e;
    public IMessageManager f;
    public C2278991E2c g;
    public final CompositeDisposable h;
    public boolean i;
    public boolean j;
    public String k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C302930BnM f5972m;
    public String n;
    public boolean o;
    public final C312950C8k p;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog != null && chatMatchDialog.isShowing()) {
            chatMatchDialog.dismiss();
        }
    }

    public final void Jg() {
        ChatMatchViewModel chatMatchViewModel = this.c;
        if (chatMatchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            chatMatchViewModel = null;
        }
        chatMatchViewModel.release();
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog != null && chatMatchDialog.isShowing()) {
            chatMatchDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.l = Boolean.FALSE;
        C2278991E2c c2278991E2c = this.g;
        if (c2278991E2c != null) {
            c2278991E2c.LIZIZ();
        }
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog != null && chatMatchDialog.isShowing()) {
            this.i = true;
        }
        Jg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        super.onStop();
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog != null && chatMatchDialog.isShowing()) {
            chatMatchDialog.dismiss();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        C2278991E2c c2278991E2c;
        C286760B5r multiLinkPerfAbilityManager;
        super.onResume();
        this.l = Boolean.TRUE;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if ((iInteractService == null || (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) == null || multiLinkPerfAbilityManager.LIZ("multilink_shake_match")) && (c2278991E2c = this.g) != null) {
            c2278991E2c.LIZJ();
        }
        if (this.i) {
            this.i = false;
            ToastUtil.centerToast(R.string.__res_0x7f11968d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLLZIL() {
        /*
            r5 = this;
            boolean r0 = r5.o
            if (r0 != 0) goto L5
            return
        L5:
            r3 = 0
            r5.o = r3
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "match link success, isFirstMatch: "
            r1.append(r0)
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r4 = com.bytedance.android.live.core.setting.LiveInfraPluginProperties.LIVE_ROOM_FIRST_FAST_MATCH
            java.lang.Object r0 = r4.LIZ()
            r1.append(r0)
            java.lang.String r0 = " , current match type: "
            r1.append(r0)
            java.lang.String r0 = r5.n
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "ChatMatchWidget"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            java.lang.String r1 = r5.n
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L6e
            if (r1 == 0) goto L6e
            java.lang.Object r0 = r4.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6f
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            X.C289910BHu.LJ(r4, r0)
        L4a:
            r3 = 1
        L4b:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showToast "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            if (r3 == 0) goto L6e
            r3 = 0
            r0 = 158(0x9e, float:2.21E-43)
            kotlin.jvm.internal.AFLambdaS302S0000000_6 r2 = kotlin.jvm.internal.AFLambdaS302S0000000_6.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS302S0000000_6 r2 = (kotlin.jvm.internal.AFLambdaS302S0000000_6) r2
            r0 = 1000(0x3e8, double:4.94E-321)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIZILJ(r0, r3, r3, r2)
        L6e:
            return
        L6f:
            java.lang.String r1 = "shake"
            java.lang.String r0 = r5.n
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4b
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget.LLLLLLLZIL():void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        IInteractService iInteractService;
        C286760B5r multiLinkPerfAbilityManager;
        ALogger.d("ChatMatchWidget", "onDestroy");
        super.onDestroy();
        ChatMatchViewModel chatMatchViewModel = this.c;
        if (chatMatchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            chatMatchViewModel = null;
        }
        chatMatchViewModel.release();
        Disposable disposable = this.e;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("disposable");
            disposable = null;
        }
        disposable.dispose();
        this.h.clear();
        ChatMatchDialog chatMatchDialog = this.d;
        if (chatMatchDialog != null && chatMatchDialog.isShowing()) {
            chatMatchDialog.dismiss();
        }
        C2278991E2c c2278991E2c = this.g;
        if (c2278991E2c != null) {
            c2278991E2c.b = null;
            c2278991E2c.a = null;
        }
        String str = this.k;
        if (str != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(false)) != null) {
            multiLinkPerfAbilityManager.LIZLLL("multilink_shake_match", str);
        }
        this.k = null;
        if (C302910BnK.LIZ.getValue().booleanValue()) {
            this.widgetCallback = null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [X.0BnM] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        IMiddlewarePageFilter iMiddlewarePageFilter;
        final boolean zIsLogin;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        C286760B5r multiLinkPerfAbilityManager;
        InterfaceC313400CAd interfaceC313400CAdMw;
        ALogger.d("ChatMatchWidget", "onCreate");
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(new ALambdaS837S0100000_6(this, 132));
        this.c = (ChatMatchViewModel) pairLIZ.getFirst();
        this.e = (Disposable) pairLIZ.getSecond();
        C183Q.LIZ("ChatMatchWidget", (C1627510sLS) pairLIZ.getFirst());
        Object obj = this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.j = ((Boolean) obj).booleanValue();
        ChatMatchViewModel chatMatchViewModel = this.c;
        ChatMatchViewModel chatMatchViewModel2 = null;
        if (chatMatchViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            chatMatchViewModel = null;
        }
        chatMatchViewModel.v = this.j;
        ChatMatchViewModel chatMatchViewModel3 = this.c;
        if (chatMatchViewModel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            chatMatchViewModel3 = null;
        }
        chatMatchViewModel3.f.observeForever(new C302720Bn1(new ALambdaS890S0100000_6(this, 434)));
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            iMiddlewarePageFilter = (IMiddlewarePageFilter) filter;
        } else {
            iMiddlewarePageFilter = null;
        }
        String str = "";
        if (iMiddlewarePageFilter != null) {
            ChatMatchViewModel chatMatchViewModel4 = this.c;
            if (chatMatchViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                chatMatchViewModel4 = null;
            }
            if (!chatMatchViewModel4.n && !TextUtils.equals("draw", iMiddlewarePageFilter.getMap().get("action_type")) && (Intrinsics.areEqual(iMiddlewarePageFilter.getMatchAutoJoin(), "match") || Intrinsics.areEqual(iMiddlewarePageFilter.getMatchAutoJoin(), "shake") || Intrinsics.areEqual(iMiddlewarePageFilter.getMatchAutoJoin(), "connection_match_result"))) {
                ChatMatchViewModel chatMatchViewModel5 = this.c;
                if (chatMatchViewModel5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    chatMatchViewModel5 = null;
                }
                chatMatchViewModel5.n = true;
                C0C8G c0c8g = (C0C8G) this.b.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
                if (c0c8g != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
                    interfaceC313400CAdMw.LJIJJ(this.p, false);
                }
                if (C309430Bxq.LJJIJL()) {
                    InterfaceC309940Byf.o2.getClass();
                    InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
                    if (interfaceC309940ByfLIZ != null) {
                        LinkApplyType linkApplyType = LinkApplyType.MATCH;
                        C302900BnJ c302900BnJ = LinkMatchType.Companion;
                        String matchType = iMiddlewarePageFilter.getMatchType();
                        if (matchType == null) {
                            matchType = "";
                        }
                        c302900BnJ.getClass();
                        LinkMatchType linkMatchTypeLIZ = C302900BnJ.LIZ(matchType);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("chat_match_auto_apply__");
                        sb.append(iMiddlewarePageFilter.getMatchAutoJoin());
                        interfaceC309940ByfLIZ.s2(-1, 105, linkApplyType, linkMatchTypeLIZ, StringBuilderCache.release(sb));
                    }
                } else {
                    IVoiceChatGuestService.Companion.getClass();
                    if (C313820CBt.LIZ() != null) {
                        IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                        if (iVoiceChatGuestServiceLIZ != null) {
                            String strValueOf = String.valueOf(105);
                            int value = LinkApplyType.MATCH.getValue();
                            C302900BnJ c302900BnJ2 = LinkMatchType.Companion;
                            String matchType2 = iMiddlewarePageFilter.getMatchType();
                            if (matchType2 == null) {
                                matchType2 = "";
                            }
                            c302900BnJ2.getClass();
                            LinkMatchType linkMatchTypeLIZ2 = C302900BnJ.LIZ(matchType2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("chat_match_auto_apply__");
                            sb2.append(iMiddlewarePageFilter.getMatchAutoJoin());
                            iVoiceChatGuestServiceLIZ.checkAndApply(-1, strValueOf, value, linkMatchTypeLIZ2, StringBuilderCache.release(sb2), "");
                        }
                    } else {
                        IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
                        String strValueOf2 = String.valueOf(105);
                        int value2 = LinkApplyType.MATCH.getValue();
                        C302900BnJ c302900BnJ3 = LinkMatchType.Companion;
                        String matchType3 = iMiddlewarePageFilter.getMatchType();
                        if (matchType3 == null) {
                            matchType3 = "";
                        }
                        c302900BnJ3.getClass();
                        LinkMatchType linkMatchTypeLIZ3 = C302900BnJ.LIZ(matchType3);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("chat_match_auto_apply__");
                        sb3.append(iMiddlewarePageFilter.getMatchAutoJoin());
                        iKtvService.checkMatchAndApply(-1, strValueOf2, value2, linkMatchTypeLIZ3, StringBuilderCache.release(sb3), "");
                    }
                }
            }
        }
        String strLIZJ = this.k;
        if (strLIZJ == null) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (multiLinkPerfAbilityManager = iInteractService.getMultiLinkPerfAbilityManager(true)) != null) {
                strLIZJ = multiLinkPerfAbilityManager.LIZJ("multilink_shake_match", new ALambdaS890S0100000_6(this, 433));
            } else {
                strLIZJ = null;
            }
        }
        this.k = strLIZJ;
        this.f5972m = new Object() { // from class: X.0BnM
        };
        this.f = (IMessageManager) this.dataCenter.get("data_message_manager");
        if (!this.j && C0Q6W.LJ().shakeMatchEnable() && this.a) {
            this.g = new C2278991E2c(this.context, C668970Q5s.LJJJLIIL().getMinShakeSpeed());
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                zIsLogin = iMiddlewareUserCenterUser.isLogin();
            } else {
                zIsLogin = false;
            }
            C2278991E2c c2278991E2c = this.g;
            if (c2278991E2c != null) {
                c2278991E2c.b = new InterfaceC287240B7n() { // from class: X.0BnN
                    @Override // X.InterfaceC287240B7n
                    public final void onShake() throws JSONException {
                        String idString;
                        IRoom iRoom;
                        FragmentManager supportFragmentManager;
                        IRoom iRoom2;
                        long paidCount;
                        IInteractService iInteractService2;
                        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter;
                        ILinkPlayerInfoBridge iLinkPlayerInfoBridgeS;
                        C302930BnM c302930BnM = this.LIZ.f5972m;
                        if (c302930BnM == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mShakeFilter");
                            c302930BnM = null;
                        }
                        c302930BnM.getClass();
                        long roomId = 0;
                        boolean z = true;
                        if (C309430Bxq.LJ() != 0) {
                            if ((!FoldScreenUtils.LJ() && !PadConfigUtils.LIZJ() && Intrinsics.areEqual(C309360Bxj.LJIIJ().LJJJJZI(), Boolean.FALSE)) || !LiveInfraPluginProperties.ENABLE_SHAKE_FAST_MATCH.LIZ().booleanValue() || LiveInfraPluginProperties.LIVE_ROOM_FORBID_FAST_MATCH.LIZ().booleanValue()) {
                                return;
                            }
                            if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin() && C0C7H.LJIIJ().LJIIL()) {
                                return;
                            }
                            IKtvService iKtvService2 = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
                            User user = C309360Bxj.LJIIJ().getUser();
                            if (user == null || (idString = user.getIdString()) == null) {
                                idString = "";
                            }
                            if (iKtvService2.getUserKtvRoomLabel(idString) == KtvRoomUserLabel.SINGER) {
                                return;
                            }
                            if (C0BSG.LIZ()) {
                                IInteractService iInteractService3 = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService3 != null && (linkUserInfoCenter = iInteractService3.getLinkUserInfoCenter()) != null && (iLinkPlayerInfoBridgeS = linkUserInfoCenter.S(C309430Bxq.LJJJJZI(), C0C58.LJIIL().LJFF)) != null) {
                                    paidCount = iLinkPlayerInfoBridgeS.getPaidCount();
                                } else {
                                    paidCount = 0;
                                }
                                if (C0C7H.LJIIJ().LJIIL() && paidCount > 0) {
                                    return;
                                }
                                if (C0C7H.LJIIJ().LJIILJJIL()) {
                                    C297730Bey.h.getClass();
                                    InterfaceC294910BaQ interfaceC294910BaQLIZIZ = C0BZ6.LIZIZ();
                                    if (interfaceC294910BaQLIZIZ != null && interfaceC294910BaQLIZIZ.Cf()) {
                                        return;
                                    }
                                }
                                if (C0C7H.LJIIJ().LJIILJJIL() && (iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService2.getGuestApplyPaidAmount() > 0) {
                                    return;
                                }
                                if (C0C7H.LJIIJ().LJIIL()) {
                                    InterfaceC309940Byf.o2.getClass();
                                    InterfaceC309940Byf interfaceC309940ByfLIZ2 = C312800C7v.LIZ();
                                    if (interfaceC309940ByfLIZ2 != null && interfaceC309940ByfLIZ2.isCurrentLinkPaid()) {
                                        return;
                                    }
                                    IVoiceChatGuestService.Companion.getClass();
                                    IVoiceChatGuestService iVoiceChatGuestServiceLIZ2 = C313820CBt.LIZ();
                                    if (iVoiceChatGuestServiceLIZ2 != null && iVoiceChatGuestServiceLIZ2.isCurrentLinkPaid()) {
                                        return;
                                    }
                                }
                            }
                            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQa = C309360Bxj.LJIIJ().Qa();
                            if (interfaceC1162204ZtQa != null && interfaceC1162204ZtQa.getValue().booleanValue()) {
                                return;
                            }
                            if (((Boolean) C0Q6W.R.getValue(null, C0Q6W.LIZ[275])).booleanValue() && (C0C7H.LJIIJ().LJIIL() || C0C7H.LJIIJ().LJIILJJIL())) {
                                return;
                            }
                            if (zIsLogin) {
                                ChatMatchWidget chatMatchWidget = this.LIZ;
                                chatMatchWidget.getClass();
                                C299980Bib.d.getClass();
                                C299410Bhg c299410BhgLIZIZ = C299990Bic.LIZIZ();
                                if (c299410BhgLIZIZ == null || !c299410BhgLIZIZ.LIZ) {
                                    z = false;
                                }
                                if (z) {
                                    ALogger.i("ChatMatchWidget", "showMatchDialogForShake return, cause: guestlink");
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("showMatchDialogForShake ");
                                    sb4.append(chatMatchWidget.isViewValid);
                                    sb4.append(' ');
                                    sb4.append(chatMatchWidget.isDestroyed);
                                    sb4.append(" : ");
                                    sb4.append(chatMatchWidget);
                                    ALogger.d("ChatMatchWidget", StringBuilderCache.release(sb4));
                                    ChatMatchDialog chatMatchDialog = chatMatchWidget.d;
                                    if (chatMatchDialog != null && chatMatchDialog.isShowing()) {
                                        chatMatchDialog.startMatchForShake();
                                    } else {
                                        ChatMatchWidget.q = "pop_panel";
                                        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                                        String str2 = ChatMatchWidget.q;
                                        talkRoomBusinessFullLinkMonitor.getClass();
                                        TalkRoomBusinessFullLinkMonitor.LJJII(str2);
                                        DataCenter dataCenter = chatMatchWidget.dataCenter;
                                        if (dataCenter != null) {
                                            iRoom = (IRoom) dataCenter.get("data_room", (String) C21248617yr.LIZLLL(IRoom.class));
                                        } else {
                                            iRoom = null;
                                        }
                                        C302780Bn7 c302780Bn7 = ChatMatchDialog.Companion;
                                        DataCenter dataCenter2 = chatMatchWidget.dataCenter;
                                        Boolean bool = Boolean.FALSE;
                                        c302780Bn7.getClass();
                                        ChatMatchDialog chatMatchDialogLIZ = C302780Bn7.LIZ(iRoom, dataCenter2, null, false, null, bool);
                                        chatMatchWidget.d = chatMatchDialogLIZ;
                                        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(chatMatchWidget.getContext());
                                        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                                            chatMatchDialogLIZ.show(supportFragmentManager, "ChatMatchWidget");
                                            chatMatchDialogLIZ.startMatchForShake();
                                        }
                                    }
                                }
                                PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.FIRST_TIME_SHAKE_FAST_MATCH;
                                if (!pluginProperty.LIZ().booleanValue()) {
                                    return;
                                }
                                C289910BHu.LJ(pluginProperty, Boolean.FALSE);
                                DataCenter dataCenter3 = chatMatchWidget.dataCenter;
                                if (dataCenter3 != null && (iRoom2 = (IRoom) dataCenter3.get("data_room")) != null) {
                                    roomId = iRoom2.getRoomId();
                                }
                                IRoomMessage roomMessage = IMessageConstructHelper.getRoomMessage(roomId, chatMatchWidget.context.getString(R.string.__res_0x7f11970e));
                                Intrinsics.checkNotNull(roomMessage);
                                C1588460rKT.LIZLLL(roomMessage, PSMessageAction.CHAT);
                                IMessageManager iMessageManager = chatMatchWidget.f;
                                if (iMessageManager == null) {
                                    return;
                                }
                                iMessageManager.insertMessage(roomMessage);
                                return;
                            }
                            ToastUtil.centerToast(R.string.__res_0x7f119fd1);
                        }
                    }
                };
            }
        }
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter2 != null && (filter2 instanceof IMiddlewarePageFilter)) {
            IMiddlewarePageFilter iMiddlewarePageFilter2 = (IMiddlewarePageFilter) filter2;
            String matchType4 = iMiddlewarePageFilter2.getMatchType();
            if (matchType4 != null && matchType4.length() != 0) {
                String matchAutoJoin = iMiddlewarePageFilter2.getMatchAutoJoin();
                if (matchAutoJoin != null) {
                    str = matchAutoJoin;
                }
                this.n = str;
            } else {
                C302880BnH.LIZ.clear();
                C302880BnH.LIZIZ.clear();
                C302880BnH.LIZJ = 0;
                C302880BnH.LIZLLL = 0;
            }
            C302880BnH.LIZ = C302880BnH.LIZIZ;
            C302880BnH.LIZJ = C302880BnH.LIZLLL;
        }
        if (this.a) {
            ChatMatchViewModel chatMatchViewModel6 = this.c;
            if (chatMatchViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            } else {
                chatMatchViewModel2 = chatMatchViewModel6;
            }
            chatMatchViewModel2.al1();
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0C8k] */
    public ChatMatchWidget(boolean z, C0C8C multiLinkRoomScopeProvider) {
        Intrinsics.checkNotNullParameter(multiLinkRoomScopeProvider, "multiLinkRoomScopeProvider");
        this.a = z;
        this.b = multiLinkRoomScopeProvider;
        this.h = new CompositeDisposable();
        this.n = "";
        this.p = new C0CLA() { // from class: X.0C8k
            @Override // X.C0CA4
            public final /* synthetic */ void A2() {
            }

            @Override // X.C0CLA
            public final void A3(ILinkerMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void B() {
            }

            @Override // X.InterfaceC316060CKj
            public final void C2(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC313320C9v
            public final void Fb(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void K9(ILinkMicMessage msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final void L2(Client client, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LJJJJ() {
            }

            @Override // X.InterfaceC316050CKi
            public final void LLFII(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.C0CLA
            public final void LLIIII(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC299950BiY
            public final /* synthetic */ void LLLLL(long j, OperateType operateType, BaseCheckException baseCheckException) {
                C299920BiV.LIZ(operateType, baseCheckException);
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLLLLLL(long j, OperateType operationType) {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LLLLLLLZIL() {
            }

            @Override // X.C0CLA
            public final void LLLZIL(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final void LLZLL(C0CLR error) {
                Intrinsics.checkNotNullParameter(error, "error");
            }

            @Override // X.InterfaceC316050CKi
            public final void LLZZ(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316350CLm
            public final void T8(int i, int i2, Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // X.C0CLA
            public final void W2(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CA3
            public final /* synthetic */ void W4() {
            }

            @Override // X.InterfaceC313320C9v
            public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                return null;
            }

            @Override // X.InterfaceC316070CKk
            public final void Z1(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316070CKk
            public final void Z6(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316080CKl
            public final void ab(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC313320C9v
            public final void cb(long j, InterfaceC316240CLb client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.InterfaceC316060CKj
            public final void e5(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void g1(Client client, String str) {
                C0C93.LIZIZ(client, str);
            }

            @Override // X.InterfaceC316350CLm
            public final /* synthetic */ void ha(int i, int i2, int i3) {
            }

            @Override // X.InterfaceC316040CKh
            public final void ja(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                C0C93.LIZ(interfaceC316240CLb, str);
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void o0() {
            }

            @Override // X.InterfaceC316080CKl
            public final void oe(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316290CLg
            public final void p3(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void q0() {
            }

            @Override // X.InterfaceC316290CLg
            public final void q1(long j, Client client) {
                Intrinsics.checkNotNullParameter(client, "client");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void q9() {
            }

            @Override // X.C0CLA
            public final void u(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316280CLf
            public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
            }

            @Override // X.InterfaceC316040CKh
            public final void n7(long j, C12M5<? extends IApplyResult> response) {
                boolean z2;
                Intrinsics.checkNotNullParameter(response, "response");
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                int waitingListOffset = (int) ((IApplyResult) response.LIZJ).getWaitingListOffset();
                c0c58LJIIL.LJIIIIZZ = waitingListOffset;
                c0c58LJIIL.LJII = waitingListOffset;
                ChatMatchWidget chatMatchWidget = this.a;
                if (((IApplyResult) response.LIZJ).getLinkType() == LinkApplyType.MATCH.getValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                chatMatchWidget.o = z2;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Kg(com.bytedance.android.live.base.model.message.IText r12, boolean r13, java.lang.String r14, java.lang.Boolean r15) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget.Kg(com.bytedance.android.live.base.model.message.IText, boolean, java.lang.String, java.lang.Boolean):void");
    }
}
