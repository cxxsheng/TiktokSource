package X;

import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.android.livesdk.room.LiveSessionStateManager;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.LiveRoomNewState;
import com.bytedance.android.livesdk.room.state.LiveSdkState;
import com.bytedance.android.livesdk.room.state.RoomStateChangeLifecycle;
import com.bytedance.android.livesdk.room.state.WidgetLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;

/* renamed from: X.04Ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1136104Ps {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r0v7, types: [X.04Pr] */
    public static C04Q4 LIZ(LiveScope scope, C1132804Ol c1132804Ol) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        int i = C1136304Pu.LIZ[scope.ordinal()];
        C1136604Px c1136604Px = null;
        final C04MX c04mx = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    final ?? r0 = new LiveContext() { // from class: X.04Pr
                    };
                    C04Q4<C1136004Pr, LiveSdkState, AbstractC1132704Ok<?>> c04q4 = new C04Q4<C1136004Pr, LiveSdkState, AbstractC1132704Ok<?>>(r0) { // from class: X.04Pp
                        @Override // X.C04Q4
                        public final LiveScope getCurrentScope() {
                            return LiveScope.LIVE;
                        }

                        @Override // X.C04Q4
                        public final void initState() {
                            setInit(true);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(r0, null);
                            Intrinsics.checkNotNullParameter(r0, "context");
                        }

                        @Override // X.C04Q4
                        public final List handlerState(C04NP c04np, String nodeName, List list) {
                            ArrayList arrayList;
                            LiveSdkState state = (LiveSdkState) c04np;
                            Intrinsics.checkNotNullParameter(state, "state");
                            Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                            int i2 = C1135904Pq.LIZ[state.ordinal()];
                            if (i2 != 1) {
                                if (i2 != 2) {
                                    if (i2 == 3) {
                                        arrayList = new ArrayList();
                                        if (list != null) {
                                            for (Object obj : list) {
                                                C04Q0<C1136004Pr> mLiveEnterRoomMonitor = getMLiveEnterRoomMonitor();
                                                String simpleName = Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
                                                Intrinsics.checkNotNull(simpleName);
                                                mLiveEnterRoomMonitor.LIZLLL(nodeName, simpleName);
                                                C1136004Pr sdkContext = getMContext();
                                                Intrinsics.checkNotNullParameter(sdkContext, "sdkContext");
                                                C04Q0<C1136004Pr> mLiveEnterRoomMonitor2 = getMLiveEnterRoomMonitor();
                                                String simpleName2 = Reflection.getOrCreateKotlinClass(AbstractC1132704Ok.class).getSimpleName();
                                                Intrinsics.checkNotNull(simpleName2);
                                                mLiveEnterRoomMonitor2.LJFF(nodeName, simpleName2);
                                            }
                                        }
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } else {
                                    arrayList = new ArrayList();
                                    if (list != null) {
                                        for (Object obj2 : list) {
                                            C04Q0<C1136004Pr> mLiveEnterRoomMonitor3 = getMLiveEnterRoomMonitor();
                                            String simpleName3 = Reflection.getOrCreateKotlinClass(obj2.getClass()).getSimpleName();
                                            Intrinsics.checkNotNull(simpleName3);
                                            mLiveEnterRoomMonitor3.LIZLLL(nodeName, simpleName3);
                                            C1136004Pr sdkContext2 = getMContext();
                                            Intrinsics.checkNotNullParameter(sdkContext2, "sdkContext");
                                            C04Q0<C1136004Pr> mLiveEnterRoomMonitor4 = getMLiveEnterRoomMonitor();
                                            String simpleName4 = Reflection.getOrCreateKotlinClass(AbstractC1132704Ok.class).getSimpleName();
                                            Intrinsics.checkNotNull(simpleName4);
                                            mLiveEnterRoomMonitor4.LJFF(nodeName, simpleName4);
                                        }
                                    }
                                }
                            } else {
                                arrayList = new ArrayList();
                                if (list != null) {
                                    for (Object obj3 : list) {
                                        C04Q0<C1136004Pr> mLiveEnterRoomMonitor5 = getMLiveEnterRoomMonitor();
                                        String simpleName5 = Reflection.getOrCreateKotlinClass(obj3.getClass()).getSimpleName();
                                        Intrinsics.checkNotNull(simpleName5);
                                        mLiveEnterRoomMonitor5.LIZLLL(nodeName, simpleName5);
                                        C1136004Pr sdkContext3 = getMContext();
                                        Intrinsics.checkNotNullParameter(sdkContext3, "sdkContext");
                                        C04Q0<C1136004Pr> mLiveEnterRoomMonitor6 = getMLiveEnterRoomMonitor();
                                        String simpleName6 = Reflection.getOrCreateKotlinClass(AbstractC1132704Ok.class).getSimpleName();
                                        Intrinsics.checkNotNull(simpleName6);
                                        mLiveEnterRoomMonitor6.LJFF(nodeName, simpleName6);
                                    }
                                }
                            }
                            return arrayList;
                        }
                    };
                    c04q4.setInit(true);
                    return c04q4;
                }
                throw new NoWhenBranchMatchedException();
            }
            final C1116204Ib c1116204Ib = new C1116204Ib();
            if (c1132804Ol instanceof C04MX) {
                c04mx = (C04MX) c1132804Ol;
            }
            C04Q4<C1116204Ib, LiveRoomNewState, AbstractC1132304Og<?>> c04q42 = new C04Q4<C1116204Ib, LiveRoomNewState, AbstractC1132304Og<?>>(c1116204Ib, c04mx) { // from class: X.04Oh
                @Override // X.C04Q4
                public final LiveScope getCurrentScope() {
                    return LiveScope.ROOM;
                }

                @Override // X.C04Q4
                public final void initState() {
                    setInit(true);
                }

                @Override // X.C04Q4
                public final /* bridge */ /* synthetic */ String getNodeName(C04NP c04np) {
                    return LIZ((LiveRoomNewState) c04np);
                }

                @Override // X.C04Q4
                public final boolean isNeedRecordNode(String nodeName) {
                    Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                    LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_WIDGET_LOAD_FINISH;
                    liveRoomNewState.setExtraContainerData(new C1119604Jj(WidgetLevel.P0));
                    if (!Intrinsics.areEqual(nodeName, LIZ(liveRoomNewState))) {
                        liveRoomNewState.setExtraContainerData(new C1119604Jj(WidgetLevel.ALL));
                        if (!Intrinsics.areEqual(nodeName, LIZ(liveRoomNewState)) && !Intrinsics.areEqual(nodeName, LIZ(LiveRoomNewState.ROOM_STOP_ROOM_FINISH))) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }

                public static String LIZ(LiveRoomNewState state) {
                    Intrinsics.checkNotNullParameter(state, "state");
                    String strName = null;
                    if (state.getContainerLifecycle() != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(state.getDes());
                        sb.append('_');
                        ContainerLifecycle containerLifecycle = state.getContainerLifecycle();
                        if (containerLifecycle != null) {
                            strName = containerLifecycle.name();
                        }
                        sb.append(strName);
                        return StringBuilderCache.release(sb);
                    }
                    if (state.getRoomStateChangeLifecycle() != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(state.getDes());
                        sb2.append('_');
                        RoomStateChangeLifecycle roomStateChangeLifecycle = state.getRoomStateChangeLifecycle();
                        if (roomStateChangeLifecycle != null) {
                            strName = roomStateChangeLifecycle.name();
                        }
                        sb2.append(strName);
                        return StringBuilderCache.release(sb2);
                    }
                    if (state == LiveRoomNewState.ROOM_WIDGET_LOAD_FINISH) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(state.getDes());
                        sb3.append('_');
                        C1128804Mx extraContainerData = state.getExtraContainerData();
                        Intrinsics.checkNotNull(extraContainerData, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.state.RoomWidgetLoadFinishData");
                        sb3.append(((C1119604Jj) extraContainerData).LIZ);
                        return StringBuilderCache.release(sb3);
                    }
                    return String.valueOf(state.getDes());
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c1116204Ib, c04mx);
                    Intrinsics.checkNotNullParameter(c1116204Ib, "context");
                }

                @Override // X.C04Q4
                public final boolean isCanReportLog(String nodeName, Map<String, String> extra) {
                    Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                    Intrinsics.checkNotNullParameter(extra, "extra");
                    LiveRoomNewState liveRoomNewState = LiveRoomNewState.ROOM_STOP_ROOM_FINISH;
                    String strLIZ = LIZ(liveRoomNewState);
                    if (Intrinsics.areEqual(nodeName, LIZ(liveRoomNewState))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strLIZ);
                        sb.append("_duration");
                        if (extra.containsKey(StringBuilderCache.release(sb))) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(LIZ(LiveRoomNewState.ROOM_START_ENTER_ROOM_FINISH));
                            sb2.append("_duration");
                            if (extra.containsKey(StringBuilderCache.release(sb2))) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }

                @Override // X.C04Q4
                public final List handlerState(C04NP c04np, String nodeName, List list) throws JSONException {
                    boolean z;
                    String strRelease;
                    LiveRoomNewState state = (LiveRoomNewState) c04np;
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                    C1132804Ol roomConfig = getRoomConfig();
                    boolean z2 = true;
                    if (roomConfig != null && !roomConfig.LIZIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        if (Intrinsics.areEqual(getMContext().LJIJI, Boolean.TRUE)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("[roomId: ");
                            sb.append(getMContext().LIZJ);
                            sb.append("},currentRoom] ->> ");
                            sb.append(state);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("[roomId: ");
                            sb2.append(getMContext().LIZJ);
                            sb2.append("] ->> ");
                            sb2.append(state);
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        C1136204Pt.LIZ(LiveScope.ROOM, String.valueOf(hashCode()), strRelease);
                    }
                    C04JK c04jk = null;
                    C04JD c04jd = null;
                    switch (C04JO.LIZ[state.ordinal()]) {
                        case 1:
                            C1132804Ol roomConfig2 = getRoomConfig();
                            if (roomConfig2 == null || !roomConfig2.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList = new ArrayList();
                                if (list == null) {
                                    return arrayList;
                                }
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og = (AbstractC1132304Og) it.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor = getMLiveEnterRoomMonitor();
                                    String simpleName = Reflection.getOrCreateKotlinClass(abstractC1132304Og.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName);
                                    mLiveEnterRoomMonitor.LIZLLL(nodeName, simpleName);
                                    abstractC1132304Og.LJIIJJI(getMContext());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor2 = getMLiveEnterRoomMonitor();
                                    String simpleName2 = Reflection.getOrCreateKotlinClass(abstractC1132304Og.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName2);
                                    mLiveEnterRoomMonitor2.LJFF(nodeName, simpleName2);
                                }
                                return arrayList;
                            }
                            ArrayList arrayList2 = new ArrayList();
                            if (list == null) {
                                return arrayList2;
                            }
                            Iterator it2 = list.iterator();
                            while (it2.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it2.next()).LJIIJJI(getMContext());
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th);
                                    reportError(th, "10");
                                }
                            }
                            return arrayList2;
                        case 2:
                            C1128804Mx extraContainerData = state.getExtraContainerData();
                            if (extraContainerData instanceof C04JK) {
                                c04jk = (C04JK) extraContainerData;
                            }
                            C1132804Ol roomConfig3 = getRoomConfig();
                            if (roomConfig3 == null || !roomConfig3.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList3 = new ArrayList();
                                if (list == null) {
                                    return arrayList3;
                                }
                                Iterator it3 = list.iterator();
                                while (it3.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og2 = (AbstractC1132304Og) it3.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor3 = getMLiveEnterRoomMonitor();
                                    String simpleName3 = Reflection.getOrCreateKotlinClass(abstractC1132304Og2.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName3);
                                    mLiveEnterRoomMonitor3.LIZLLL(nodeName, simpleName3);
                                    abstractC1132304Og2.LJI(getMContext(), c04jk);
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor4 = getMLiveEnterRoomMonitor();
                                    String simpleName4 = Reflection.getOrCreateKotlinClass(abstractC1132304Og2.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName4);
                                    mLiveEnterRoomMonitor4.LJFF(nodeName, simpleName4);
                                }
                                return arrayList3;
                            }
                            ArrayList arrayList4 = new ArrayList();
                            if (list == null) {
                                return arrayList4;
                            }
                            Iterator it4 = list.iterator();
                            while (it4.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it4.next()).LJI(getMContext(), c04jk);
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th2);
                                    reportError(th2, "10");
                                }
                            }
                            return arrayList4;
                        case 3:
                            C1132804Ol roomConfig4 = getRoomConfig();
                            if (roomConfig4 == null || !roomConfig4.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList5 = new ArrayList();
                                if (list == null) {
                                    return arrayList5;
                                }
                                Iterator it5 = list.iterator();
                                while (it5.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og3 = (AbstractC1132304Og) it5.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor5 = getMLiveEnterRoomMonitor();
                                    String simpleName5 = Reflection.getOrCreateKotlinClass(abstractC1132304Og3.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName5);
                                    mLiveEnterRoomMonitor5.LIZLLL(nodeName, simpleName5);
                                    abstractC1132304Og3.LJIIIZ(getMContext());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor6 = getMLiveEnterRoomMonitor();
                                    String simpleName6 = Reflection.getOrCreateKotlinClass(abstractC1132304Og3.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName6);
                                    mLiveEnterRoomMonitor6.LJFF(nodeName, simpleName6);
                                }
                                return arrayList5;
                            }
                            ArrayList arrayList6 = new ArrayList();
                            if (list == null) {
                                return arrayList6;
                            }
                            Iterator it6 = list.iterator();
                            while (it6.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it6.next()).LJIIIZ(getMContext());
                                } catch (Throwable th3) {
                                    CatcherTrace.reportThrowable(th3, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th3);
                                    reportError(th3, "10");
                                }
                            }
                            return arrayList6;
                        case 4:
                            C1132804Ol roomConfig5 = getRoomConfig();
                            if (roomConfig5 == null || !roomConfig5.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList7 = new ArrayList();
                                if (list == null) {
                                    return arrayList7;
                                }
                                Iterator it7 = list.iterator();
                                while (it7.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og4 = (AbstractC1132304Og) it7.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor7 = getMLiveEnterRoomMonitor();
                                    String simpleName7 = Reflection.getOrCreateKotlinClass(abstractC1132304Og4.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName7);
                                    mLiveEnterRoomMonitor7.LIZLLL(nodeName, simpleName7);
                                    abstractC1132304Og4.LJIIJ(getMContext());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor8 = getMLiveEnterRoomMonitor();
                                    String simpleName8 = Reflection.getOrCreateKotlinClass(abstractC1132304Og4.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName8);
                                    mLiveEnterRoomMonitor8.LJFF(nodeName, simpleName8);
                                }
                                return arrayList7;
                            }
                            ArrayList arrayList8 = new ArrayList();
                            if (list == null) {
                                return arrayList8;
                            }
                            Iterator it8 = list.iterator();
                            while (it8.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it8.next()).LJIIJ(getMContext());
                                } catch (Throwable th4) {
                                    CatcherTrace.reportThrowable(th4, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th4);
                                    reportError(th4, "10");
                                }
                            }
                            return arrayList8;
                        case 5:
                            C1128804Mx extraContainerData2 = state.getExtraContainerData();
                            if (extraContainerData2 instanceof C04JD) {
                                c04jd = (C04JD) extraContainerData2;
                            }
                            C1132804Ol roomConfig6 = getRoomConfig();
                            if (roomConfig6 == null || !roomConfig6.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList9 = new ArrayList();
                                if (list == null) {
                                    return arrayList9;
                                }
                                Iterator it9 = list.iterator();
                                while (it9.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og5 = (AbstractC1132304Og) it9.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor9 = getMLiveEnterRoomMonitor();
                                    String simpleName9 = Reflection.getOrCreateKotlinClass(abstractC1132304Og5.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName9);
                                    mLiveEnterRoomMonitor9.LIZLLL(nodeName, simpleName9);
                                    abstractC1132304Og5.LJII(getMContext(), c04jd);
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor10 = getMLiveEnterRoomMonitor();
                                    String simpleName10 = Reflection.getOrCreateKotlinClass(abstractC1132304Og5.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName10);
                                    mLiveEnterRoomMonitor10.LJFF(nodeName, simpleName10);
                                }
                                return arrayList9;
                            }
                            ArrayList arrayList10 = new ArrayList();
                            if (list == null) {
                                return arrayList10;
                            }
                            Iterator it10 = list.iterator();
                            while (it10.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it10.next()).LJII(getMContext(), c04jd);
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th5);
                                    reportError(th5, "10");
                                }
                            }
                            return arrayList10;
                        case 6:
                            C1128804Mx extraContainerData3 = state.getExtraContainerData();
                            Intrinsics.checkNotNull(extraContainerData3, "null cannot be cast to non-null type com.bytedance.android.livesdk.room.state.RoomWidgetLoadFinishData");
                            C1119604Jj c1119604Jj = (C1119604Jj) extraContainerData3;
                            C1132804Ol roomConfig7 = getRoomConfig();
                            if (roomConfig7 == null || !roomConfig7.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList11 = new ArrayList();
                                if (list == null) {
                                    return arrayList11;
                                }
                                Iterator it11 = list.iterator();
                                while (it11.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og6 = (AbstractC1132304Og) it11.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor11 = getMLiveEnterRoomMonitor();
                                    String simpleName11 = Reflection.getOrCreateKotlinClass(abstractC1132304Og6.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName11);
                                    mLiveEnterRoomMonitor11.LIZLLL(nodeName, simpleName11);
                                    abstractC1132304Og6.LJIILJJIL(getMContext(), c1119604Jj.LIZ, c1119604Jj);
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor12 = getMLiveEnterRoomMonitor();
                                    String simpleName12 = Reflection.getOrCreateKotlinClass(abstractC1132304Og6.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName12);
                                    mLiveEnterRoomMonitor12.LJFF(nodeName, simpleName12);
                                }
                                return arrayList11;
                            }
                            ArrayList arrayList12 = new ArrayList();
                            if (list == null) {
                                return arrayList12;
                            }
                            Iterator it12 = list.iterator();
                            while (it12.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it12.next()).LJIILJJIL(getMContext(), c1119604Jj.LIZ, c1119604Jj);
                                } catch (Throwable th6) {
                                    CatcherTrace.reportThrowable(th6, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th6);
                                    reportError(th6, "10");
                                }
                            }
                            return arrayList12;
                        case 7:
                            C1132804Ol roomConfig8 = getRoomConfig();
                            if (roomConfig8 == null || !roomConfig8.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList13 = new ArrayList();
                                if (list == null) {
                                    return arrayList13;
                                }
                                Iterator it13 = list.iterator();
                                while (it13.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og7 = (AbstractC1132304Og) it13.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor13 = getMLiveEnterRoomMonitor();
                                    String simpleName13 = Reflection.getOrCreateKotlinClass(abstractC1132304Og7.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName13);
                                    mLiveEnterRoomMonitor13.LIZLLL(nodeName, simpleName13);
                                    abstractC1132304Og7.LJIILIIL(getMContext());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor14 = getMLiveEnterRoomMonitor();
                                    String simpleName14 = Reflection.getOrCreateKotlinClass(abstractC1132304Og7.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName14);
                                    mLiveEnterRoomMonitor14.LJFF(nodeName, simpleName14);
                                }
                                return arrayList13;
                            }
                            ArrayList arrayList14 = new ArrayList();
                            if (list == null) {
                                return arrayList14;
                            }
                            Iterator it14 = list.iterator();
                            while (it14.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it14.next()).LJIILIIL(getMContext());
                                } catch (Throwable th7) {
                                    CatcherTrace.reportThrowable(th7, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th7);
                                    reportError(th7, "10");
                                }
                            }
                            return arrayList14;
                        case 8:
                            C1132804Ol roomConfig9 = getRoomConfig();
                            if (roomConfig9 == null || !roomConfig9.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList15 = new ArrayList();
                                if (list == null) {
                                    return arrayList15;
                                }
                                Iterator it15 = list.iterator();
                                while (it15.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og8 = (AbstractC1132304Og) it15.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor15 = getMLiveEnterRoomMonitor();
                                    String simpleName15 = Reflection.getOrCreateKotlinClass(abstractC1132304Og8.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName15);
                                    mLiveEnterRoomMonitor15.LIZLLL(nodeName, simpleName15);
                                    abstractC1132304Og8.LJFF(getMContext());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor16 = getMLiveEnterRoomMonitor();
                                    String simpleName16 = Reflection.getOrCreateKotlinClass(abstractC1132304Og8.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName16);
                                    mLiveEnterRoomMonitor16.LJFF(nodeName, simpleName16);
                                }
                                return arrayList15;
                            }
                            ArrayList arrayList16 = new ArrayList();
                            if (list == null) {
                                return arrayList16;
                            }
                            Iterator it16 = list.iterator();
                            while (it16.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it16.next()).LJFF(getMContext());
                                } catch (Throwable th8) {
                                    CatcherTrace.reportThrowable(th8, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th8);
                                    reportError(th8, "10");
                                }
                            }
                            return arrayList16;
                        case 9:
                            C1132804Ol roomConfig10 = getRoomConfig();
                            if (roomConfig10 == null || !roomConfig10.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList17 = new ArrayList();
                                if (list == null) {
                                    return arrayList17;
                                }
                                Iterator it17 = list.iterator();
                                while (it17.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og9 = (AbstractC1132304Og) it17.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor17 = getMLiveEnterRoomMonitor();
                                    String simpleName17 = Reflection.getOrCreateKotlinClass(abstractC1132304Og9.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName17);
                                    mLiveEnterRoomMonitor17.LIZLLL(nodeName, simpleName17);
                                    abstractC1132304Og9.LJIIL(getMContext());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor18 = getMLiveEnterRoomMonitor();
                                    String simpleName18 = Reflection.getOrCreateKotlinClass(abstractC1132304Og9.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName18);
                                    mLiveEnterRoomMonitor18.LJFF(nodeName, simpleName18);
                                }
                                return arrayList17;
                            }
                            ArrayList arrayList18 = new ArrayList();
                            if (list == null) {
                                return arrayList18;
                            }
                            Iterator it18 = list.iterator();
                            while (it18.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it18.next()).LJIIL(getMContext());
                                } catch (Throwable th9) {
                                    CatcherTrace.reportThrowable(th9, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th9);
                                    reportError(th9, "10");
                                }
                            }
                            return arrayList18;
                        case 10:
                            C1132804Ol roomConfig11 = getRoomConfig();
                            if (roomConfig11 == null || !roomConfig11.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList19 = new ArrayList();
                                if (list == null) {
                                    return arrayList19;
                                }
                                Iterator it19 = list.iterator();
                                while (it19.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og10 = (AbstractC1132304Og) it19.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor19 = getMLiveEnterRoomMonitor();
                                    String simpleName19 = Reflection.getOrCreateKotlinClass(abstractC1132304Og10.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName19);
                                    mLiveEnterRoomMonitor19.LIZLLL(nodeName, simpleName19);
                                    abstractC1132304Og10.LJ(getMContext());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor20 = getMLiveEnterRoomMonitor();
                                    String simpleName20 = Reflection.getOrCreateKotlinClass(abstractC1132304Og10.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName20);
                                    mLiveEnterRoomMonitor20.LJFF(nodeName, simpleName20);
                                }
                                return arrayList19;
                            }
                            ArrayList arrayList20 = new ArrayList();
                            if (list == null) {
                                return arrayList20;
                            }
                            Iterator it20 = list.iterator();
                            while (it20.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it20.next()).LJ(getMContext());
                                } catch (Throwable th10) {
                                    CatcherTrace.reportThrowable(th10, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th10);
                                    reportError(th10, "10");
                                }
                            }
                            return arrayList20;
                        case 11:
                            ContainerLifecycle containerLifecycle = state.getContainerLifecycle();
                            C1132804Ol roomConfig12 = getRoomConfig();
                            if (roomConfig12 == null || !roomConfig12.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList21 = new ArrayList();
                                if (list == null) {
                                    return arrayList21;
                                }
                                Iterator it21 = list.iterator();
                                while (it21.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og11 = (AbstractC1132304Og) it21.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor21 = getMLiveEnterRoomMonitor();
                                    String simpleName21 = Reflection.getOrCreateKotlinClass(abstractC1132304Og11.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName21);
                                    mLiveEnterRoomMonitor21.LIZLLL(nodeName, simpleName21);
                                    abstractC1132304Og11.LIZLLL(getMContext(), containerLifecycle, state.getExtraContainerData());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor22 = getMLiveEnterRoomMonitor();
                                    String simpleName22 = Reflection.getOrCreateKotlinClass(abstractC1132304Og11.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName22);
                                    mLiveEnterRoomMonitor22.LJFF(nodeName, simpleName22);
                                }
                                return arrayList21;
                            }
                            ArrayList arrayList22 = new ArrayList();
                            if (list == null) {
                                return arrayList22;
                            }
                            Iterator it22 = list.iterator();
                            while (it22.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it22.next()).LIZLLL(getMContext(), containerLifecycle, state.getExtraContainerData());
                                } catch (Throwable th11) {
                                    CatcherTrace.reportThrowable(th11, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th11);
                                    reportError(th11, "10");
                                }
                            }
                            return arrayList22;
                        case 12:
                            RoomStateChangeLifecycle roomStateChangeLifecycle = state.getRoomStateChangeLifecycle();
                            C1132804Ol roomConfig13 = getRoomConfig();
                            if (roomConfig13 == null || !roomConfig13.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList23 = new ArrayList();
                                if (list == null) {
                                    return arrayList23;
                                }
                                Iterator it23 = list.iterator();
                                while (it23.hasNext()) {
                                    AbstractC1132304Og abstractC1132304Og12 = (AbstractC1132304Og) it23.next();
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor23 = getMLiveEnterRoomMonitor();
                                    String simpleName23 = Reflection.getOrCreateKotlinClass(abstractC1132304Og12.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName23);
                                    mLiveEnterRoomMonitor23.LIZLLL(nodeName, simpleName23);
                                    abstractC1132304Og12.LJIIIIZZ(getMContext(), roomStateChangeLifecycle, state.getExtraContainerData());
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor24 = getMLiveEnterRoomMonitor();
                                    String simpleName24 = Reflection.getOrCreateKotlinClass(abstractC1132304Og12.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName24);
                                    mLiveEnterRoomMonitor24.LJFF(nodeName, simpleName24);
                                }
                                return arrayList23;
                            }
                            ArrayList arrayList24 = new ArrayList();
                            if (list == null) {
                                return arrayList24;
                            }
                            Iterator it24 = list.iterator();
                            while (it24.hasNext()) {
                                try {
                                    ((AbstractC1132304Og) it24.next()).LJIIIIZZ(getMContext(), roomStateChangeLifecycle, state.getExtraContainerData());
                                } catch (Throwable th12) {
                                    CatcherTrace.reportThrowable(th12, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th12);
                                    reportError(th12, "10");
                                }
                            }
                            return arrayList24;
                        case 13:
                            C1132804Ol roomConfig14 = getRoomConfig();
                            if (roomConfig14 == null || !roomConfig14.LIZ) {
                                z2 = false;
                            }
                            if (z2) {
                                ArrayList arrayList25 = new ArrayList();
                                if (list == null) {
                                    return arrayList25;
                                }
                                for (Object obj : list) {
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor25 = getMLiveEnterRoomMonitor();
                                    String simpleName25 = Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName25);
                                    mLiveEnterRoomMonitor25.LIZLLL(nodeName, simpleName25);
                                    C1116204Ib context = getMContext();
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    C04Q0<C1116204Ib> mLiveEnterRoomMonitor26 = getMLiveEnterRoomMonitor();
                                    String simpleName26 = Reflection.getOrCreateKotlinClass(obj.getClass()).getSimpleName();
                                    Intrinsics.checkNotNull(simpleName26);
                                    mLiveEnterRoomMonitor26.LJFF(nodeName, simpleName26);
                                }
                                return arrayList25;
                            }
                            ArrayList arrayList26 = new ArrayList();
                            if (list == null) {
                                return arrayList26;
                            }
                            for (Object obj2 : list) {
                                try {
                                    C1116204Ib context2 = getMContext();
                                    obj2.getClass();
                                    Intrinsics.checkNotNullParameter(context2, "context");
                                } catch (Throwable th13) {
                                    CatcherTrace.reportThrowable(th13, "c.b.a.li.r.LiveRoomStateManager", "handlerState", "java/lang/Throwable", ProfileManager.VERSION);
                                    C1136204Pt.LIZIZ(th13);
                                    reportError(th13, "10");
                                }
                            }
                            return arrayList26;
                        default:
                            return new ArrayList();
                    }
                }
            };
            c04q42.setInit(true);
            return c04q42;
        }
        C1161404Zl c1161404Zl = new C1161404Zl();
        if (c1132804Ol instanceof C1136604Px) {
            c1136604Px = (C1136604Px) c1132804Ol;
        }
        LiveSessionStateManager liveSessionStateManager = new LiveSessionStateManager(c1161404Zl, c1136604Px);
        liveSessionStateManager.initState();
        return liveSessionStateManager;
    }
}
