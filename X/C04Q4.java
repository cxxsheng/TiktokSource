package X;

import X.C04NP;
import X.C04Q5;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.04Q4, reason: invalid class name */
/* loaded from: classes23.dex */
public abstract class C04Q4<T extends LiveContext, R extends C04NP, C extends C04Q5<?>> {
    public int index;
    public boolean isInit;
    public C04Q6<C> lifeCycleManager;
    public T mContext;
    public R mCurrentState;
    public final C04Q0<T> mLiveEnterRoomMonitor;
    public C2270461Dn7 mLiveTaskManager;
    public C1132804Ol roomConfig;

    public abstract LiveScope getCurrentScope();

    public abstract List<C0BC0<T, ? extends LiveContext>> handlerState(R r, String str, List<? extends C> list);

    public abstract void initState();

    public boolean isCanReportLog(String nodeName, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return false;
    }

    public boolean isNeedRecordNode(String nodeName) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        return false;
    }

    public final T getContext() {
        return this.mContext;
    }

    public final int getIndex() {
        return this.index;
    }

    public final T getMContext() {
        return this.mContext;
    }

    public final R getMCurrentState() {
        return this.mCurrentState;
    }

    public final C04Q0<T> getMLiveEnterRoomMonitor() {
        return this.mLiveEnterRoomMonitor;
    }

    public final C1132804Ol getRoomConfig() {
        return this.roomConfig;
    }

    public final boolean isInit() {
        return this.isInit;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setInit(boolean z) {
        this.isInit = z;
    }

    public final void setMCurrentState(R r) {
        this.mCurrentState = r;
    }

    public final void setRoomConfig(C1132804Ol c1132804Ol) {
        this.roomConfig = c1132804Ol;
    }

    public final void setMContext(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.mContext = t2;
    }

    public String getNodeName(R state) {
        Intrinsics.checkNotNullParameter(state, "state");
        return state.toString();
    }

    public final void addBusinessUnit(List<? extends C> lifeList) {
        T t2;
        Intrinsics.checkNotNullParameter(lifeList, "lifeList");
        Iterator<T> it = lifeList.iterator();
        while (it.hasNext()) {
            C04Q5 lifecycle = (C04Q5) it.next();
            C04Q6<C> c04q6 = this.lifeCycleManager;
            if (c04q6 != null) {
                Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
                ((ArrayList) c04q6.LIZ).add(lifecycle);
            }
            if (lifecycle.LIZJ() && (t2 = lifecycle.a) != null) {
                T t3 = this.mContext;
                String businessTagId = lifecycle.LIZ();
                t3.getClass();
                Intrinsics.checkNotNullParameter(businessTagId, "businessTagId");
                if (!t3.LIZ.containsKey(businessTagId)) {
                    t3.LIZ.put(businessTagId, t2);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(businessTagId);
                    sb.append(" 已经注册过");
                    throw new RuntimeException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.04Q3] */
    public void transition(R state) {
        List<C> list;
        Intrinsics.checkNotNullParameter(state, "state");
        try {
            C04Q6<C> c04q6 = this.lifeCycleManager;
            if (c04q6 != null) {
                LiveScope scope = getCurrentScope();
                Intrinsics.checkNotNullParameter(scope, "scope");
                list = c04q6.LIZ;
            } else {
                list = null;
            }
            final String nodeName = getNodeName(state);
            this.mLiveEnterRoomMonitor.LJ(nodeName);
            List<C0BC0<T, ? extends LiveContext>> listHandlerState = handlerState(state, nodeName, list);
            if (listHandlerState.isEmpty()) {
                this.mLiveEnterRoomMonitor.LJI(nodeName);
                return;
            }
            C2270461Dn7 c2270461Dn7 = this.mLiveTaskManager;
            ?? r0 = new InterfaceC2270551DnG(this) { // from class: X.04Q3
                public final /* synthetic */ C04Q4<T, R, C> LIZ;

                @Override // X.InterfaceC2270551DnG
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC2270551DnG
                public final void LIZ() throws JSONException {
                    this.LIZ.getMLiveEnterRoomMonitor().LJI(nodeName);
                }

                {
                    this.LIZ = this;
                }
            };
            c2270461Dn7.getClass();
            C2270461Dn7.LIZ(nodeName, listHandlerState, r0);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.r.abs79", "tra6", "java/lang/Throwable", ProfileManager.VERSION);
            C1136204Pt.LIZIZ(th);
            reportError(th, ProfileManager.VERSION);
        }
    }

    public C04Q4(T context, final C1132804Ol c1132804Ol) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.mContext = context;
        this.lifeCycleManager = new C04Q6<>();
        this.mLiveTaskManager = new C2270461Dn7();
        this.roomConfig = c1132804Ol;
        final T t2 = this.mContext;
        final LiveScope currentScope = getCurrentScope();
        this.mLiveEnterRoomMonitor = (C04Q0<T>) new C04Q0<T>(c1132804Ol, t2, currentScope) { // from class: X.04Q1
            @Override // X.C04Q0
            public final boolean LIZJ(String nodeName) {
                Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                return this.isNeedRecordNode(nodeName);
            }

            @Override // X.C04Q0
            public final boolean LIZ(String nodeName, Map<String, String> extra) {
                Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                Intrinsics.checkNotNullParameter(extra, "extra");
                return this.isCanReportLog(nodeName, extra);
            }
        };
    }

    public final void reportError(Throwable e, String str) throws JSONException {
        String str2;
        String str3;
        String string;
        C1161304Zk c1161304Zk;
        C1161304Zk c1161304Zk2;
        C1161304Zk c1161304Zk3;
        C1116104Ia c1116104Ia;
        C1116104Ia c1116104Ia2;
        C1116104Ia c1116104Ia3;
        Long l;
        Intrinsics.checkNotNullParameter(e, "e");
        LiveScope currentScope = getCurrentScope();
        String string2 = null;
        if (currentScope == LiveScope.ROOM) {
            T t2 = this.mContext;
            if ((t2 instanceof C1116104Ia) && (c1116104Ia3 = (C1116104Ia) t2) != null && (l = c1116104Ia3.LIZJ) != null) {
                string = l.toString();
            } else {
                string = null;
            }
            T t3 = this.mContext;
            boolean z = t3 instanceof C1116104Ia;
            if (z && (c1116104Ia2 = (C1116104Ia) t3) != null) {
                str2 = c1116104Ia2.LJFF;
            } else {
                str2 = null;
            }
            if (z && (c1116104Ia = (C1116104Ia) t3) != null) {
                string2 = c1116104Ia.LJI;
            }
            str3 = string2;
        } else {
            T t4 = this.mContext;
            boolean z2 = t4 instanceof C1161304Zk;
            if (z2 && (c1161304Zk3 = (C1161304Zk) t4) != null) {
                str2 = c1161304Zk3.LJ;
            } else {
                str2 = null;
            }
            if (z2 && (c1161304Zk2 = (C1161304Zk) t4) != null) {
                str3 = c1161304Zk2.LJFF;
            } else {
                str3 = null;
            }
            if (z2 && (c1161304Zk = (C1161304Zk) t4) != null) {
                string2 = Long.valueOf(c1161304Zk.LIZLLL).toString();
            }
            string = string2;
        }
        C937020aNl.LIZ(e, str, currentScope, string, str2, str3, null);
    }
}
