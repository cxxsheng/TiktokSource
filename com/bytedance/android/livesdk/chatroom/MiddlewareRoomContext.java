package com.bytedance.android.livesdk.chatroom;

import X.C04W4;
import X.C04YF;
import X.C063G;
import X.C06KW;
import X.C06VK;
import X.C06ZD;
import X.C078C;
import X.C07A5;
import X.C07QV;
import X.C0C2N;
import X.C0C5F;
import X.C0C73;
import X.C0CCE;
import X.C1520605qb;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1625106Hu;
import X.C1627510sLS;
import X.C1783506ru;
import X.C1888507Lc;
import X.C310440BzT;
import X.C951570alE;
import X.InterfaceC1144304Sw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1163104a2;
import X.InterfaceC1455860nsb;
import X.InterfaceC1473450oKy;
import X.InterfaceC1591830rPu;
import X.InterfaceC1616790s4A;
import X.InterfaceC1618680s7D;
import X.InterfaceC1627390sLG;
import X.InterfaceC1627400sLH;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC1808906w0;
import X.InterfaceC312270C5u;
import X.InterfaceC639450Ovs;
import X.InterfaceC956410at2;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.helper.DataContextExtKt;
import com.bytedance.android.livesdk.chatroom.model.PadOrientation;
import com.bytedance.android.livesdk.chatroom.ui.RoomTimer;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.VS_ROOM_DRAWER_CONFIG;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.message.model.RoomRankMessage;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdk.widget.schedule.DelegateWidgetLoadTaskScheduler;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.live.LiveRoomState;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSConfigDrawer;
import com.bytedance.android.livesdkapi.floatview.FloatWindowRevisitParam;
import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.thirdrow.ThirdRowContentCount;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.datacontext.ConstantKt;
import com.google.gson.JsonObject;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public class MiddlewareRoomContext extends CommonRoomContext {
    public static final C04YF y8;
    public static final /* synthetic */ KProperty<Object>[] z8;
    public final C951570alE A;
    public final C951570alE A4;
    public final C951570alE A5;
    public final C951570alE A6;
    public final C951570alE A7;
    public final C951570alE B;
    public final C951570alE B4;
    public final C951570alE B5;
    public final C951570alE B6;
    public final C951570alE B7;
    public final C951570alE C;
    public final C951570alE C1;
    public final C951570alE C2;
    public final C951570alE C3;
    public final C951570alE C4;
    public final C951570alE C5;
    public final C951570alE C6;
    public final C951570alE C7;
    public final C951570alE D;
    public final C951570alE D4;
    public final C951570alE D5;
    public final C951570alE D6;
    public final C951570alE D7;
    public final C951570alE E;
    public final C951570alE E4;
    public final C951570alE E5;
    public final C951570alE E6;
    public final C951570alE E7;
    public final C951570alE F;
    public final C951570alE F4;
    public final C951570alE F5;
    public final C951570alE F6;
    public final C951570alE F7;
    public final C951570alE G;
    public final C951570alE G2;
    public final C951570alE G3;
    public final C951570alE G4;
    public final C951570alE G5;
    public final C951570alE G6;
    public final C951570alE G7;
    public final C951570alE H;
    public final C951570alE H0;
    public final C951570alE H1;
    public final C951570alE H2;
    public final C951570alE H3;
    public final C951570alE H4;
    public final C951570alE H5;
    public final C951570alE H6;
    public final C951570alE H7;
    public final C951570alE I;
    public final C951570alE I4;
    public final C951570alE I5;
    public final C951570alE I6;
    public final C951570alE I7;

    /* renamed from: J, reason: collision with root package name */
    public final C951570alE f6247J;
    public final C951570alE J4;
    public final C951570alE J5;
    public final C951570alE J6;
    public final C951570alE J7;
    public final C951570alE K;
    public final C951570alE K4;
    public final C951570alE K5;
    public final C951570alE K6;
    public final C951570alE K7;
    public final C951570alE L;
    public final C951570alE L0;
    public boolean L1;
    public final C951570alE L4;
    public final C951570alE L5;
    public final C951570alE L6;
    public final C951570alE L7;
    public final C951570alE M;
    public final C951570alE M4;
    public boolean M5;
    public final C951570alE M6;
    public final C951570alE M7;
    public final C951570alE N;
    public final C951570alE N4;
    public final C951570alE N5;
    public final C951570alE N6;
    public final C951570alE N7;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f6248O;
    public final C951570alE O4;
    public final C951570alE O5;
    public final C951570alE O6;
    public final C951570alE O7;
    public final float P;
    public final C951570alE P0;
    public final C951570alE P1;
    public final C951570alE P2;
    public final C951570alE P3;
    public final C951570alE P4;
    public final C951570alE P5;
    public final C951570alE P6;
    public final C951570alE P7;
    public final C951570alE Q;
    public final C951570alE Q4;
    public final C951570alE Q5;
    public final C951570alE Q6;
    public final C951570alE Q7;
    public final C951570alE R;
    public final C951570alE R4;
    public final C951570alE R5;
    public final C951570alE R6;
    public final C951570alE R7;
    public boolean S;
    public final C951570alE S4;
    public final C951570alE S5;
    public final C951570alE S6;
    public final C951570alE S7;
    public final C951570alE T;
    public final C951570alE T1;
    public final C951570alE T2;
    public final C951570alE T4;
    public final C951570alE T5;
    public final C951570alE T6;
    public final C951570alE T7;
    public final C951570alE U;
    public final C951570alE U4;
    public final C951570alE U5;
    public final C951570alE U6;
    public final C951570alE U7;
    public final C951570alE V;
    public final C951570alE V0;
    public final C951570alE V1;
    public final C951570alE V2;
    public final C951570alE V3;
    public final C951570alE V4;
    public final C951570alE V5;
    public final C951570alE V6;
    public final C951570alE V7;
    public final C951570alE W;
    public final C951570alE W4;
    public final C951570alE W5;
    public final C951570alE W6;
    public final C951570alE W7;

    /* renamed from: X, reason: collision with root package name */
    public final BehaviorSubject<BackendGeneratedData> f6249X;
    public final C951570alE X4;
    public final Map<String, String> X5;
    public final C951570alE X6;
    public final C951570alE X7;

    /* renamed from: Y, reason: collision with root package name */
    public final C951570alE f6250Y;
    public final C951570alE Y4;
    public final C951570alE Y5;
    public final C951570alE Y6;
    public final C951570alE Y7;
    public final C951570alE Z;
    public final C951570alE Z4;
    public final C951570alE Z5;
    public final C951570alE Z6;
    public final C951570alE Z7;
    public final C951570alE a5;
    public final C951570alE a6;
    public final C951570alE a7;
    public final C951570alE a8;
    public final C951570alE b1;
    public final C951570alE b2;
    public final C951570alE b4;
    public final C951570alE b5;
    public final C951570alE b6;
    public final C951570alE b7;
    public final C951570alE b8;
    public final C951570alE c5;
    public final C951570alE c6;
    public final C951570alE c7;
    public final C951570alE c8;
    public final C951570alE d5;
    public final C951570alE d6;
    public final C951570alE d7;
    public final C951570alE d8;
    public final C951570alE e5;
    public final C951570alE e6;
    public final C951570alE e7;
    public final C951570alE e8;
    public final C951570alE f5;
    public final C951570alE f6;
    public final C951570alE f7;
    public final C951570alE f8;
    public final C951570alE g1;
    public final C951570alE g2;
    public final C951570alE g5;
    public final C951570alE g6;
    public final C951570alE g7;
    public final C951570alE g8;
    public final C951570alE h5;
    public final C951570alE h6;
    public final C951570alE h7;
    public final C951570alE h8;
    public final C951570alE i;
    public final C951570alE i5;
    public final C951570alE i6;
    public FloatWindowRevisitParam i7;
    public final C951570alE i8;
    public final C951570alE j;
    public final C951570alE j5;
    public final C951570alE j6;
    public long j7;
    public final C951570alE j8;
    public final C951570alE k;
    public final C951570alE k4;
    public final C951570alE k5;
    public final C951570alE k6;
    public boolean k7;
    public final C951570alE k8;
    public final C951570alE l;
    public final C951570alE l4;
    public final C951570alE l5;
    public boolean l6;
    public final C951570alE l7;
    public final C951570alE l8;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference<AbsLivePlayerView> f6251m;
    public final C951570alE m4;
    public final C951570alE m5;
    public final C951570alE m6;
    public final C951570alE m7;
    public final C951570alE m8;
    public final C951570alE n;
    public final C951570alE n4;
    public final C951570alE n5;
    public final C951570alE n6;
    public boolean n7;
    public final C951570alE n8;
    public final C951570alE o;
    public final C951570alE o3;
    public final C951570alE o4;
    public final C951570alE o5;
    public final C951570alE o6;
    public final C951570alE o7;
    public final C951570alE o8;
    public final C951570alE p;
    public final C951570alE p1;
    public final C951570alE p2;
    public final C951570alE p4;
    public final C951570alE p5;
    public Map<String, Map<String, Long>> p6;
    public final C951570alE p7;
    public final C951570alE p8;
    public final C951570alE q;
    public final C951570alE q4;
    public final C951570alE q5;
    public final C951570alE q6;
    public final C951570alE q7;
    public final C951570alE q8;
    public final C951570alE r;
    public final C951570alE r4;
    public final C951570alE r5;
    public final C951570alE r6;
    public final C951570alE r7;
    public final C951570alE r8;
    public final C951570alE s;
    public final C951570alE s4;
    public final C951570alE s5;
    public final C951570alE s6;
    public final C951570alE s7;
    public final C951570alE s8;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f6252t;
    public final C951570alE t4;
    public final C951570alE t5;
    public final C951570alE t6;
    public final C951570alE t7;
    public final C951570alE t8;
    public final C951570alE u;
    public final C951570alE u1;
    public final C951570alE u2;
    public final C951570alE u4;
    public final C951570alE u5;
    public final C951570alE u6;
    public final C951570alE u7;
    public final C951570alE u8;
    public final C951570alE v;
    public final C951570alE v1;
    public final C951570alE v2;
    public final C951570alE v4;
    public final C951570alE v5;
    public final C951570alE v6;
    public final C951570alE v7;
    public final C951570alE v8;
    public final C951570alE w;
    public final C951570alE w4;
    public final C951570alE w5;
    public final C951570alE w6;
    public final C951570alE w7;
    public final C951570alE w8;
    public final C951570alE x;
    public final C951570alE x1;
    public final C951570alE x2;
    public final C951570alE x4;
    public final C951570alE x5;
    public final C951570alE x6;
    public final C951570alE x7;
    public final C951570alE x8;
    public final C951570alE y;
    public final C951570alE y1;
    public final C951570alE y2;
    public final C951570alE y4;
    public final C951570alE y5;
    public final C951570alE y6;
    public final C951570alE y7;
    public final C951570alE z;
    public final C951570alE z4;
    public final C951570alE z5;
    public final C951570alE z6;
    public final C951570alE z7;

    @JvmStatic
    public static final MiddlewareRoomContext Mm1(long j) {
        y8.getClass();
        return C04YF.LIZ(j, null);
    }

    public MiddlewareRoomContext() {
        Boolean bool = Boolean.FALSE;
        this.i = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.j = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.k = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(101));
        this.l = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "dynamicStrategy", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.n = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(109));
        ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(111));
        this.o = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "widgetLoadTaskScheduler", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.p = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(120));
        this.q = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "dispatchContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.r = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(126));
        this.s = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(133));
        this.f6252t = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.u = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.v = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.w = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.x = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.y = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.z = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.A = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.B = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "toolbarBubbleManager", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.C = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.D = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.E = C1606420rnR.LIZ(this, new HashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.F = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.G = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.H = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.I = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6247J = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.K = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.L = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.M = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.N = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6248O = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.P = 60.0f;
        this.Q = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.R = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.T = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.U = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.V = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.W = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        BehaviorSubject<BackendGeneratedData> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.f6249X = behaviorSubjectCreate;
        this.f6250Y = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Z = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.H0 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.L0 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.P0 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.V0 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.b1 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "micRoomStatusContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.g1 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "playModeLogContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.p1 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.u1 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "pageUIContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        Boolean bool2 = Boolean.TRUE;
        this.v1 = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.x1 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.y1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.C1 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.H1 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.P1 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.T1 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.V1 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.b2 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.g2 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.p2 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.u2 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "commonSlotViewModel", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.v2 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "tbContextViewModel", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.x2 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "compactTbLoader", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.y2 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "IToolbarComponentConfigRegister", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.C2 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.G2 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.H2 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "animationCenterScheduler", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.P2 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.T2 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.V2 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.o3 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "ceremonyViewModel", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.C3 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "newRoomAuthViewModel", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.G3 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.H3 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.P3 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.V3 = C1606420rnR.LIZ(this, new C0C2N(0, 1), AFLambdaS390S0000000_32.get$arr$(332));
        this.b4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.k4 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "videoTalkRoomSubScene", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.l4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.m4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.n4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.o4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.p4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.q4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.r4 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.s4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.t4 = C1606420rnR.LIZ(this, new MutableLiveData(), AFLambdaS390S0000000_32.get$arr$(332));
        this.u4 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(131));
        this.v4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.w4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.x4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.y4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.z4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.A4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.B4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.C4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.D4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.E4 = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.F4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.G4 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.H4 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "anchorInfoWidgetContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.I4 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.J4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.K4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.L4 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.M4 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.N4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.O4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.P4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Q4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.R4 = C1606420rnR.LIZ(this, -2, AFLambdaS390S0000000_32.get$arr$(332));
        this.S4 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.T4 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.U4 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.V4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.W4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.X4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Y4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Z4 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.a5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.b5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.c5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e5 = ConstantKt.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(328));
        this.f5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.g5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.h5 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "interactiveComponentContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.i5 = C1606420rnR.LIZ(this, 1, AFLambdaS390S0000000_32.get$arr$(332));
        this.j5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.k5 = C1606420rnR.LIZ(this, new C04W4(System.currentTimeMillis(), System.currentTimeMillis()), AFLambdaS390S0000000_32.get$arr$(332));
        this.l5 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.m5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.n5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.o5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.p5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.q5 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "dataCenter2", AFLambdaS355S0000000_3.get$arr$(105)) : ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(107));
        this.r5 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.s5 = ConstantKt.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(328));
        this.t5 = ConstantKt.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(328));
        this.u5 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.v5 = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.w5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.x5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.y5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.z5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.A5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.B5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.C5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.D5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.E5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.F5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.G5 = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.H5 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.I5 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(118));
        this.J5 = C1606420rnR.LIZ(this, new HashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.K5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.L5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.N5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.O5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.P5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Q5 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.R5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.S5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.T5 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.U5 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "cardContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.V5 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.W5 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "draggableWindowContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.X5 = new LinkedHashMap();
        this.Y5 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "rotateContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.Z5 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "expContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.a6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.b6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.c6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d6 = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
        this.e6 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.f6 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.g6 = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.h6 = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.i6 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.j6 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.k6 = C1606420rnR.LIZ(this, LiveRoomState.IDLE, AFLambdaS390S0000000_32.get$arr$(332));
        this.l6 = true;
        this.m6 = C1606420rnR.LIZ(this, 1, AFLambdaS390S0000000_32.get$arr$(332));
        this.n6 = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
        this.o6 = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
        this.q6 = C1606420rnR.LIZ(this, MapsKt__MapsKt.emptyMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.r6 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.s6 = C1606420rnR.LIZ(this, new ArrayList(), AFLambdaS390S0000000_32.get$arr$(332));
        this.t6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.u6 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.v6 = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
        this.w6 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.x6 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.y6 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.z6 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.A6 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "audienceRankContext", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.B6 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.C6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.D6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.E6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.F6 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.G6 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.H6 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.I6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.J6 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.K6 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.L6 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.M6 = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(116));
        this.N6 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.O6 = C1606420rnR.LIZ(this, "comment_area", AFLambdaS390S0000000_32.get$arr$(332));
        this.P6 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.Q6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.R6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.S6 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.T6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.U6 = C1606420rnR.LIZ(this, Unit.INSTANCE, AFLambdaS390S0000000_32.get$arr$(332));
        this.V6 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(BuildConfig.VERSION_CODE));
        this.W6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.X6 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Y6 = ConstantKt.LIZ(this, new CompositeDisposable(), AFLambdaS355S0000000_3.get$arr$(103));
        this.Z6 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.a7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.b7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.c7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.d7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f7 = C1606420rnR.LIZ(this, "0", AFLambdaS390S0000000_32.get$arr$(332));
        this.g7 = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(332));
        this.h7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.m7 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.o7 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(124));
        this.p7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.q7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.r7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.s7 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.t7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.u7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.w7 = C07QV.LIZ() ? DataContextExtKt.LIZ(this, "voiceTalkRoomSubScene", AFLambdaS355S0000000_3.get$arr$(158)) : ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.x7 = ConstantKt.LIZ(this, LiveMode.VIDEO, AFLambdaS390S0000000_32.get$arr$(328));
        this.y7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.z7 = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.A7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.B7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.C7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.D7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.E7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.F7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.G7 = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.H7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.I7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.J7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.K7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.L7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.M7 = ConstantKt.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(328));
        this.N7 = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.O7 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.P7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Q7 = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.R7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.S7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.T7 = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.U7 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.V7 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.W7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.X7 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Y7 = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(122));
        this.Z7 = C1606420rnR.LIZ(this, new C1625106Hu(0, 0, 0, 0), AFLambdaS390S0000000_32.get$arr$(332));
        this.a8 = C1606420rnR.LIZ(this, Float.valueOf(0.0f), AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.b8 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.c8 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d8 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e8 = C1606420rnR.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.f8 = C1606420rnR.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(112));
        this.g8 = C1606420rnR.LIZ(this, new Room(), AFLambdaS390S0000000_32.get$arr$(332));
        this.h8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.i8 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.j8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(114));
        this.k8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.l8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(130));
        this.m8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.n8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.o8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.p8 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.q8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.r8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.s8 = ConstantKt.LIZ(this, new ThirdRowContentCount(), AFLambdaS390S0000000_32.get$arr$(328));
        this.t8 = ConstantKt.LIZIZ(this, AFLambdaS355S0000000_3.get$arr$(128));
        this.u8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.v8 = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.w8 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.x8 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, TuplesKt.to("", ""), AFLambdaS390S0000000_32.get$arr$(332));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(MiddlewareRoomContext.class, "revenueInstanceInitialized", "getRevenueInstanceInitialized()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(MiddlewareRoomContext.class, "interactivityContext", "getInteractivityContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(MiddlewareRoomContext.class, "chatChannelCreator", "getChatChannelCreator()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dynamicStrategy", "getDynamicStrategy()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dslManager", "getDslManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dslTemplateCenter", "getDslTemplateCenter()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(MiddlewareRoomContext.class, "widgetLoadTaskScheduler", "getWidgetLoadTaskScheduler()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(MiddlewareRoomContext.class, "messageManager", "getMessageManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dispatchContext", "getDispatchContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(MiddlewareRoomContext.class, "seekMessageManager", "getSeekMessageManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(MiddlewareRoomContext.class, "wrdsManager", "getWrdsManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(MiddlewareRoomContext.class, "linkRoomSyncViewModel", "getLinkRoomSyncViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(MiddlewareRoomContext.class, "linkRoomSyncUsingLocalTime", "getLinkRoomSyncUsingLocalTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playbackContext", "getPlaybackContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isFirstFrameShown", "isFirstFrameShown()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isAppBackground", "isAppBackground()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(MiddlewareRoomContext.class, "roomUISizeGetter", "getRoomUISizeGetter()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(MiddlewareRoomContext.class, "videoSizeInfoGetter", "getVideoSizeInfoGetter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(MiddlewareRoomContext.class, "multitabSizeGetter", "getMultitabSizeGetter()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(MiddlewareRoomContext.class, "toolbarBubbleManager", "getToolbarBubbleManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(MiddlewareRoomContext.class, "permissionContext", "getPermissionContext()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(MiddlewareRoomContext.class, "userContext", "getUserContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(MiddlewareRoomContext.class, "enterRoomParams", "getEnterRoomParams()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(MiddlewareRoomContext.class, "cameraId", "getCameraId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(MiddlewareRoomContext.class, "clearDanmuForCameraChange", "getClearDanmuForCameraChange()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(MiddlewareRoomContext.class, "contentId", "getContentId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(MiddlewareRoomContext.class, "changingCamera", "getChangingCamera()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(MiddlewareRoomContext.class, "defaultContentId", "getDefaultContentId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(MiddlewareRoomContext.class, "sharePlatform", "getSharePlatform()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(MiddlewareRoomContext.class, "feedRespFrom", "getFeedRespFrom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(MiddlewareRoomContext.class, "currentMatchId", "getCurrentMatchId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(MiddlewareRoomContext.class, "streamTransitionAnimating", "getStreamTransitionAnimating()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(MiddlewareRoomContext.class, "cameraMessageShared", "getCameraMessageShared()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vsHybridPanelHeight", "getVsHybridPanelHeight()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vsHybridPanelFirstFrameHeight", "getVsHybridPanelFirstFrameHeight()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(MiddlewareRoomContext.class, "matchRoomMultiCameraPanelShowing", "getMatchRoomMultiCameraPanelShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(MiddlewareRoomContext.class, "matchPlayerControlInitComplete", "getMatchPlayerControlInitComplete()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(MiddlewareRoomContext.class, "landscapePlayerControlInit", "getLandscapePlayerControlInit()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(MiddlewareRoomContext.class, "totalStopTime", "getTotalStopTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(MiddlewareRoomContext.class, "roomBackendData", "getRoomBackendData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl40);
        PropertyReference1Impl propertyReference1Impl41 = new PropertyReference1Impl(MiddlewareRoomContext.class, "innerDrawEnterRoomWRDSPreloadUse", "getInnerDrawEnterRoomWRDSPreloadUse()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl41);
        PropertyReference1Impl propertyReference1Impl42 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasShortTouchInit", "getHasShortTouchInit()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl42);
        PropertyReference1Impl propertyReference1Impl43 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasBannerInit", "getHasBannerInit()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl43);
        PropertyReference1Impl propertyReference1Impl44 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasRankBackendRequest", "getHasRankBackendRequest()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl44);
        PropertyReference1Impl propertyReference1Impl45 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasRankShown", "getHasRankShown()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl45);
        PropertyReference1Impl propertyReference1Impl46 = new PropertyReference1Impl(MiddlewareRoomContext.class, "firstFrameTime", "getFirstFrameTime()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl46);
        PropertyReference1Impl propertyReference1Impl47 = new PropertyReference1Impl(MiddlewareRoomContext.class, "micRoomStatusContext", "getMicRoomStatusContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl47);
        PropertyReference1Impl propertyReference1Impl48 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playModeLogContext", "getPlayModeLogContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl48);
        PropertyReference1Impl propertyReference1Impl49 = new PropertyReference1Impl(MiddlewareRoomContext.class, "releaseAvPermissionEvent", "getReleaseAvPermissionEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl49);
        PropertyReference1Impl propertyReference1Impl50 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pageUIContext", "getPageUIContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl50);
        PropertyReference1Impl propertyReference1Impl51 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vrSensorOpened", "getVrSensorOpened()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl51);
        PropertyReference1Impl propertyReference1Impl52 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vrOrientationChangeByClick", "getVrOrientationChangeByClick()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl52);
        PropertyReference1Impl propertyReference1Impl53 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vrCleanModeAnchorViews", "getVrCleanModeAnchorViews()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl53);
        PropertyReference1Impl propertyReference1Impl54 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vrTetrisCreated", "getVrTetrisCreated()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl54);
        PropertyReference1Impl propertyReference1Impl55 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vrInImmersedMode", "getVrInImmersedMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl55);
        PropertyReference1Impl propertyReference1Impl56 = new PropertyReference1Impl(MiddlewareRoomContext.class, "landscapeClearStatusVM", "getLandscapeClearStatusVM()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl56);
        PropertyReference1Impl propertyReference1Impl57 = new PropertyReference1Impl(MiddlewareRoomContext.class, "morePanelDynamicController", "getMorePanelDynamicController()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl57);
        PropertyReference1Impl propertyReference1Impl58 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playFragmentPreLoadToolbarVM", "getPlayFragmentPreLoadToolbarVM()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl58);
        PropertyReference1Impl propertyReference1Impl59 = new PropertyReference1Impl(MiddlewareRoomContext.class, "toolbarLoadTimeStats", "getToolbarLoadTimeStats()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl59);
        PropertyReference1Impl propertyReference1Impl60 = new PropertyReference1Impl(MiddlewareRoomContext.class, "preloadToolbarManager", "getPreloadToolbarManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl60);
        PropertyReference1Impl propertyReference1Impl61 = new PropertyReference1Impl(MiddlewareRoomContext.class, "toolbarContainerImpl", "getToolbarContainerImpl()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl61);
        PropertyReference1Impl propertyReference1Impl62 = new PropertyReference1Impl(MiddlewareRoomContext.class, "commonSlotViewModel", "getCommonSlotViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl62);
        PropertyReference1Impl propertyReference1Impl63 = new PropertyReference1Impl(MiddlewareRoomContext.class, "tbContext", "getTbContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl63);
        PropertyReference1Impl propertyReference1Impl64 = new PropertyReference1Impl(MiddlewareRoomContext.class, "compactTbLoader", "getCompactTbLoader()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl64);
        PropertyReference1Impl propertyReference1Impl65 = new PropertyReference1Impl(MiddlewareRoomContext.class, "tbCompConfigRegister", "getTbCompConfigRegister()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl65);
        PropertyReference1Impl propertyReference1Impl66 = new PropertyReference1Impl(MiddlewareRoomContext.class, "curToolbarList", "getCurToolbarList()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl66);
        PropertyReference1Impl propertyReference1Impl67 = new PropertyReference1Impl(MiddlewareRoomContext.class, "curMorePanelList", "getCurMorePanelList()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl67);
        PropertyReference1Impl propertyReference1Impl68 = new PropertyReference1Impl(MiddlewareRoomContext.class, "animationCenterScheduler", "getAnimationCenterScheduler()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl68);
        PropertyReference1Impl propertyReference1Impl69 = new PropertyReference1Impl(MiddlewareRoomContext.class, "skipRoomStatsSync", "getSkipRoomStatsSync()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl69);
        PropertyReference1Impl propertyReference1Impl70 = new PropertyReference1Impl(MiddlewareRoomContext.class, "templateContext", "getTemplateContext()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl70);
        PropertyReference1Impl propertyReference1Impl71 = new PropertyReference1Impl(MiddlewareRoomContext.class, "templateDelegateHolder", "getTemplateDelegateHolder()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl71);
        PropertyReference1Impl propertyReference1Impl72 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ceremonyViewModel", "getCeremonyViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl72);
        PropertyReference1Impl propertyReference1Impl73 = new PropertyReference1Impl(MiddlewareRoomContext.class, "newRoomAuthViewModel", "getNewRoomAuthViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl73);
        PropertyReference1Impl propertyReference1Impl74 = new PropertyReference1Impl(MiddlewareRoomContext.class, "liveStream", "getLiveStream()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl74);
        PropertyReference1Impl propertyReference1Impl75 = new PropertyReference1Impl(MiddlewareRoomContext.class, "textAudioManager", "getTextAudioManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl75);
        PropertyReference1Impl propertyReference1Impl76 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ktvComponentMultiplePlayMode", "getKtvComponentMultiplePlayMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl76);
        PropertyReference1Impl propertyReference1Impl77 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasShownLinkFollowGuide", "getHasShownLinkFollowGuide()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl77);
        PropertyReference1Impl propertyReference1Impl78 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ktvHostConfig", "getKtvHostConfig()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl78);
        PropertyReference1Impl propertyReference1Impl79 = new PropertyReference1Impl(MiddlewareRoomContext.class, "curUserIsKtvHost", "getCurUserIsKtvHost()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl79);
        PropertyReference1Impl propertyReference1Impl80 = new PropertyReference1Impl(MiddlewareRoomContext.class, "videoTalkRoomSubScene", "getVideoTalkRoomSubScene()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl80);
        PropertyReference1Impl propertyReference1Impl81 = new PropertyReference1Impl(MiddlewareRoomContext.class, "videoTalkRoomPlayMethodList", "getVideoTalkRoomPlayMethodList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl81);
        PropertyReference1Impl propertyReference1Impl82 = new PropertyReference1Impl(MiddlewareRoomContext.class, "videoTalkRoomRoomModeList", "getVideoTalkRoomRoomModeList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl82);
        PropertyReference1Impl propertyReference1Impl83 = new PropertyReference1Impl(MiddlewareRoomContext.class, "voiceChatRoomLinkModeList", "getVoiceChatRoomLinkModeList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl83);
        PropertyReference1Impl propertyReference1Impl84 = new PropertyReference1Impl(MiddlewareRoomContext.class, "voiceChatRoomRoomModeList", "getVoiceChatRoomRoomModeList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl84);
        PropertyReference1Impl propertyReference1Impl85 = new PropertyReference1Impl(MiddlewareRoomContext.class, "voiceChatRoomPlayMethodList", "getVoiceChatRoomPlayMethodList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl85);
        PropertyReference1Impl propertyReference1Impl86 = new PropertyReference1Impl(MiddlewareRoomContext.class, "voiceChatRoomPlayingList", "getVoiceChatRoomPlayingList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl86);
        PropertyReference1Impl propertyReference1Impl87 = new PropertyReference1Impl(MiddlewareRoomContext.class, "linkRequestMonitor", "getLinkRequestMonitor()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl87);
        PropertyReference1Impl propertyReference1Impl88 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isFromLinkMicFloatWindow", "isFromLinkMicFloatWindow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl88);
        PropertyReference1Impl propertyReference1Impl89 = new PropertyReference1Impl(MiddlewareRoomContext.class, "newBusinessMsgArrived", "getNewBusinessMsgArrived()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl89);
        PropertyReference1Impl propertyReference1Impl90 = new PropertyReference1Impl(MiddlewareRoomContext.class, "updateLastEnterRoomTimeTask", "getUpdateLastEnterRoomTimeTask()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl90);
        PropertyReference1Impl propertyReference1Impl91 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isBannerRightBottom", "isBannerRightBottom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl91);
        PropertyReference1Impl propertyReference1Impl92 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isStreamHorizontal", "isStreamHorizontal()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl92);
        PropertyReference1Impl propertyReference1Impl93 = new PropertyReference1Impl(MiddlewareRoomContext.class, "streamSize", "getStreamSize()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl93);
        PropertyReference1Impl propertyReference1Impl94 = new PropertyReference1Impl(MiddlewareRoomContext.class, "liveFrameBitmap", "getLiveFrameBitmap()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl94);
        PropertyReference1Impl propertyReference1Impl95 = new PropertyReference1Impl(MiddlewareRoomContext.class, "endWatchLiveForCall", "getEndWatchLiveForCall()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl95);
        PropertyReference1Impl propertyReference1Impl96 = new PropertyReference1Impl(MiddlewareRoomContext.class, "headsetState", "getHeadsetState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl96);
        PropertyReference1Impl propertyReference1Impl97 = new PropertyReference1Impl(MiddlewareRoomContext.class, "wiredHeadsetConnectState", "getWiredHeadsetConnectState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl97);
        PropertyReference1Impl propertyReference1Impl98 = new PropertyReference1Impl(MiddlewareRoomContext.class, "wiredHeadsetActiveState", "getWiredHeadsetActiveState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl98);
        PropertyReference1Impl propertyReference1Impl99 = new PropertyReference1Impl(MiddlewareRoomContext.class, "wirelessHeadsetState", "getWirelessHeadsetState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl99);
        PropertyReference1Impl propertyReference1Impl100 = new PropertyReference1Impl(MiddlewareRoomContext.class, "liveTouchListenerList", "getLiveTouchListenerList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl100);
        PropertyReference1Impl propertyReference1Impl101 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isLoadLiveSourcePlugin", "isLoadLiveSourcePlugin()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl101);
        PropertyReference1Impl propertyReference1Impl102 = new PropertyReference1Impl(MiddlewareRoomContext.class, "roomContextInitHelperOnce", "getRoomContextInitHelperOnce()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl102);
        PropertyReference1Impl propertyReference1Impl103 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorInfoWidgetContext", "getAnchorInfoWidgetContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl103);
        PropertyReference1Impl propertyReference1Impl104 = new PropertyReference1Impl(MiddlewareRoomContext.class, "fromRequestId", "getFromRequestId()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl104);
        PropertyReference1Impl propertyReference1Impl105 = new PropertyReference1Impl(MiddlewareRoomContext.class, "fragmentInfoGetter", "getFragmentInfoGetter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl105);
        PropertyReference1Impl propertyReference1Impl106 = new PropertyReference1Impl(MiddlewareRoomContext.class, "interactionFragmentDoubleTap", "getInteractionFragmentDoubleTap()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl106);
        PropertyReference1Impl propertyReference1Impl107 = new PropertyReference1Impl(MiddlewareRoomContext.class, "interactionFragmentSwipeListener", "getInteractionFragmentSwipeListener()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl107);
        PropertyReference1Impl propertyReference1Impl108 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pixCurrentResourceId", "getPixCurrentResourceId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl108);
        PropertyReference1Impl propertyReference1Impl109 = new PropertyReference1Impl(MiddlewareRoomContext.class, "startWearPixProp", "getStartWearPixProp()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl109);
        PropertyReference1Impl propertyReference1Impl110 = new PropertyReference1Impl(MiddlewareRoomContext.class, "startRandomLink", "getStartRandomLink()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl110);
        PropertyReference1Impl propertyReference1Impl111 = new PropertyReference1Impl(MiddlewareRoomContext.class, "needStartLinkOnCloudRenderSuccess", "getNeedStartLinkOnCloudRenderSuccess()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl111);
        PropertyReference1Impl propertyReference1Impl112 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pixDismissLoadingDialog", "getPixDismissLoadingDialog()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl112);
        PropertyReference1Impl propertyReference1Impl113 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pixLinkLevel", "getPixLinkLevel()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl113);
        PropertyReference1Impl propertyReference1Impl114 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pixEffectUrlPrefix", "getPixEffectUrlPrefix()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl114);
        PropertyReference1Impl propertyReference1Impl115 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pixEnterFrom", "getPixEnterFrom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl115);
        PropertyReference1Impl propertyReference1Impl116 = new PropertyReference1Impl(MiddlewareRoomContext.class, "cleanMode", "getCleanMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl116);
        PropertyReference1Impl propertyReference1Impl117 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isCleanMode", "isCleanMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl117);
        PropertyReference1Impl propertyReference1Impl118 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isInZoom", "isInZoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl118);
        PropertyReference1Impl propertyReference1Impl119 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isHiboardShowing", "isHiboardShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl119);
        PropertyReference1Impl propertyReference1Impl120 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isShowFastGift", "isShowFastGift()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl120);
        PropertyReference1Impl propertyReference1Impl121 = new PropertyReference1Impl(MiddlewareRoomContext.class, "enableToolbarLog", "getEnableToolbarLog()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl121);
        PropertyReference1Impl propertyReference1Impl122 = new PropertyReference1Impl(MiddlewareRoomContext.class, "needForceStyle", "getNeedForceStyle()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl122);
        PropertyReference1Impl propertyReference1Impl123 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isLandscapeLock", "isLandscapeLock()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl123);
        PropertyReference1Impl propertyReference1Impl124 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isCompleteStreaming", "isCompleteStreaming()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl124);
        PropertyReference1Impl propertyReference1Impl125 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasShowFollowGuideDialog", "getHasShowFollowGuideDialog()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl125);
        PropertyReference1Impl propertyReference1Impl126 = new PropertyReference1Impl(MiddlewareRoomContext.class, "enterRoomTime", "getEnterRoomTime()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl126);
        PropertyReference1Impl propertyReference1Impl127 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isAnchorSettingPanelPlayModeRefresh", "isAnchorSettingPanelPlayModeRefresh()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl127);
        PropertyReference1Impl propertyReference1Impl128 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorPlayingVideo", "getAnchorPlayingVideo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl128);
        PropertyReference1Impl propertyReference1Impl129 = new PropertyReference1Impl(MiddlewareRoomContext.class, "interactiveComponentContext", "getInteractiveComponentContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl129);
        PropertyReference1Impl propertyReference1Impl130 = new PropertyReference1Impl(MiddlewareRoomContext.class, "orientationAfterChanged", "getOrientationAfterChanged()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl130);
        PropertyReference1Impl propertyReference1Impl131 = new PropertyReference1Impl(MiddlewareRoomContext.class, "showFullVideoButton", "getShowFullVideoButton()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl131);
        PropertyReference1Impl propertyReference1Impl132 = new PropertyReference1Impl(MiddlewareRoomContext.class, "seiTimePair", "getSeiTimePair()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl132);
        PropertyReference1Impl propertyReference1Impl133 = new PropertyReference1Impl(MiddlewareRoomContext.class, "paidLiveTicketSaleManager", "getPaidLiveTicketSaleManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl133);
        PropertyReference1Impl propertyReference1Impl134 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ticketConversionCardNeedAutoOpen", "getTicketConversionCardNeedAutoOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl134);
        PropertyReference1Impl propertyReference1Impl135 = new PropertyReference1Impl(MiddlewareRoomContext.class, "alwaysShowAbsolutePkScore", "getAlwaysShowAbsolutePkScore()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl135);
        PropertyReference1Impl propertyReference1Impl136 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isPkTopXContributor", "isPkTopXContributor()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl136);
        PropertyReference1Impl propertyReference1Impl137 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isHugeRewardPk", "isHugeRewardPk()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl137);
        PropertyReference1Impl propertyReference1Impl138 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isMultiPkState", "isMultiPkState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl138);
        PropertyReference1Impl propertyReference1Impl139 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isMultiAnchorLinkOn", "isMultiAnchorLinkOn()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl139);
        PropertyReference1Impl propertyReference1Impl140 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dataCenter", "getDataCenter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl140);
        PropertyReference1Impl propertyReference1Impl141 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dataCenter2", "getDataCenter2()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl141);
        PropertyReference1Impl propertyReference1Impl142 = new PropertyReference1Impl(MiddlewareRoomContext.class, "previewParameters", "getPreviewParameters()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl142);
        PropertyReference1Impl propertyReference1Impl143 = new PropertyReference1Impl(MiddlewareRoomContext.class, "needUpdateDotBroadcastToolbarBehaviorList", "getNeedUpdateDotBroadcastToolbarBehaviorList()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl143);
        PropertyReference1Impl propertyReference1Impl144 = new PropertyReference1Impl(MiddlewareRoomContext.class, "needUpdateDotBroadcastToolbarKeyList", "getNeedUpdateDotBroadcastToolbarKeyList()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl144);
        PropertyReference1Impl propertyReference1Impl145 = new PropertyReference1Impl(MiddlewareRoomContext.class, "mediaReviewStatus", "getMediaReviewStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl145);
        PropertyReference1Impl propertyReference1Impl146 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isRestartBroadcast", "isRestartBroadcast()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl146);
        PropertyReference1Impl propertyReference1Impl147 = new PropertyReference1Impl(MiddlewareRoomContext.class, "bottomBEFViewContainer", "getBottomBEFViewContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl147);
        PropertyReference1Impl propertyReference1Impl148 = new PropertyReference1Impl(MiddlewareRoomContext.class, "previewViewContainer", "getPreviewViewContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl148);
        PropertyReference1Impl propertyReference1Impl149 = new PropertyReference1Impl(MiddlewareRoomContext.class, "surfaceView", "getSurfaceView()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl149);
        PropertyReference1Impl propertyReference1Impl150 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isCasting", "isCasting()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl150);
        PropertyReference1Impl propertyReference1Impl151 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isCastingForAudience", "isCastingForAudience()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl151);
        PropertyReference1Impl propertyReference1Impl152 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isEverCast", "isEverCast()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl152);
        PropertyReference1Impl propertyReference1Impl153 = new PropertyReference1Impl(MiddlewareRoomContext.class, "shouldResumeCast", "getShouldResumeCast()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl153);
        PropertyReference1Impl propertyReference1Impl154 = new PropertyReference1Impl(MiddlewareRoomContext.class, "surfaceRenderViewRect", "getSurfaceRenderViewRect()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl154);
        PropertyReference1Impl propertyReference1Impl155 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isShowCastScreenUIByClickScreen", "isShowCastScreenUIByClickScreen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl155);
        PropertyReference1Impl propertyReference1Impl156 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isShowTitleUIByClickScreen", "isShowTitleUIByClickScreen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl156);
        PropertyReference1Impl propertyReference1Impl157 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isShowFullScreenUIByClickScreen", "isShowFullScreenUIByClickScreen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl157);
        PropertyReference1Impl propertyReference1Impl158 = new PropertyReference1Impl(MiddlewareRoomContext.class, "padAndPcPlayVm", "getPadAndPcPlayVm()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl158);
        PropertyReference1Impl propertyReference1Impl159 = new PropertyReference1Impl(MiddlewareRoomContext.class, "loggerHelper", "getLoggerHelper()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl159);
        PropertyReference1Impl propertyReference1Impl160 = new PropertyReference1Impl(MiddlewareRoomContext.class, "liveActivityContext", "getLiveActivityContext()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl160);
        PropertyReference1Impl propertyReference1Impl161 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorGamePromoteInLIveConfirmed", "getAnchorGamePromoteInLIveConfirmed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl161);
        PropertyReference1Impl propertyReference1Impl162 = new PropertyReference1Impl(MiddlewareRoomContext.class, "registerAnim", "getRegisterAnim()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl162);
        PropertyReference1Impl propertyReference1Impl163 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasAnchorPromote", "getHasAnchorPromote()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl163);
        PropertyReference1Impl propertyReference1Impl164 = new PropertyReference1Impl(MiddlewareRoomContext.class, "seasonAlbumTab", "getSeasonAlbumTab()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl164);
        PropertyReference1Impl propertyReference1Impl165 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorFinishLive", "getAnchorFinishLive()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl165);
        PropertyReference1Impl propertyReference1Impl166 = new PropertyReference1Impl(MiddlewareRoomContext.class, "audienceReplyPrepareInvite", "getAudienceReplyPrepareInvite()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl166);
        PropertyReference1Impl propertyReference1Impl167 = new PropertyReference1Impl(MiddlewareRoomContext.class, "audiencePrepareApply", "getAudiencePrepareApply()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl167);
        PropertyReference1Impl propertyReference1Impl168 = new PropertyReference1Impl(MiddlewareRoomContext.class, "msgCardContainer", "getMsgCardContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl168);
        PropertyReference1Impl propertyReference1Impl169 = new PropertyReference1Impl(MiddlewareRoomContext.class, "topLeftMsgCardContainer", "getTopLeftMsgCardContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl169);
        PropertyReference1Impl propertyReference1Impl170 = new PropertyReference1Impl(MiddlewareRoomContext.class, "topRightMsgCardContainer", "getTopRightMsgCardContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl170);
        PropertyReference1Impl propertyReference1Impl171 = new PropertyReference1Impl(MiddlewareRoomContext.class, "cardContext", "getCardContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl171);
        PropertyReference1Impl propertyReference1Impl172 = new PropertyReference1Impl(MiddlewareRoomContext.class, "floatingBannerManager", "getFloatingBannerManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl172);
        PropertyReference1Impl propertyReference1Impl173 = new PropertyReference1Impl(MiddlewareRoomContext.class, "draggableWindowContext", "getDraggableWindowContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl173);
        PropertyReference1Impl propertyReference1Impl174 = new PropertyReference1Impl(MiddlewareRoomContext.class, "rotateContext", "getRotateContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl174);
        PropertyReference1Impl propertyReference1Impl175 = new PropertyReference1Impl(MiddlewareRoomContext.class, "expContext", "getExpContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl175);
        PropertyReference1Impl propertyReference1Impl176 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isAnchorStableMode", "isAnchorStableMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl176);
        PropertyReference1Impl propertyReference1Impl177 = new PropertyReference1Impl(MiddlewareRoomContext.class, "multiAnchorControlLoaded", "getMultiAnchorControlLoaded()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl177);
        PropertyReference1Impl propertyReference1Impl178 = new PropertyReference1Impl(MiddlewareRoomContext.class, "revenueLinkHasLoad", "getRevenueLinkHasLoad()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl178);
        PropertyReference1Impl propertyReference1Impl179 = new PropertyReference1Impl(MiddlewareRoomContext.class, "countdownDuration", "getCountdownDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl179);
        PropertyReference1Impl propertyReference1Impl180 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorBizPanelViewModel", "getAnchorBizPanelViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl180);
        PropertyReference1Impl propertyReference1Impl181 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorStatusPanelStatus", "getAnchorStatusPanelStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl181);
        PropertyReference1Impl propertyReference1Impl182 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorVisibilityWhiteList", "getAnchorVisibilityWhiteList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl182);
        PropertyReference1Impl propertyReference1Impl183 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorVisibilityBlocklist", "getAnchorVisibilityBlocklist()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl183);
        PropertyReference1Impl propertyReference1Impl184 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playTogetherTrigger", "getPlayTogetherTrigger()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl184);
        PropertyReference1Impl propertyReference1Impl185 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playTogetherReportEvent", "getPlayTogetherReportEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl185);
        PropertyReference1Impl propertyReference1Impl186 = new PropertyReference1Impl(MiddlewareRoomContext.class, "fastStartLivePlayModes", "getFastStartLivePlayModes()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl186);
        PropertyReference1Impl propertyReference1Impl187 = new PropertyReference1Impl(MiddlewareRoomContext.class, "recentFastStartedLivePlayMode", "getRecentFastStartedLivePlayMode()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl187);
        PropertyReference1Impl propertyReference1Impl188 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playTogetherFloatWindowContainerGetter", "getPlayTogetherFloatWindowContainerGetter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl188);
        PropertyReference1Impl propertyReference1Impl189 = new PropertyReference1Impl(MiddlewareRoomContext.class, "audienceRoomState", "getAudienceRoomState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl189);
        PropertyReference1Impl propertyReference1Impl190 = new PropertyReference1Impl(MiddlewareRoomContext.class, "reportScreenOrientation", "getReportScreenOrientation()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl190);
        PropertyReference1Impl propertyReference1Impl191 = new PropertyReference1Impl(MiddlewareRoomContext.class, "enterRoomTimeStamp", "getEnterRoomTimeStamp()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl191);
        PropertyReference1Impl propertyReference1Impl192 = new PropertyReference1Impl(MiddlewareRoomContext.class, "liveDurationStartTime", "getLiveDurationStartTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl192);
        PropertyReference1Impl propertyReference1Impl193 = new PropertyReference1Impl(MiddlewareRoomContext.class, "enterRoomDurationLogMap", "getEnterRoomDurationLogMap()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl193);
        PropertyReference1Impl propertyReference1Impl194 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dynamicStrategyRoomHelper", "getDynamicStrategyRoomHelper()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl194);
        PropertyReference1Impl propertyReference1Impl195 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorPaidLiveCreateRights", "getAnchorPaidLiveCreateRights()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl195);
        PropertyReference1Impl propertyReference1Impl196 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorPaidReplayRight", "getAnchorPaidReplayRight()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl196);
        PropertyReference1Impl propertyReference1Impl197 = new PropertyReference1Impl(MiddlewareRoomContext.class, "openPanelInRoom", "getOpenPanelInRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl197);
        PropertyReference1Impl propertyReference1Impl198 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ownerIdOfSellTicket", "getOwnerIdOfSellTicket()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl198);
        PropertyReference1Impl propertyReference1Impl199 = new PropertyReference1Impl(MiddlewareRoomContext.class, "openPanelType", "getOpenPanelType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl199);
        PropertyReference1Impl propertyReference1Impl200 = new PropertyReference1Impl(MiddlewareRoomContext.class, "videoKtvType", "getVideoKtvType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl200);
        PropertyReference1Impl propertyReference1Impl201 = new PropertyReference1Impl(MiddlewareRoomContext.class, "platformActivityId", "getPlatformActivityId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl201);
        PropertyReference1Impl propertyReference1Impl202 = new PropertyReference1Impl(MiddlewareRoomContext.class, "profileOuterContext", "getProfileOuterContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl202);
        PropertyReference1Impl propertyReference1Impl203 = new PropertyReference1Impl(MiddlewareRoomContext.class, "audienceRankContext", "getAudienceRankContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl203);
        PropertyReference1Impl propertyReference1Impl204 = new PropertyReference1Impl(MiddlewareRoomContext.class, "autoLoginGuideLauncher", "getAutoLoginGuideLauncher()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl204);
        PropertyReference1Impl propertyReference1Impl205 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isRoomTitleMarqueed", "isRoomTitleMarqueed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl205);
        PropertyReference1Impl propertyReference1Impl206 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isAnchorNameMarqueed", "isAnchorNameMarqueed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl206);
        PropertyReference1Impl propertyReference1Impl207 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playerInInteractMode", "getPlayerInInteractMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl207);
        PropertyReference1Impl propertyReference1Impl208 = new PropertyReference1Impl(MiddlewareRoomContext.class, "layerConfigGetter", "getLayerConfigGetter()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl208);
        PropertyReference1Impl propertyReference1Impl209 = new PropertyReference1Impl(MiddlewareRoomContext.class, "widgetManager", "getWidgetManager()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl209);
        PropertyReference1Impl propertyReference1Impl210 = new PropertyReference1Impl(MiddlewareRoomContext.class, "tabHost", "getTabHost()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl210);
        PropertyReference1Impl propertyReference1Impl211 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isEnterByDraw", "isEnterByDraw()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl211);
        PropertyReference1Impl propertyReference1Impl212 = new PropertyReference1Impl(MiddlewareRoomContext.class, "userClose", "getUserClose()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl212);
        PropertyReference1Impl propertyReference1Impl213 = new PropertyReference1Impl(MiddlewareRoomContext.class, "curTabId", "getCurTabId()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl213);
        PropertyReference1Impl propertyReference1Impl214 = new PropertyReference1Impl(MiddlewareRoomContext.class, "userCityName", "getUserCityName()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl214);
        PropertyReference1Impl propertyReference1Impl215 = new PropertyReference1Impl(MiddlewareRoomContext.class, "landscapeTabsManager", "getLandscapeTabsManager()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl215);
        PropertyReference1Impl propertyReference1Impl216 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playAwemeVideoId", "getPlayAwemeVideoId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl216);
        PropertyReference1Impl propertyReference1Impl217 = new PropertyReference1Impl(MiddlewareRoomContext.class, "videoPlaySource", "getVideoPlaySource()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl217);
        PropertyReference1Impl propertyReference1Impl218 = new PropertyReference1Impl(MiddlewareRoomContext.class, "guideInfoViewModel", "getGuideInfoViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl218);
        PropertyReference1Impl propertyReference1Impl219 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playingAwemeVideoComment", "getPlayingAwemeVideoComment()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl219);
        PropertyReference1Impl propertyReference1Impl220 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isShowDSGuideAnim", "isShowDSGuideAnim()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl220);
        PropertyReference1Impl propertyReference1Impl221 = new PropertyReference1Impl(MiddlewareRoomContext.class, "dsGuideUrl", "getDsGuideUrl()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl221);
        PropertyReference1Impl propertyReference1Impl222 = new PropertyReference1Impl(MiddlewareRoomContext.class, "landscapeVideoQualityDialogShow", "getLandscapeVideoQualityDialogShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl222);
        PropertyReference1Impl propertyReference1Impl223 = new PropertyReference1Impl(MiddlewareRoomContext.class, "mockOpenAssetMessage", "getMockOpenAssetMessage()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl223);
        PropertyReference1Impl propertyReference1Impl224 = new PropertyReference1Impl(MiddlewareRoomContext.class, "profitInteractionDataContext", "getProfitInteractionDataContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl224);
        PropertyReference1Impl propertyReference1Impl225 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isMultiTabRoom", "isMultiTabRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl225);
        PropertyReference1Impl propertyReference1Impl226 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isBubbleInit", "isBubbleInit()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl226);
        PropertyReference1Impl propertyReference1Impl227 = new PropertyReference1Impl(MiddlewareRoomContext.class, "compositeDisposable", "getCompositeDisposable()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl227);
        PropertyReference1Impl propertyReference1Impl228 = new PropertyReference1Impl(MiddlewareRoomContext.class, "multiCameraContext", "getMultiCameraContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl228);
        PropertyReference1Impl propertyReference1Impl229 = new PropertyReference1Impl(MiddlewareRoomContext.class, "currentMatchInfo", "getCurrentMatchInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl229);
        PropertyReference1Impl propertyReference1Impl230 = new PropertyReference1Impl(MiddlewareRoomContext.class, "lastMatchInfo", "getLastMatchInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl230);
        PropertyReference1Impl propertyReference1Impl231 = new PropertyReference1Impl(MiddlewareRoomContext.class, "currentActiveTabId", "getCurrentActiveTabId()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl231);
        PropertyReference1Impl propertyReference1Impl232 = new PropertyReference1Impl(MiddlewareRoomContext.class, "mountCandy", "getMountCandy()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl232);
        PropertyReference1Impl propertyReference1Impl233 = new PropertyReference1Impl(MiddlewareRoomContext.class, "openDrawerWhenRoomOpen", "getOpenDrawerWhenRoomOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl233);
        PropertyReference1Impl propertyReference1Impl234 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vsLiveRecording", "getVsLiveRecording()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl234);
        PropertyReference1Impl propertyReference1Impl235 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isLiveLandSlideReturn", "isLiveLandSlideReturn()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl235);
        PropertyReference1Impl propertyReference1Impl236 = new PropertyReference1Impl(MiddlewareRoomContext.class, "playFragmentHash", "getPlayFragmentHash()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl236);
        PropertyReference1Impl propertyReference1Impl237 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isAnchorEffectInit", "isAnchorEffectInit()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl237);
        PropertyReference1Impl propertyReference1Impl238 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isOptLandscapeMargin", "isOptLandscapeMargin()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl238);
        PropertyReference1Impl propertyReference1Impl239 = new PropertyReference1Impl(MiddlewareRoomContext.class, "panelManager", "getPanelManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl239);
        PropertyReference1Impl propertyReference1Impl240 = new PropertyReference1Impl(MiddlewareRoomContext.class, "roomTitleAndAnchorNameTimer", "getRoomTitleAndAnchorNameTimer()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl240);
        PropertyReference1Impl propertyReference1Impl241 = new PropertyReference1Impl(MiddlewareRoomContext.class, "relevantLiveEnterRoomReqParams", "getRelevantLiveEnterRoomReqParams()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl241);
        PropertyReference1Impl propertyReference1Impl242 = new PropertyReference1Impl(MiddlewareRoomContext.class, "relevantLiveEnterRoomExtraParams", "getRelevantLiveEnterRoomExtraParams()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl242);
        PropertyReference1Impl propertyReference1Impl243 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ktvContext", "getKtvContext()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl243);
        PropertyReference1Impl propertyReference1Impl244 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ktvEnterShowOrderPanel", "getKtvEnterShowOrderPanel()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl244);
        PropertyReference1Impl propertyReference1Impl245 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ktvEnterShowOrderPanelPair", "getKtvEnterShowOrderPanelPair()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl245);
        PropertyReference1Impl propertyReference1Impl246 = new PropertyReference1Impl(MiddlewareRoomContext.class, "ktvEnterSource", "getKtvEnterSource()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl246);
        PropertyReference1Impl propertyReference1Impl247 = new PropertyReference1Impl(MiddlewareRoomContext.class, "openVoiceKtvRoom", "getOpenVoiceKtvRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl247);
        PropertyReference1Impl propertyReference1Impl248 = new PropertyReference1Impl(MiddlewareRoomContext.class, "voiceTalkRoomSubScene", "getVoiceTalkRoomSubScene()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl248);
        PropertyReference1Impl propertyReference1Impl249 = new PropertyReference1Impl(MiddlewareRoomContext.class, "liveMode", "getLiveMode()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl249);
        PropertyReference1Impl propertyReference1Impl250 = new PropertyReference1Impl(MiddlewareRoomContext.class, "widgetLoadedProperty", "getWidgetLoadedProperty()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl250);
        PropertyReference1Impl propertyReference1Impl251 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isPortraitInteraction", "isPortraitInteraction()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl251);
        PropertyReference1Impl propertyReference1Impl252 = new PropertyReference1Impl(MiddlewareRoomContext.class, "multiSceneEnterRoomStatistics", "getMultiSceneEnterRoomStatistics()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl252);
        PropertyReference1Impl propertyReference1Impl253 = new PropertyReference1Impl(MiddlewareRoomContext.class, "linkmicReturnRoomParams", "getLinkmicReturnRoomParams()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl253);
        PropertyReference1Impl propertyReference1Impl254 = new PropertyReference1Impl(MiddlewareRoomContext.class, "relevantLiveFromMusicDetailPage", "getRelevantLiveFromMusicDetailPage()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl254);
        PropertyReference1Impl propertyReference1Impl255 = new PropertyReference1Impl(MiddlewareRoomContext.class, "relevantLiveFromVideoBar", "getRelevantLiveFromVideoBar()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl255);
        PropertyReference1Impl propertyReference1Impl256 = new PropertyReference1Impl(MiddlewareRoomContext.class, "liveDrawListPosition", "getLiveDrawListPosition()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl256);
        PropertyReference1Impl propertyReference1Impl257 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isKeyboardOpen", "isKeyboardOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl257);
        PropertyReference1Impl propertyReference1Impl258 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isLiveEnd", "isLiveEnd()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl258);
        PropertyReference1Impl propertyReference1Impl259 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasCommerceEntrance", "getHasCommerceEntrance()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl259);
        PropertyReference1Impl propertyReference1Impl260 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasShowmTempAnim", "getHasShowmTempAnim()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl260);
        PropertyReference1Impl propertyReference1Impl261 = new PropertyReference1Impl(MiddlewareRoomContext.class, "userNicknameTempShow", "getUserNicknameTempShow()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl261);
        PropertyReference1Impl propertyReference1Impl262 = new PropertyReference1Impl(MiddlewareRoomContext.class, "userNicknameTempAnimFraction", "getUserNicknameTempAnimFraction()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl262);
        PropertyReference1Impl propertyReference1Impl263 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasCouponEntryShown", "getHasCouponEntryShown()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl263);
        PropertyReference1Impl propertyReference1Impl264 = new PropertyReference1Impl(MiddlewareRoomContext.class, "animationLayer", "getAnimationLayer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl264);
        PropertyReference1Impl propertyReference1Impl265 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isAnchor", "isAnchor()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl265);
        PropertyReference1Impl propertyReference1Impl266 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isFirstLoadFS", "isFirstLoadFS()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl266);
        PropertyReference1Impl propertyReference1Impl267 = new PropertyReference1Impl(MiddlewareRoomContext.class, "padOrientation", "getPadOrientation()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl267);
        PropertyReference1Impl propertyReference1Impl268 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pinchEnterRoom", "getPinchEnterRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl268);
        PropertyReference1Impl propertyReference1Impl269 = new PropertyReference1Impl(MiddlewareRoomContext.class, "enterClearType", "getEnterClearType()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl269);
        PropertyReference1Impl propertyReference1Impl270 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pinchLog", "getPinchLog()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl270);
        PropertyReference1Impl propertyReference1Impl271 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isReported", "isReported()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl271);
        PropertyReference1Impl propertyReference1Impl272 = new PropertyReference1Impl(MiddlewareRoomContext.class, "profileStyle", "getProfileStyle()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl272);
        PropertyReference1Impl propertyReference1Impl273 = new PropertyReference1Impl(MiddlewareRoomContext.class, "hasProfileStyleSmartSwitch", "getHasProfileStyleSmartSwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl273);
        PropertyReference1Impl propertyReference1Impl274 = new PropertyReference1Impl(MiddlewareRoomContext.class, "profileStyleSmartSwitch", "getProfileStyleSmartSwitch()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl274);
        PropertyReference1Impl propertyReference1Impl275 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isUserBannedTalk", "isUserBannedTalk()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl275);
        PropertyReference1Impl propertyReference1Impl276 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isHotMsgShow", "isHotMsgShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl276);
        PropertyReference1Impl propertyReference1Impl277 = new PropertyReference1Impl(MiddlewareRoomContext.class, "quickCommentManager", "getQuickCommentManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl277);
        PropertyReference1Impl propertyReference1Impl278 = new PropertyReference1Impl(MiddlewareRoomContext.class, "fromPortrait", "getFromPortrait()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl278);
        PropertyReference1Impl propertyReference1Impl279 = new PropertyReference1Impl(MiddlewareRoomContext.class, "pushCoverCache", "getPushCoverCache()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl279);
        PropertyReference1Impl propertyReference1Impl280 = new PropertyReference1Impl(MiddlewareRoomContext.class, "landscapeRootChange", "getLandscapeRootChange()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl280);
        PropertyReference1Impl propertyReference1Impl281 = new PropertyReference1Impl(MiddlewareRoomContext.class, "landscapeToolbarWidth", "getLandscapeToolbarWidth()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl281);
        PropertyReference1Impl propertyReference1Impl282 = new PropertyReference1Impl(MiddlewareRoomContext.class, "largePortraitMargin", "getLargePortraitMargin()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl282);
        PropertyReference1Impl propertyReference1Impl283 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isSandwichAdapter", "isSandwichAdapter()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl283);
        PropertyReference1Impl propertyReference1Impl284 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isRestoreSandwich", "isRestoreSandwich()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl284);
        PropertyReference1Impl propertyReference1Impl285 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isFromLinkMicApplyFloatWindow", "isFromLinkMicApplyFloatWindow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl285);
        PropertyReference1Impl propertyReference1Impl286 = new PropertyReference1Impl(MiddlewareRoomContext.class, "previewTrackParams", "getPreviewTrackParams()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl286);
        PropertyReference1Impl propertyReference1Impl287 = new PropertyReference1Impl(MiddlewareRoomContext.class, "interactionDataPreparedForToolbar", "getInteractionDataPreparedForToolbar()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl287);
        PropertyReference1Impl propertyReference1Impl288 = new PropertyReference1Impl(MiddlewareRoomContext.class, "prepareRoom", "getPrepareRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl288);
        PropertyReference1Impl propertyReference1Impl289 = new PropertyReference1Impl(MiddlewareRoomContext.class, "nextPreLoadRoom", "getNextPreLoadRoom()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl289);
        PropertyReference1Impl propertyReference1Impl290 = new PropertyReference1Impl(MiddlewareRoomContext.class, "isLiveRoomPreview", "isLiveRoomPreview()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl290);
        PropertyReference1Impl propertyReference1Impl291 = new PropertyReference1Impl(MiddlewareRoomContext.class, "interactivityMonitor", "getInteractivityMonitor()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl291);
        PropertyReference1Impl propertyReference1Impl292 = new PropertyReference1Impl(MiddlewareRoomContext.class, "shortTermIndicatorManager", "getShortTermIndicatorManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl292);
        PropertyReference1Impl propertyReference1Impl293 = new PropertyReference1Impl(MiddlewareRoomContext.class, "streamMessageManager", "getStreamMessageManager()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl293);
        PropertyReference1Impl propertyReference1Impl294 = new PropertyReference1Impl(MiddlewareRoomContext.class, "platformPlayerRoomDepend", "getPlatformPlayerRoomDepend()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl294);
        PropertyReference1Impl propertyReference1Impl295 = new PropertyReference1Impl(MiddlewareRoomContext.class, "curStatMessage", "getCurStatMessage()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl295);
        PropertyReference1Impl propertyReference1Impl296 = new PropertyReference1Impl(MiddlewareRoomContext.class, "curRankMessage", "getCurRankMessage()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl296);
        PropertyReference1Impl propertyReference1Impl297 = new PropertyReference1Impl(MiddlewareRoomContext.class, "externalConfigJudger", "getExternalConfigJudger()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl297);
        PropertyReference1Impl propertyReference1Impl298 = new PropertyReference1Impl(MiddlewareRoomContext.class, "injectRoomInfoProvider", "getInjectRoomInfoProvider()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl298);
        PropertyReference1Impl propertyReference1Impl299 = new PropertyReference1Impl(MiddlewareRoomContext.class, "injectRoomEventBus", "getInjectRoomEventBus()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl299);
        PropertyReference1Impl propertyReference1Impl300 = new PropertyReference1Impl(MiddlewareRoomContext.class, "shortTermIconFramework", "getShortTermIconFramework()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl300);
        PropertyReference1Impl propertyReference1Impl301 = new PropertyReference1Impl(MiddlewareRoomContext.class, "stopRoomTrigger", "getStopRoomTrigger()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl301);
        PropertyReference1Impl propertyReference1Impl302 = new PropertyReference1Impl(MiddlewareRoomContext.class, "thirdRowContentCount", "getThirdRowContentCount()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl302);
        PropertyReference1Impl propertyReference1Impl303 = new PropertyReference1Impl(MiddlewareRoomContext.class, "shortTermDynamicShowFramework", "getShortTermDynamicShowFramework()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl303);
        PropertyReference1Impl propertyReference1Impl304 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorStableViewModel", "getAnchorStableViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl304);
        PropertyReference1Impl propertyReference1Impl305 = new PropertyReference1Impl(MiddlewareRoomContext.class, "anchorRoomScopeViewModel", "getAnchorRoomScopeViewModel()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl305);
        PropertyReference1Impl propertyReference1Impl306 = new PropertyReference1Impl(MiddlewareRoomContext.class, "closeRoomInterceptors", "getCloseRoomInterceptors()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl306);
        PropertyReference1Impl propertyReference1Impl307 = new PropertyReference1Impl(MiddlewareRoomContext.class, "vsVoteActivityToolbarShow", "getVsVoteActivityToolbarShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl307);
        PropertyReference1Impl propertyReference1Impl308 = new PropertyReference1Impl(MiddlewareRoomContext.class, "roomTabAppointmentShowed", "getRoomTabAppointmentShowed()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl308);
        PropertyReference1Impl propertyReference1Impl309 = new PropertyReference1Impl(MiddlewareRoomContext.class, "keyRoomInfo", "getKeyRoomInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl309);
        z8 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40, propertyReference1Impl41, propertyReference1Impl42, propertyReference1Impl43, propertyReference1Impl44, propertyReference1Impl45, propertyReference1Impl46, propertyReference1Impl47, propertyReference1Impl48, propertyReference1Impl49, propertyReference1Impl50, propertyReference1Impl51, propertyReference1Impl52, propertyReference1Impl53, propertyReference1Impl54, propertyReference1Impl55, propertyReference1Impl56, propertyReference1Impl57, propertyReference1Impl58, propertyReference1Impl59, propertyReference1Impl60, propertyReference1Impl61, propertyReference1Impl62, propertyReference1Impl63, propertyReference1Impl64, propertyReference1Impl65, propertyReference1Impl66, propertyReference1Impl67, propertyReference1Impl68, propertyReference1Impl69, propertyReference1Impl70, propertyReference1Impl71, propertyReference1Impl72, propertyReference1Impl73, propertyReference1Impl74, propertyReference1Impl75, propertyReference1Impl76, propertyReference1Impl77, propertyReference1Impl78, propertyReference1Impl79, propertyReference1Impl80, propertyReference1Impl81, propertyReference1Impl82, propertyReference1Impl83, propertyReference1Impl84, propertyReference1Impl85, propertyReference1Impl86, propertyReference1Impl87, propertyReference1Impl88, propertyReference1Impl89, propertyReference1Impl90, propertyReference1Impl91, propertyReference1Impl92, propertyReference1Impl93, propertyReference1Impl94, propertyReference1Impl95, propertyReference1Impl96, propertyReference1Impl97, propertyReference1Impl98, propertyReference1Impl99, propertyReference1Impl100, propertyReference1Impl101, propertyReference1Impl102, propertyReference1Impl103, propertyReference1Impl104, propertyReference1Impl105, propertyReference1Impl106, propertyReference1Impl107, propertyReference1Impl108, propertyReference1Impl109, propertyReference1Impl110, propertyReference1Impl111, propertyReference1Impl112, propertyReference1Impl113, propertyReference1Impl114, propertyReference1Impl115, propertyReference1Impl116, propertyReference1Impl117, propertyReference1Impl118, propertyReference1Impl119, propertyReference1Impl120, propertyReference1Impl121, propertyReference1Impl122, propertyReference1Impl123, propertyReference1Impl124, propertyReference1Impl125, propertyReference1Impl126, propertyReference1Impl127, propertyReference1Impl128, propertyReference1Impl129, propertyReference1Impl130, propertyReference1Impl131, propertyReference1Impl132, propertyReference1Impl133, propertyReference1Impl134, propertyReference1Impl135, propertyReference1Impl136, propertyReference1Impl137, propertyReference1Impl138, propertyReference1Impl139, propertyReference1Impl140, propertyReference1Impl141, propertyReference1Impl142, propertyReference1Impl143, propertyReference1Impl144, propertyReference1Impl145, propertyReference1Impl146, propertyReference1Impl147, propertyReference1Impl148, propertyReference1Impl149, propertyReference1Impl150, propertyReference1Impl151, propertyReference1Impl152, propertyReference1Impl153, propertyReference1Impl154, propertyReference1Impl155, propertyReference1Impl156, propertyReference1Impl157, propertyReference1Impl158, propertyReference1Impl159, propertyReference1Impl160, propertyReference1Impl161, propertyReference1Impl162, propertyReference1Impl163, propertyReference1Impl164, propertyReference1Impl165, propertyReference1Impl166, propertyReference1Impl167, propertyReference1Impl168, propertyReference1Impl169, propertyReference1Impl170, propertyReference1Impl171, propertyReference1Impl172, propertyReference1Impl173, propertyReference1Impl174, propertyReference1Impl175, propertyReference1Impl176, propertyReference1Impl177, propertyReference1Impl178, propertyReference1Impl179, propertyReference1Impl180, propertyReference1Impl181, propertyReference1Impl182, propertyReference1Impl183, propertyReference1Impl184, propertyReference1Impl185, propertyReference1Impl186, propertyReference1Impl187, propertyReference1Impl188, propertyReference1Impl189, propertyReference1Impl190, propertyReference1Impl191, propertyReference1Impl192, propertyReference1Impl193, propertyReference1Impl194, propertyReference1Impl195, propertyReference1Impl196, propertyReference1Impl197, propertyReference1Impl198, propertyReference1Impl199, propertyReference1Impl200, propertyReference1Impl201, propertyReference1Impl202, propertyReference1Impl203, propertyReference1Impl204, propertyReference1Impl205, propertyReference1Impl206, propertyReference1Impl207, propertyReference1Impl208, propertyReference1Impl209, propertyReference1Impl210, propertyReference1Impl211, propertyReference1Impl212, propertyReference1Impl213, propertyReference1Impl214, propertyReference1Impl215, propertyReference1Impl216, propertyReference1Impl217, propertyReference1Impl218, propertyReference1Impl219, propertyReference1Impl220, propertyReference1Impl221, propertyReference1Impl222, propertyReference1Impl223, propertyReference1Impl224, propertyReference1Impl225, propertyReference1Impl226, propertyReference1Impl227, propertyReference1Impl228, propertyReference1Impl229, propertyReference1Impl230, propertyReference1Impl231, propertyReference1Impl232, propertyReference1Impl233, propertyReference1Impl234, propertyReference1Impl235, propertyReference1Impl236, propertyReference1Impl237, propertyReference1Impl238, propertyReference1Impl239, propertyReference1Impl240, propertyReference1Impl241, propertyReference1Impl242, propertyReference1Impl243, propertyReference1Impl244, propertyReference1Impl245, propertyReference1Impl246, propertyReference1Impl247, propertyReference1Impl248, propertyReference1Impl249, propertyReference1Impl250, propertyReference1Impl251, propertyReference1Impl252, propertyReference1Impl253, propertyReference1Impl254, propertyReference1Impl255, propertyReference1Impl256, propertyReference1Impl257, propertyReference1Impl258, propertyReference1Impl259, propertyReference1Impl260, propertyReference1Impl261, propertyReference1Impl262, propertyReference1Impl263, propertyReference1Impl264, propertyReference1Impl265, propertyReference1Impl266, propertyReference1Impl267, propertyReference1Impl268, propertyReference1Impl269, propertyReference1Impl270, propertyReference1Impl271, propertyReference1Impl272, propertyReference1Impl273, propertyReference1Impl274, propertyReference1Impl275, propertyReference1Impl276, propertyReference1Impl277, propertyReference1Impl278, propertyReference1Impl279, propertyReference1Impl280, propertyReference1Impl281, propertyReference1Impl282, propertyReference1Impl283, propertyReference1Impl284, propertyReference1Impl285, propertyReference1Impl286, propertyReference1Impl287, propertyReference1Impl288, propertyReference1Impl289, propertyReference1Impl290, propertyReference1Impl291, propertyReference1Impl292, propertyReference1Impl293, propertyReference1Impl294, propertyReference1Impl295, propertyReference1Impl296, propertyReference1Impl297, propertyReference1Impl298, propertyReference1Impl299, propertyReference1Impl300, propertyReference1Impl301, propertyReference1Impl302, propertyReference1Impl303, propertyReference1Impl304, propertyReference1Impl305, propertyReference1Impl306, propertyReference1Impl307, propertyReference1Impl308, propertyReference1Impl309};
        y8 = new C04YF();
    }

    @JvmStatic
    public static final MiddlewareRoomContext Lm1() {
        C04YF c04yf = y8;
        c04yf.getClass();
        c04yf.getClass();
        return C04YF.LIZ(0L, null);
    }

    public final InterfaceC1702406ep<C1627510sLS> Al1() {
        return (InterfaceC1702406ep) this.q.LIZ(this, z8[8]);
    }

    public final InterfaceC1162204Zt<Room> Am1() {
        return (InterfaceC1162204Zt) this.g8.LIZ(this, z8[287]);
    }

    public final InterfaceC1162204Zt<Boolean> An1() {
        return (InterfaceC1162204Zt) this.B5.LIZ(this, z8[151]);
    }

    public InterfaceC1702406ep<InterfaceC956410at2> Bl1() {
        return (InterfaceC1702406ep) this.n.LIZ(this, z8[4]);
    }

    public final InterfaceC1702406ep<C0C5F> Bm1() {
        return (InterfaceC1702406ep) this.r5.LIZ(this, z8[141]);
    }

    public final InterfaceC1702406ep<Unit> Bn1() {
        return (InterfaceC1702406ep) this.w.LIZ(this, z8[14]);
    }

    public InterfaceC1702406ep<IDynamicStrategyContext> Cl1() {
        return (InterfaceC1702406ep) this.l.LIZ(this, z8[3]);
    }

    public final InterfaceC1162704Zy<String> Cm1() {
        return (InterfaceC1162704Zy) this.q7.LIZ(this, z8[241]);
    }

    public final InterfaceC1162204Zt<Boolean> Cn1() {
        return (InterfaceC1162204Zt) this.N7.LIZ(this, z8[265]);
    }

    public final InterfaceC1162204Zt<Boolean> Dl1() {
        return (InterfaceC1162204Zt) this.Z4.LIZ(this, z8[120]);
    }

    public final InterfaceC1162704Zy<String> Dm1() {
        return (InterfaceC1162704Zy) this.p7.LIZ(this, z8[240]);
    }

    public final InterfaceC1162204Zt<Boolean> Dn1() {
        return (InterfaceC1162204Zt) this.W4.LIZ(this, z8[117]);
    }

    public final InterfaceC1162704Zy<Function2<Function0<Unit>, Function0<Unit>, Unit>> El1() {
        return (InterfaceC1162704Zy) this.z4.LIZ(this, z8[94]);
    }

    public final InterfaceC1162204Zt<Boolean> Em1() {
        return (InterfaceC1162204Zt) this.C7.LIZ(this, z8[253]);
    }

    public final InterfaceC1162204Zt<Boolean> En1() {
        return (InterfaceC1162204Zt) this.b5.LIZ(this, z8[122]);
    }

    public final InterfaceC1162204Zt<String> Fl1() {
        return (InterfaceC1162204Zt) this.Q7.LIZ(this, z8[268]);
    }

    public final InterfaceC1162204Zt<Integer> Fm1() {
        return (InterfaceC1162204Zt) this.m6.LIZ(this, z8[189]);
    }

    public final InterfaceC1702306eo<Boolean> Fn1() {
        return (InterfaceC1702306eo) this.G7.LIZ(this, z8[257]);
    }

    public final InterfaceC1162204Zt<Long> G2() {
        return (InterfaceC1162204Zt) this.n6.LIZ(this, z8[190]);
    }

    public final InterfaceC1162204Zt<Map<String, String>> Gl1() {
        return (InterfaceC1162204Zt) this.E.LIZ(this, z8[22]);
    }

    public final InterfaceC1162204Zt<Boolean> Gm1() {
        return (InterfaceC1162204Zt) this.c6.LIZ(this, z8[177]);
    }

    public final InterfaceC1162204Zt<String> Gn1() {
        return (InterfaceC1162204Zt) this.f7.LIZ(this, z8[234]);
    }

    public final InterfaceC1702306eo<Long> Hl1() {
        return (InterfaceC1702306eo) this.e5.LIZ(this, z8[125]);
    }

    public final InterfaceC1702406ep<RoomTimer> Hm1() {
        return (InterfaceC1702406ep) this.o7.LIZ(this, z8[239]);
    }

    public final InterfaceC1162204Zt<Boolean> Hn1() {
        return (InterfaceC1162204Zt) this.o5.LIZ(this, z8[138]);
    }

    public final InterfaceC1162704Zy<C078C> Il1() {
        return (InterfaceC1162704Zy) this.p8.LIZ(this, z8[296]);
    }

    public final InterfaceC1702406ep<InterfaceC1163104a2> Im1() {
        return (InterfaceC1702406ep) this.y.LIZ(this, z8[16]);
    }

    public final InterfaceC1162204Zt<Boolean> In1() {
        return (InterfaceC1162204Zt) this.W6.LIZ(this, z8[224]);
    }

    public final InterfaceC1162704Zy<ArrayList<Integer>> Jl1() {
        return (InterfaceC1162704Zy) this.i6.LIZ(this, z8[185]);
    }

    public final InterfaceC1702406ep<IMessageManager> Jm1() {
        return (InterfaceC1702406ep) this.r.LIZ(this, z8[9]);
    }

    public final InterfaceC1162204Zt<Boolean> Jn1() {
        return (InterfaceC1162204Zt) this.l7.LIZ(this, z8[237]);
    }

    public final InterfaceC1702406ep<Long> Kl1() {
        return (InterfaceC1702406ep) this.V0.LIZ(this, z8[45]);
    }

    public final InterfaceC1162204Zt<C04W4> Km1() {
        return (InterfaceC1162204Zt) this.k5.LIZ(this, z8[131]);
    }

    public final InterfaceC1702306eo<Boolean> Kn1() {
        return (InterfaceC1702306eo) this.v5.LIZ(this, z8[145]);
    }

    public final InterfaceC1162204Zt<Boolean> LJI() {
        return (InterfaceC1162204Zt) this.V4.LIZ(this, z8[116]);
    }

    public final InterfaceC1702406ep<IMessageManager> LJIIL() {
        return (InterfaceC1702406ep) this.p.LIZ(this, z8[7]);
    }

    public final InterfaceC1162204Zt<Boolean> LJJJJZI() {
        return (InterfaceC1162204Zt) this.z7.LIZ(this, z8[250]);
    }

    public final boolean LLFZ() {
        return pn1().isMergeVSRoom();
    }

    public final InterfaceC1162704Zy<InterfaceC1144304Sw<Pair<Fragment, FragmentManager>>> Ll1() {
        return (InterfaceC1162704Zy) this.J4.LIZ(this, z8[104]);
    }

    public final InterfaceC1162204Zt<Boolean> Ln1() {
        return (InterfaceC1162204Zt) this.C6.LIZ(this, z8[204]);
    }

    public final InterfaceC1162204Zt<Boolean> Ml1() {
        return (InterfaceC1162204Zt) this.X7.LIZ(this, z8[277]);
    }

    public final InterfaceC1162204Zt<Boolean> Mn1() {
        return (InterfaceC1162204Zt) this.b8.LIZ(this, z8[282]);
    }

    public final InterfaceC1162204Zt<Boolean> Nl1() {
        return (InterfaceC1162204Zt) this.N5.LIZ(this, z8[162]);
    }

    public final InterfaceC1702406ep<InterfaceC1627400sLH> Nm1() {
        return (InterfaceC1702406ep) this.q8.LIZ(this, z8[299]);
    }

    public final InterfaceC1162204Zt<Boolean> Nn1() {
        return (InterfaceC1162204Zt) this.E5.LIZ(this, z8[154]);
    }

    public final InterfaceC1162704Zy<Boolean> Ol1() {
        return (InterfaceC1162704Zy) this.L0.LIZ(this, z8[43]);
    }

    public final InterfaceC1702406ep<InterfaceC1627390sLG> Om1() {
        return (InterfaceC1702406ep) this.k8.LIZ(this, z8[291]);
    }

    public final InterfaceC1162204Zt<Boolean> On1() {
        return (InterfaceC1162204Zt) this.R6.LIZ(this, z8[219]);
    }

    public final InterfaceC1162704Zy<Boolean> Pl1() {
        return (InterfaceC1162704Zy) this.P0.LIZ(this, z8[44]);
    }

    public final InterfaceC1162204Zt<Boolean> Pm1() {
        return (InterfaceC1162204Zt) this.j5.LIZ(this, z8[130]);
    }

    public final InterfaceC1162204Zt<Boolean> Pn1() {
        return (InterfaceC1162204Zt) this.Y4.LIZ(this, z8[119]);
    }

    public final InterfaceC1162204Zt<Boolean> Ql1() {
        return (InterfaceC1162204Zt) this.P3.LIZ(this, z8[76]);
    }

    public final InterfaceC1162204Zt<Boolean> Qm1() {
        return (InterfaceC1162204Zt) this.O4.LIZ(this, z8[109]);
    }

    public final InterfaceC1162204Zt<Boolean> Qn1() {
        return (InterfaceC1162204Zt) this.G5.LIZ(this, z8[156]);
    }

    public final InterfaceC1162704Zy<Room> Rl1() {
        return (InterfaceC1162704Zy) this.f8.LIZ(this, z8[286]);
    }

    public final InterfaceC1162204Zt<Boolean> Rm1() {
        return (InterfaceC1162204Zt) this.N4.LIZ(this, z8[108]);
    }

    public final InterfaceC1162204Zt<Boolean> Rn1() {
        return (InterfaceC1162204Zt) this.F5.LIZ(this, z8[155]);
    }

    public final InterfaceC1702406ep<ViewModel> Sl1() {
        return (InterfaceC1702406ep) this.j.LIZ(this, z8[1]);
    }

    public final InterfaceC1702406ep<MessageStreamManager> Sm1() {
        return (InterfaceC1702406ep) this.l8.LIZ(this, z8[292]);
    }

    public final InterfaceC1162704Zy<Function0<Boolean>> Sn1() {
        return (InterfaceC1162704Zy) this.w4.LIZ(this, z8[91]);
    }

    public final InterfaceC1702406ep<InterfaceC1591830rPu> Tl1() {
        return (InterfaceC1702406ep) this.j8.LIZ(this, z8[290]);
    }

    public final InterfaceC1162204Zt<Boolean> Tm1() {
        return (InterfaceC1162204Zt) this.N.LIZ(this, z8[31]);
    }

    public final InterfaceC1162204Zt<C1625106Hu> Ul1() {
        return (InterfaceC1162204Zt) this.Z7.LIZ(this, z8[279]);
    }

    public final InterfaceC1162704Zy<WeakReference<SurfaceView>> Um1() {
        return (InterfaceC1162704Zy) this.y5.LIZ(this, z8[148]);
    }

    public final InterfaceC1702406ep<C0C73> Vl1() {
        return (InterfaceC1702406ep) this.r4.LIZ(this, z8[86]);
    }

    public final InterfaceC1702406ep<InterfaceC1808906w0> Vm1() {
        return (InterfaceC1702406ep) this.y2.LIZ(this, z8[64]);
    }

    public final InterfaceC1162204Zt<Map<String, String>> Wl1() {
        return (InterfaceC1162204Zt) this.J5.LIZ(this, z8[159]);
    }

    public final InterfaceC1702406ep<ViewModel> Wm1() {
        return (InterfaceC1702406ep) this.v2.LIZ(this, z8[62]);
    }

    public final InterfaceC1162704Zy<Integer> Xl1() {
        return (InterfaceC1162704Zy) this.E7.LIZ(this, z8[255]);
    }

    public final InterfaceC1162704Zy<ITemplateContext> Xm1() {
        return (InterfaceC1162704Zy) this.T2.LIZ(this, z8[69]);
    }

    public final InterfaceC1702306eo<LiveMode> Yl1() {
        return (InterfaceC1702306eo) this.x7.LIZ(this, z8[248]);
    }

    public final InterfaceC1162704Zy<Object> Ym1() {
        return (InterfaceC1162704Zy) this.V2.LIZ(this, z8[70]);
    }

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.K5.LIZ(this, z8[160]);
    }

    public final InterfaceC1162204Zt<List<View.OnTouchListener>> Zl1() {
        return (InterfaceC1162204Zt) this.E4.LIZ(this, z8[99]);
    }

    public final InterfaceC1702406ep<ViewModel> Zm1() {
        return (InterfaceC1702406ep) this.H3.LIZ(this, z8[74]);
    }

    public final InterfaceC1162204Zt<List<Integer>> al1() {
        return (InterfaceC1162204Zt) this.s6.LIZ(this, z8[194]);
    }

    public final InterfaceC1702406ep<C06ZD> am1() {
        return (InterfaceC1702406ep) this.I5.LIZ(this, z8[158]);
    }

    public final InterfaceC1702306eo<ThirdRowContentCount> an1() {
        return (InterfaceC1702306eo) this.s8.LIZ(this, z8[301]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.g5.LIZ(this, z8[127]);
    }

    public final InterfaceC1616790s4A<Boolean> bm1() {
        return (InterfaceC1616790s4A) this.U.LIZ(this, z8[36]);
    }

    public final InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> bn1() {
        return (InterfaceC1702406ep) this.B.LIZ(this, z8[19]);
    }

    public final InterfaceC1702406ep<C063G> cl1() {
        return (InterfaceC1702406ep) this.v8.LIZ(this, z8[304]);
    }

    public final InterfaceC1162204Zt<Integer> cm1() {
        return (InterfaceC1162204Zt) this.u5.LIZ(this, z8[144]);
    }

    public final InterfaceC1702406ep<ViewModel> cn1() {
        return (InterfaceC1702406ep) this.b2.LIZ(this, z8[58]);
    }

    public final InterfaceC1702406ep<InterfaceC1455860nsb> dl1() {
        return (InterfaceC1702406ep) this.u8.LIZ(this, z8[303]);
    }

    public final InterfaceC1162204Zt<Boolean> dm1() {
        return (InterfaceC1162204Zt) this.b6.LIZ(this, z8[176]);
    }

    public final InterfaceC1616790s4A<Boolean> dn1() {
        return (InterfaceC1616790s4A) this.J6.LIZ(this, z8[211]);
    }

    public final InterfaceC1162204Zt<Integer> el1() {
        return (InterfaceC1162204Zt) this.f6.LIZ(this, z8[180]);
    }

    public final InterfaceC1702406ep<ViewModel> em1() {
        return (InterfaceC1702406ep) this.Z6.LIZ(this, z8[227]);
    }

    public final InterfaceC1702406ep<C07A5> en1() {
        return (InterfaceC1702406ep) this.D.LIZ(this, z8[21]);
    }

    public final InterfaceC1162204Zt<List<User>> fl1() {
        return (InterfaceC1162204Zt) this.g6.LIZ(this, z8[181]);
    }

    public final InterfaceC1162704Zy<Object> fm1() {
        return (InterfaceC1162704Zy) this.A7.LIZ(this, z8[251]);
    }

    public final InterfaceC1162204Zt<String> fn1() {
        return (InterfaceC1162204Zt) this.O6.LIZ(this, z8[216]);
    }

    public final InterfaceC1162204Zt<Long> getCameraId() {
        return (InterfaceC1162204Zt) this.F.LIZ(this, z8[23]);
    }

    public final InterfaceC1162204Zt<Integer> getCleanMode() {
        return (InterfaceC1162204Zt) this.U4.LIZ(this, z8[115]);
    }

    public final InterfaceC1702406ep<InterfaceC639450Ovs> getLiveStream() {
        return (InterfaceC1702406ep) this.G3.LIZ(this, z8[73]);
    }

    public final InterfaceC1702406ep<ViewModel> gl1() {
        return (InterfaceC1702406ep) this.A6.LIZ(this, z8[202]);
    }

    public final InterfaceC1702406ep<ViewModel> gm1() {
        return (InterfaceC1702406ep) this.C3.LIZ(this, z8[72]);
    }

    public final InterfaceC1162704Zy<C06KW> gn1() {
        return (InterfaceC1162704Zy) this.z.LIZ(this, z8[17]);
    }

    public final InterfaceC1162204Zt<LiveRoomState> hl1() {
        return (InterfaceC1162204Zt) this.k6.LIZ(this, z8[188]);
    }

    public final InterfaceC1162204Zt<Boolean> hm1() {
        return (InterfaceC1162204Zt) this.d7.LIZ(this, z8[232]);
    }

    public final InterfaceC1702406ep<C0CCE> hn1() {
        return (InterfaceC1702406ep) this.k4.LIZ(this, z8[79]);
    }

    public final InterfaceC1162704Zy<WeakReference<ViewGroup>> il1() {
        return (InterfaceC1162704Zy) this.w5.LIZ(this, z8[146]);
    }

    public final InterfaceC1162204Zt<Integer> im1() {
        return (InterfaceC1162204Zt) this.w6.LIZ(this, z8[198]);
    }

    public final InterfaceC1702406ep<InterfaceC312270C5u> in1() {
        return (InterfaceC1702406ep) this.w7.LIZ(this, z8[247]);
    }

    public final InterfaceC1702306eo<Boolean> isAnchor() {
        return (InterfaceC1702306eo) this.M7.LIZ(this, z8[264]);
    }

    public final InterfaceC1162204Zt<Boolean> isCasting() {
        return (InterfaceC1162204Zt) this.z5.LIZ(this, z8[149]);
    }

    public final boolean isMediaRoom() {
        return pn1().isMediaRoom();
    }

    public final InterfaceC1162704Zy<BackendGeneratedData> j50() {
        return (InterfaceC1162704Zy) this.W.LIZ(this, z8[39]);
    }

    public final InterfaceC1162204Zt<Boolean> jl1() {
        return (InterfaceC1162204Zt) this.f6248O.LIZ(this, z8[32]);
    }

    public final InterfaceC1162204Zt<Boolean> jm1() {
        return (InterfaceC1162204Zt) this.v7.LIZ(this, z8[246]);
    }

    public final InterfaceC1162704Zy<ArrayList<C06VK>> jn1() {
        return (InterfaceC1162704Zy) this.y1.LIZ(this, z8[52]);
    }

    public final InterfaceC1702406ep<ViewModel> kl1() {
        return (InterfaceC1702406ep) this.U5.LIZ(this, z8[170]);
    }

    public final InterfaceC1162204Zt<Integer> km1() {
        return (InterfaceC1162204Zt) this.i5.LIZ(this, z8[129]);
    }

    public final InterfaceC1162204Zt<Boolean> kn1() {
        return (InterfaceC1162204Zt) this.H1.LIZ(this, z8[54]);
    }

    public final InterfaceC1162204Zt<Boolean> ll1() {
        return (InterfaceC1162204Zt) this.I.LIZ(this, z8[26]);
    }

    public final InterfaceC1702406ep<C1627510sLS> lm1() {
        return (InterfaceC1702406ep) this.H5.LIZ(this, z8[157]);
    }

    public final InterfaceC1162204Zt<Boolean> ln1() {
        return (InterfaceC1162204Zt) this.x1.LIZ(this, z8[51]);
    }

    public final InterfaceC1702406ep<ViewModel> ml1() {
        return (InterfaceC1702406ep) this.u2.LIZ(this, z8[61]);
    }

    public final InterfaceC1162704Zy<PadOrientation> mm1() {
        return (InterfaceC1162704Zy) this.O7.LIZ(this, z8[266]);
    }

    public final InterfaceC1162204Zt<Boolean> mn1() {
        return (InterfaceC1162204Zt) this.v1.LIZ(this, z8[50]);
    }

    public final InterfaceC1702406ep<InterfaceC1618680s7D> nl1() {
        return (InterfaceC1702406ep) this.x2.LIZ(this, z8[63]);
    }

    public final InterfaceC1702406ep<ViewModel> nm1() {
        return (InterfaceC1702406ep) this.u1.LIZ(this, z8[49]);
    }

    public final InterfaceC1162204Zt<Boolean> nn1() {
        return (InterfaceC1162204Zt) this.C1.LIZ(this, z8[53]);
    }

    public final InterfaceC1702306eo<CompositeDisposable> ol1() {
        return (InterfaceC1702306eo) this.Y6.LIZ(this, z8[226]);
    }

    public final InterfaceC1702406ep<ViewModel> om1() {
        return (InterfaceC1702406ep) this.l5.LIZ(this, z8[132]);
    }

    public final InterfaceC1162204Zt<Boolean> on1() {
        return (InterfaceC1162204Zt) this.e7.LIZ(this, z8[233]);
    }

    public final InterfaceC1162204Zt<Long> pl1() {
        return (InterfaceC1162204Zt) this.H.LIZ(this, z8[25]);
    }

    public final InterfaceC1702406ep<C1627510sLS> pm1() {
        return (InterfaceC1702406ep) this.m7.LIZ(this, z8[238]);
    }

    public final InterfaceC1702406ep<List<C1888507Lc>> ql1() {
        return (InterfaceC1702406ep) this.G2.LIZ(this, z8[66]);
    }

    public final InterfaceC1162704Zy<C1783506ru> qm1() {
        return (InterfaceC1162704Zy) this.C.LIZ(this, z8[20]);
    }

    public final InterfaceC1702406ep<DelegateWidgetLoadTaskScheduler> qn1() {
        return (InterfaceC1702406ep) this.o.LIZ(this, z8[6]);
    }

    public final InterfaceC1162704Zy<RoomRankMessage> rl1() {
        return (InterfaceC1162704Zy) this.o8.LIZ(this, z8[295]);
    }

    public final InterfaceC1162204Zt<Boolean> rm1() {
        return (InterfaceC1162204Zt) this.P7.LIZ(this, z8[267]);
    }

    public final InterfaceC1162704Zy<C1520605qb> rn1() {
        return (InterfaceC1162704Zy) this.y7.LIZ(this, z8[249]);
    }

    public final InterfaceC1162704Zy<RoomStatsMessage> sl1() {
        return (InterfaceC1162704Zy) this.n8.LIZ(this, z8[294]);
    }

    public final InterfaceC1162204Zt<Boolean> sm1() {
        return (InterfaceC1162204Zt) this.R7.LIZ(this, z8[269]);
    }

    public final InterfaceC1162704Zy<RecyclableWidgetManager> sn1() {
        return (InterfaceC1162704Zy) this.G6.LIZ(this, z8[208]);
    }

    public final InterfaceC1162704Zy<Long> tl1() {
        return (InterfaceC1162704Zy) this.K6.LIZ(this, z8[212]);
    }

    public final InterfaceC1162204Zt<String> tm1() {
        return (InterfaceC1162204Zt) this.T4.LIZ(this, z8[114]);
    }

    public final InterfaceC1702406ep<WRDSManager> tn1() {
        return (InterfaceC1702406ep) this.s.LIZ(this, z8[10]);
    }

    public final InterfaceC1702406ep<List<C1888507Lc>> ul1() {
        return (InterfaceC1702406ep) this.C2.LIZ(this, z8[65]);
    }

    public final InterfaceC1162204Zt<Integer> um1() {
        return (InterfaceC1162204Zt) this.R4.LIZ(this, z8[112]);
    }

    public final InterfaceC1162204Zt<Boolean> un1() {
        return (InterfaceC1162204Zt) this.D6.LIZ(this, z8[205]);
    }

    public final InterfaceC1162704Zy<JsonObject> vl1() {
        return (InterfaceC1162704Zy) this.c7.LIZ(this, z8[230]);
    }

    public final InterfaceC1162204Zt<String> vm1() {
        return (InterfaceC1162204Zt) this.y6.LIZ(this, z8[200]);
    }

    public final InterfaceC1162204Zt<Boolean> vn1() {
        return (InterfaceC1162204Zt) this.a6.LIZ(this, z8[175]);
    }

    public final InterfaceC1162204Zt<Long> wl1() {
        return (InterfaceC1162204Zt) this.M.LIZ(this, z8[30]);
    }

    public final InterfaceC1162204Zt<Long> wm1() {
        return (InterfaceC1162204Zt) this.N6.LIZ(this, z8[215]);
    }

    public final InterfaceC1162204Zt<Boolean> wn1() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, z8[15]);
    }

    public final InterfaceC1162704Zy<JsonObject> xl1() {
        return (InterfaceC1162704Zy) this.a7.LIZ(this, z8[228]);
    }

    public final InterfaceC1702406ep<C310440BzT> xm1() {
        return (InterfaceC1702406ep) this.g1.LIZ(this, z8[47]);
    }

    public final InterfaceC1162204Zt<Boolean> xn1() {
        return (InterfaceC1162204Zt) this.v4.LIZ(this, z8[90]);
    }

    public final InterfaceC1162704Zy<DataCenter> yl1() {
        return (InterfaceC1162704Zy) this.p5.LIZ(this, z8[139]);
    }

    public final InterfaceC1162204Zt<Boolean> ym1() {
        return (InterfaceC1162204Zt) this.E6.LIZ(this, z8[206]);
    }

    public final InterfaceC1162204Zt<Boolean> yn1() {
        return (InterfaceC1162204Zt) this.A5.LIZ(this, z8[150]);
    }

    public final InterfaceC1702406ep<DataCenter> zl1() {
        return (InterfaceC1702406ep) this.q5.LIZ(this, z8[140]);
    }

    public final InterfaceC1702406ep<ViewModel> zm1() {
        return (InterfaceC1702406ep) this.g2.LIZ(this, z8[59]);
    }

    public final InterfaceC1162204Zt<Boolean> zn1() {
        return (InterfaceC1162204Zt) this.I6.LIZ(this, z8[210]);
    }

    public final boolean x0() {
        EpisodeMod episodeMod;
        EpisodeExtraInfo episodeExtraInfo = pn1().episodeExtra;
        if (episodeExtraInfo == null || (episodeMod = episodeExtraInfo.mod) == null || episodeMod.episodeStage != 2) {
            return false;
        }
        return true;
    }

    public final boolean Tn1() {
        EpisodeExtraInfo episodeExtraInfo;
        VSConfigDrawer vSConfigDrawer;
        if (VS_ROOM_DRAWER_CONFIG.INSTANCE.getValue().getEnableSpecialDrawer() && LLFZ() && (episodeExtraInfo = getRoom().getValue().episodeExtra) != null && (vSConfigDrawer = episodeExtraInfo.vsConfigDrawer) != null && vSConfigDrawer.drawer != null) {
            return true;
        }
        return false;
    }

    public final Room pn1() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtAm1;
        if (getRoom().getValue().getId() > 0) {
            interfaceC1162204ZtAm1 = getRoom();
        } else {
            interfaceC1162204ZtAm1 = Am1();
        }
        return interfaceC1162204ZtAm1.getValue();
    }
}
