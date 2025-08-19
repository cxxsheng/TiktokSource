package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.messagewindow.business.presenter.JsEventType;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Position;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardConstant$Result;
import com.bytedance.android.live.room.api.messagewindow.model.CommonCardInitScene;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sHN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624980sHN extends AbstractC1625090sHY implements InterfaceC1485640oed {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;

    /* renamed from: m, reason: collision with root package name */
    public C0AE7 f3511m;
    public final DataCenter n;
    public final Context o;
    public final CommonCardInitScene p;
    public final MsgWindowPosition q;
    public C1625080sHX r;
    public IRoom s;

    /* renamed from: t, reason: collision with root package name */
    public HybridCard f3512t;
    public ViewGroup u;
    public long v;
    public long w;
    public long x;
    public C956230ask y;
    public InterfaceC956240asl z;

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625110sHa
    public final DataCenter getDataCenter() {
        return this.n;
    }

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625070sHW
    public final MsgWindowPosition getPosition() {
        return this.q;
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
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCardLoadStart");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZI() {
        C1625080sHX c1625080sHX = this.r;
        if (c1625080sHX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1625080sHX = null;
        }
        c1625080sHX.LJJJJZ(this.f3512t, false);
        this.x += System.currentTimeMillis() - this.w;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHide");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJIIJI() {
        DataCenter dataCenter = this.n;
        IRoom iRoom = null;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        }
        this.s = iRoom;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onStart");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJ() {
        Integer num;
        C1625080sHX c1625080sHX = this.r;
        Integer num2 = null;
        if (c1625080sHX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1625080sHX = null;
        }
        c1625080sHX.LJJJJZ(this.f3512t, true);
        this.w = System.currentTimeMillis();
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_show");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.TOP_RIGHT.getValue()), "position");
            C0AE7 c0ae7 = this.f3511m;
            if (c0ae7 != null) {
                num = c0ae7.b;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            C0AE7 c0ae72 = this.f3511m;
            if (c0ae72 != null) {
                num2 = c0ae72.c;
            }
            c1624220sG9.LIZIZ(num2, "priority");
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onShow");
            interfaceC1623900sFdLIZ2.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
    }

    @Override // X.InterfaceC1485640oed
    public final void JG() {
        Integer num;
        ViewGroup viewGroup;
        HybridCard hybridCard = this.f3512t;
        Integer num2 = null;
        if (hybridCard != null) {
            ViewParent parent = hybridCard.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, hybridCard);
            }
            ViewGroup viewGroup2 = this.u;
            if (viewGroup2 != null) {
                viewGroup2.addView(hybridCard, new ViewGroup.LayoutParams(-1, -1));
            }
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCardLoadSuccess");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_result");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.TOP_RIGHT.getValue()), "position");
            C0AE7 c0ae7 = this.f3511m;
            if (c0ae7 != null) {
                num = c0ae7.b;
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
            c1624220sG92.LIZIZ(Integer.valueOf(CommonCardConstant$Position.TOP_RIGHT.getValue()), "position");
            C0AE7 c0ae72 = this.f3511m;
            if (c0ae72 != null) {
                num2 = c0ae72.b;
            }
            c1624220sG92.LIZIZ(num2, "type");
            c1624220sG92.LIZIZ(Long.valueOf(System.currentTimeMillis() - this.v), "cost_time");
            interfaceC1623900sFdLIZ3.LJ(c1624220sG92.LIZ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ea  */
    @Override // X.AbstractC1625090sHY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL() {
        /*
            r7 = this;
            X.0AE7 r0 = r7.f3511m
            java.lang.String r2 = "TopRightCommonCard"
            if (r0 == 0) goto Lc1
            X.0ACh r1 = r0.e
            if (r1 == 0) goto Lc1
            com.bytedance.android.livesdkapi.depend.model.live.LiveDSLModel r0 = r1.b
            if (r0 == 0) goto Lf8
            r0.getDslType()
        L11:
            java.lang.Integer r0 = r1.e
            java.lang.Integer r3 = r1.f
            java.lang.Integer r5 = r1.j
            java.lang.Integer r4 = r1.h
            if (r0 == 0) goto Lea
            int r0 = r0.intValue()
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1625060sHV.LIZ(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Lea
            int r6 = r1.intValue()
        L3b:
            if (r3 == 0) goto Ldc
            int r0 = r3.intValue()
            int r0 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            int r0 = r1.intValue()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = X.C1625060sHV.LIZ(r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto Ldc
            int r0 = r1.intValue()
        L5d:
            com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint r3 = new com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint
            r3.<init>(r6, r0)
            com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint$Position r0 = com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint.Position.TopRight
            r3.LIZIZ(r0)
            kotlin.jvm.internal.ALambdaS255S0300000_32 r1 = new kotlin.jvm.internal.ALambdaS255S0300000_32
            r0 = 2
            r1.<init>(r5, r7, r4, r0)
            r3.LIZ(r1)
            r7.LJJIJL(r3)
            X.0sFd r3 = X.C1623960sFj.LIZ()
            if (r3 == 0) goto Lc1
            com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder r4 = new com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder
            r4.<init>()
            r4.LIZLLL(r2)
            java.lang.String r0 = "setConstraint"
            r4.LIZJ(r0)
            com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint r0 = r7.f
            int r0 = r0.LIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "width"
            r4.LIZ(r1, r0)
            com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint r0 = r7.f
            int r0 = r0.LIZIZ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "height"
            r4.LIZ(r1, r0)
            com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint r0 = r7.f
            int r0 = r0.LJFF
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "right"
            r4.LIZ(r1, r0)
            com.bytedance.android.live.room.api.messagewindow.constraint.CardConstraint r0 = r7.f
            int r0 = r0.LJ
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "top"
            r4.LIZ(r1, r0)
            X.07YT r0 = r4.LIZIZ()
            r3.LIZ(r0)
        Lc1:
            X.0sFd r3 = X.C1623960sFj.LIZ()
            if (r3 == 0) goto Ldb
            com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder r1 = new com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder
            r1.<init>()
            r1.LIZLLL(r2)
            java.lang.String r0 = "onCreate"
            r1.LIZJ(r0)
            X.07YT r0 = r1.LIZIZ()
            r3.LIZ(r0)
        Ldb:
            return
        Ldc:
            kotlin.Lazy r0 = r7.C
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L5d
        Lea:
            kotlin.Lazy r0 = r7.B
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r6 = r0.intValue()
            goto L3b
        Lf8:
            com.bytedance.android.livesdkapi.depend.model.live.DslTypeInt r0 = com.bytedance.android.livesdkapi.depend.model.live.DslTypeInt.DslTypeSchema
            r0.getValue()
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1624980sHN.LJJIIJZLJL():void");
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIIZ() {
        Integer num;
        InterfaceC956410at2 value;
        C2323751Fqs c2323751Fqs;
        InterfaceC1603630riw roomDslService;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epIa;
        super.LJJIIZ();
        Integer num2 = null;
        if (this.r != null) {
            if (C06XN.LIZ.getValue().LJI()) {
                C1625080sHX c1625080sHX = this.r;
                if (c1625080sHX == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("presenter");
                    c1625080sHX = null;
                }
                C956230ask c956230ask = this.y;
                InterfaceC956240asl interfaceC956240asl = this.z;
                c1625080sHX.getClass();
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                if (iRoomContextService != null && (roomDslService = iRoomContextService.getRoomDslService(c1625080sHX.b, 0L)) != null && (interfaceC1702406epIa = roomDslService.Ia()) != null) {
                    value = interfaceC1702406epIa.getValue();
                } else {
                    value = null;
                }
                if (c956230ask != null && (c2323751Fqs = c956230ask.LIZ) != null && value != null) {
                    value.LIZLLL(c2323751Fqs, interfaceC956240asl);
                }
            } else {
                InterfaceC956240asl interfaceC956240asl2 = this.z;
                if (interfaceC956240asl2 != null) {
                    interfaceC956240asl2.release();
                }
            }
            C1625080sHX c1625080sHX2 = this.r;
            if (c1625080sHX2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                c1625080sHX2 = null;
            }
            c1625080sHX2.detachView();
        }
        ViewGroup viewGroup = this.u;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        this.f3512t = null;
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onDestroy");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_show_duration");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.TOP_RIGHT.getValue()), "position");
            C0AE7 c0ae7 = this.f3511m;
            if (c0ae7 != null) {
                num = c0ae7.b;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            C0AE7 c0ae72 = this.f3511m;
            if (c0ae72 != null) {
                num2 = c0ae72.c;
            }
            c1624220sG9.LIZIZ(num2, "priority");
            c1624220sG9.LIZIZ(Long.valueOf(this.x), "duration");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
        this.x = 0L;
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIJLIJ(HybridCard hybridCard) {
        this.f3512t = hybridCard;
    }

    @Override // X.AbstractC1625090sHY
    public final void LJJIL(C0AE7 c0ae7) {
        String dslData;
        C2323751Fqs c2323751Fqs;
        InterfaceC1702406ep<InterfaceC956410at2> interfaceC1702406epBl1;
        InterfaceC956410at2 value;
        List<String> list;
        LiveDSLModel liveDSLModel;
        C263000ACh c263000ACh = c0ae7.e;
        if (c263000ACh != null && (liveDSLModel = c263000ACh.b) != null) {
            dslData = liveDSLModel.getDslData();
        } else {
            dslData = null;
        }
        HashMap map = (HashMap) GsonProtectorUtils.fromJson(C0E5W.LIZJ, dslData, new C459201jn().getType());
        C263000ACh c263000ACh2 = c0ae7.e;
        if (c263000ACh2 != null && (list = c263000ACh2.c) != null) {
            for (Object obj : list) {
                if (map != null) {
                    map.remove(obj);
                }
            }
        }
        C956230ask c956230ask = this.y;
        if (c956230ask != null && (c2323751Fqs = c956230ask.LIZ) != null) {
            C04YF c04yf = MiddlewareRoomContext.y8;
            DataCenter dataCenter = this.n;
            c04yf.getClass();
            MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
            if (middlewareRoomContextLIZ != null && (interfaceC1702406epBl1 = middlewareRoomContextLIZ.Bl1()) != null && (value = interfaceC1702406epBl1.getValue()) != null) {
                value.LIZJ(map, c2323751Fqs);
            }
        }
        this.f3511m = c0ae7;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r6) {
        /*
            r5 = this;
            java.lang.String r4 = "activeClose"
            if (r6 == 0) goto L67
            java.lang.Object r1 = r6.get(r4)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4b
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.s
            r3 = 0
            if (r0 == 0) goto L65
            X.06WB r0 = r0.getOfficialChannelExtraInfo()
            if (r0 == 0) goto L65
            long r0 = r0.LJ
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L21:
            boolean r0 = X.C1625060sHV.LIZIZ(r0)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.s
            if (r0 == 0) goto L63
            long r0 = r0.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
        L35:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r5.s
            if (r0 == 0) goto L61
            java.lang.String r0 = r0.getOfficialChannelUidString()
        L3d:
            java.lang.String r1 = X.C1625060sHV.LIZJ(r2, r1, r0)
            X.0AE7 r0 = r5.f3511m
            if (r0 == 0) goto L47
            java.lang.Integer r3 = r0.b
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1624980sHN.LJJIZ(java.util.Map):void");
    }

    @Override // X.InterfaceC1485640oed
    public final void X7(String str) {
        Integer num;
        dismiss();
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCadLoadFail");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_result");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.TOP_RIGHT.getValue()), "position");
            C0AE7 c0ae7 = this.f3511m;
            if (c0ae7 != null) {
                num = c0ae7.b;
            } else {
                num = null;
            }
            c1624220sG9.LIZIZ(num, "type");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Result.FAIL.getValue()), "result");
            c1624220sG9.LIZIZ(str, "error_msg");
            interfaceC1623900sFdLIZ2.LJ(c1624220sG9.LIZ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00d5  */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.06GX, X.0sHX] */
    @Override // X.AbstractC1625090sHY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJIL(android.view.View r12) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1624980sHN.LJJIJIIJIL(android.view.View):void");
    }

    @Override // X.AbstractC1625090sHY, X.InterfaceC1625260sHp
    public final void LJIJI(InterfaceC2508409lX interfaceC2508409lX, String str) {
        C0AE7 c0ae7;
        C263000ACh c263000ACh;
        LiveDSLModel liveDSLModel;
        String dslData = null;
        if (interfaceC2508409lX instanceof C0AE7) {
            c0ae7 = (C0AE7) interfaceC2508409lX;
        } else {
            c0ae7 = null;
        }
        C1625080sHX c1625080sHX = this.r;
        if (c1625080sHX == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1625080sHX = null;
        }
        HybridCard hybridCard = this.f3512t;
        if (c0ae7 != null && (c263000ACh = c0ae7.e) != null && (liveDSLModel = c263000ACh.b) != null) {
            dslData = liveDSLModel.getDslData();
        }
        c1625080sHX.LJJJJZI(hybridCard, String.valueOf(dslData), str);
        if (c0ae7 != null) {
            this.f3511m = c0ae7;
        }
    }

    @Override // X.InterfaceC1485640oed
    public final void Ji(int i, String errorMessage) {
        Integer num;
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("onHybridCardLoadFallback");
            cardAlogParamsBuilder.LIZ(String.valueOf(i), "errorCode");
            cardAlogParamsBuilder.LIZ(errorMessage, "errorMessage");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ2 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_load_fallback");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.TOP_RIGHT.getValue()), "position");
            C0AE7 c0ae7 = this.f3511m;
            if (c0ae7 != null) {
                num = c0ae7.b;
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
            cardAlogParamsBuilder.LIZLLL("TopRightCommonCard");
            cardAlogParamsBuilder.LIZJ("handleJsEvent");
            cardAlogParamsBuilder.LIZ(eventType, "eventType");
            cardAlogParamsBuilder.LIZ(String.valueOf(map), "params");
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
        }
        int i = C1485630oec.LIZ[eventType.ordinal()];
        String str = "2";
        Integer num2 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    show();
                    InterfaceC1623900sFd interfaceC1623900sFdLIZ2 = C1623960sFj.LIZ();
                    if (interfaceC1623900sFdLIZ2 != null) {
                        CardAlogParamsBuilder cardAlogParamsBuilder2 = new CardAlogParamsBuilder();
                        cardAlogParamsBuilder2.LIZLLL("TopRightCommonCard");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handle js event: show card, card type: ");
                        C0AE7 c0ae7 = this.f3511m;
                        if (c0ae7 != null) {
                            num2 = c0ae7.b;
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
            LJJIZ(map);
            hide();
            InterfaceC1623900sFd interfaceC1623900sFdLIZ3 = C1623960sFj.LIZ();
            if (interfaceC1623900sFdLIZ3 == null) {
                return;
            }
            CardAlogParamsBuilder cardAlogParamsBuilder3 = new CardAlogParamsBuilder();
            cardAlogParamsBuilder3.LIZLLL("TopRightCommonCard");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handle js event: hide card, card type: ");
            C0AE7 c0ae72 = this.f3511m;
            if (c0ae72 != null) {
                num2 = c0ae72.b;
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
        LJJIZ(map);
        InterfaceC1623900sFd interfaceC1623900sFdLIZ4 = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ4 != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_destroy");
            c1624220sG9.LIZIZ(Integer.valueOf(CommonCardConstant$Position.TOP_RIGHT.getValue()), "position");
            C0AE7 c0ae73 = this.f3511m;
            if (c0ae73 != null) {
                num = c0ae73.b;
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
            cardAlogParamsBuilder4.LIZLLL("TopRightCommonCard");
            StringBuilder sb3 = new StringBuilder("handle js event: close card, card type: ");
            C0AE7 c0ae74 = this.f3511m;
            if (c0ae74 != null) {
                num2 = c0ae74.b;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1624980sHN(C0AE7 c0ae7, DataCenter dataCenter, int i, int i2, Context context, CommonCardInitScene initScene) {
        super(dataCenter, Integer.valueOf(i), i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initScene, "initScene");
        this.f3511m = c0ae7;
        this.n = dataCenter;
        this.o = context;
        this.p = initScene;
        this.q = MsgWindowPosition.TOP_RIGHT;
        this.v = System.currentTimeMillis();
        this.w = -1L;
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 12));
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(92));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(90));
        this.D = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(7));
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(91));
    }
}
