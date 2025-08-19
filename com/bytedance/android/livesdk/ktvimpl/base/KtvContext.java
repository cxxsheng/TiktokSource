package com.bytedance.android.livesdk.ktvimpl.base;

import X.AbstractC1443570nYm;
import X.AbstractC650230PVq;
import X.AnonymousClass0775;
import X.C0AEG;
import X.C0AEI;
import X.C0AYH;
import X.C0C62;
import X.C0PDC;
import X.C0PS3;
import X.C0PU0;
import X.C0PUA;
import X.C0PUY;
import X.C0PV5;
import X.C0PV8;
import X.C0PVR;
import X.C0PW2;
import X.C0PW3;
import X.C0PW4;
import X.C0PW5;
import X.C0PWP;
import X.C0PWT;
import X.C0PXA;
import X.C0PY2;
import X.C0PYK;
import X.C0PYS;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1627510sLS;
import X.C1634230sWI;
import X.C269750Aaw;
import X.C269880Ab9;
import X.C270180Abd;
import X.C270790Acc;
import X.C297100Bdx;
import X.C309360Bxj;
import X.C312290C5w;
import X.C649780PTx;
import X.C650050PUy;
import X.C651190PZi;
import X.C651400Pa3;
import X.C654420Pev;
import X.C657820PkP;
import X.C668970Q5s;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC270250Abk;
import X.InterfaceC312270C5u;
import X.InterfaceC649050PRc;
import X.InterfaceC649360PSh;
import X.InterfaceC649820PUb;
import X.InterfaceC918970Zue;
import android.util.LongSparseArray;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.ktvapi.KtvSingerChangedEvent;
import com.bytedance.android.livesdk.ktvimpl.base.sei.KtvSeiProcessor;
import com.bytedance.android.livesdk.message.model.OrderInfo;
import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressInfo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class KtvContext extends C1627510sLS {
    public static final C0PWP L1;
    public static final /* synthetic */ KProperty<Object>[] P1;
    public static final boolean T1;
    public final C951570alE A;
    public final C951570alE B;
    public final C951570alE C;
    public final C951570alE C1;
    public final C951570alE D;
    public final C951570alE E;
    public final C951570alE F;
    public final LongSparseArray<C0PYS> G;
    public final C951570alE H;
    public final C951570alE H0;
    public final C951570alE H1;
    public final C951570alE I;

    /* renamed from: J, reason: collision with root package name */
    public final List<String> f6673J;
    public final C951570alE K;
    public final C951570alE L;
    public final C0PW3 L0;
    public final C951570alE M;
    public final C951570alE N;

    /* renamed from: O, reason: collision with root package name */
    public final C951570alE f6674O;
    public final C951570alE P;
    public Boolean P0;
    public final C951570alE Q;
    public final NextLiveData<C0PYK> R;
    public final C951570alE S;
    public final C951570alE T;
    public final C951570alE U;
    public final C951570alE V;
    public final C951570alE V0;
    public final C951570alE W;

    /* renamed from: X, reason: collision with root package name */
    public final C951570alE f6675X;

    /* renamed from: Y, reason: collision with root package name */
    public final C951570alE f6676Y;
    public final C951570alE Z;
    public Disposable b;
    public final C951570alE b1;
    public C0PXA c;
    public DataCenter d;
    public final HashMap<String, String> e = new HashMap<>();
    public final C0PY2 f;
    public final C951570alE g;
    public final C951570alE g1;
    public final C650050PUy h;
    public final C654420Pev i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6677m;
    public final C951570alE n;
    public final MutableLiveData<Boolean> o;
    public final C657820PkP p;
    public final C951570alE p1;
    public final C951570alE q;
    public final C951570alE r;
    public final C951570alE s;

    /* renamed from: t, reason: collision with root package name */
    public final C951570alE f6678t;
    public final C951570alE u;
    public final C951570alE u1;
    public final C951570alE v;
    public float v1;
    public final C951570alE w;
    public final C951570alE x;
    public final C951570alE x1;
    public final C951570alE y;
    public final C951570alE y1;
    public final C951570alE z;

    public final InterfaceC1616790s4A<C0PS3> Al1() {
        return (InterfaceC1616790s4A) this.K.LIZ(this, P1[24]);
    }

    public final InterfaceC1616790s4A<C651400Pa3> Bl1() {
        return (InterfaceC1616790s4A) this.f6676Y.LIZ(this, P1[37]);
    }

    public final InterfaceC1702306eo<KtvSeiProcessor> Cl1() {
        return (InterfaceC1702306eo) this.F.LIZ(this, P1[21]);
    }

    public final InterfaceC1162204Zt<Boolean> Dl1() {
        return (InterfaceC1162204Zt) this.y1.LIZ(this, P1[48]);
    }

    public final InterfaceC1162704Zy<AnonymousClass0775> El1() {
        return (InterfaceC1162704Zy) this.f6677m.LIZ(this, P1[4]);
    }

    public final boolean Fl1() {
        return el1().getValue().booleanValue();
    }

    public final InterfaceC1162204Zt<Boolean> Hl1() {
        return (InterfaceC1162204Zt) this.V0.LIZ(this, P1[40]);
    }

    public final InterfaceC1162204Zt<Boolean> Il1() {
        return (InterfaceC1162204Zt) this.P.LIZ(this, P1[29]);
    }

    public final InterfaceC1162704Zy<C0AYH> al1() {
        return (InterfaceC1162704Zy) this.q.LIZ(this, P1[6]);
    }

    public final InterfaceC1616790s4A<C0PUY> bl1() {
        return (InterfaceC1616790s4A) this.U.LIZ(this, P1[33]);
    }

    public final InterfaceC1162204Zt<Integer> cl1() {
        return (InterfaceC1162204Zt) this.N.LIZ(this, P1[27]);
    }

    public final InterfaceC1162704Zy<String> dl1() {
        return (InterfaceC1162704Zy) this.M.LIZ(this, P1[26]);
    }

    public final InterfaceC1162204Zt<Boolean> el1() {
        return (InterfaceC1162204Zt) this.r.LIZ(this, P1[7]);
    }

    public final InterfaceC1702406ep<C0PV5> fl1() {
        return (InterfaceC1702406ep) this.I.LIZ(this, P1[23]);
    }

    public final InterfaceC1162204Zt<Boolean> gl1() {
        return (InterfaceC1162204Zt) this.s.LIZ(this, P1[8]);
    }

    public final InterfaceC1162704Zy<Long> hl1() {
        return (InterfaceC1162704Zy) this.p1.LIZ(this, P1[43]);
    }

    public final InterfaceC1162204Zt<Integer> il1() {
        return (InterfaceC1162204Zt) this.B.LIZ(this, P1[17]);
    }

    public final InterfaceC1162704Zy<Integer> jl1() {
        return (InterfaceC1162704Zy) this.D.LIZ(this, P1[19]);
    }

    public final InterfaceC1616790s4A<KtvSingerChangedEvent> kl1() {
        return (InterfaceC1616790s4A) this.w.LIZ(this, P1[12]);
    }

    public final InterfaceC1162204Zt<Integer> ll1() {
        return (InterfaceC1162204Zt) this.x.LIZ(this, P1[13]);
    }

    public final InterfaceC1616790s4A<C269750Aaw> ml1() {
        return (InterfaceC1616790s4A) this.x1.LIZ(this, P1[47]);
    }

    public final InterfaceC1162704Zy<KtvCoreController> nl1() {
        return (InterfaceC1162704Zy) this.u.LIZ(this, P1[10]);
    }

    public final InterfaceC1162704Zy<InterfaceC649360PSh> ol1() {
        return (InterfaceC1162704Zy) this.S.LIZ(this, P1[31]);
    }

    public final InterfaceC1162704Zy<OrderInfo> pl1() {
        return (InterfaceC1162704Zy) this.y.LIZ(this, P1[14]);
    }

    public final InterfaceC1162204Zt<C0PW2> ql1() {
        return (InterfaceC1162204Zt) this.L.LIZ(this, P1[25]);
    }

    public final InterfaceC1616790s4A<Object> rl1() {
        return (InterfaceC1616790s4A) this.v.LIZ(this, P1[11]);
    }

    public final InterfaceC1162704Zy<C0PVR> sl1() {
        return (InterfaceC1162704Zy) this.H.LIZ(this, P1[22]);
    }

    public final InterfaceC1162704Zy<InterfaceC649050PRc> tl1() {
        return (InterfaceC1162704Zy) this.l.LIZ(this, P1[3]);
    }

    public final InterfaceC1162204Zt<InterfaceC270250Abk> ul1() {
        return (InterfaceC1162204Zt) this.C.LIZ(this, P1[18]);
    }

    public final InterfaceC1162704Zy<InterfaceC649820PUb> vl1() {
        return (InterfaceC1162704Zy) this.T.LIZ(this, P1[32]);
    }

    public final InterfaceC1162704Zy<C0PWT> wl1() {
        return (InterfaceC1162704Zy) this.g1.LIZ(this, P1[42]);
    }

    public final InterfaceC1162704Zy<MidiSkinDressInfo> xl1() {
        return (InterfaceC1162704Zy) this.b1.LIZ(this, P1[41]);
    }

    public final InterfaceC1162204Zt<Map<String, C0PDC>> yl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, P1[2]);
    }

    public final InterfaceC1616790s4A<C0PU0> zl1() {
        return (InterfaceC1616790s4A) this.j.LIZ(this, P1[1]);
    }

    public final boolean Gl1() {
        C0C62 c0c62LJFF;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        if (C270180Abd.LIZ(il1().getValue().intValue(), 8) || ((c0c62LJFF = C309360Bxj.LJFF()) != null && (interfaceC1702406epLJJ = c0c62LJFF.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null && c312290C5wLJJIII.LIZ == 9)) {
            return true;
        }
        return false;
    }

    public final void Zk1() {
        ALogger.i("coreVm-check", "clearKtvCoreAndSingerViewModel");
        InterfaceC649360PSh value = ol1().getValue();
        if (value != null) {
            value.clearData();
        }
        InterfaceC649820PUb value2 = vl1().getValue();
        if (value2 != null) {
            value2.clearData();
        }
        ol1().setValue(null);
        vl1().setValue(null);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(KtvContext.class, "openKtvEvent", "getOpenKtvEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(KtvContext.class, "openKtvRoomDialogEvent", "getOpenKtvRoomDialogEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(KtvContext.class, "musicDownloadResourceMap", "getMusicDownloadResourceMap()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(KtvContext.class, "ktvRoomProvider", "getKtvRoomProvider()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(KtvContext.class, "streamInfoSender", "getStreamInfoSender()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(KtvContext.class, "linkMicSettingUpdate", "getLinkMicSettingUpdate()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(KtvContext.class, "bigEventHelper", "getBigEventHelper()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(KtvContext.class, "currentUserIsSinger", "getCurrentUserIsSinger()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(KtvContext.class, "hasBgm", "getHasBgm()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(KtvContext.class, "currentSongOfSelf", "getCurrentSongOfSelf()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(KtvContext.class, "ktvCoreController", "getKtvCoreController()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(KtvContext.class, "ktvRoomLabelChangeEvent", "getKtvRoomLabelChangeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(KtvContext.class, "ktvComponentSingerUserIdChangedEvent", "getKtvComponentSingerUserIdChangedEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(KtvContext.class, "ktvComponentStatus", "getKtvComponentStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(KtvContext.class, "ktvCurrentSingOrderInfo", "getKtvCurrentSingOrderInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl15);
        PropertyReference1Impl propertyReference1Impl16 = new PropertyReference1Impl(KtvContext.class, "ktvStageIdleEvent", "getKtvStageIdleEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl16);
        PropertyReference1Impl propertyReference1Impl17 = new PropertyReference1Impl(KtvContext.class, "ktvStagePreparedEvent", "getKtvStagePreparedEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl17);
        PropertyReference1Impl propertyReference1Impl18 = new PropertyReference1Impl(KtvContext.class, "ktvAllState", "getKtvAllState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl18);
        PropertyReference1Impl propertyReference1Impl19 = new PropertyReference1Impl(KtvContext.class, "ktvRoomStrategy", "getKtvRoomStrategy()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl19);
        PropertyReference1Impl propertyReference1Impl20 = new PropertyReference1Impl(KtvContext.class, "ktvCardViewSizeChanged", "getKtvCardViewSizeChanged()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl20);
        PropertyReference1Impl propertyReference1Impl21 = new PropertyReference1Impl(KtvContext.class, "ktvStageReadyEvent", "getKtvStageReadyEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl21);
        PropertyReference1Impl propertyReference1Impl22 = new PropertyReference1Impl(KtvContext.class, "seiProcessor", "getSeiProcessor()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl22);
        PropertyReference1Impl propertyReference1Impl23 = new PropertyReference1Impl(KtvContext.class, "ktvRoomModel", "getKtvRoomModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl23);
        PropertyReference1Impl propertyReference1Impl24 = new PropertyReference1Impl(KtvContext.class, "dataEntity", "getDataEntity()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl24);
        PropertyReference1Impl propertyReference1Impl25 = new PropertyReference1Impl(KtvContext.class, "openOpusPreViewDialog", "getOpenOpusPreViewDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl25);
        PropertyReference1Impl propertyReference1Impl26 = new PropertyReference1Impl(KtvContext.class, "ktvRoomInfo", "getKtvRoomInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl26);
        PropertyReference1Impl propertyReference1Impl27 = new PropertyReference1Impl(KtvContext.class, "currentMvVid", "getCurrentMvVid()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl27);
        PropertyReference1Impl propertyReference1Impl28 = new PropertyReference1Impl(KtvContext.class, "curKtvMode", "getCurKtvMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl28);
        PropertyReference1Impl propertyReference1Impl29 = new PropertyReference1Impl(KtvContext.class, "curIsMultipleKtvMode", "getCurIsMultipleKtvMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl29);
        PropertyReference1Impl propertyReference1Impl30 = new PropertyReference1Impl(KtvContext.class, "isPushingExternalVideo", "isPushingExternalVideo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl30);
        PropertyReference1Impl propertyReference1Impl31 = new PropertyReference1Impl(KtvContext.class, "echoStateCheckEvent", "getEchoStateCheckEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl31);
        PropertyReference1Impl propertyReference1Impl32 = new PropertyReference1Impl(KtvContext.class, "ktvCoreViewModel", "getKtvCoreViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl32);
        PropertyReference1Impl propertyReference1Impl33 = new PropertyReference1Impl(KtvContext.class, "ktvSingerViewModel", "getKtvSingerViewModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl33);
        PropertyReference1Impl propertyReference1Impl34 = new PropertyReference1Impl(KtvContext.class, "countDownEvent", "getCountDownEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl34);
        PropertyReference1Impl propertyReference1Impl35 = new PropertyReference1Impl(KtvContext.class, "enableKtvAtmosphere", "getEnableKtvAtmosphere()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl35);
        PropertyReference1Impl propertyReference1Impl36 = new PropertyReference1Impl(KtvContext.class, "moveSongToOtherRoomEvent", "getMoveSongToOtherRoomEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl36);
        PropertyReference1Impl propertyReference1Impl37 = new PropertyReference1Impl(KtvContext.class, "ktvChallengeSettingPanelData", "getKtvChallengeSettingPanelData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl37);
        PropertyReference1Impl propertyReference1Impl38 = new PropertyReference1Impl(KtvContext.class, "prepareChallengeEvent", "getPrepareChallengeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl38);
        PropertyReference1Impl propertyReference1Impl39 = new PropertyReference1Impl(KtvContext.class, "targetScoreSelected", "getTargetScoreSelected()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl39);
        PropertyReference1Impl propertyReference1Impl40 = new PropertyReference1Impl(KtvContext.class, "durationSelected", "getDurationSelected()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl40);
        PropertyReference1Impl propertyReference1Impl41 = new PropertyReference1Impl(KtvContext.class, "isKtvRoomContextInit", "isKtvRoomContextInit()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl41);
        PropertyReference1Impl propertyReference1Impl42 = new PropertyReference1Impl(KtvContext.class, "midiSkinContext", "getMidiSkinContext()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl42);
        PropertyReference1Impl propertyReference1Impl43 = new PropertyReference1Impl(KtvContext.class, "linkmicRealTimeChorusDress", "getLinkmicRealTimeChorusDress()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl43);
        PropertyReference1Impl propertyReference1Impl44 = new PropertyReference1Impl(KtvContext.class, "ktvAddDressVersion", "getKtvAddDressVersion()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl44);
        PropertyReference1Impl propertyReference1Impl45 = new PropertyReference1Impl(KtvContext.class, "eachKtvTabHasMore", "getEachKtvTabHasMore()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl45);
        PropertyReference1Impl propertyReference1Impl46 = new PropertyReference1Impl(KtvContext.class, "labelList", "getLabelList()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl46);
        PropertyReference1Impl propertyReference1Impl47 = new PropertyReference1Impl(KtvContext.class, "voiceKtvSwitchTime", "getVoiceKtvSwitchTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl47);
        PropertyReference1Impl propertyReference1Impl48 = new PropertyReference1Impl(KtvContext.class, "ktvContainerPositionUpdateEvent", "getKtvContainerPositionUpdateEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl48);
        PropertyReference1Impl propertyReference1Impl49 = new PropertyReference1Impl(KtvContext.class, "soundCardSelectedStatus", "getSoundCardSelectedStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl49);
        PropertyReference1Impl propertyReference1Impl50 = new PropertyReference1Impl(KtvContext.class, "singEndedFeedbackSei", "getSingEndedFeedbackSei()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl50);
        PropertyReference1Impl propertyReference1Impl51 = new PropertyReference1Impl(KtvContext.class, "ktvComponentCmdForAnchor", "getKtvComponentCmdForAnchor()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl51);
        P1 = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15, propertyReference1Impl16, propertyReference1Impl17, propertyReference1Impl18, propertyReference1Impl19, propertyReference1Impl20, propertyReference1Impl21, propertyReference1Impl22, propertyReference1Impl23, propertyReference1Impl24, propertyReference1Impl25, propertyReference1Impl26, propertyReference1Impl27, propertyReference1Impl28, propertyReference1Impl29, propertyReference1Impl30, propertyReference1Impl31, propertyReference1Impl32, propertyReference1Impl33, propertyReference1Impl34, propertyReference1Impl35, propertyReference1Impl36, propertyReference1Impl37, propertyReference1Impl38, propertyReference1Impl39, propertyReference1Impl40, propertyReference1Impl41, propertyReference1Impl42, propertyReference1Impl43, propertyReference1Impl44, propertyReference1Impl45, propertyReference1Impl46, propertyReference1Impl47, propertyReference1Impl48, propertyReference1Impl49, propertyReference1Impl50, propertyReference1Impl51};
        L1 = new C0PWP();
        T1 = ((Boolean) C668970Q5s.LLLZIIL.getValue(null, C668970Q5s.LIZ[213])).booleanValue();
    }

    public KtvContext() {
        C0PY2 c0py2 = new C0PY2(this);
        c0py2.LIZJ = true;
        this.f = c0py2;
        this.g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.h = new C650050PUy();
        this.i = new C654420Pev();
        this.j = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.k = C1606420rnR.LIZ(this, new LinkedHashMap(), AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.f6677m = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.n = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.o = new MutableLiveData<>();
        C657820PkP c657820PkP = new C657820PkP();
        c657820PkP.a = 0.7f;
        this.p = c657820PkP;
        this.q = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        Boolean bool = Boolean.FALSE;
        this.r = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.s = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6678t = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.u = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.v = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.w = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.x = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.y = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.z = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.A = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.B = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.C = C1606420rnR.LIZ(this, new C270790Acc(), AFLambdaS390S0000000_32.get$arr$(332));
        this.D = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.E = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C651190PZi c651190PZi = new C651190PZi();
        c651190PZi.LIZ("ktv_sei", C0PV8.class);
        c651190PZi.LIZ("ktv_score_sei", C0AEI.class);
        c651190PZi.LIZ("ktv_hot_info", C297100Bdx.class);
        c651190PZi.LIZ("ktv_hot_sei", C0AEG.class);
        c651190PZi.LIZ("ktv_midi_feedback_sei", C0PW4.class);
        c651190PZi.LIZ("ktv_midi_sei", C649780PTx.class);
        c651190PZi.LIZ("ktv_chorus_midi", C0PUA.class);
        KtvSeiProcessor ktvSeiProcessor = new KtvSeiProcessor(c651190PZi);
        ktvSeiProcessor.i = (FunctionReferenceImpl) ktvSeiProcessor.h;
        this.F = ConstantKt.LIZ(this, ktvSeiProcessor, AFLambdaS369S0000000_15.get$arr$(143));
        this.G = new LongSparseArray<>();
        this.H = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.I = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.f6673J = new ArrayList();
        this.K = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.L = C1606420rnR.LIZ(this, C0PW5.LIZ, AFLambdaS390S0000000_32.get$arr$(332));
        this.M = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.N = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.f6674O = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.P = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.Q = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.R = new NextLiveData<>();
        this.S = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.T = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.U = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.V = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        this.W = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f6675X = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.f6676Y = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.Z = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.H0 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.L0 = new C0PW3();
        this.V0 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.b1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.g1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.p1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.u1 = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
        this.x1 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.y1 = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.C1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.H1 = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    }

    public final void Ml1(boolean z) {
        el1().setValue(Boolean.valueOf(z));
    }

    public final Disposable Jl1(Consumer<AbstractC1443570nYm<AbstractC650230PVq>> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        Disposable disposableSubscribe = ((InterfaceC1162704Zy) this.C1.LIZ(this, P1[49])).onValueChanged().subscribe(consumer);
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public final void Nl1(boolean z) {
        int iLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateKtvAllStateValue:");
        sb.append(z);
        ALogger.i("KtvUtils", StringBuilderCache.release(sb));
        int iIntValue = il1().getValue().intValue();
        if (z) {
            iLIZIZ = C270180Abd.LIZIZ(iIntValue, 1) | 8;
        } else {
            iLIZIZ = C270180Abd.LIZIZ(iIntValue, 8);
        }
        if (il1().getValue().intValue() != iLIZIZ) {
            il1().setValue(Integer.valueOf(iLIZIZ));
        }
    }

    public final void Ol1(AbstractC650230PVq feedbackResult) {
        Intrinsics.checkNotNullParameter(feedbackResult, "feedbackResult");
        if (feedbackResult instanceof C297100Bdx) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateSingEndedFeedback， hot: ");
            C297100Bdx c297100Bdx = (C297100Bdx) feedbackResult;
            sb.append(c297100Bdx.LIZJ());
            String strRelease = StringBuilderCache.release(sb);
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(", invoke class :");
            sb2.append(KtvContext.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
            if (c297100Bdx.LIZJ() > 0) {
                ((InterfaceC1162304Zu) this.C1.LIZ(this, P1[49])).setValue(feedbackResult);
                return;
            }
            return;
        }
        if (!(feedbackResult instanceof C0PW4)) {
            return;
        }
        ALogger.i("midi-check", "sendMidiFeedbackSei");
        ((InterfaceC1162304Zu) this.C1.LIZ(this, P1[49])).setValue(feedbackResult);
    }

    public final Disposable Kl1(LifecycleOwner lifecycleOwner, boolean z, Consumer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner != null) {
            if (z) {
                return ((InterfaceC918970Zue) RxUtilKt.LJ(el1().onValueChanged()).as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
            }
            return ((InterfaceC918970Zue) el1().onValueChanged().as(C1634230sWI.LJFF(lifecycleOwner))).LIZ(observer);
        }
        if (z) {
            return RxUtilKt.LJ(el1().onValueChanged()).subscribe(observer);
        }
        return el1().onValueChanged().subscribe(observer);
    }
}
