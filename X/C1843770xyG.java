package X;

import androidx.recyclerview.widget.DiffUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843770xyG {
    public static <T> void LIZ(InterfaceC1843750xyE<T> interfaceC1843750xyE, final List<? extends T> list, final Function0<Unit> function0) {
        final C1843780xyH<T> mDiffer = interfaceC1843750xyE.getMDiffer();
        final int i = mDiffer.LIZLLL + 1;
        mDiffer.LIZLLL = i;
        final List<? extends T> list2 = mDiffer.LJ;
        if (list != list2) {
            if (list == null) {
                Intrinsics.checkNotNull(list2);
                int size = list2.size();
                mDiffer.LJ = null;
                mDiffer.LIZ.onRemoved(0, size);
                return;
            }
            if (list2 == null) {
                mDiffer.LJ = list;
                mDiffer.LIZ.onInserted(0, list.size());
            } else {
                mDiffer.LIZIZ.LIZIZ.execute(new Runnable() { // from class: X.0xyI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        final List<Object> list3 = list2;
                        final List<Object> list4 = list;
                        final C1843780xyH<Object> c1843780xyH = mDiffer;
                        final DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback() { // from class: X.0xyJ
                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final int getNewListSize() {
                                return list4.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final int getOldListSize() {
                                return list3.size();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final boolean areContentsTheSame(int i2, int i3) {
                                Object obj = list3.get(i2);
                                Object obj2 = list4.get(i3);
                                if (obj != null) {
                                    if (obj2 != null) {
                                        return c1843780xyH.LIZIZ.LIZ.areContentsTheSame(obj, obj2);
                                    }
                                } else if (obj2 == null) {
                                    return true;
                                }
                                throw new AssertionError();
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final boolean areItemsTheSame(int i2, int i3) {
                                Object obj = list3.get(i2);
                                Object obj2 = list4.get(i3);
                                if (obj != null) {
                                    if (obj2 != null) {
                                        return c1843780xyH.LIZIZ.LIZ.areItemsTheSame(obj, obj2);
                                    }
                                    return false;
                                }
                                if (obj2 == null) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // androidx.recyclerview.widget.DiffUtil.Callback
                            public final Object getChangePayload(int i2, int i3) {
                                Object obj = list3.get(i2);
                                Object obj2 = list4.get(i3);
                                if (obj != null && obj2 != null) {
                                    return c1843780xyH.LIZIZ.LIZ.getChangePayload(obj, obj2);
                                }
                                throw new AssertionError();
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
                        final C1843780xyH<Object> c1843780xyH2 = mDiffer;
                        Executor executor = c1843780xyH2.LIZJ;
                        final int i2 = i;
                        final List<Object> list5 = list;
                        final Function0<Unit> function02 = function0;
                        executor.execute(new Runnable() { // from class: X.0xyK
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1843780xyH<Object> c1843780xyH3 = c1843780xyH2;
                                if (c1843780xyH3.LIZLLL == i2) {
                                    List<? extends T> list6 = list5;
                                    DiffUtil.DiffResult diffResult = diffResultCalculateDiff;
                                    c1843780xyH3.LJ = list6;
                                    diffResult.dispatchUpdatesTo(c1843780xyH3.LIZ);
                                }
                                Function0<Unit> function03 = function02;
                                if (function03 != null) {
                                    function03.invoke();
                                }
                            }
                        });
                    }
                });
            }
        }
    }
}
