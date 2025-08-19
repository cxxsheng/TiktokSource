package com.bytedance.android.live.utils;

import X.C04YG;
import X.C0ZMV;
import X.C1623170sES;
import X.C1623270sEc;
import X.C1623400sEp;
import X.C18550078f;
import X.C1888507Lc;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C944720aaB;
import X.InterfaceC1162204Zt;
import X.InterfaceC1623130sEO;
import X.InterfaceC1623330sEi;
import X.InterfaceC1623460sEv;
import X.InterfaceC936960aNf;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.ILiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class BottomToolbarLogUtil implements InterfaceC1623130sEO {
    public static final BottomToolbarLogUtil LIZ = new BottomToolbarLogUtil();
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final int LIZLLL;
    public static final PluginProperty<Long> LJ;

    @Override // X.InterfaceC1623130sEO
    public final String LJ() {
        return "ServerDataError";
    }

    @Override // X.InterfaceC1623130sEO
    public final String LJFF() {
        return "SystemError";
    }

    @Override // X.InterfaceC1623130sEO
    public final String LLIZ() {
        return "NewToolbarLogV2";
    }

    @Override // X.InterfaceC1623130sEO
    public final String LIZ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC1623130sEO
    public final int LIZIZ() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1623130sEO
    public final String LIZJ() {
        return LIZJ;
    }

    @Override // X.InterfaceC1623130sEO
    public final boolean isOpen() {
        return C18550078f.LIZ.getValue().booleanValue();
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewToolbarLogV2");
        sb.append("Toolbar");
        LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("NewToolbarLogV2");
        sb2.append("More");
        LIZJ = StringBuilderCache.release(sb2);
        LIZLLL = 99999;
        LJ = new PluginProperty<>("live_toolbar_alog_upload_record", 0L);
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJI(IRoom room) {
        IToolbarComponentData iToolbarComponentData;
        Object next;
        Object objCreateFailure;
        int iIntValue;
        Object objCreateFailure2;
        int iIntValue2;
        List<IToolbarComponentData> toolbarDataList;
        Object next2;
        Intrinsics.checkNotNullParameter(room, "room");
        ILiveToolbarData toolbarData = room.getToolbarData();
        if (toolbarData != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
            Iterator<T> it = toolbarDataList.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (((IToolbarComponentData) next2).getGroupId() == 0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            iToolbarComponentData = (IToolbarComponentData) next2;
        } else {
            iToolbarComponentData = null;
        }
        ArrayList arrayList = new ArrayList();
        final String strValueOf = String.valueOf(NewToolbarButtonConstants.CommerceCart.INSTANCE.getId());
        final AFLambdaS354S0000000_2 aFLambdaS354S0000000_2 = AFLambdaS354S0000000_2.get$arr$(35);
        arrayList.add(new InterfaceC1623460sEv() { // from class: X.04T7
            @Override // X.InterfaceC1623460sEv
            public final String getName() {
                return strValueOf;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1623460sEv
            public final boolean LIZ(IRoom room2) {
                Intrinsics.checkNotNullParameter(room2, "room");
                Function1<Room, Boolean> function1 = aFLambdaS354S0000000_2;
                if (!(room2 instanceof Room)) {
                    room2 = null;
                }
                return ((Boolean) function1.invoke(room2)).booleanValue();
            }
        });
        final String strValueOf2 = String.valueOf(NewToolbarButtonConstants.MiniApp.LJ.getId());
        final AFLambdaS357S0000000_5 aFLambdaS357S0000000_5 = AFLambdaS357S0000000_5.get$arr$(46);
        arrayList.add(new InterfaceC1623460sEv() { // from class: X.04T7
            @Override // X.InterfaceC1623460sEv
            public final String getName() {
                return strValueOf2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1623460sEv
            public final boolean LIZ(IRoom room2) {
                Intrinsics.checkNotNullParameter(room2, "room");
                Function1<Room, Boolean> function1 = aFLambdaS357S0000000_5;
                if (!(room2 instanceof Room)) {
                    room2 = null;
                }
                return ((Boolean) function1.invoke(room2)).booleanValue();
            }
        });
        final String strValueOf3 = String.valueOf(NewToolbarButtonConstants.GamePromote.LJ.getId());
        final AFLambdaS380S0000000_22 aFLambdaS380S0000000_22 = AFLambdaS380S0000000_22.get$arr$(62);
        arrayList.add(new InterfaceC1623460sEv() { // from class: X.04T7
            @Override // X.InterfaceC1623460sEv
            public final String getName() {
                return strValueOf3;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1623460sEv
            public final boolean LIZ(IRoom room2) {
                Intrinsics.checkNotNullParameter(room2, "room");
                Function1<Room, Boolean> function1 = aFLambdaS380S0000000_22;
                if (!(room2 instanceof Room)) {
                    room2 = null;
                }
                return ((Boolean) function1.invoke(room2)).booleanValue();
            }
        });
        final String strValueOf4 = String.valueOf(NewToolbarButtonConstants.Welfare.LJ.getId());
        final AFLambdaS355S0000000_3 aFLambdaS355S0000000_3 = AFLambdaS355S0000000_3.get$arr$(70);
        arrayList.add(new InterfaceC1623460sEv() { // from class: X.04T7
            @Override // X.InterfaceC1623460sEv
            public final String getName() {
                return strValueOf4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1623460sEv
            public final boolean LIZ(IRoom room2) {
                Intrinsics.checkNotNullParameter(room2, "room");
                Function1<Room, Boolean> function1 = aFLambdaS355S0000000_3;
                if (!(room2 instanceof Room)) {
                    room2 = null;
                }
                return ((Boolean) function1.invoke(room2)).booleanValue();
            }
        });
        final String strValueOf5 = String.valueOf(NewToolbarButtonConstants.LifeGroupon.LJ.getId());
        final AFLambdaS357S0000000_5 aFLambdaS357S0000000_52 = AFLambdaS357S0000000_5.get$arr$(47);
        arrayList.add(new InterfaceC1623460sEv() { // from class: X.04T7
            @Override // X.InterfaceC1623460sEv
            public final String getName() {
                return strValueOf5;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1623460sEv
            public final boolean LIZ(IRoom room2) {
                Intrinsics.checkNotNullParameter(room2, "room");
                Function1<Room, Boolean> function1 = aFLambdaS357S0000000_52;
                if (!(room2 instanceof Room)) {
                    room2 = null;
                }
                return ((Boolean) function1.invoke(room2)).booleanValue();
            }
        });
        final String strValueOf6 = String.valueOf(NewToolbarButtonConstants.TicketSale.LJ.getId());
        final AFLambdaS357S0000000_5 aFLambdaS357S0000000_53 = AFLambdaS357S0000000_5.get$arr$(48);
        arrayList.add(new InterfaceC1623460sEv() { // from class: X.04T7
            @Override // X.InterfaceC1623460sEv
            public final String getName() {
                return strValueOf6;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1623460sEv
            public final boolean LIZ(IRoom room2) {
                Intrinsics.checkNotNullParameter(room2, "room");
                Function1<Room, Boolean> function1 = aFLambdaS357S0000000_53;
                if (!(room2 instanceof Room)) {
                    room2 = null;
                }
                return ((Boolean) function1.invoke(room2)).booleanValue();
            }
        });
        String strValueOf7 = String.valueOf(room.getRoomId());
        StringBuilder sb = new StringBuilder("OldDataCheck: ");
        if (iToolbarComponentData == null) {
            sb.append("new data is Error, ");
            Iterator it2 = arrayList.iterator();
            boolean z = false;
            String name = "";
            while (it2.hasNext()) {
                InterfaceC1623460sEv interfaceC1623460sEv = (InterfaceC1623460sEv) it2.next();
                if (interfaceC1623460sEv.LIZ(room)) {
                    if (name.length() == 0) {
                        name = interfaceC1623460sEv.getName();
                    }
                    sb.append(interfaceC1623460sEv.getName());
                    sb.append(" ");
                    z = true;
                }
            }
            if (z) {
                sb.append(" has data.");
                RxBus.LIZJ().LIZ(new ApmTraceEvent("ToolbarCheck", sb.toString()));
                try {
                    objCreateFailure2 = Integer.valueOf(Integer.parseInt(name));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.ut.bot12", "chrod", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                Integer num = (Integer) objCreateFailure2;
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = -1;
                }
                LJIIL(iIntValue2, "ServerError", "", strValueOf7, false);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ToolbarCheck");
                sb2.append(" : ");
                sb2.append((Object) sb);
                ALogger.i("NewToolbarLogV2", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        Iterator it3 = arrayList.iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                if (Intrinsics.areEqual(((InterfaceC1623460sEv) next).getName(), String.valueOf(iToolbarComponentData.getId()))) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InterfaceC1623460sEv interfaceC1623460sEv2 = (InterfaceC1623460sEv) next;
        if (interfaceC1623460sEv2 != null && !interfaceC1623460sEv2.LIZ(room)) {
            sb.append("old data is Error--");
            sb.append(interfaceC1623460sEv2.getName());
            RxBus.LIZJ().LIZ(new ApmTraceEvent("ToolbarCheck", sb.toString()));
            try {
                objCreateFailure = Integer.valueOf(iToolbarComponentData.getId());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.l.ut.bot12", "chrod", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num2 = (Integer) objCreateFailure;
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = -1;
            }
            LJIIL(iIntValue, "OldServerError", "", strValueOf7, false);
            ALogger.i("NewToolbarLogV2", "ToolbarCheck : " + ((Object) sb));
        }
    }

    @Override // X.InterfaceC1623130sEO
    public final Disposable LIZLLL(final int i, final Function1<? super Integer, Boolean> checkFunc) {
        Intrinsics.checkNotNullParameter(checkFunc, "checkFunc");
        Disposable disposableSubscribe = Observable.timer(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.utils.BottomToolbarLogUtil$getCheckTask$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                if (!checkFunc.invoke(Integer.valueOf(i)).booleanValue()) {
                    BottomToolbarLogUtil.LIZ.LJIIJ(i, "MsgError", false);
                }
                return Unit.INSTANCE;
            }
        }, 97), new AConsumerS119S0100000_32((Function1) AFLambdaS358S0000000_6.get$arr$(188), 97));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJII(int i, String type, String reason) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(reason, "reason");
        String strValueOf = String.valueOf(i);
        LJIIJJI(strValueOf, type, reason);
        LJIILJJIL(strValueOf, type, reason);
        LJIIL(i, type, reason, "", false);
        LJIILL(i, type, reason, false);
    }

    public static void LJIIJJI(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarCheck");
        sb.append(" : ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(" reason: ");
        sb.append(str3);
        ALogger.i("NewToolbarLogV2", StringBuilderCache.release(sb));
    }

    public static void LJIILIIL(int i, String str, boolean z) {
        String str2;
        C944720aaB c944720aaB = new C944720aaB("ttlive_common_slot_error_alog_upload", LiveTracingMonitor.EventModule.common);
        c944720aaB.LJIILIIL(0);
        c944720aaB.LJ("id", String.valueOf(i));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c944720aaB.LJ("isAnchor", str2);
        c944720aaB.LJ("type", str);
        c944720aaB.LIZ().LIZ();
    }

    public static void LJIILJJIL(String str, String str2, String str3) {
        RxBus rxBusLIZJ = RxBus.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarCheck");
        sb.append(" : ");
        sb.append(str);
        sb.append(' ');
        sb.append(str2);
        sb.append(" reason: ");
        sb.append(str3);
        rxBusLIZJ.LIZ(new ApmTraceEvent("ToolbarCheck", StringBuilderCache.release(sb)));
    }

    public final void LJIIJ(int i, String str, boolean z) {
        String strValueOf = String.valueOf(i);
        String strLIZJ = C1623170sES.LIZJ(i);
        InterfaceC1623330sEi.LIZ.getClass();
        InterfaceC1623330sEi interfaceC1623330sEiLIZ = C0ZMV.LIZ(null);
        if (interfaceC1623330sEiLIZ != null && interfaceC1623330sEiLIZ.LIZIZ(i) && (strLIZJ.length() == 0 || Intrinsics.areEqual(strLIZJ, "UnKnown"))) {
            strLIZJ = "InDelayList";
        }
        C1623170sES.LIZ.remove(String.valueOf(i));
        LJIIJJI(strValueOf, str, strLIZJ);
        LJIILJJIL(strValueOf, str, strLIZJ);
        if (!Intrinsics.areEqual(str, "Success") && !StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) ToolbarReasonTag.NORMAL.getTag(), false, 2, (Object) null)) {
            LJIIL(i, str, strLIZJ, "", z);
            LJIILL(i, str, strLIZJ, z);
        } else {
            if (!Intrinsics.areEqual(str, "Success")) {
                return;
            }
            LJIIL(i, str, strLIZJ, "", z);
        }
    }

    public static void LJIILL(int i, String str, String str2, boolean z) {
        if (Intrinsics.areEqual(str, "Success")) {
            return;
        }
        C1623270sEc value = C1623400sEp.LIZ.getValue();
        if (!value.LIZIZ()) {
            return;
        }
        if (value.LJ() != -1 && i != value.LJ()) {
            return;
        }
        String strLIZLLL = value.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() > 0 && !Intrinsics.areEqual(str, value.LIZLLL())) {
            return;
        }
        String strLIZJ = value.LIZJ();
        if (strLIZJ != null && strLIZJ.length() > 0 && !StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) value.LIZJ(), false, 2, (Object) null)) {
            return;
        }
        try {
            int iLIZ = value.LIZ();
            int iLJFF = value.LJFF();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            PluginProperty<Long> pluginProperty = LJ;
            Long lLIZ = pluginProperty.LIZ();
            Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
            if (jCurrentTimeMillis - lLIZ.longValue() > iLJFF) {
                long j = jCurrentTimeMillis - iLIZ;
                InterfaceC936960aNf interfaceC936960aNf = (InterfaceC936960aNf) ServiceManager.getService(InterfaceC936960aNf.class);
                if (interfaceC936960aNf != null) {
                    interfaceC936960aNf.LLILLJJLI(j, jCurrentTimeMillis, "ttlive_toolbar");
                }
                C289910BHu.LJ(pluginProperty, Long.valueOf(jCurrentTimeMillis));
                LJIILIIL(i, str, z);
                ALogger.i("NewToolbarLogV2", "upload alog success");
                return;
            }
            ALogger.i("NewToolbarLogV2", "upload alog interval");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ut.bot12", "upalo", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("upload alog error! ");
            String string = e.toString();
            if (string == null) {
                string = "";
            }
            sb.append(string);
            ALogger.i("NewToolbarLogV2", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJIIIIZZ(List<C1888507Lc> list, Set<Integer> loadErrorIds, Set<Integer> showErrorIds, boolean z) {
        Intrinsics.checkNotNullParameter(loadErrorIds, "loadErrorIds");
        Intrinsics.checkNotNullParameter(showErrorIds, "showErrorIds");
        BottomToolbarLogUtil bottomToolbarLogUtil = LIZ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (C1888507Lc c1888507Lc : list) {
                if (c1888507Lc.LJFF == 0) {
                    arrayList.add(c1888507Lc);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1888507Lc c1888507Lc2 = (C1888507Lc) it.next();
                if (!((HashSet) loadErrorIds).contains(Integer.valueOf(c1888507Lc2.LIZ))) {
                    if (!((HashSet) showErrorIds).contains(Integer.valueOf(c1888507Lc2.LIZ))) {
                        bottomToolbarLogUtil.LJIIJ(c1888507Lc2.LIZ, "Success", z);
                    }
                }
            }
        }
        if (((HashSet) loadErrorIds).isEmpty() && ((HashSet) showErrorIds).isEmpty()) {
            return;
        }
        Iterator<Integer> it2 = loadErrorIds.iterator();
        while (it2.hasNext()) {
            bottomToolbarLogUtil.LJIIJ(it2.next().intValue(), "LoadError", z);
        }
        Iterator<Integer> it3 = showErrorIds.iterator();
        while (it3.hasNext()) {
            bottomToolbarLogUtil.LJIIJ(it3.next().intValue(), "ShowError", z);
        }
        C1623170sES.LIZ.clear();
    }

    public static void LJIIL(int i, String str, String str2, String str3, boolean z) {
        boolean z2;
        String str4;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        C1888507Lc c1888507Lc = new C1888507Lc();
        c1888507Lc.LIZ = i;
        c1888507Lc.LJIIJJI.LIZIZ = false;
        if (str3.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (str3 = Long.valueOf(value.getId()).toString()) == null)) {
            str3 = "";
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("action", "ToolbarCheck");
        pairArr[1] = TuplesKt.to("result", str);
        pairArr[2] = TuplesKt.to("id", String.valueOf(c1888507Lc.LIZ));
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        pairArr[3] = TuplesKt.to("isAnchor", str4);
        pairArr[4] = TuplesKt.to("roomId", str3);
        pairArr[5] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str2);
        pairArr[6] = TuplesKt.to("fromMsg", String.valueOf(c1888507Lc.LJIIJJI.LIZIZ));
        C2359291HGy.LIZLLL().sendLog("livesdk_toolbar_check_load_icon", MapsKt__MapsKt.mapOf(pairArr), Room.class, C274780Aj3.class);
    }

    @Override // X.InterfaceC1623130sEO
    public final void LJIIIZ(C1888507Lc data, String action, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        String str3;
        String strRelease;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(action, "action");
        if (z) {
            str = "more";
        } else {
            str = "toolbar";
        }
        if (z2) {
            str2 = "anchor";
        } else {
            str2 = "audience";
        }
        if (data.LJIIJJI.LIZIZ) {
            str3 = "msg";
        } else {
            str3 = "room";
        }
        if (!z3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("result=");
            sb.append(z3);
            sb.append(' ');
            sb.append(C1623170sES.LIZJ(data.LIZ));
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("path: ");
        sb2.append(action);
        sb2.append(' ');
        sb2.append(data);
        sb2.append(' ');
        sb2.append(str);
        sb2.append(' ');
        sb2.append(str2);
        sb2.append(' ');
        sb2.append(str3);
        sb2.append(' ');
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        RxBus.LIZJ().LIZ(new ApmTraceEvent("ToolbarCheck", strRelease2));
        ALogger.i("NewToolbarLogV2", strRelease2);
    }
}
