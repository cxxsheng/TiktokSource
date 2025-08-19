package X;

import androidx.arch.core.executor.ArchTaskExecutor;
import androidx.arch.core.internal.FastSafeIterableMap;
import com.bytedance.ies.ugc.aweme.evil.lifecycle.Lifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868670ycQ extends Lifecycle {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final FastSafeIterableMap<InterfaceC1868700ycT, C1868650ycO> LIZ;
    public Lifecycle.State LIZIZ;
    public final WeakReference<InterfaceC1868720ycV> LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final ArrayList<Lifecycle.State> LJI;
    public final boolean LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ() {
        Lifecycle.Event event;
        Lifecycle.Event event2;
        InterfaceC1868720ycV interfaceC1868720ycV = this.LIZJ.get();
        if (interfaceC1868720ycV == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (this.LIZ.size() != 0) {
            Lifecycle.State state = this.LIZ.eldest().getValue().LIZ;
            Lifecycle.State state2 = this.LIZ.newest().getValue().LIZ;
            if (state == state2 && this.LIZIZ == state2) {
                break;
            }
            this.LJFF = false;
            if (this.LIZIZ.compareTo(this.LIZ.eldest().getValue().LIZ) < 0) {
                Iterator<Map.Entry<InterfaceC1868700ycT, C1868650ycO>> itDescendingIterator = this.LIZ.descendingIterator();
                while (itDescendingIterator.hasNext() && !this.LJFF) {
                    Map.Entry<InterfaceC1868700ycT, C1868650ycO> next = itDescendingIterator.next();
                    C1868650ycO value = next.getValue();
                    while (value.LIZ.compareTo(this.LIZIZ) > 0 && !this.LJFF && this.LIZ.contains(next.getKey())) {
                        C1868710ycU c1868710ycU = Lifecycle.Event.Companion;
                        Lifecycle.State state3 = value.LIZ;
                        c1868710ycU.getClass();
                        Intrinsics.checkNotNullParameter(state3, "state");
                        int i = C1868660ycP.LIZ[state3.ordinal()];
                        if (i != 1) {
                            if (i == 2) {
                                event2 = Lifecycle.Event.ON_HIDE;
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("no event down from ");
                                sb.append(value.LIZ);
                                throw new IllegalStateException(StringBuilderCache.release(sb));
                            }
                        } else {
                            event2 = Lifecycle.Event.ON_OFFLOAD;
                        }
                        if (event2 != null) {
                            this.LJI.add(event2.getTargetState());
                            value.LIZ(interfaceC1868720ycV, event2);
                            this.LJI.remove(r1.size() - 1);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("no event down from ");
                            sb2.append(value.LIZ);
                            throw new IllegalStateException(StringBuilderCache.release(sb2));
                        }
                    }
                }
            }
            Map.Entry<InterfaceC1868700ycT, C1868650ycO> entryNewest = this.LIZ.newest();
            if (!this.LJFF && entryNewest != null && this.LIZIZ.compareTo(entryNewest.getValue().LIZ) > 0) {
                C1899780zQb<InterfaceC1868700ycT, C1868650ycO>.d dVarIteratorWithAdditions = this.LIZ.iteratorWithAdditions();
                Intrinsics.checkNotNullExpressionValue(dVarIteratorWithAdditions, "mObserverMap.iteratorWithAdditions()");
                while (dVarIteratorWithAdditions.hasNext() && !this.LJFF) {
                    Map.Entry entry = (Map.Entry) dVarIteratorWithAdditions.next();
                    C1868650ycO c1868650ycO = (C1868650ycO) entry.getValue();
                    while (c1868650ycO.LIZ.compareTo(this.LIZIZ) < 0 && !this.LJFF && this.LIZ.contains(entry.getKey())) {
                        this.LJI.add(c1868650ycO.LIZ);
                        C1868710ycU c1868710ycU2 = Lifecycle.Event.Companion;
                        Lifecycle.State state4 = c1868650ycO.LIZ;
                        c1868710ycU2.getClass();
                        Intrinsics.checkNotNullParameter(state4, "state");
                        int i2 = C1868660ycP.LIZIZ[state4.ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                event = Lifecycle.Event.ON_SHOW;
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("no event up from ");
                                sb3.append(c1868650ycO.LIZ);
                                throw new IllegalStateException(StringBuilderCache.release(sb3));
                            }
                        } else {
                            event = Lifecycle.Event.ON_LOAD;
                        }
                        if (event != null) {
                            c1868650ycO.LIZ(interfaceC1868720ycV, event);
                            this.LJI.remove(r1.size() - 1);
                        } else {
                            StringBuilder sb32 = StringBuilderCache.get();
                            sb32.append("no event up from ");
                            sb32.append(c1868650ycO.LIZ);
                            throw new IllegalStateException(StringBuilderCache.release(sb32));
                        }
                    }
                }
            }
        }
        this.LJFF = false;
    }

    public C1868670ycQ(InterfaceC1868720ycV provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = new FastSafeIterableMap<>();
        this.LJI = new ArrayList<>();
        this.LIZJ = new WeakReference<>(provider);
        this.LIZIZ = Lifecycle.State.INITIALIZED;
        this.LJII = false;
    }

    public final void LIZIZ(String str) {
        if (this.LJII) {
            ArchTaskExecutor archTaskExecutor = ArchTaskExecutor.getInstance();
            Intrinsics.checkNotNullExpressionValue(archTaskExecutor, "ArchTaskExecutor.getInstance()");
            if (!archTaskExecutor.LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Method ");
                sb.append(str);
                sb.append(" must be called on the ");
                sb.append("main thread");
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
        }
    }

    public final Lifecycle.State LIZ(InterfaceC1868700ycT interfaceC1868700ycT) {
        Lifecycle.State state;
        C1899770zQa<InterfaceC1868700ycT, C1868650ycO> c1899770zQa;
        C1868650ycO c1868650ycO;
        FastSafeIterableMap<InterfaceC1868700ycT, C1868650ycO> fastSafeIterableMap = this.LIZ;
        Lifecycle.State state2 = null;
        if (fastSafeIterableMap.contains(interfaceC1868700ycT) && (c1899770zQa = fastSafeIterableMap.e.get(interfaceC1868700ycT).d) != null && (c1868650ycO = c1899770zQa.b) != null) {
            state = c1868650ycO.LIZ;
        } else {
            state = null;
        }
        if (!this.LJI.isEmpty()) {
            state2 = this.LJI.get(r1.size() - 1);
        }
        Lifecycle.State state1 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(state1, "state1");
        if (state == null || state.compareTo(state1) >= 0) {
            state = state1;
        }
        if (state2 != null && state2.compareTo(state) < 0) {
            return state2;
        }
        return state;
    }
}
