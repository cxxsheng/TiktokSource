package X;

import Y.AObjectS500S0100000_20;
import Y.ARunnableS157S0200000_20;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezlist.paging.EzPagingEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0XKB, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKB<Value> {
    public final ListUpdateCallback LIZ;
    public final DiffUtil.ItemCallback<Value> LIZIZ;
    public final LifecycleOwner LIZJ;
    public final boolean LIZLLL;
    public final Lazy LJ;
    public List<? extends Value> LJFF;

    public final void onEvent(EzPagingEvent<Value> event) {
        Object changePayload;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = 0;
        if (event instanceof EzPagingEvent.Success) {
            EzPagingEvent.Success success = (EzPagingEvent.Success) event;
            this.LJFF = success.getData();
            if (success instanceof EzPagingEvent.Success.Refresh) {
                EzPagingEvent.Success.Refresh refresh = (EzPagingEvent.Success.Refresh) success;
                final List<T> list = refresh.LIZJ;
                final List<T> data = refresh.getData();
                Intrinsics.checkNotNull(data);
                DiffUtil.Callback callback = new DiffUtil.Callback() { // from class: X.0XKE
                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return data.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        return list.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i2, int i3) {
                        Object obj = list.get(i2);
                        Object obj2 = data.get(i3);
                        DiffUtil.ItemCallback<Object> itemCallback = this.LIZIZ;
                        if (itemCallback != null) {
                            Intrinsics.checkNotNull(obj);
                            Intrinsics.checkNotNull(obj2);
                            return itemCallback.areContentsTheSame(obj, obj2);
                        }
                        return false;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i2, int i3) {
                        Object obj = list.get(i2);
                        Object obj2 = data.get(i3);
                        DiffUtil.ItemCallback<Object> itemCallback = this.LIZIZ;
                        if (itemCallback != null) {
                            Intrinsics.checkNotNull(obj);
                            Intrinsics.checkNotNull(obj2);
                            return itemCallback.areItemsTheSame(obj, obj2);
                        }
                        return false;
                    }
                };
                if (!this.LIZLLL) {
                    DiffUtil.calculateDiff(callback).dispatchUpdatesTo(this.LIZ);
                    return;
                }
                AnonymousClass0910 anonymousClass0910 = (AnonymousClass0910) this.LJ.getValue();
                anonymousClass0910.getClass();
                try {
                    Result.m1866constructorimpl(Boolean.valueOf(((ConcurrentLinkedQueue) anonymousClass0910.LIZIZ).add(callback)));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.ezl.pag2.ezp2", "enq", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (anonymousClass0910.LIZJ) {
                    return;
                }
                anonymousClass0910.LIZ();
                return;
            }
            if (success instanceof C0XEX) {
                C0XEX c0xex = (C0XEX) success;
                List<T> data2 = c0xex.getData();
                Intrinsics.checkNotNull(data2);
                int size = data2.size();
                int size2 = c0xex.LIZJ.size();
                this.LIZ.onInserted(size - size2, size2);
                return;
            }
            if (success instanceof C0XEW) {
                this.LIZ.onInserted(0, ((C0XEW) success).LIZJ.size());
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!(event instanceof C0XK5)) {
            return;
        }
        C0XK5 c0xk5 = (C0XK5) event;
        this.LJFF = (List<? extends Value>) c0xk5.LIZIZ;
        if (c0xk5 instanceof C0XKF) {
            this.LIZ.onInserted(((C0XKF) c0xk5).LIZJ, 1);
            return;
        }
        if (c0xk5 instanceof C0XK9) {
            C0XK9 c0xk9 = (C0XK9) c0xk5;
            this.LIZ.onInserted(c0xk9.LIZJ.getFirst(), CollectionsKt___CollectionsKt.count(c0xk9.LIZJ));
            return;
        }
        if (c0xk5 instanceof C0XK6) {
            this.LIZ.onRemoved(((C0XK6) c0xk5).LIZJ, 1);
            return;
        }
        if (c0xk5 instanceof C851000XJv) {
            Iterator it = CollectionsKt___CollectionsKt.reversed(((C851000XJv) c0xk5).LIZJ).iterator();
            while (it.hasNext()) {
                this.LIZ.onRemoved(((Number) it.next()).intValue(), 1);
            }
            return;
        }
        Object changePayload2 = null;
        if (!(c0xk5 instanceof C851010XJw)) {
            if (c0xk5 instanceof C0XKD) {
                C0XKD c0xkd = (C0XKD) c0xk5;
                ListUpdateCallback listUpdateCallback = this.LIZ;
                int i2 = c0xkd.LIZJ;
                DiffUtil.ItemCallback<Value> itemCallback = this.LIZIZ;
                if (itemCallback != null) {
                    T t2 = c0xkd.LIZLLL;
                    Intrinsics.checkNotNull(t2);
                    Object obj = c0xkd.LIZIZ.get(c0xkd.LIZJ);
                    Intrinsics.checkNotNull(obj);
                    changePayload2 = itemCallback.getChangePayload(t2, obj);
                }
                listUpdateCallback.onChanged(i2, 1, changePayload2);
                return;
            }
            if (c0xk5 instanceof C0XKA) {
                C0XKA c0xka = (C0XKA) c0xk5;
                IntRange intRange = c0xka.LIZJ;
                IntRange intRange2 = c0xka.LJ;
                if (intRange2 != null && CollectionsKt___CollectionsKt.count(intRange) == CollectionsKt___CollectionsKt.count(intRange2)) {
                    Iterator<Integer> it2 = intRange.iterator();
                    while (it2.hasNext()) {
                        int iNextInt = ((IntIterator) it2).nextInt();
                        int i3 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ListUpdateCallback listUpdateCallback2 = this.LIZ;
                        DiffUtil.ItemCallback<Value> itemCallback2 = this.LIZIZ;
                        if (itemCallback2 != null) {
                            Object obj2 = c0xka.LIZLLL.get(i);
                            Intrinsics.checkNotNull(obj2);
                            Object obj3 = c0xka.LIZIZ.get(iNextInt);
                            Intrinsics.checkNotNull(obj3);
                            changePayload = itemCallback2.getChangePayload(obj2, obj3);
                        } else {
                            changePayload = null;
                        }
                        listUpdateCallback2.onChanged(iNextInt, 1, changePayload);
                        i = i3;
                    }
                    return;
                }
                this.LIZ.onRemoved(intRange.getFirst(), CollectionsKt___CollectionsKt.count(intRange));
                if (intRange2 == null) {
                    return;
                }
                this.LIZ.onInserted(intRange2.getFirst(), CollectionsKt___CollectionsKt.count(intRange2));
                return;
            }
            if (c0xk5 instanceof C0XKC) {
                this.LIZ.onRemoved(0, ((C0XKC) c0xk5).LIZJ.size());
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        throw null;
    }

    public C0XKB(C0QZL updateCallback, DiffUtil.ItemCallback itemCallback, LifecycleOwner lifecycleOwner, boolean z) {
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        this.LIZ = updateCallback;
        this.LIZIZ = itemCallback;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = z;
        this.LJ = LazyKt__LazyJVMKt.lazy(new AObjectS500S0100000_20(this, 2));
        if (lifecycleOwner != null) {
            FamiliarFeedCommonExtensionsKt.LIZIZ(new ARunnableS157S0200000_20(lifecycleOwner, this, 3));
        }
        this.LJFF = CollectionsKt__CollectionsKt.emptyList();
    }
}
