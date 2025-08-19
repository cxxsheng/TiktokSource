package com.bytedance.android.livesdk.interactivity;

import X.C07QV;
import X.C1585610rFs;
import X.C1585850rGG;
import X.C1606420rnR;
import X.C1709906g2;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1578800r4t;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579360r5n;
import X.InterfaceC1579380r5p;
import X.InterfaceC1580710r7y;
import X.InterfaceC1580870r8E;
import X.InterfaceC1593920rTH;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.chatroom.helper.DataContextExtKt;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChatChannelLinkStateController;
import com.bytedance.android.livesdk.interactivity.api.utils.PSTopMessagePayload;
import com.bytedance.live.datacontext.ConstantKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class InteractivityContext extends InteractivityPlatformContext implements InterfaceC1580710r7y {
    public static final /* synthetic */ KProperty<Object>[] v1;
    public final C951570alE H0;
    public final C951570alE L0;
    public final C951570alE P;
    public final C951570alE P0;
    public final C951570alE Q;
    public final C951570alE R;
    public final C951570alE S;
    public final C951570alE T;
    public final C951570alE U;
    public final C951570alE V;
    public final C951570alE V0;
    public final C951570alE W;

    /* renamed from: X, reason: collision with root package name */
    public final C951570alE f6562X;

    /* renamed from: Y, reason: collision with root package name */
    public final C951570alE f6563Y;
    public final C951570alE Z;
    public final C951570alE b1;
    public final C951570alE g1;
    public final C951570alE p1;
    public final CompositeDisposable u1;

    @Override // X.InterfaceC1580710r7y
    public final InterfaceC1702406ep<InterfaceC1580870r8E> FG() {
        return (InterfaceC1702406ep) this.S.LIZ(this, v1[3]);
    }

    @Override // X.InterfaceC1580710r7y
    public final InterfaceC1702406ep<C1585850rGG> Fq() {
        return (InterfaceC1702406ep) this.H0.LIZ(this, v1[11]);
    }

    @Override // X.InterfaceC1580710r7y
    public final InterfaceC1702406ep<InterfaceC1579000r5D> MS() {
        return (InterfaceC1702406ep) this.Q.LIZ(this, v1[1]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1579360r5n> QF0() {
        return (InterfaceC1702406ep) this.f6562X.LIZ(this, v1[8]);
    }

    @Override // X.InterfaceC1580710r7y
    public final InterfaceC1702406ep<InterfaceC1578800r4t> RY0() {
        return (InterfaceC1702406ep) this.P0.LIZ(this, v1[13]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<InterfaceC1579360r5n> W60() {
        return (InterfaceC1702406ep) this.f6563Y.LIZ(this, v1[9]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<PSTopMessagePayload> XC() {
        return (InterfaceC1702406ep) this.g1.LIZ(this, v1[17]);
    }

    @Override // com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext, X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<C1709906g2> getDiggContext() {
        return (InterfaceC1702406ep) this.P.LIZ(this, v1[0]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<Integer> k70() {
        return (InterfaceC1702406ep) this.V.LIZ(this, v1[6]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1702406ep<Long> ml() {
        return (InterfaceC1702406ep) this.U.LIZ(this, v1[5]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<Boolean> q71() {
        return (InterfaceC1162204Zt) this.T.LIZ(this, v1[4]);
    }

    @Override // X.InterfaceC1580710r7y
    public final InterfaceC1702406ep<ChatChannelLinkStateController> qg0() {
        return (InterfaceC1702406ep) this.R.LIZ(this, v1[2]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1162204Zt<Integer> rj1() {
        return (InterfaceC1162204Zt) this.W.LIZ(this, v1[7]);
    }

    @Override // X.InterfaceC1580710r7y
    public final InterfaceC1702406ep<InterfaceC1593920rTH> ur() {
        return (InterfaceC1702406ep) this.L0.LIZ(this, v1[12]);
    }

    @Override // X.InterfaceC1583400rCJ
    public final InterfaceC1579380r5p FK() {
        InterfaceC1578800r4t value = RY0().getValue();
        if (value != null) {
            return value.zO0();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InteractivityContext.class, "diggContext", "getDiggContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InteractivityContext.class, "chatChannelManager", "getChatChannelManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InteractivityContext.class, "chatChannelLinkStateController", "getChatChannelLinkStateController()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InteractivityContext.class, "chatChannelLinkServiceManager", "getChatChannelLinkServiceManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InteractivityContext.class, "chatChannelLandscapeDialogState", "getChatChannelLandscapeDialogState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InteractivityContext.class, "userFansCountOnStart", "getUserFansCountOnStart()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(InteractivityContext.class, "userHonorLevelOnStart", "getUserHonorLevelOnStart()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(InteractivityContext.class, "markHighlightStatusCode", "getMarkHighlightStatusCode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(InteractivityContext.class, "publicScreenAreaStateManager", "getPublicScreenAreaStateManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(InteractivityContext.class, "multiChatTabAreaStateManager", "getMultiChatTabAreaStateManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(InteractivityContext.class, "psOperatePanelManager", "getPsOperatePanelManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(InteractivityContext.class, "miniAppPreloader", "getMiniAppPreloader()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(InteractivityContext.class, "highlightDataContext", "getHighlightDataContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(InteractivityContext.class, "anchorAsrContext", "getAnchorAsrContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(InteractivityContext.class, "liveRoomEnvStateHolder", "getLiveRoomEnvStateHolder()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(InteractivityContext.class, "chatImageBitmapMap", "getChatImageBitmapMap()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(InteractivityContext.class, "psOperatePanelItem", "getPsOperatePanelItem()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(InteractivityContext.class, "psTopMessage", "getPsTopMessage()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(InteractivityContext.class, "psHeightPlatformStrategyReporter", "getPsHeightPlatformStrategyReporter()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl19);
        v1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19};
    }

    public InteractivityContext() {
        C951570alE c951570alELIZIZ;
        C951570alE c951570alELIZIZ2;
        C951570alE c951570alELIZIZ3;
        C951570alE c951570alELIZIZ4;
        C951570alE c951570alELIZIZ5;
        C951570alE c951570alELIZIZ6;
        C951570alE c951570alELIZIZ7;
        C951570alE c951570alELIZIZ8;
        C951570alE c951570alELIZIZ9;
        C951570alE c951570alELIZIZ10;
        if (C07QV.LIZ()) {
            c951570alELIZIZ = DataContextExtKt.LIZ(this, "diggContext", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.P = c951570alELIZIZ;
        this.Q = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        if (C07QV.LIZ()) {
            c951570alELIZIZ2 = DataContextExtKt.LIZ(this, "chatChannelLinkStateController", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ2 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.R = c951570alELIZIZ2;
        if (C07QV.LIZ()) {
            c951570alELIZIZ3 = DataContextExtKt.LIZ(this, "chatChannelLinkServiceManager", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ3 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.S = c951570alELIZIZ3;
        this.T = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
        this.U = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.V = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.W = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        if (C07QV.LIZ()) {
            c951570alELIZIZ4 = DataContextExtKt.LIZ(this, "publicScreenAreaStateManager", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ4 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.f6562X = c951570alELIZIZ4;
        if (C07QV.LIZ()) {
            c951570alELIZIZ5 = DataContextExtKt.LIZ(this, "multiChatTabAreaStateManager", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ5 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.f6563Y = c951570alELIZIZ5;
        this.Z = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(208));
        if (C07QV.LIZ()) {
            c951570alELIZIZ6 = DataContextExtKt.LIZ(this, "miniAppPreloader", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ6 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.H0 = c951570alELIZIZ6;
        if (C07QV.LIZ()) {
            c951570alELIZIZ7 = DataContextExtKt.LIZ(this, "highlightDataContext", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ7 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.L0 = c951570alELIZIZ7;
        this.P0 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        if (C07QV.LIZ()) {
            c951570alELIZIZ8 = DataContextExtKt.LIZ(this, "liveRoomEnvStateHolder", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.V0 = c951570alELIZIZ8;
        C1606420rnR.LIZ(this, new HashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        if (C07QV.LIZ()) {
            c951570alELIZIZ9 = DataContextExtKt.LIZ(this, "psOperatePanelItem", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ9 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.b1 = c951570alELIZIZ9;
        if (C07QV.LIZ()) {
            c951570alELIZIZ10 = DataContextExtKt.LIZ(this, "psTopMessage", AFLambdaS355S0000000_3.get$arr$(158));
        } else {
            c951570alELIZIZ10 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        }
        this.g1 = c951570alELIZIZ10;
        this.p1 = ConstantKt.LIZ(this, new C1585610rFs(), AFLambdaS390S0000000_32.get$arr$(206));
        this.u1 = new CompositeDisposable();
    }
}
