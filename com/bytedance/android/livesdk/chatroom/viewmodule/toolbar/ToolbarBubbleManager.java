package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C07BO;
import X.C1FXX;
import X.C2370131HjU;
import X.InterfaceC1473450oKy;
import X.InterfaceC1811306wO;
import X.InterfaceC2370151HjW;
import X.InterfaceC2370191Hja;
import Y.AComparatorS72S0000000_19;
import Y.AConsumerS139S0100000_52;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager;
import com.bytedance.android.livesdk.log.ContextTraceLogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public final class ToolbarBubbleManager<CMD> extends ViewModel implements InterfaceC1473450oKy<CMD> {
    public final CompositeDisposable a = new CompositeDisposable();
    public final PriorityQueue<BubbleInfo<CMD>> b = new PriorityQueue<>(11, new AComparatorS72S0000000_19(5));
    public final List<InterfaceC2370191Hja> c = new ArrayList();
    public final Set<Object> d = Collections.newSetFromMap(new WeakHashMap());
    public final ContextTraceLogger e;

    public static final class BubbleInfo<CMD> implements InterfaceC1811306wO {
        public final CMD LIZ;
        public final int LIZIZ;
        public final InterfaceC2370151HjW<CMD> LIZJ;
        public final C07BO LIZLLL;
        public final C1FXX LJ;
        public final String LJFF;
        public final PropertyOwner<State> LJI;
        public final PropertyOwner LJII;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class State {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ State[] $VALUES;
            public static final State DISMISSED;
            public static final State PENDING;
            public static final State SHOWING;
            public static final State SHOW_REQUESTED;
            public final int level;

            public static EnumEntries<State> getEntries() {
                return $ENTRIES;
            }

            public final int getLevel() {
                return this.level;
            }

            public static State[] values() {
                return (State[]) $VALUES.clone();
            }

            static {
                State state = new State("PENDING", 0, 0);
                PENDING = state;
                State state2 = new State("SHOW_REQUESTED", 1, 1);
                SHOW_REQUESTED = state2;
                State state3 = new State("SHOWING", 2, 2);
                SHOWING = state3;
                State state4 = new State("DISMISSED", 3, 3);
                DISMISSED = state4;
                State[] stateArr = {state, state2, state3, state4};
                $VALUES = stateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
            }

            public static State valueOf(String str) {
                return (State) Enum.valueOf(State.class, str);
            }

            public final boolean isAtLeast(State target) {
                Intrinsics.checkNotNullParameter(target, "target");
                if (this.level >= target.level) {
                    return true;
                }
                return false;
            }

            public State(String str, int i, int i2) {
                this.level = i2;
            }
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJFF);
            sb.append("(state=");
            sb.append(this.LJI.c);
            sb.append(", command=");
            sb.append(this.LIZ);
            sb.append(", bubble=");
            sb.append(this.LIZJ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean LIZ(State target) {
            Intrinsics.checkNotNullParameter(target, "target");
            if (this.LJI.c.isAtLeast(target)) {
                return false;
            }
            this.LJI.LIZJ(target);
            int i = C2370131HjU.LIZ[target.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.LIZJ.dismiss();
                }
                return true;
            }
            this.LIZJ.LIZ(this.LIZ, this.LIZLLL, this.LJ);
            return true;
        }

        public BubbleInfo(CMD cmd, int i, InterfaceC2370151HjW<CMD> bubble, C07BO clickCallback, C1FXX livePopupCallback) {
            Intrinsics.checkNotNullParameter(bubble, "bubble");
            Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
            Intrinsics.checkNotNullParameter(livePopupCallback, "livePopupCallback");
            this.LIZ = cmd;
            this.LIZIZ = i;
            this.LIZJ = bubble;
            this.LIZLLL = clickCallback;
            this.LJ = livePopupCallback;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BubbleInfo@");
            sb.append(KotlinUtilsKt.LIZLLL(this));
            this.LJFF = StringBuilderCache.release(sb);
            PropertyOwner<State> propertyOwner = new PropertyOwner<>(State.PENDING);
            this.LJI = propertyOwner;
            this.LJII = propertyOwner;
        }
    }

    @Override // X.InterfaceC1473450oKy
    public final boolean W4() {
        BubbleInfo<CMD> bubbleInfoPeek = this.b.peek();
        if (bubbleInfoPeek == null) {
            return false;
        }
        ContextTraceLogger contextTraceLogger = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissBubble: ");
        sb.append(bubbleInfoPeek);
        contextTraceLogger.i(StringBuilderCache.release(sb));
        return bubbleInfoPeek.LIZ(BubbleInfo.State.DISMISSED);
    }

    public ToolbarBubbleManager() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(KotlinUtilsKt.LIZLLL(this));
        sb.append(']');
        ContextTraceLogger contextTraceLogger = new ContextTraceLogger("ToolbarBubbleManager", StringBuilderCache.release(sb));
        this.e = contextTraceLogger;
        contextTraceLogger.i("created");
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.dispose();
        Iterator<BubbleInfo<CMD>> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ(BubbleInfo.State.DISMISSED);
        }
        this.b.clear();
        Iterator it2 = ((ArrayList) this.c).iterator();
        while (it2.hasNext()) {
            ((InterfaceC2370191Hja) it2.next()).onUnload();
        }
        ((ArrayList) this.c).clear();
        this.d.clear();
        this.e.i("onCleared");
    }

    public final void Yk1() {
        BubbleInfo<CMD> bubbleInfoPeek;
        boolean z;
        if (!this.a.isDisposed() && (bubbleInfoPeek = this.b.peek()) != null && bubbleInfoPeek.LJII.c == BubbleInfo.State.PENDING) {
            List<InterfaceC2370191Hja> list = this.c;
            String strRelease = "";
            if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                z = false;
            } else {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    InterfaceC2370191Hja interfaceC2370191Hja = (InterfaceC2370191Hja) it.next();
                    if (!interfaceC2370191Hja.LIZJ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("strategy ");
                        sb.append(interfaceC2370191Hja);
                        strRelease = StringBuilderCache.release(sb);
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            int size = this.d.size();
            if (!z && size == 0) {
                bubbleInfoPeek.LIZ(BubbleInfo.State.SHOW_REQUESTED);
                return;
            }
            this.e.i("cannot show bubble, blockSource=" + strRelease + ", lockCount=" + size);
        }
    }

    @Override // X.InterfaceC1473450oKy
    public final void ld(Object holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ContextTraceLogger contextTraceLogger = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lock: ");
        sb.append(holder);
        contextTraceLogger.i(StringBuilderCache.release(sb));
        this.d.add(holder);
    }

    @Override // X.InterfaceC1473450oKy
    public final void unlock(Object holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ContextTraceLogger contextTraceLogger = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unlock: ");
        sb.append(holder);
        contextTraceLogger.i(StringBuilderCache.release(sb));
        this.d.remove(holder);
        Yk1();
    }

    @Override // X.InterfaceC1473450oKy
    public final ToolbarBubble M4(Context context, View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        return new ToolbarBubble(context, anchorView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager$BubbleInfo] */
    @Override // X.InterfaceC1473450oKy
    public final InterfaceC1811306wO ZN0(CMD cmd, int i, InterfaceC2370151HjW<CMD> bubble, final Function0<Unit> onClickBubbleArea) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        Intrinsics.checkNotNullParameter(onClickBubbleArea, "onClickBubbleArea");
        if (this.a.isDisposed()) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BubbleInfo(cmd, i, bubble, new C07BO() { // from class: X.1Hjd
            @Override // X.C07BO
            public final void LIZ() {
            }

            @Override // X.C07BO
            public final void LIZIZ() {
                onClickBubbleArea.invoke();
            }
        }, new C1FXX() { // from class: X.1HjZ
            @Override // X.C1FXX
            public final void LIZJ() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1FXX
            public final void LIZ() {
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                ((ToolbarBubbleManager.BubbleInfo) t2).LIZ(ToolbarBubbleManager.BubbleInfo.State.SHOWING);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1FXX
            public final void LIZIZ() {
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                ((ToolbarBubbleManager.BubbleInfo) t2).LIZ(ToolbarBubbleManager.BubbleInfo.State.DISMISSED);
            }
        });
        ContextTraceLogger contextTraceLogger = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addBubble: ");
        sb.append(objectRef.element);
        contextTraceLogger.i(StringBuilderCache.release(sb));
        BubbleInfo bubbleInfo = (BubbleInfo) objectRef.element;
        RxUtilKt.LIZIZ(bubbleInfo.LJII.subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS274S0300000_52((ToolbarBubbleManager) this, (ToolbarBubbleManager<Object>) bubbleInfo, (BubbleInfo<Object>) new Ref.BooleanRef(), (Ref.BooleanRef) 2), 12)), this.a);
        this.b.add(objectRef.element);
        Yk1();
        return (InterfaceC1811306wO) objectRef.element;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubbleManager$BubbleInfo] */
    @Override // X.InterfaceC1473450oKy
    public final InterfaceC1811306wO cf0(CMD cmd, int i, InterfaceC2370151HjW<CMD> bubble, final Function0<Unit> onClickButtonArea) {
        Intrinsics.checkNotNullParameter(bubble, "bubble");
        Intrinsics.checkNotNullParameter(onClickButtonArea, "onClickButtonArea");
        if (this.a.isDisposed()) {
            return null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new BubbleInfo(cmd, i, bubble, new C07BO() { // from class: X.1Hjc
            @Override // X.C07BO
            public final void LIZIZ() {
            }

            @Override // X.C07BO
            public final void LIZ() {
                onClickButtonArea.invoke();
            }
        }, new C1FXX() { // from class: X.1HjY
            @Override // X.C1FXX
            public final void LIZJ() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1FXX
            public final void LIZ() {
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                ((ToolbarBubbleManager.BubbleInfo) t2).LIZ(ToolbarBubbleManager.BubbleInfo.State.SHOWING);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1FXX
            public final void LIZIZ() {
                T t2 = objectRef.element;
                Intrinsics.checkNotNull(t2);
                ((ToolbarBubbleManager.BubbleInfo) t2).LIZ(ToolbarBubbleManager.BubbleInfo.State.DISMISSED);
            }
        });
        ContextTraceLogger contextTraceLogger = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addBubble: ");
        sb.append(objectRef.element);
        contextTraceLogger.i(StringBuilderCache.release(sb));
        BubbleInfo bubbleInfo = (BubbleInfo) objectRef.element;
        RxUtilKt.LIZIZ(bubbleInfo.LJII.subscribe(new AConsumerS139S0100000_52((Function1) new ALambdaS274S0300000_52((ToolbarBubbleManager) this, (ToolbarBubbleManager<Object>) bubbleInfo, (BubbleInfo<Object>) new Ref.BooleanRef(), (Ref.BooleanRef) 2), 12)), this.a);
        this.b.add(objectRef.element);
        Yk1();
        return (InterfaceC1811306wO) objectRef.element;
    }
}
