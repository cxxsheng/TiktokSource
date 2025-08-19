package com.bytedance.android.live.messagewindow.business.card;

import X.AbstractC1625090sHY;
import X.AbstractC1625410sI4;
import X.C06XN;
import X.C0A8N;
import X.C0AE9;
import X.C1359000lMN;
import X.C1485620oeb;
import X.C1485650oee;
import X.C1621630sBy;
import X.C1623960sFj;
import X.C1624060sFt;
import X.C1624220sG9;
import X.C1625060sHV;
import X.C1626040sJ5;
import X.C1808606vx;
import X.C2136508Im;
import X.C262980ACf;
import X.C263020ACj;
import X.InterfaceC1162204Zt;
import X.InterfaceC1485640oed;
import X.InterfaceC1591810rPs;
import X.InterfaceC1623900sFd;
import X.InterfaceC1624110sFy;
import X.InterfaceC1626060sJ7;
import X.InterfaceC2508409lX;
import Y.ATListenerS638S0100000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.messagewindow.business.presenter.BottomRightCommonCardPresenter;
import com.bytedance.android.live.messagewindow.business.presenter.JsEventType;
import com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Result;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.event.LiveBottomRightCardShowEvent;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class BottomRightCommonCard extends AbstractC1625090sHY implements InterfaceC1485640oed {
    public final Lazy A;
    public final Lazy B;
    public BottomRightCommonCardPresenter C;
    public IRoom D;
    public Disposable E;
    public long F;
    public long G;
    public long H;

    /* renamed from: m, reason: collision with root package name */
    public C0AE9 f6004m;
    public final DataCenter n;
    public final Context o;
    public HybridCard p;
    public final CommonCardInitScene q;
    public final int r;
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f6005t;
    public HybridCard u;
    public boolean v;
    public C1624060sFt w;
    public Animator x;
    public Animator y;
    public final Lazy z;

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        return this.n;
    }

    @Override // X.InterfaceC1625070sHW
    public final InterfaceC1624110sFy<?, ?> content() {
        InterfaceC1624110sFy.LIZ.getClass();
        return new C1359000lMN();
    }

    @Override // X.InterfaceC1485640oed
    public final void Mf() {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCardLoadStart");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    public final void LJJIZ() {
        ViewGroup viewGroup;
        HybridCard hybridCard = this.u;
        if (hybridCard != null) {
            ViewParent parent = hybridCard.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hybridCard);
            }
            ViewGroup viewGroup2 = this.f6005t;
            if (viewGroup2 != null) {
                viewGroup2.addView(hybridCard, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    public final void LJJJ() {
        Boolean boolLJJJJI = LJJJJI();
        if (boolLJJJJI != null && boolLJJJJI.booleanValue()) {
            boolLJJJJI.booleanValue();
            Disposable disposable = this.E;
            if (disposable != null) {
                disposable.dispose();
            }
            BottomRightCommonCardPresenter bottomRightCommonCardPresenter = this.C;
            if (bottomRightCommonCardPresenter != null) {
                this.E = bottomRightCommonCardPresenter.LJJJLIIL(this.h, this.D);
            }
        }
    }

    public final Boolean LJJJJI() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtGb;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        boolean zEquals = true;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(this.n, 0L)) != null && (interfaceC1162204ZtGb = roomDataContext.gb()) != null) {
            zEquals = Integer.valueOf(interfaceC1162204ZtGb.getValue().intValue()).equals(1);
        }
        return Boolean.valueOf(zEquals);
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZI() {
        BottomRightCommonCardPresenter bottomRightCommonCardPresenter = this.C;
        if (bottomRightCommonCardPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            bottomRightCommonCardPresenter = null;
        }
        bottomRightCommonCardPresenter.LJJJJZ(this.u, false);
        if (this.G > 0) {
            this.H += System.currentTimeMillis() - this.G;
            this.G = -1L;
        }
        DataCenter dataCenter = this.n;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_live_bottom_right_card_show", new LiveBottomRightCardShowEvent(false, 0));
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHide");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJIIJI() {
        HybridCard hybridCard = this.p;
        if (hybridCard != null) {
            this.u = hybridCard;
            this.v = true;
        }
        if (C06XN.LIZ.getValue().LIZ()) {
            LJJJJ();
        }
        DataCenter dataCenter = this.n;
        IRoom iRoom = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        }
        this.D = iRoom;
        LJJJ();
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onStart");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.InterfaceC1485640oed
    public final void JG() {
        Integer num;
        C0A8N c0a8n;
        Boolean bool;
        Integer num2;
        C0A8N c0a8n2;
        LJJIZ();
        C0AE9 c0ae9 = this.f6004m;
        Integer num3 = null;
        if (c0ae9 != null && (c0a8n = c0ae9.f) != null && (bool = c0a8n.a) != null && bool.booleanValue() && this.p == null) {
            bool.booleanValue();
            Animator animator = this.x;
            if (animator != null) {
                animator.cancel();
            }
            C0AE9 c0ae92 = this.f6004m;
            if (c0ae92 != null && (c0a8n2 = c0ae92.f) != null) {
                num2 = c0a8n2.b;
            } else {
                num2 = null;
            }
            Animator animatorLIZ = C2136508Im.LIZ(num2, true, this.f6005t);
            if (animatorLIZ != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorLIZ, new AnimatorListenerAdapter() { // from class: X.0sHU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Function0<Unit> function0;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1624060sFt c1624060sFt = this.a.w;
                        if (c1624060sFt != null && (function0 = c1624060sFt.LIZIZ) != null) {
                            function0.invoke();
                        }
                    }
                });
            } else {
                animatorLIZ = null;
            }
            this.x = animatorLIZ;
            if (animatorLIZ != null) {
                animatorLIZ.start();
            }
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCardLoadSuccess");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_result");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            C0AE9 c0ae93 = this.f6004m;
            if (c0ae93 != null) {
                num = c0ae93.a;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Result.SUCCESS.getValue()), "result");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ3 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ3 != null) {
            C1624220sG9 c1624220sG92 = new C1624220sG9("livesdk_common_card_load_time_cost");
            c1624220sG92.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            C0AE9 c0ae94 = this.f6004m;
            if (c0ae94 != null) {
                num3 = c0ae94.a;
            }
            c1624220sG92.LIZIZ(num3, "type");
            c1624220sG92.LIZIZ(Long.valueOf(System.currentTimeMillis() - this.F), "cost_time");
            interfaceC1623900sFdLIZ3.LJ(c1624220sG92.LIZ());
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZ() {
        Integer num;
        Integer num2;
        super.LJJIIZ();
        BottomRightCommonCardPresenter bottomRightCommonCardPresenter = this.C;
        if (bottomRightCommonCardPresenter != null) {
            bottomRightCommonCardPresenter.detachView();
        }
        HybridCard hybridCard = this.u;
        if (hybridCard != null) {
            hybridCard.release();
        }
        ViewGroup viewGroup = this.f6005t;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.u = null;
        this.v = false;
        Disposable disposable = this.E;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onDestroy");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        if (this.G > 0) {
            this.H += System.currentTimeMillis() - this.G;
            this.G = -1L;
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_show_duration");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            C0AE9 c0ae9 = this.f6004m;
            if (c0ae9 != null) {
                num = c0ae9.a;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            C0AE9 c0ae92 = this.f6004m;
            if (c0ae92 != null) {
                num2 = c0ae92.b;
            } else {
                num2 = null;
            }
            c1624220sG9.LIZIZ(num2, "priority");
            c1624220sG9.LIZIZ(Long.valueOf(this.H), "duration");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
        this.H = 0L;
        if (new SSettingKey<Boolean>() { // from class: X.0OlK
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Animator animator = this.x;
            if (animator != null) {
                animator.removeAllListeners();
            }
            Animator animator2 = this.y;
            if (animator2 != null) {
                animator2.removeAllListeners();
            }
        }
        if (new SSettingKey<Boolean>() { // from class: X.0OlL
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            Animator animator3 = this.x;
            if (animator3 != null) {
                animator3.cancel();
            }
            Animator animator4 = this.y;
            if (animator4 != null) {
                animator4.cancel();
            }
        }
        this.x = null;
        this.y = null;
        this.w = null;
    }

    public final void LJJJJ() {
        C263020ACj c263020ACj;
        Integer num;
        Integer num2;
        Integer num3;
        CardConstraint cardConstraintLJJJI;
        C0AE9 c0ae9 = this.f6004m;
        if (c0ae9 != null && (c263020ACj = c0ae9.d) != null) {
            if (Intrinsics.areEqual(LJJJJI(), Boolean.TRUE)) {
                cardConstraintLJJJI = LJJJI(c263020ACj.f, c263020ACj.g, c263020ACj.i, c263020ACj.h);
            } else {
                C262980ACf c262980ACf = c263020ACj.o;
                Integer num4 = null;
                if (c262980ACf != null) {
                    num = c262980ACf.b;
                    num2 = c262980ACf.c;
                    num3 = c262980ACf.e;
                    num4 = c262980ACf.d;
                } else {
                    num = null;
                    num2 = null;
                    num3 = null;
                }
                cardConstraintLJJJI = LJJJI(num, num2, num3, num4);
            }
            LJJIJL(cardConstraintLJJJI);
            InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ != null) {
                CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
                cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
                cardAlogParamsBuilder.LIZJ("setConstraint");
                cardAlogParamsBuilder.LIZ(Integer.valueOf(this.f.LIZ), "width");
                cardAlogParamsBuilder.LIZ(Integer.valueOf(this.f.LIZIZ), "height");
                cardAlogParamsBuilder.LIZ(Integer.valueOf(this.f.LJFF), "right");
                cardAlogParamsBuilder.LIZ(Integer.valueOf(this.f.LJI), "bottom");
                interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2 A[PHI: r1
      0x00a2: PHI (r1v1 X.09dI) = (r1v0 X.09dI), (r1v11 X.09dI) binds: [B:42:0x009e, B:8:0x0010] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1625090sHY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.messagewindow.business.card.BottomRightCommonCard.LJJIIJZLJL():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    @Override // X.AbstractC1625090sHY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJ() {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.messagewindow.business.card.BottomRightCommonCard.LJJIJ():void");
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJLIJ(HybridCard hybridCard) {
        this.p = hybridCard;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJIL(java.util.Map<java.lang.String, ? extends java.lang.Object> r6) {
        /*
            r5 = this;
            java.lang.String r4 = "activeClose"
            if (r6 == 0) goto L67
            java.lang.Object r1 = r6.get(r4)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.D
            r3 = 0
            if (r0 == 0) goto L65
            X.06WB r0 = r0.getOfficialChannelExtraInfo()
            if (r0 == 0) goto L65
            long r0 = r0.LJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L21:
            boolean r0 = X.C1625060sHV.LIZIZ(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.D
            if (r0 == 0) goto L63
            long r0 = r0.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L35:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.D
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getOfficialChannelUidString()
        L3d:
            java.lang.String r1 = X.C1625060sHV.LIZJ(r2, r1, r0)
            X.0AE9 r0 = r5.f6004m
            if (r0 == 0) goto L47
            java.lang.Integer r3 = r0.a
        L47:
            r0 = 1
            X.C637602Tz.LIZ(r3, r1, r0)
        L4b:
            if (r6 == 0) goto L67
            java.lang.Object r1 = r6.get(r4)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L67
            X.0sHi r0 = new X.0sHi
            r0.<init>()
        L5e:
            r5.l = r0
            return
        L61:
            r0 = r3
            goto L3d
        L63:
            r1 = r3
            goto L35
        L65:
            r0 = r3
            goto L21
        L67:
            X.0sHj r0 = new X.0sHj
            r0.<init>()
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.messagewindow.business.card.BottomRightCommonCard.LJJJIL(java.util.Map):void");
    }

    @Override // X.InterfaceC1485640oed
    public final void X7(String str) {
        Integer num;
        dismiss();
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCadLoadFail");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_result");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            C0AE9 c0ae9 = this.f6004m;
            if (c0ae9 != null) {
                num = c0ae9.a;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Result.FAIL.getValue()), "result");
            c1624220sG9.LIZIZ(str, "error_msg");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJIIJIL(View container) {
        ViewGroup viewGroup;
        Uri uriLIZJ;
        int iIntValue;
        Map<String, Object> linkedHashMap;
        C263020ACj c263020ACj;
        Integer num;
        String str;
        C263020ACj c263020ACj2;
        Intrinsics.checkNotNullParameter(container, "container");
        View view = this.h;
        BottomRightCommonCardPresenter bottomRightCommonCardPresenter = null;
        hybridCard = null;
        hybridCard = null;
        HybridCard hybridCard = null;
        if (view != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0_j_res_0x7f0ab1af);
        } else {
            viewGroup = null;
        }
        if (!(viewGroup instanceof ViewGroup)) {
            viewGroup = null;
        }
        this.f6005t = viewGroup;
        View view2 = this.h;
        if (view2 != null) {
            C0AE9 c0ae9 = this.f6004m;
            if (c0ae9 != null && (c263020ACj2 = c0ae9.d) != null) {
                str = c263020ACj2.p;
            } else {
                str = null;
            }
            view2.setContentDescription(str);
        }
        BottomRightCommonCardPresenter bottomRightCommonCardPresenter2 = this.C;
        if (bottomRightCommonCardPresenter2 != null) {
            bottomRightCommonCardPresenter2.attachView(this);
        } else {
            BottomRightCommonCardPresenter bottomRightCommonCardPresenter3 = new BottomRightCommonCardPresenter(this.n);
            bottomRightCommonCardPresenter3.attachView(this);
            this.C = bottomRightCommonCardPresenter3;
        }
        this.F = System.currentTimeMillis();
        HybridCard hybridCard2 = this.u;
        if (hybridCard2 == null) {
            C0AE9 c0ae92 = this.f6004m;
            if (c0ae92 != null && (uriLIZJ = C1626040sJ5.LIZJ(c0ae92)) != null) {
                BottomRightCommonCardPresenter bottomRightCommonCardPresenter4 = this.C;
                if (bottomRightCommonCardPresenter4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    bottomRightCommonCardPresenter4 = null;
                }
                Context context = this.o;
                C0AE9 c0ae93 = this.f6004m;
                if (c0ae93 != null && (c263020ACj = c0ae93.d) != null && (num = c263020ACj.f) != null) {
                    iIntValue = UtilityKotlinExtentionsKt.LJIIJ(num.intValue());
                } else {
                    iIntValue = ((Number) this.z.getValue()).intValue();
                }
                bottomRightCommonCardPresenter4.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                HybridCard hybridCard3 = ((IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class)).getHybridCard(context, uriLIZJ, iIntValue, new C1485650oee(bottomRightCommonCardPresenter4));
                if (hybridCard3 != null) {
                    BottomRightCommonCardPresenter bottomRightCommonCardPresenter5 = this.C;
                    if (bottomRightCommonCardPresenter5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        bottomRightCommonCardPresenter5 = null;
                    }
                    bottomRightCommonCardPresenter5.LJJJLL();
                    BottomRightCommonCardPresenter bottomRightCommonCardPresenter6 = this.C;
                    if (bottomRightCommonCardPresenter6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        bottomRightCommonCardPresenter6 = null;
                    }
                    bottomRightCommonCardPresenter6.LJJJLZIJ();
                    BottomRightCommonCardPresenter bottomRightCommonCardPresenter7 = this.C;
                    if (bottomRightCommonCardPresenter7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        bottomRightCommonCardPresenter7 = null;
                    }
                    bottomRightCommonCardPresenter7.LJJJJLL(hybridCard3);
                    BottomRightCommonCardPresenter bottomRightCommonCardPresenter8 = this.C;
                    if (bottomRightCommonCardPresenter8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        bottomRightCommonCardPresenter8 = null;
                    }
                    Observable<AbstractC1625410sI4> observableLJIIJJI = LJIIJJI();
                    InterfaceC1626060sJ7 interfaceC1626060sJ7LJJJJL = bottomRightCommonCardPresenter8.LJJJJL();
                    if (interfaceC1626060sJ7LJJJJL != null) {
                        interfaceC1626060sJ7LJJJJL.IV(hybridCard3, observableLJIIJJI);
                    }
                    BottomRightCommonCardPresenter bottomRightCommonCardPresenter9 = this.C;
                    if (bottomRightCommonCardPresenter9 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("presenter");
                        linkedHashMap = null;
                    } else {
                        C0AE9 c0ae94 = this.f6004m;
                        CommonCardInitScene initScene = this.q;
                        Intrinsics.checkNotNullParameter(initScene, "initScene");
                        InterfaceC1626060sJ7 interfaceC1626060sJ7LJJJJL2 = bottomRightCommonCardPresenter9.LJJJJL();
                        if (interfaceC1626060sJ7LJJJJL2 == null || (linkedHashMap = interfaceC1626060sJ7LJJJJL2.el0(c0ae94, initScene)) == null) {
                            linkedHashMap = new LinkedHashMap<>();
                        }
                    }
                    hybridCard3.load(null, linkedHashMap);
                    hybridCard = hybridCard3;
                }
            }
            this.u = hybridCard;
        } else if (this.p != null) {
            BottomRightCommonCardPresenter bottomRightCommonCardPresenter10 = this.C;
            if (bottomRightCommonCardPresenter10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                bottomRightCommonCardPresenter10 = null;
            }
            bottomRightCommonCardPresenter10.LJJJLL();
            BottomRightCommonCardPresenter bottomRightCommonCardPresenter11 = this.C;
            if (bottomRightCommonCardPresenter11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                bottomRightCommonCardPresenter11 = null;
            }
            bottomRightCommonCardPresenter11.LJJJLZIJ();
            BottomRightCommonCardPresenter bottomRightCommonCardPresenter12 = this.C;
            if (bottomRightCommonCardPresenter12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                bottomRightCommonCardPresenter = bottomRightCommonCardPresenter12;
            }
            bottomRightCommonCardPresenter.LJJJJLL(hybridCard2);
        }
        ATListenerS638S0100000_32 aTListenerS638S0100000_32 = new ATListenerS638S0100000_32(this, 0);
        HybridCard hybridCard4 = this.u;
        if (hybridCard4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(hybridCard4, aTListenerS638S0100000_32);
        }
        LJJJ();
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onViewCreate");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625260sHp
    public final void LJIJI(InterfaceC2508409lX interfaceC2508409lX, String str) {
        C0AE9 c0ae9;
        C263020ACj c263020ACj;
        String str2 = null;
        if (interfaceC2508409lX instanceof C0AE9) {
            c0ae9 = (C0AE9) interfaceC2508409lX;
        } else {
            c0ae9 = null;
        }
        if (this.C == null) {
            this.C = new BottomRightCommonCardPresenter(this.n);
        }
        BottomRightCommonCardPresenter bottomRightCommonCardPresenter = this.C;
        if (bottomRightCommonCardPresenter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            bottomRightCommonCardPresenter = null;
        }
        HybridCard hybridCard = this.u;
        if (hybridCard == null) {
            hybridCard = this.p;
        }
        if (c0ae9 != null && (c263020ACj = c0ae9.d) != null) {
            str2 = c263020ACj.j;
        }
        bottomRightCommonCardPresenter.LJJJJZI(hybridCard, str2, str);
        if (c0ae9 != null) {
            this.f6004m = c0ae9;
        }
    }

    @Override // X.InterfaceC1485640oed
    public final void Ji(int i, String errorMessage) {
        Integer num;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCardLoadFallback");
            cardAlogParamsBuilder.LIZ(String.valueOf(i), "errorCode");
            cardAlogParamsBuilder.LIZ(errorMessage, "errorMessage");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_fallback");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            C0AE9 c0ae9 = this.f6004m;
            if (c0ae9 != null) {
                num = c0ae9.a;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            c1624220sG9.LIZIZ(String.valueOf(i), "error_code");
            c1624220sG9.LIZIZ(errorMessage, "error_msg");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
    }

    @Override // X.InterfaceC1485640oed
    public final void ri(JsEventType eventType, Map<String, ? extends Object> map) {
        Integer num;
        Object obj;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("PortraitBottomRightCommonCard");
            cardAlogParamsBuilder.LIZJ("handleJsEvent");
            cardAlogParamsBuilder.LIZ(eventType, "eventType");
            cardAlogParamsBuilder.LIZ(String.valueOf(map), "params");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        int i = C1485620oeb.LIZ[eventType.ordinal()];
        String str = "2";
        Integer num2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    show();
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ2 != null) {
                        CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                        cardAlogParamsBuilder2.LIZLLL("PortraitBottomRightCommonCard");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handle js event: show card, card type: ");
                        C0AE9 c0ae9 = this.f6004m;
                        if (c0ae9 != null) {
                            num2 = c0ae9.a;
                        }
                        sb.append(num2);
                        cardAlogParamsBuilder2.LIZJ(StringBuilderCache.release(sb));
                        interfaceC1623900sFdLIZ2.LIZ(cardAlogParamsBuilder2.LIZIZ());
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            LJJJIL(map);
            hide();
            InterfaceC1623900sFd interfaceC1623900sFdLIZ3 = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ3 == null) {
                return;
            }
            CardAlogParamsBuilder cardAlogParamsBuilder3 = new CardAlogParamsBuilder();
            cardAlogParamsBuilder3.LIZLLL("PortraitBottomRightCommonCard");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle js event: hide card, card type: ");
            C0AE9 c0ae92 = this.f6004m;
            if (c0ae92 != null) {
                num2 = c0ae92.a;
            }
            sb2.append(num2);
            sb2.append("reason: ");
            if (map == null || !Intrinsics.areEqual(map.get("activeClose"), Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            }
            sb2.append(str);
            cardAlogParamsBuilder3.LIZJ(StringBuilderCache.release(sb2));
            interfaceC1623900sFdLIZ3.LIZ(cardAlogParamsBuilder3.LIZIZ());
            return;
        }
        LJJJIL(map);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ4 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ4 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_destroy");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.BOTTOM_RIGHT.getValue()), "position");
            C0AE9 c0ae93 = this.f6004m;
            if (c0ae93 != null) {
                num = c0ae93.a;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            if (map != null && Intrinsics.areEqual(map.get("activeClose"), Boolean.TRUE)) {
                obj = "2";
            } else {
                obj = ProfileManager.VERSION;
            }
            c1624220sG9.LIZIZ(obj, MiPushCommandMessage.KEY_REASON);
            interfaceC1623900sFdLIZ4.LJ(c1624220sG9.LIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ5 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ5 != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder4 = new CardAlogParamsBuilder();
            cardAlogParamsBuilder4.LIZLLL("PortraitBottomRightCommonCard");
            StringBuilder sb3 = new StringBuilder("handle js event: close card, card type: ");
            C0AE9 c0ae94 = this.f6004m;
            if (c0ae94 != null) {
                num2 = c0ae94.a;
            }
            sb3.append(num2);
            sb3.append(", reason: ");
            if (map == null || !Intrinsics.areEqual(map.get("activeClose"), Boolean.TRUE)) {
                str = ProfileManager.VERSION;
            }
            sb3.append(str);
            cardAlogParamsBuilder4.LIZJ(sb3.toString());
            interfaceC1623900sFdLIZ5.LIZ(cardAlogParamsBuilder4.LIZIZ());
        }
        dismiss();
    }

    public final CardConstraint LJJJI(Integer num, Integer num2, Integer num3, Integer num4) {
        CardConstraint cardConstraint;
        int iIntValue;
        int iIntValue2;
        if (!C1625060sHV.LIZ(num) && !C1625060sHV.LIZ(num2)) {
            if (num != null) {
                iIntValue = UtilityKotlinExtentionsKt.LJIIJ(num.intValue());
            } else {
                iIntValue = ((Number) this.z.getValue()).intValue();
            }
            if (num2 != null) {
                iIntValue2 = UtilityKotlinExtentionsKt.LJIIJ(num2.intValue());
            } else {
                iIntValue2 = ((Number) this.A.getValue()).intValue();
            }
            cardConstraint = new CardConstraint(new CardConstraint(iIntValue, iIntValue2));
        } else {
            cardConstraint = new CardConstraint(new CardConstraint(((Number) this.z.getValue()).intValue(), ((Number) this.A.getValue()).intValue()));
        }
        cardConstraint.LIZIZ(CardConstraint.Position.BottomRight);
        cardConstraint.LIZ(new ALambdaS255S0300000_32(this, num3, num4, 1));
        return cardConstraint;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomRightCommonCard(C0AE9 c0ae9, DataCenter dataCenter, int i, int i2, Context context, CommonCardInitScene initScene) {
        super(dataCenter, Integer.valueOf(i), i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        this.f6004m = c0ae9;
        this.n = dataCenter;
        this.o = context;
        this.p = null;
        this.q = initScene;
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(C1808606vx.LIZ(Boolean.valueOf(DataCenterMiddlewareExKt.isMiddlewareAnchor(dataCenter, false))));
        this.r = iLJIIIIZZ;
        this.s = iLJIIIIZZ + C1621630sBy.LIZJ(8.0f);
        this.z = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(89));
        this.A = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(87));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(88));
        this.F = System.currentTimeMillis();
        this.G = -1L;
    }
}
