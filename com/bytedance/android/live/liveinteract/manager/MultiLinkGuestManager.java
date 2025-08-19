package com.bytedance.android.live.liveinteract.manager;

import X.C0C1Y;
import X.C0C58;
import X.C0C7H;
import X.C0C8A;
import X.C0C92;
import X.C0C93;
import X.C0C99;
import X.C0C9G;
import X.C0C9Z;
import X.C0CA2;
import X.C0CA8;
import X.C0CB7;
import X.C0CF8;
import X.C0CLA;
import X.C0CLC;
import X.C0CLQ;
import X.C0CLR;
import X.C0CLV;
import X.C0Q6W;
import X.C12M5;
import X.C1417120ms7;
import X.C1637570sbg;
import X.C266560APz;
import X.C304610Bq4;
import X.C309360Bxj;
import X.C312970C8m;
import X.C313200C9j;
import X.C316200CKx;
import X.C316360CLn;
import X.C316410CLs;
import X.C316430CLu;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC313180C9h;
import X.InterfaceC313220C9l;
import X.InterfaceC313230C9m;
import X.InterfaceC313250C9o;
import X.InterfaceC313260C9p;
import X.InterfaceC313300C9t;
import X.InterfaceC313310C9u;
import X.InterfaceC313320C9v;
import X.InterfaceC313400CAd;
import X.InterfaceC315430CHy;
import X.InterfaceC316240CLb;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.IControlMessageBridge;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.browser.jsbridge.base.PaidLinkMicApplyParamModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.manager.MultiLinkGuestManager;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.liveinteract.voicechat.match.widget.ChatMatchWidget;
import com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.BusinessDegradeStrategy;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.chatroom.model.IJoinChannelResult;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.ILockPositionData;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.config.LiveFastMatchConfig;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.android.livesdk.message.model.ReplyType;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.ALambdaS0S0002100_6;
import kotlin.jvm.internal.ALambdaS10S1100100_6;
import kotlin.jvm.internal.ALambdaS2S0102100_6;
import kotlin.jvm.internal.ALambdaS2S1110100_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes52.dex */
public final class MultiLinkGuestManager implements InterfaceC313180C9h, OnMessageListener, InterfaceC315430CHy {
    public final C316200CKx a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final BusinessDegradeStrategy j;
    public C312970C8m k;
    public C313200C9j l;

    /* renamed from: m, reason: collision with root package name */
    public final List<Object> f5912m;
    public final C0CA2 n;
    public final List<InterfaceC313220C9l> o;
    public boolean p;
    public final IMessageManager q;
    public final CompositeDisposable r;

    @Override // X.InterfaceC313180C9h
    public final boolean LIZ() {
        return this.b;
    }

    @Override // X.InterfaceC313180C9h
    public final boolean LIZJ() {
        return this.c;
    }

    @Override // X.InterfaceC313180C9h
    public final boolean LJ() {
        return this.e;
    }

    @Override // X.InterfaceC313180C9h
    public final boolean LJI() {
        return this.h;
    }

    @Override // X.InterfaceC313180C9h
    public final boolean LJII() {
        return this.i;
    }

    @Override // X.InterfaceC313180C9h
    public final InterfaceC313400CAd B1() {
        return this.a.a;
    }

    @Override // X.InterfaceC315430CHy
    public final void LJIIL() {
        if (this.a.LJJ()) {
            this.h = true;
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void LJJLIIIJILLIZJL() {
        int iZk1;
        InterfaceC313400CAd interfaceC313400CAd = this.a.a;
        if (interfaceC313400CAd != null) {
            C0C9Z c0c9zLIZ = C0C92.LIZ();
            if (c0c9zLIZ != null) {
                iZk1 = c0c9zLIZ.Zk1();
            } else {
                iZk1 = 0;
            }
            interfaceC313400CAd.LJIJI(iZk1);
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void LJFF(InterfaceC313220C9l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.o).contains(listener)) {
            ((ArrayList) this.o).add(listener);
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void LJIIIIZZ(C0C99 replyInterceptor) {
        Intrinsics.checkNotNullParameter(replyInterceptor, "replyInterceptor");
        if (!((ArrayList) this.f5912m).contains(replyInterceptor)) {
            ((ArrayList) this.f5912m).add(replyInterceptor);
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void LJIIJJI(InterfaceC313220C9l listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.o).contains(listener)) {
            ((ArrayList) this.o).remove(listener);
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void LJIIIZ(final C313200C9j replyParams) {
        boolean z;
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        if (this.b) {
            return;
        }
        this.l = replyParams;
        int i = replyParams.LIZLLL;
        ReplyType replyType = ReplyType.Agree;
        if (i == replyType.ordinal()) {
            C0C58.LJIIL().LJJIJIIJI = "";
        }
        int i2 = replyParams.LJ;
        System.currentTimeMillis();
        InterfaceC313400CAd interfaceC313400CAd = this.a.a;
        if (interfaceC313400CAd != null) {
            Intrinsics.checkNotNull(interfaceC313400CAd);
            interfaceC313400CAd.LJIILL(new C0CLV() { // from class: X.0C9g
                @Override // X.C0CLV
                public final void LIZ(C641020OyP config) {
                    Intrinsics.checkNotNullParameter(config, "config");
                }

                @Override // X.C0CLV
                public final String LIZIZ(Map params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return "";
                }

                @Override // X.C0CLV
                public final void LIZJ(Map params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                }

                @Override // X.C0CLV
                public final String LIZLLL(Map params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return "";
                }

                @Override // X.C0CLV
                public final String LJ(C0CAF params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return "";
                }

                @Override // X.C0CLV
                public final String LJFF(Map<String, String> params) {
                    DataCenter dataCenter;
                    Intrinsics.checkNotNullParameter(params, "params");
                    this.LIZ.b = true;
                    C0C58.LJIIL().LJJIIJ = false;
                    C0C9Z c0c9zLIZ = C0C92.LIZ();
                    Object obj = "";
                    if (c0c9zLIZ != null && (dataCenter = c0c9zLIZ.b) != null) {
                        obj = dataCenter.get("user_distribution_source", "");
                        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    }
                    HashMap map = new HashMap();
                    map.put("layout", String.valueOf(replyParams.LJFF));
                    map.put("user_distribution_source", obj);
                    params.putAll(map);
                    return "VoiceChatRoomGuestPresenter#reply";
                }
            }, false);
            if (replyParams.LIZLLL == replyType.ordinal()) {
                z = true;
            } else {
                z = false;
            }
            InterfaceC313400CAd interfaceC313400CAd2 = this.a.a;
            if (interfaceC313400CAd2 != null) {
                interfaceC313400CAd2.LJIL(replyParams.LIZLLL, replyParams.LIZIZ, i2, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene(), z, replyParams.LIZJ);
            }
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void apply(final C312970C8m applyParams) {
        Intrinsics.checkNotNullParameter(applyParams, "applyParams");
        if (this.c) {
            return;
        }
        this.k = applyParams;
        if (this.a.a != null) {
            System.currentTimeMillis();
            InteractLinkFullLinkMonitor.LIZIZ(applyParams.LIZ, 2, applyParams.LJII);
            InterfaceC313400CAd interfaceC313400CAd = this.a.a;
            if (interfaceC313400CAd != null) {
                interfaceC313400CAd.LJIILL(new C0CLV() { // from class: X.0C8e
                    @Override // X.C0CLV
                    public final void LIZ(C641020OyP config) {
                        Intrinsics.checkNotNullParameter(config, "config");
                    }

                    @Override // X.C0CLV
                    public final void LIZJ(Map params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                    }

                    @Override // X.C0CLV
                    public final String LIZLLL(Map params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return "";
                    }

                    @Override // X.C0CLV
                    public final String LJ(C0CAF params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return "";
                    }

                    @Override // X.C0CLV
                    public final String LJFF(Map params) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        return "";
                    }

                    @Override // X.C0CLV
                    public final String LIZIZ(Map<String, String> params) {
                        DataCenter dataCenter;
                        Object obj;
                        Intrinsics.checkNotNullParameter(params, "params");
                        boolean z = true;
                        this.LIZ.c = true;
                        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkBridgeService() != null) {
                            C294890BaO.LJIILIIL(applyParams.LJIIJJI);
                        }
                        MultiLinkGuestManager multiLinkGuestManager = this.LIZ;
                        multiLinkGuestManager.getClass();
                        if (((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).isInKtvState(8)) {
                            BusinessDegradeStrategy businessDegradeStrategy = multiLinkGuestManager.j;
                            if (businessDegradeStrategy != null && businessDegradeStrategy.getInDegraded()) {
                                ToastUtil.centerToast(R.string.__res_0x7f11a705);
                            }
                            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).resetBusinessDegradeStrategy(9, "ktv_linkmic_warning");
                            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).resetBusinessDegradeStrategy(9, "ktv_singing_warning");
                            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).resetBusinessDegradeStrategy(9, "ktv_singing_alert");
                            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).resetBusinessDegradeStrategy(9, "talking_animation");
                        }
                        boolean z2 = false;
                        C0C58.LJIIL().LJJIIJ = false;
                        C0C58.LJIIL().LJJIJL = applyParams.LIZJ;
                        C0C58.LJIIL().LJJIJLIJ = applyParams.LJ;
                        C0C58.LJIIL().LJJIL = applyParams.LJI;
                        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getMultiLinkBridgeService() != null) {
                            C315470CIc c315470CIc = LinkmicApplyFloatWindowManager.y;
                            C271020Acz.LIZ().f = false;
                        }
                        HashMap map = new HashMap();
                        map.put("link_type", String.valueOf(applyParams.LJIIZILJ));
                        map.put("position", String.valueOf(applyParams.LIZ));
                        map.put("layout", String.valueOf(applyParams.LIZLLL));
                        map.put("apply_type", String.valueOf(applyParams.LIZJ));
                        map.put("apply_after_follow", String.valueOf(applyParams.LJFF));
                        int i = applyParams.LJIIIIZZ;
                        if (i != 0) {
                            map.put("teamfight_team_id", String.valueOf(i));
                        }
                        C312970C8m c312970C8m = applyParams;
                        boolean z3 = c312970C8m.LJIIL;
                        if (z3 && c312970C8m.LJIILIIL > 0) {
                            map.put("use_member_benefits", String.valueOf(z3));
                            map.put("member_discount_amount", String.valueOf(applyParams.LJIILIIL));
                        }
                        C312970C8m c312970C8m2 = applyParams;
                        int i2 = c312970C8m2.LJIIIZ;
                        if (i2 != 0 && c312970C8m2.LJIIJ != 0) {
                            map.put("paid_count", String.valueOf(i2));
                            map.put("limited_time", String.valueOf(applyParams.LJIIJ));
                            String str = C0C58.LJIIL().LJJIIZI;
                            Intrinsics.checkNotNull(str);
                            if (str.length() != 0) {
                                map.put("apply_reason", str);
                            }
                            map.put("is_anonymous", String.valueOf(applyParams.LJIIJJI));
                        }
                        C0C9Z c0c9zLIZ = C0C92.LIZ();
                        if (c0c9zLIZ != null && (dataCenter = c0c9zLIZ.b) != null) {
                            C312970C8m c312970C8m3 = applyParams;
                            map.put("user_distribution_source", dataCenter.get("user_distribution_source", ""));
                            if (C0C92.LIZ() != null) {
                                IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                                if (iInteractService == null || iInteractService.getMultiLinkBridgeService() == null || !ChatMatchWidget.r) {
                                    z = false;
                                }
                                z2 = z;
                            }
                            String str2 = ProfileManager.VERSION;
                            if (!z2) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            if (((LiveFastMatchConfig) C0Q6W.LLD.getValue(null, C0Q6W.LIZ[98])).isEnableSilenceMemory()) {
                                map.put("silence_status", obj);
                            }
                            if (C0C8A.LIZ(c312970C8m3.LIZJ) == LinkApplyType.LINK_FROM_LINK_RESULT) {
                                if (!C0C07.LIZ.LIZ().booleanValue()) {
                                    str2 = "0";
                                }
                                map.put("silence_status", str2);
                            }
                        }
                        C312970C8m c312970C8m4 = applyParams;
                        if (c312970C8m4.LJIILL != null) {
                            Intrinsics.checkNotNull(c312970C8m4);
                            PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo = c312970C8m4.LJIILL;
                            Intrinsics.checkNotNull(paidLinkMicApplyPaidLinkmicDiscountInfo);
                            map.put("discount_mode", String.valueOf(paidLinkMicApplyPaidLinkmicDiscountInfo.getDiscount_mode()));
                            C312970C8m c312970C8m5 = applyParams;
                            Intrinsics.checkNotNull(c312970C8m5);
                            PaidLinkMicApplyParamModel.PaidLinkMicApplyPaidLinkmicDiscountInfo paidLinkMicApplyPaidLinkmicDiscountInfo2 = c312970C8m5.LJIILL;
                            Intrinsics.checkNotNull(paidLinkMicApplyPaidLinkmicDiscountInfo2);
                            map.put("discount_amount", String.valueOf(paidLinkMicApplyPaidLinkmicDiscountInfo2.getDiscount_amount()));
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("apply params=");
                        sb.append(map);
                        ALogger.w("ttlive_link", StringBuilderCache.release(sb));
                        params.putAll(map);
                        return "inject guest apply api params";
                    }
                }, false);
            }
            InterfaceC313400CAd interfaceC313400CAd2 = this.a.a;
            if (interfaceC313400CAd2 != null) {
                interfaceC313400CAd2.LJIILIIL(applyParams.LJIIZILJ, ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0CA2] */
    public MultiLinkGuestManager(C316200CKx rtcManager) {
        IMessageManager iMessageManager;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(rtcManager, "rtcManager");
        this.a = rtcManager;
        this.j = BusinessDegradeStrategy.Companion.getDegradeStrategy("ktv_pre_linkmic_warning");
        this.l = new C313200C9j(0, 0, (String) null, 0L, (String) null, 63);
        this.f5912m = new ArrayList();
        this.n = new Object() { // from class: X.0CA2
        };
        this.o = new ArrayList();
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null && (dataCenter = c0c9zLIZ.b) != null) {
            iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        } else {
            iMessageManager = null;
        }
        this.q = iMessageManager;
        this.r = new CompositeDisposable();
        C0CLA c0cla = new C0CLA() { // from class: com.bytedance.android.live.liveinteract.manager.MultiLinkGuestManager$mLinkListener$1
            @Override // X.C0CLA
            public final /* synthetic */ void B() {
            }

            @Override // X.InterfaceC313320C9v
            public final void Fb(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316280CLf
            public final void L2(Client client, int i, long j, Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
            }

            @Override // X.C0CLA
            public final /* synthetic */ void LJJJJ() {
            }

            @Override // X.C0CLA
            public final void LLIIII(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C0CLA
            public final void LLLZIL(ILinkMicMessageBridge msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.InterfaceC316350CLm
            public final void T8(int i, int i2, Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
            }

            @Override // X.InterfaceC316070CKk
            public final void Z1(long j, C12M5 response) {
                Intrinsics.checkNotNullParameter(response, "response");
            }

            @Override // X.InterfaceC316070CKk
            public final void Z6(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void g1(Client client, String str) {
                C0C93.LIZIZ(client, str);
            }

            @Override // X.InterfaceC316350CLm
            public final /* synthetic */ void ha(int i, int i2, int i3) {
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                C0C93.LIZ(interfaceC316240CLb, str);
            }

            @Override // X.InterfaceC316260CLd
            public final /* synthetic */ void o0() {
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

            @Override // X.InterfaceC316280CLf
            public final /* synthetic */ void ue(Client client, int i, long j, Exception exc) {
            }

            @Override // X.C0CLA
            public final void LLLLLLLZIL() {
                MultiLinkGuestManager multiLinkGuestManager = this.a;
                multiLinkGuestManager.f = false;
                multiLinkGuestManager.h = false;
                multiLinkGuestManager.i = false;
            }

            @Override // X.C0CA4
            public final void A2() {
                Iterator<InterfaceC313220C9l> it = this.a.o.iterator();
                while (it.hasNext()) {
                    it.next().A2();
                }
            }

            @Override // X.C0CA3
            public final void W4() {
                Iterator<InterfaceC313220C9l> it = this.a.o.iterator();
                while (it.hasNext()) {
                    it.next().W4();
                }
            }

            @Override // X.C0CLA
            public final void LLZLL(C0CLR error) {
                Intrinsics.checkNotNullParameter(error, "error");
                MultiLinkGuestManager multiLinkGuestManager = this.a;
                multiLinkGuestManager.e = false;
                multiLinkGuestManager.c = false;
                multiLinkGuestManager.b = false;
                multiLinkGuestManager.f = false;
                multiLinkGuestManager.p = true;
                if ((error instanceof C316360CLn) || (error instanceof C316430CLu) || (error instanceof C316410CLs)) {
                    multiLinkGuestManager.LIZLLL("rtc_err", true);
                }
                C0C7H.LJIIJ().LJIILL(0);
            }

            @Override // X.InterfaceC313320C9v
            public final InterfaceC316240CLb Xa(String liveCoreSetting) {
                Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
                Iterator<InterfaceC313220C9l> it = this.a.o.iterator();
                while (it.hasNext()) {
                    InterfaceC316240CLb interfaceC316240CLbXa = it.next().Xa(liveCoreSetting);
                    if (interfaceC316240CLbXa != null) {
                        return interfaceC316240CLbXa;
                    }
                }
                return null;
            }

            @Override // X.C0CLA
            public final void A3(ILinkerMessageBridge linkerMsg) throws JSONException {
                Intrinsics.checkNotNullParameter(linkerMsg, "linkerMsg");
                FlexModel flexOriginInstance = ModelXCastToKt.getFlexOriginInstance(linkerMsg);
                Intrinsics.checkNotNull(flexOriginInstance, "null cannot be cast to non-null type com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge");
                ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) flexOriginInstance;
                if (this.a.g) {
                    C0CB7.LJIJI(iLinkerMessageBridge.getMessageId(), true);
                }
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long messageId = iLinkerMessageBridge.getMessageId();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJLIIL(messageId);
                C0CF8.LJIJJLI("server_sys_kickout", new HashMap(), C0C58.LJIIL());
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313250C9o) it.next()).C(iLinkerMessageBridge);
                }
            }

            @Override // X.C0CLA
            public final void K9(ILinkMicMessage micMsg) throws JSONException {
                Intrinsics.checkNotNullParameter(micMsg, "micMsg");
                C0C58.LJIIL().LJ = micMsg.getAnchorLinkMicIdStr();
                C0C58.LJIIL().LJJII = micMsg.getBackupInfo();
                C0CB7.LJIIZILJ(micMsg.getMessageId(), micMsg.getFromUserIdStr());
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) micMsg.castTo(ILinkMicMessage.class);
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJZZI(iLinkMicMessage);
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313250C9o) it.next()).Hb(micMsg);
                }
            }

            @Override // X.C0CLA
            public final void W2(ILinkMicMessageBridge msg) throws JSONException {
                Intrinsics.checkNotNullParameter(msg, "msg");
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long messageId = msg.getMessageId();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJZZIII(messageId);
                C0CB7.LJIJ(msg.getControlType(), msg.getMessageId());
                MultiLinkGuestManager multiLinkGuestManager = this.a;
                if (!multiLinkGuestManager.g) {
                    multiLinkGuestManager.g = true;
                    if (msg.getKickOutSource() == 2) {
                        this.a.i = true;
                    } else {
                        this.a.h = true;
                    }
                } else {
                    C0CB7.LJIJI(msg.getMessageId(), false);
                }
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313250C9o) it.next()).LLJJJ(msg);
                }
            }

            @Override // X.C0CLA
            public final void u(ILinkMicMessageBridge message) throws JSONException {
                Intrinsics.checkNotNullParameter(message, "message");
                C0C58.LJIIL().LJIIJ = message.getRtcExtInfo();
                C0C58.LJIIL().LJIILIIL = message.getMultiRtcInfo();
                C0C58.LJIIL().LJIJ = message.getMcuContent();
                C0C58.LJIIL().LJ = message.getAnchorLinkMicIdStr();
                C0CB7.LJIJJ(message.getMessageId(), message.getRtcExtInfo());
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                ILinkMicMessage iLinkMicMessage = (ILinkMicMessage) message.castTo(ILinkMicMessage.class);
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJL(iLinkMicMessage);
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313250C9o) it.next()).u(message);
                }
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLLLLLL(long j, OperateType operationType) throws JSONException {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
                OperateType operateType = OperateType.APPLY;
                if (operateType == operationType) {
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLZIJ();
                    C0CB7.LJJJJIZL();
                    InteractLinkFullLinkMonitor.LJFF(operateType.ordinal(), 2);
                }
            }

            @Override // X.InterfaceC313320C9v
            public final void cb(long j, InterfaceC316240CLb client) {
                Intrinsics.checkNotNullParameter(client, "client");
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313320C9v) it.next()).cb(j, client);
                }
            }

            @Override // X.InterfaceC316060CKj
            public final void C2(long j, Throwable throwable) throws JSONException {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                getClass();
                InteractLinkFullLinkMonitor.LJIJJLI(j, "", throwable);
                getClass();
                C0CB7.LJJIIJZLJL(throwable, j, "", Boolean.valueOf(this.a.p));
                Iterator<InterfaceC313220C9l> it = this.a.o.iterator();
                while (it.hasNext()) {
                    it.next().LJLJI(throwable);
                }
            }

            @Override // X.InterfaceC316050CKi
            public final void LLFII(long j, Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                MultiLinkGuestManager multiLinkGuestManager = this.a;
                multiLinkGuestManager.e = false;
                if (multiLinkGuestManager.f && !(throwable instanceof ApiServerException) && C0Q6W.LJLLJ()) {
                    this.a.LIZLLL("join_channel_fail", true);
                }
                C0CB7.LJJIFFI(j, throwable);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJJJ(jCurrentTimeMillis, throwable);
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313260C9p) it.next()).LJJJJJL(throwable);
                }
            }

            @Override // X.InterfaceC316060CKj
            public final void e5(long j, C12M5<? extends ILeaveChannelResponse> response) throws JSONException {
                ILinkMediaManager iLinkMediaManagerLIZ;
                C0CLQ c0clqLLIIIILZ;
                DataCenter dataCenter2;
                Intrinsics.checkNotNullParameter(response, "response");
                getClass();
                InteractLinkFullLinkMonitor.LJIL(j, "", response.logId);
                getClass();
                C0CB7.LJJIIZ(j, "");
                InterfaceC313400CAd interfaceC313400CAd = this.a.a.a;
                if (interfaceC313400CAd != null && (iLinkMediaManagerLIZ = interfaceC313400CAd.LIZ()) != null && (c0clqLLIIIILZ = iLinkMediaManagerLIZ.LLIIIILZ()) != null && !c0clqLLIIIILZ.LJ) {
                    C0C9Z c0c9zLIZ2 = C0C92.LIZ();
                    if (c0c9zLIZ2 != null && (dataCenter2 = c0c9zLIZ2.b) != null) {
                        dataCenter2.lambda$put$1("cmd_interact_state_change", new C304610Bq4(4));
                    }
                    C0C7H.LJIIJ().LJIILL(0);
                }
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313300C9t) it.next()).LLLLLJIL((ILeaveChannelResponse) response.LIZJ);
                }
            }

            @Override // X.InterfaceC316080CKl
            public final void oe(long j, Throwable throwable) throws JSONException {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                this.a.b = false;
                new C1417120ms7(2, new ALambdaS531S0200000_6(throwable, this.a, 8), AFLambdaS302S0000000_6.get$arr$(139)).LIZJ(throwable);
                C313200C9j c313200C9j = this.a.l;
                String str = c313200C9j.LIZIZ;
                C0CB7.LJIL(System.currentTimeMillis() - 0, c313200C9j.LIZLLL, str, throwable);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                C313200C9j c313200C9j2 = this.a.l;
                String str2 = c313200C9j2.LIZIZ;
                int i = c313200C9j2.LIZLLL;
                int i2 = c313200C9j2.LJ;
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJIL(i, i2, 0L, str2, throwable);
                Iterator it = ((ArrayList) this.a.o).iterator();
                while (it.hasNext()) {
                    ((InterfaceC313310C9u) it.next()).LJLIL(throwable);
                }
            }

            @Override // X.InterfaceC316080CKl
            public final void ab(long j, C12M5<IAudienceLinkReplyResult> response) throws JSONException {
                Intrinsics.checkNotNullParameter(response, "response");
                MultiLinkGuestManager multiLinkGuestManager = this.a;
                multiLinkGuestManager.b = false;
                IAudienceLinkReplyResult iAudienceLinkReplyResult = response.LIZJ;
                if (iAudienceLinkReplyResult != null) {
                    IAudienceLinkReplyResult iAudienceLinkReplyResult2 = iAudienceLinkReplyResult;
                    if (multiLinkGuestManager.l.LIZLLL == ReplyType.Agree.ordinal()) {
                        C0C58 c0c58LJIIL = C0C58.LJIIL();
                        if (TextUtils.isEmpty(iAudienceLinkReplyResult2.getLinkMicIdStr())) {
                            c0c58LJIIL.LJFF = String.valueOf(iAudienceLinkReplyResult2.getLinkMicId());
                        } else {
                            c0c58LJIIL.LJFF = iAudienceLinkReplyResult2.getLinkMicIdStr();
                        }
                        if (!TextUtils.isEmpty(iAudienceLinkReplyResult2.getAnchorLinkMicIdStr())) {
                            c0c58LJIIL.LJ = iAudienceLinkReplyResult2.getAnchorLinkMicIdStr();
                        }
                        c0c58LJIIL.LJIIZILJ = iAudienceLinkReplyResult2.getMultiLiveCoreInfo();
                        c0c58LJIIL.LJIIJ = iAudienceLinkReplyResult2.getRtcExtInfo();
                        c0c58LJIIL.LJIILIIL = iAudienceLinkReplyResult2.getMultiRtcInfo();
                        c0c58LJIIL.LJIJ = iAudienceLinkReplyResult2.getMcuContent();
                        c0c58LJIIL.LJIJJ = iAudienceLinkReplyResult2.getConfluenceType();
                    }
                    C313200C9j c313200C9j = this.a.l;
                    C0CB7.LJIJJLI(c313200C9j.LIZLLL, System.currentTimeMillis() - 0, c313200C9j.LIZIZ);
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    C313200C9j c313200C9j2 = this.a.l;
                    String str = c313200C9j2.LIZIZ;
                    int i = c313200C9j2.LIZLLL;
                    int i2 = c313200C9j2.LJ;
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJJ(str, i, i2, response, 0L);
                    MultiLinkGuestManager multiLinkGuestManager2 = this.a;
                    Iterator it = ((ArrayList) multiLinkGuestManager2.o).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC313310C9u) it.next()).e(iAudienceLinkReplyResult2, multiLinkGuestManager2.l.LIZLLL);
                    }
                }
            }

            @Override // X.InterfaceC316040CKh
            public final void ja(long j, Throwable throwable) throws JSONException {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                if (this.a.k == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    if (Unit.INSTANCE == null) {
                        return;
                    }
                }
                this.a.c = false;
                new C1417120ms7(2, new ALambdaS837S0100000_6(this.a, 108), AFLambdaS302S0000000_6.get$arr$(138)).LIZJ(throwable);
                C312970C8m c312970C8m = this.a.k;
                if (c312970C8m == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m = null;
                }
                int i = c312970C8m.LIZ;
                C312970C8m c312970C8m2 = this.a.k;
                if (c312970C8m2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m2 = null;
                }
                InteractLinkFullLinkMonitor.LIZJ(i, 2, j, c312970C8m2.LJII, throwable);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C0CB7.LJJLI(throwable, linkedHashMap);
                linkedHashMap.put("duration", Long.valueOf(j));
                C0CB7.LJLJJL("guest_apply_failed", linkedHashMap);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                C312970C8m c312970C8m3 = this.a.k;
                if (c312970C8m3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m3 = null;
                }
                int i2 = c312970C8m3.LIZ;
                C312970C8m c312970C8m4 = this.a.k;
                if (c312970C8m4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m4 = null;
                }
                LinkApplyType linkApplyTypeLIZ = C0C8A.LIZ(c312970C8m4.LIZJ);
                C312970C8m c312970C8m5 = this.a.k;
                if (c312970C8m5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m5 = null;
                }
                c312970C8m5.getClass();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJ(i2, linkApplyTypeLIZ, 2, throwable, 0L);
                MultiLinkGuestManager multiLinkGuestManager = this.a;
                Iterator it = ((ArrayList) multiLinkGuestManager.o).iterator();
                while (it.hasNext()) {
                    InterfaceC313230C9m interfaceC313230C9m = (InterfaceC313230C9m) it.next();
                    C312970C8m c312970C8m6 = multiLinkGuestManager.k;
                    if (c312970C8m6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                        c312970C8m6 = null;
                    }
                    interfaceC313230C9m.Zc(c312970C8m6, j, throwable);
                }
            }

            @Override // X.InterfaceC316050CKi
            public final void LLZZ(long j, final C12M5<? extends IJoinChannelResult> response) {
                List<IAnchorLinkUserBridge> linkedUsers;
                String idString;
                IBaseUser user;
                String idString2;
                Intrinsics.checkNotNullParameter(response, "response");
                this.a.e = false;
                String strLIZ = null;
                if (((IJoinChannelResult) response.LIZJ).getLinkedUsers() != null) {
                    List<IAnchorLinkUserBridge> linkedUsers2 = ((IJoinChannelResult) response.LIZJ).getLinkedUsers();
                    Intrinsics.checkNotNull(linkedUsers2);
                    Iterator<IAnchorLinkUserBridge> it = linkedUsers2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        IAnchorLinkUserBridge next = it.next();
                        IBaseUser user2 = next.getUser();
                        if (user2 != null) {
                            idString2 = user2.getIdString();
                        } else {
                            idString2 = null;
                        }
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                        if (Intrinsics.areEqual(idString2, currentUserIdStr) && next.getSilenceStatus() == 1) {
                            C0C58.LJIIL().LJJIIJ = true;
                            break;
                        }
                    }
                }
                this.a.f = true;
                IJoinChannelResult iJoinChannelResult = (IJoinChannelResult) response.LIZJ;
                if (iJoinChannelResult != null && (linkedUsers = iJoinChannelResult.getLinkedUsers()) != null) {
                    for (IAnchorLinkUserBridge iAnchorLinkUserBridge : linkedUsers) {
                        if (iAnchorLinkUserBridge != null && (user = iAnchorLinkUserBridge.getUser()) != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                            C0C58.LJIIL().LJFF = iAnchorLinkUserBridge.getLinkMicIdStr();
                        }
                    }
                }
                C0C7H.LJIIJ().LJIILL(2);
                String token = ((C0CA8) response.LIZJ).getToken();
                Long lValueOf = Long.valueOf(((IJoinChannelResult) response.LIZJ).getVersion());
                List<IAnchorLinkUserBridge> linkedUsers3 = ((IJoinChannelResult) response.LIZJ).getLinkedUsers();
                if (linkedUsers3 != null) {
                    strLIZ = C266560APz.LIZ(linkedUsers3);
                }
                C0CB7.LJJII(j, token, lValueOf, strLIZ);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJJJL(jCurrentTimeMillis, response);
                InterfaceC313400CAd interfaceC313400CAd = this.a.a.a;
                if (interfaceC313400CAd != null) {
                    Intrinsics.checkNotNull(interfaceC313400CAd);
                    interfaceC313400CAd.LJIILL(new C0CLV() { // from class: X.0C9i
                        @Override // X.C0CLV
                        public final void LIZ(C641020OyP config) {
                            Intrinsics.checkNotNullParameter(config, "config");
                        }

                        @Override // X.C0CLV
                        public final String LIZIZ(Map params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            return "";
                        }

                        @Override // X.C0CLV
                        public final void LIZJ(Map params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                        }

                        @Override // X.C0CLV
                        public final String LIZLLL(Map params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            return "";
                        }

                        @Override // X.C0CLV
                        public final String LJFF(Map params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            return "";
                        }

                        @Override // X.C0CLV
                        public final String LJ(C0CAF params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                            if (!TextUtils.isEmpty(((IJoinChannelResult) response.LIZJ).getLiveCoreSettings())) {
                                String liveCoreSettings = ((IJoinChannelResult) response.LIZJ).getLiveCoreSettings();
                                if (liveCoreSettings == null) {
                                    liveCoreSettings = "";
                                }
                                params.LIZ = liveCoreSettings;
                                return "inject voice chat live client params";
                            }
                            return "inject voice chat live client params";
                        }
                    }, false);
                    InterfaceC313400CAd interfaceC313400CAd2 = this.a.a.a;
                    Intrinsics.checkNotNull(interfaceC313400CAd2);
                    final MultiLinkGuestManager multiLinkGuestManager = this.a;
                    interfaceC313400CAd2.LJIJJ(new C0CLA() { // from class: X.0C9f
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
                        public final void C2(long j2, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.InterfaceC313320C9v
                        public final void Fb(long j2, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.C0CLA
                        public final void K9(ILinkMicMessage msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }

                        @Override // X.InterfaceC316280CLf
                        public final void L2(Client client, int i, long j2, Object... params) {
                            Intrinsics.checkNotNullParameter(params, "params");
                        }

                        @Override // X.C0CLA
                        public final /* synthetic */ void LJJJJ() {
                        }

                        @Override // X.InterfaceC316050CKi
                        public final void LLFII(long j2, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.C0CLA
                        public final void LLIIII(ILinkMicMessageBridge msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }

                        @Override // X.InterfaceC299950BiY
                        public final /* synthetic */ void LLLLL(long j2, OperateType operateType, BaseCheckException baseCheckException) {
                            C299920BiV.LIZ(operateType, baseCheckException);
                        }

                        @Override // X.InterfaceC299950BiY
                        public final void LLLLLLLLL(long j2, OperateType operationType) {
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
                        public final void LLZZ(long j2, C12M5 response2) {
                            Intrinsics.checkNotNullParameter(response2, "response");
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
                        public final void Z1(long j2, C12M5 response2) {
                            Intrinsics.checkNotNullParameter(response2, "response");
                        }

                        @Override // X.InterfaceC316070CKk
                        public final void Z6(long j2, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.InterfaceC316080CKl
                        public final void ab(long j2, C12M5 response2) {
                            Intrinsics.checkNotNullParameter(response2, "response");
                        }

                        @Override // X.InterfaceC316060CKj
                        public final void e5(long j2, C12M5 response2) {
                            Intrinsics.checkNotNullParameter(response2, "response");
                        }

                        @Override // X.InterfaceC316260CLd
                        public final /* synthetic */ void g1(Client client, String str) {
                            C0C93.LIZIZ(client, str);
                        }

                        @Override // X.InterfaceC316350CLm
                        public final /* synthetic */ void ha(int i, int i2, int i3) {
                        }

                        @Override // X.InterfaceC316040CKh
                        public final void ja(long j2, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.InterfaceC316260CLd
                        public final /* synthetic */ void mg(InterfaceC316240CLb interfaceC316240CLb, String str) {
                            C0C93.LIZ(interfaceC316240CLb, str);
                        }

                        @Override // X.InterfaceC316040CKh
                        public final void n7(long j2, C12M5 response2) {
                            Intrinsics.checkNotNullParameter(response2, "response");
                        }

                        @Override // X.InterfaceC316260CLd
                        public final /* synthetic */ void o0() {
                        }

                        @Override // X.InterfaceC316080CKl
                        public final void oe(long j2, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.InterfaceC316290CLg
                        public final void p3(long j2, Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                        }

                        @Override // X.InterfaceC316260CLd
                        public final /* synthetic */ void q0() {
                        }

                        @Override // X.InterfaceC316290CLg
                        public final void q1(long j2, Client client) {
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
                        public final /* synthetic */ void ue(Client client, int i, long j2, Exception exc) {
                        }

                        @Override // X.InterfaceC313320C9v
                        public final void cb(long j2, InterfaceC316240CLb client) {
                            Intrinsics.checkNotNullParameter(client, "client");
                            List<InterfaceC313220C9l> list = multiLinkGuestManager.o;
                            C12M5<? extends IJoinChannelResult> c12m5 = response;
                            Iterator it2 = ((ArrayList) list).iterator();
                            while (it2.hasNext()) {
                                ((InterfaceC313260C9p) it2.next()).Da(c12m5);
                            }
                        }
                    }, false);
                }
            }

            @Override // X.InterfaceC316040CKh
            public final void n7(long j, C12M5<? extends IApplyResult> response) throws JSONException {
                C0C1Y selfDisciplineService;
                String value;
                IInteractService iInteractService;
                C0C1Y selfDisciplineService2;
                Intrinsics.checkNotNullParameter(response, "response");
                IApplyResult iApplyResult = (IApplyResult) response.LIZJ;
                boolean z = false;
                this.a.c = false;
                if (iApplyResult == null) {
                    return;
                }
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                int waitingListOffset = (int) iApplyResult.getWaitingListOffset();
                c0c58LJIIL.LJIIIIZZ = waitingListOffset;
                c0c58LJIIL.LJII = waitingListOffset;
                IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
                if (iInteractService2 != null) {
                    selfDisciplineService = iInteractService2.getSelfDisciplineService();
                } else {
                    selfDisciplineService = null;
                }
                if (selfDisciplineService == null || ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (selfDisciplineService2 = iInteractService.getSelfDisciplineService()) != null && !selfDisciplineService2.isSelfDisciplineOn())) {
                    ToastUtil.centerToast(iApplyResult.getPrompts());
                }
                C312970C8m c312970C8m = this.a.k;
                if (c312970C8m == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m = null;
                }
                String str = "";
                if (c312970C8m.LJ != null) {
                    C312970C8m c312970C8m2 = this.a.k;
                    if (c312970C8m2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                        c312970C8m2 = null;
                    }
                    LinkMatchType linkMatchType = c312970C8m2.LJ;
                    if (linkMatchType == null || (value = linkMatchType.getValue()) == null) {
                        value = "";
                    }
                } else {
                    value = "NULL";
                }
                C312970C8m c312970C8m3 = this.a.k;
                if (c312970C8m3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m3 = null;
                }
                if (!TextUtils.isEmpty(c312970C8m3.LJII)) {
                    C312970C8m c312970C8m4 = this.a.k;
                    if (c312970C8m4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                        c312970C8m4 = null;
                    }
                    str = c312970C8m4.LJII;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_M_");
                sb.append(value);
                String strRelease = StringBuilderCache.release(sb);
                C312970C8m c312970C8m5 = this.a.k;
                if (c312970C8m5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m5 = null;
                }
                int i = c312970C8m5.LIZ;
                C312970C8m c312970C8m6 = this.a.k;
                if (c312970C8m6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m6 = null;
                }
                InteractLinkFullLinkMonitor.LIZLLL(i, 2, c312970C8m6.LJII, response.logId, iApplyResult.getAutoJoin() ? 1 : 0, iApplyResult.getAutoJoinFull() ? 1 : 0, j);
                int silenceStatus = iApplyResult.getSilenceStatus();
                C312970C8m c312970C8m7 = this.a.k;
                if (c312970C8m7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m7 = null;
                }
                int i2 = c312970C8m7.LIZ;
                C312970C8m c312970C8m8 = this.a.k;
                if (c312970C8m8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m8 = null;
                }
                int i3 = c312970C8m8.LIZIZ;
                C312970C8m c312970C8m9 = this.a.k;
                if (c312970C8m9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m9 = null;
                }
                C0CB7.LJIILLIIL(silenceStatus, 2, j, i2, strRelease, i3, c312970C8m9.LIZJ);
                TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                C312970C8m c312970C8m10 = this.a.k;
                if (c312970C8m10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m10 = null;
                }
                int i4 = c312970C8m10.LIZ;
                C312970C8m c312970C8m11 = this.a.k;
                if (c312970C8m11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m11 = null;
                }
                LinkApplyType linkApplyTypeLIZ = C0C8A.LIZ(c312970C8m11.LIZJ);
                C312970C8m c312970C8m12 = this.a.k;
                if (c312970C8m12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                    c312970C8m12 = null;
                }
                c312970C8m12.getClass();
                talkRoomBusinessFullLinkMonitor.getClass();
                TalkRoomBusinessFullLinkMonitor.LJJJI(i4, linkApplyTypeLIZ, 2, response, 0L);
                C0C58.LJIIL().LJJ = ((IApplyResult) response.LIZJ).getLinkerSessionId();
                if (TextUtils.isEmpty(iApplyResult.getLinkMicIdStr())) {
                    C0C58.LJIIL().LJFF = String.valueOf(iApplyResult.getLinkMicId());
                } else {
                    C0C58.LJIIL().LJFF = iApplyResult.getLinkMicIdStr();
                }
                C0C58 c0c58LJIIL2 = C0C58.LJIIL();
                if (iApplyResult.getSilenceStatus() == 1) {
                    z = true;
                }
                c0c58LJIIL2.LJJIIJ = z;
                C0C58.LJIIL().LJIIIZ = iApplyResult.getVendor();
                C0C7H.LJIIJ().LJIILL(1);
                C0C7H.LJIIJ().LJI = iApplyResult.getLinkType();
                C0C7H.LJIIJ().LJFF = System.currentTimeMillis();
                MultiLinkGuestManager multiLinkGuestManager = this.a;
                Iterator it = ((ArrayList) multiLinkGuestManager.o).iterator();
                while (it.hasNext()) {
                    InterfaceC313230C9m interfaceC313230C9m = (InterfaceC313230C9m) it.next();
                    C312970C8m c312970C8m13 = multiLinkGuestManager.k;
                    if (c312970C8m13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mApplyParam");
                        c312970C8m13 = null;
                    }
                    interfaceC313230C9m.la(c312970C8m13, j, response);
                }
            }

            @Override // X.InterfaceC299950BiY
            public final void LLLLL(long j, OperateType operationType, BaseCheckException exception) throws JSONException {
                Intrinsics.checkNotNullParameter(operationType, "operationType");
                Intrinsics.checkNotNullParameter(exception, "exception");
                OperateType operateType = OperateType.APPLY;
                if (operateType == operationType) {
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJJLL(exception);
                    C0CB7.LJJJJI(exception);
                    InteractLinkFullLinkMonitor.LJ(operateType.ordinal(), 2, exception);
                }
            }
        };
        C0CLC c0clc = new C0CLC() { // from class: X.0C9C
            @Override // X.C0CLC
            public final /* synthetic */ Pair LIZ() {
                return C313020C8r.LJIIJ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LIZIZ() {
                return C313020C8r.LIZ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                return C313020C8r.LJFF(iLinkMicMessageBridge);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                return C313020C8r.LIZLLL(iLinkMicMessage);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                return C313020C8r.LJII(iLinkMicMessageBridge);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                return C313020C8r.LJIIL(iLinkerMessageBridge);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJI() {
                return C313020C8r.LIZIZ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str, String str2) {
                return C313020C8r.LJIIIZ(str, str2);
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIIZ() {
                return C313020C8r.LJIIJJI();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIJ() {
                return C313020C8r.LJI();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIJJI() {
                return C313020C8r.LJIIIIZZ();
            }

            @Override // X.C0CLC
            public final /* synthetic */ Pair LJIIL() {
                return C313020C8r.LIZJ();
            }

            @Override // X.C0CLC
            public final Pair<Boolean, String> LJII() {
                IRoom mRoom;
                String str;
                if (LiveFlavorUtils.isDylite && !C0Q6Z.LIZIZ()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119fc6);
                    return new Pair<>(Boolean.TRUE, "check link premise");
                }
                MultiLinkGuestManager multiLinkGuestManager = this.LIZ;
                if (multiLinkGuestManager.e) {
                    return new Pair<>(Boolean.TRUE, "current joining channel");
                }
                multiLinkGuestManager.e = true;
                HashMap map = new HashMap();
                C0C9Z c0c9zLIZ2 = C0C92.LIZ();
                if (c0c9zLIZ2 != null && (mRoom = c0c9zLIZ2.getMRoom()) != null) {
                    if (mRoom.getStreamType() == LiveMode.AUDIO) {
                        str = "radio";
                    } else {
                        str = UGCMonitor.TYPE_VIDEO;
                    }
                    map.put("room_type", str);
                }
                map.put("audience_connection_type", UGCMonitor.TYPE_VIDEO);
                MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
                C274780Aj3 c274780Aj3 = new C274780Aj3();
                c274780Aj3.LIZIZ = "live_detail";
                c274780Aj3.LIZ = "live";
                c274780Aj3.LJFF = "click";
                middlewareLiveLoggerInst.sendLog("audience_connection_success", map, c274780Aj3, C274780Aj3.class, IRoom.class);
                return new Pair<>(Boolean.FALSE, "check join channel");
            }
        };
        InterfaceC313400CAd interfaceC313400CAd = rtcManager.a;
        if (interfaceC313400CAd != null) {
            interfaceC313400CAd.LJIJJ(c0cla, true);
        }
        InterfaceC313400CAd interfaceC313400CAd2 = rtcManager.a;
        if (interfaceC313400CAd2 != null) {
            interfaceC313400CAd2.LJIILLIIL(c0clc, true);
        }
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINK_MIC.getIntType(), this);
            iMessageManager.addMessageListener(MessageType.LINKER.getKey(), this);
            iMessageManager.addMessageListener(MessageType.LINK_SETTING_NOTIFY_MESSAGE.getKey(), this);
            iMessageManager.addMessageListener(MessageType.CONTROL.getKey(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        if (iMessage == null) {
            return;
        }
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            int mType = iLinkerMessageBridge.getMType();
            if (mType != 13) {
                if (mType == 24) {
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJJLJ(iLinkerMessageBridge);
                    Iterator it = ((ArrayList) this.o).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC313220C9l) it.next()).LLIIJLIL(iLinkerMessageBridge);
                    }
                    return;
                }
                return;
            }
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            long messageId = iLinkerMessageBridge.getMessageId();
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJZZIII(messageId);
            Iterator it2 = ((ArrayList) this.o).iterator();
            while (it2.hasNext()) {
                ((InterfaceC313250C9o) it2.next()).LJLIIIL(iLinkerMessageBridge);
            }
            return;
        }
        if (iMessage instanceof ILinkMicMessage) {
            if (((int) ((C0C9G) iMessage).getType()) == 4 && this.a.LJJ()) {
                this.h = true;
                return;
            }
            return;
        }
        if (iMessage instanceof ILinkSettingNotifyMessage) {
            ILinkSettingNotifyMessage iLinkSettingNotifyMessage = (ILinkSettingNotifyMessage) iMessage;
            if (iLinkSettingNotifyMessage.getPaidOrTimeLimitChangeContent() != null) {
                Iterator it3 = ((ArrayList) this.o).iterator();
                while (it3.hasNext()) {
                    ((InterfaceC313220C9l) it3.next()).LLJJJJLIIL(iLinkSettingNotifyMessage);
                }
                return;
            }
            return;
        }
        if ((iMessage instanceof IControlMessageBridge) && ((IControlMessageBridge) iMessage).getAction() == 3) {
            this.a.LJJLIIIJ("live end", false);
            if (this.a.LJJ()) {
                this.h = true;
            }
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void LIZLLL(String reqFrom, boolean z) {
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        InterfaceC313400CAd interfaceC313400CAd = this.a.a;
        if (interfaceC313400CAd != null) {
            Intrinsics.checkNotNull(interfaceC313400CAd);
            interfaceC313400CAd.LJIILLIIL(new C0CLC() { // from class: X.0C9O
                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZ() {
                    return C313020C8r.LJIIJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZIZ() {
                    return C313020C8r.LIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJFF(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                    return C313020C8r.LIZLLL(iLinkMicMessage);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJII(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                    return C313020C8r.LJIIL(iLinkerMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJI() {
                    return C313020C8r.LIZIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJII() {
                    return C313020C8r.LJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str, String str2) {
                    return C313020C8r.LJIIIZ(str, str2);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIZ() {
                    return C313020C8r.LJIIJJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJ() {
                    return C313020C8r.LJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJJI() {
                    return C313020C8r.LJIIIIZZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIL() {
                    return C313020C8r.LIZJ();
                }
            }, false);
            InterfaceC313400CAd interfaceC313400CAd2 = this.a.a;
            Intrinsics.checkNotNull(interfaceC313400CAd2);
            interfaceC313400CAd2.LIZLLL(reqFrom, z);
        }
    }

    @Override // X.InterfaceC313180C9h
    public final void LJIIJ(String reqFrom, boolean z) {
        long id;
        IRoom value;
        Intrinsics.checkNotNullParameter(reqFrom, "reqFrom");
        if (this.d) {
            return;
        }
        this.d = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        InteractLinkFullLinkMonitor.LJIJJ(reqFrom);
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        Single<C12M5<ILeaveChannelResponse>> singleLeave = linkApi.leave(id, reqFrom);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.r.add(singleLeave.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS2S1110100_6(this, z, reqFrom, jCurrentTimeMillis, 0), 116), new AConsumerS94S0100000_6((Function1) new ALambdaS10S1100100_6(this, reqFrom, jCurrentTimeMillis, 7), 116)));
    }

    @Override // X.InterfaceC313180C9h
    public final void LIZIZ(int i, int i2, Context context) {
        long id;
        IRoom mRoom;
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null && (mRoom = c0c9zLIZ.getMRoom()) != null) {
            id = mRoom.getId();
        } else {
            id = 0;
        }
        Single<C12M5<ILockPositionData>> singleLockPostion = linkApi.lockPostion(id, i, i2);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.r.add(singleLockPostion.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS0S0002100_6(i, i2, jCurrentTimeMillis, 2), 116), new AConsumerS94S0100000_6((Function1) new ALambdaS2S0102100_6(i, i2, jCurrentTimeMillis, context, 2), 116)));
    }
}
