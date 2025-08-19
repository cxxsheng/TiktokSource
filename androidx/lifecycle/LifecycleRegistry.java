package androidx.lifecycle;

import X.C1899770zQa;
import X.C1899780zQb;
import X.C1899860zQj;
import X.C1899870zQk;
import X.C2337151GTu;
import android.os.Looper;
import android.util.Log;
import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.FastSafeIterableMap;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.experiment.AndroidxEnforceMainThreadAB;
import com.ss.android.ugc.aweme.lancet.LifeCycleHookUtils;
import com.ss.android.ugc.aweme.lancet.LifecycleRegistryLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes32.dex */
public class LifecycleRegistry extends Lifecycle {
    public static final C1899870zQk Companion = new C1899870zQk();
    public final MutableStateFlow<Lifecycle.State> _currentStateFlow;
    public int addingObserverCounter;
    public final boolean enforceMainThread;
    public boolean handlingEvent;
    public final WeakReference<LifecycleOwner> lifecycleOwner;
    public Object mObserverMap;
    public boolean newEventOccurred;
    public FastSafeIterableMap<LifecycleObserver, C1899860zQj> observerMap;
    public ArrayList<Lifecycle.State> parentStates;
    public Lifecycle.State state;

    private final Lifecycle.State calculateTargetState(LifecycleObserver lifecycleObserver) {
        return androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_calculateTargetState(this, lifecycleObserver);
    }

    @JvmStatic
    public static final Lifecycle.State min$lifecycle_runtime_release(Lifecycle.State state, Lifecycle.State state2) {
        Companion.getClass();
        return C1899870zQk.LIZ(state, state2);
    }

    private final void moveToState(Lifecycle.State state) {
        androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_moveToState(this, state);
    }

    private final void popParentState() {
        androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_popParentState(this);
    }

    private final void pushParentState(Lifecycle.State state) {
        androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_pushParentState(this, state);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void addObserver(LifecycleObserver lifecycleObserver) {
        androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_addObserver(this, lifecycleObserver);
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State getCurrentState() {
        return this.state;
    }

    @Override // androidx.lifecycle.Lifecycle
    public StateFlow<Lifecycle.State> getCurrentStateFlow() {
        return FlowKt.asStateFlow(this._currentStateFlow);
    }

    public final void androidx_lifecycle_LifecycleRegistry__popParentState$___twin___() {
        this.parentStates.remove(r1.size() - 1);
    }

    public int getObserverCount() {
        INVOKESPECIAL_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_enforceMainThreadIfNeeded(this, "getObserverCount");
        return this.observerMap.size();
    }

    private final boolean isSynced() {
        if (this.observerMap.size() == 0) {
            return true;
        }
        Map.Entry<LifecycleObserver, C1899860zQj> entryEldest = this.observerMap.eldest();
        Intrinsics.checkNotNull(entryEldest);
        Lifecycle.State state = entryEldest.getValue().LIZ;
        Map.Entry<LifecycleObserver, C1899860zQj> entryNewest = this.observerMap.newest();
        Intrinsics.checkNotNull(entryNewest);
        Lifecycle.State state2 = entryNewest.getValue().LIZ;
        if (state == state2 && this.state == state2) {
            return true;
        }
        return false;
    }

    private final void sync() {
        LifecycleOwner lifecycleOwner = this.lifecycleOwner.get();
        if (lifecycleOwner == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!isSynced()) {
            this.newEventOccurred = false;
            Lifecycle.State state = this.state;
            Map.Entry<LifecycleObserver, C1899860zQj> entryEldest = this.observerMap.eldest();
            Intrinsics.checkNotNull(entryEldest);
            if (state.compareTo(entryEldest.getValue().LIZ) < 0) {
                backwardPass(lifecycleOwner);
            }
            Map.Entry<LifecycleObserver, C1899860zQj> entryNewest = this.observerMap.newest();
            if (!this.newEventOccurred && entryNewest != null && this.state.compareTo(entryNewest.getValue().LIZ) > 0) {
                forwardPass(lifecycleOwner);
            }
        }
        this.newEventOccurred = false;
        this._currentStateFlow.setValue(getCurrentState());
    }

    public final void androidx_lifecycle_LifecycleRegistry__pushParentState$___twin___(Lifecycle.State state) {
        this.parentStates.add(state);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LifecycleRegistry(LifecycleOwner provider) {
        this(provider, true);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    public static void androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_popParentState(LifecycleRegistry lifecycleRegistry) {
        synchronized (LifecycleRegistryLancet.lock) {
            lifecycleRegistry.androidx_lifecycle_LifecycleRegistry__popParentState$___twin___();
        }
    }

    @Deprecated(message = "Override [currentState].")
    public void markState(Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        INVOKESPECIAL_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_enforceMainThreadIfNeeded(this, "markState");
        setCurrentState(state);
    }

    @Override // androidx.lifecycle.Lifecycle
    public void removeObserver(LifecycleObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        INVOKESPECIAL_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_enforceMainThreadIfNeeded(this, "removeObserver");
        this.observerMap.LIZLLL(observer);
    }

    public void setCurrentState(Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state, "state");
        INVOKESPECIAL_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_enforceMainThreadIfNeeded(this, "setCurrentState");
        moveToState(state);
    }

    @JvmStatic
    public static final LifecycleRegistry createUnsafe(LifecycleOwner owner) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(owner, "owner");
        return new LifecycleRegistry(owner, false);
    }

    public void handleLifecycleEvent(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        INVOKESPECIAL_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_enforceMainThreadIfNeeded(this, "handleLifecycleEvent");
        moveToState(event.getTargetState());
    }

    public final void enforceMainThreadIfNeeded(String str) {
        if (this.enforceMainThread && !ArchTaskExecutor.getInstance().LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Method ");
            sb.append(str);
            sb.append(" must be called on the main thread");
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    }

    private final void backwardPass(LifecycleOwner lifecycleOwner) {
        Iterator<Map.Entry<LifecycleObserver, C1899860zQj>> itDescendingIterator = this.observerMap.descendingIterator();
        Intrinsics.checkNotNullExpressionValue(itDescendingIterator, "observerMap.descendingIterator()");
        while (itDescendingIterator.hasNext() && !this.newEventOccurred) {
            Map.Entry<LifecycleObserver, C1899860zQj> next = itDescendingIterator.next();
            Intrinsics.checkNotNullExpressionValue(next, "next()");
            LifecycleObserver key = next.getKey();
            C1899860zQj value = next.getValue();
            while (value.LIZ.compareTo(this.state) > 0 && !this.newEventOccurred && this.observerMap.contains(key)) {
                Lifecycle.Event eventDownFrom = Lifecycle.Event.Companion.downFrom(value.LIZ);
                if (eventDownFrom != null) {
                    pushParentState(eventDownFrom.getTargetState());
                    value.LIZ(lifecycleOwner, eventDownFrom);
                    popParentState();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("no event down from ");
                    sb.append(value.LIZ);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void forwardPass(LifecycleOwner lifecycleOwner) {
        C1899780zQb<LifecycleObserver, C1899860zQj>.d dVarIteratorWithAdditions = this.observerMap.iteratorWithAdditions();
        Intrinsics.checkNotNullExpressionValue(dVarIteratorWithAdditions, "observerMap.iteratorWithAdditions()");
        while (dVarIteratorWithAdditions.hasNext() && !this.newEventOccurred) {
            Map.Entry entry = (Map.Entry) dVarIteratorWithAdditions.next();
            Object key = entry.getKey();
            C1899860zQj c1899860zQj = (C1899860zQj) entry.getValue();
            while (c1899860zQj.LIZ.compareTo(this.state) < 0 && !this.newEventOccurred && this.observerMap.contains(key)) {
                pushParentState(c1899860zQj.LIZ);
                Lifecycle.Event eventUpFrom = Lifecycle.Event.Companion.upFrom(c1899860zQj.LIZ);
                if (eventUpFrom != null) {
                    c1899860zQj.LIZ(lifecycleOwner, eventUpFrom);
                    popParentState();
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("no event up from ");
                    sb.append(c1899860zQj.LIZ);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public final Lifecycle.State androidx_lifecycle_LifecycleRegistry__calculateTargetState$___twin___(LifecycleObserver lifecycleObserver) {
        Lifecycle.State state;
        C1899770zQa<LifecycleObserver, C1899860zQj> c1899770zQa;
        C1899860zQj c1899860zQj;
        FastSafeIterableMap<LifecycleObserver, C1899860zQj> fastSafeIterableMap = this.observerMap;
        Lifecycle.State state2 = null;
        if (fastSafeIterableMap.contains(lifecycleObserver) && (c1899770zQa = fastSafeIterableMap.e.get(lifecycleObserver).d) != null && (c1899860zQj = c1899770zQa.b) != null) {
            state = c1899860zQj.LIZ;
        } else {
            state = null;
        }
        if (!this.parentStates.isEmpty()) {
            state2 = this.parentStates.get(r1.size() - 1);
        }
        C1899870zQk c1899870zQk = Companion;
        Lifecycle.State state3 = this.state;
        c1899870zQk.getClass();
        return C1899870zQk.LIZ(C1899870zQk.LIZ(state3, state), state2);
    }

    public final void androidx_lifecycle_LifecycleRegistry__moveToState$___twin___(Lifecycle.State state) {
        Lifecycle.State state2 = this.state;
        if (state2 == state) {
            return;
        }
        if (state2 == Lifecycle.State.INITIALIZED && state == Lifecycle.State.DESTROYED) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("State must be at least CREATED to move to ");
            sb.append(state);
            sb.append(", but was ");
            sb.append(this.state);
            sb.append(" in component ");
            sb.append(this.lifecycleOwner.get());
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        this.state = state;
        if (!this.handlingEvent && this.addingObserverCounter == 0) {
            this.handlingEvent = true;
            sync();
            this.handlingEvent = false;
            if (this.state == Lifecycle.State.DESTROYED) {
                this.observerMap = new FastSafeIterableMap<>();
                return;
            }
            return;
        }
        this.newEventOccurred = true;
    }

    public void androidx_lifecycle_LifecycleRegistry__addObserver$___twin___(LifecycleObserver observer) {
        LifecycleOwner lifecycleOwner;
        boolean z;
        Intrinsics.checkNotNullParameter(observer, "observer");
        INVOKESPECIAL_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_enforceMainThreadIfNeeded(this, "addObserver");
        Lifecycle.State state = this.state;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        C1899860zQj c1899860zQj = new C1899860zQj(observer, state2);
        if (this.observerMap.LIZ(observer, c1899860zQj) != null || (lifecycleOwner = this.lifecycleOwner.get()) == null) {
            return;
        }
        if (this.addingObserverCounter == 0 && !this.handlingEvent) {
            z = false;
        } else {
            z = true;
        }
        Lifecycle.State stateCalculateTargetState = calculateTargetState(observer);
        this.addingObserverCounter++;
        while (c1899860zQj.LIZ.compareTo(stateCalculateTargetState) < 0 && this.observerMap.contains(observer)) {
            pushParentState(c1899860zQj.LIZ);
            Lifecycle.Event eventUpFrom = Lifecycle.Event.Companion.upFrom(c1899860zQj.LIZ);
            if (eventUpFrom != null) {
                c1899860zQj.LIZ(lifecycleOwner, eventUpFrom);
                popParentState();
                stateCalculateTargetState = calculateTargetState(observer);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("no event up from ");
                sb.append(c1899860zQj.LIZ);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
        if (!z) {
            sync();
        }
        this.addingObserverCounter--;
    }

    public static Lifecycle.State androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_calculateTargetState(LifecycleRegistry lifecycleRegistry, LifecycleObserver lifecycleObserver) {
        Lifecycle.State stateAndroidx_lifecycle_LifecycleRegistry__calculateTargetState$___twin___;
        synchronized (LifecycleRegistryLancet.lock) {
            stateAndroidx_lifecycle_LifecycleRegistry__calculateTargetState$___twin___ = lifecycleRegistry.androidx_lifecycle_LifecycleRegistry__calculateTargetState$___twin___(lifecycleObserver);
        }
        return stateAndroidx_lifecycle_LifecycleRegistry__calculateTargetState$___twin___;
    }

    public static void androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_moveToState(LifecycleRegistry lifecycleRegistry, Lifecycle.State state) {
        lifecycleRegistry.androidx_lifecycle_LifecycleRegistry__moveToState$___twin___(state);
        if (state == Lifecycle.State.DESTROYED) {
            LifecycleRegistryLancet.clearLifecycle((C1899780zQb) lifecycleRegistry.mObserverMap);
        }
    }

    public static void androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_pushParentState(LifecycleRegistry lifecycleRegistry, Lifecycle.State state) {
        synchronized (LifecycleRegistryLancet.lock) {
            lifecycleRegistry.androidx_lifecycle_LifecycleRegistry__pushParentState$___twin___(state);
        }
    }

    public static void androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_addObserver(LifecycleRegistry lifecycleRegistry, LifecycleObserver lifecycleObserver) {
        Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        if (looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper != Looper.myLooper()) {
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper);
            QmiHandler.setName2(transmitHandler, "LifecycleRegistry_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_addObserver_mainHandler");
            LifeCycleHookUtils.doAddObserver(transmitHandler, lifecycleRegistry, lifecycleObserver);
            return;
        }
        lifecycleRegistry.androidx_lifecycle_LifecycleRegistry__addObserver$___twin___(lifecycleObserver);
    }

    public LifecycleRegistry(LifecycleOwner lifecycleOwner, boolean z) {
        this.enforceMainThread = z;
        this.observerMap = new FastSafeIterableMap<>();
        Lifecycle.State state = Lifecycle.State.INITIALIZED;
        this.state = state;
        this.parentStates = new ArrayList<>();
        this.lifecycleOwner = new WeakReference<>(lifecycleOwner);
        this._currentStateFlow = StateFlowKt.MutableStateFlow(state);
    }

    public static void INVOKESPECIAL_androidx_lifecycle_LifecycleRegistry_com_ss_android_ugc_aweme_lancet_LifecycleRegistryLancet_enforceMainThreadIfNeeded(LifecycleRegistry lifecycleRegistry, String str) {
        if (Looper.getMainLooper() != Looper.myLooper() && ((Boolean) AndroidxEnforceMainThreadAB.LIZ.getValue()).booleanValue()) {
            if ("local_test".equals(AppContextManager.INSTANCE.getChannel()) && LifecycleRegistryLancet.isDebuggable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Method ");
                sb.append(str);
                sb.append(" must be called on the main thread");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            LifecycleRegistryLancet.reportException(str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Method ");
            sb2.append(str);
            sb2.append(" must be called on the main thread");
            C2337151GTu.LIZ(Log.getStackTraceString(new Throwable(StringBuilderCache.release(sb2))));
        }
    }
}
