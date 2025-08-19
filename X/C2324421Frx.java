package X;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.LLMRecyclerView;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Frx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324421Frx implements InterfaceC2325401FtX {
    public final ShoppingGuideViewModel LIZ;
    public final LLMRecyclerView LIZIZ;
    public final View LIZJ;
    public final InterfaceC2324441Frz LIZLLL;
    public final Function0<String> LJ;
    public LinearLayoutManager LJFF;
    public final C2294641El1 LJI;
    public final List<InterfaceC1101290eei> LJII;
    public final Lazy LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    @Override // X.InterfaceC2325401FtX
    public final boolean LJIIL() {
        if (this.LJIIIZ == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2325401FtX
    public final InterfaceC1101290eei LJIIIZ() {
        return (InterfaceC1101290eei) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJII);
    }

    @Override // X.InterfaceC2325401FtX
    public final void clearAllData() {
        int size = ((ArrayList) this.LJII).size();
        ((ArrayList) this.LJII).clear();
        this.LJI.notifyItemRangeRemoved(0, size);
        this.LJIIIZ = 0;
        LJIILL(false);
    }

    @Override // X.InterfaceC2325401FtX
    public final void notifyDataSetChanged() {
        try {
            this.LJI.notifyDataSetChanged();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ass1.lis.lis14", "nodsecha1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC2325401FtX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ() {
        /*
            r3 = this;
            X.1El1 r0 = r3.LJI
            java.util.List<X.0eei> r1 = r0.a
            int r0 = r1.size()
            java.util.ListIterator r2 = r1.listIterator(r0)
        Lc:
            boolean r0 = r2.hasPrevious()
            r1 = 0
            if (r0 == 0) goto L23
            java.lang.Object r1 = r2.previous()
            boolean r0 = r1 instanceof X.C2324491Fs4
            if (r0 != 0) goto Lc
            boolean r0 = r1 instanceof X.C2325351FtS
            if (r0 != 0) goto Lc
            boolean r0 = r1 instanceof X.C2324481Fs3
            if (r0 != 0) goto Lc
        L23:
            X.0eei r1 = (X.InterfaceC1101290eei) r1
            boolean r0 = r1 instanceof X.AbstractC2324251Frg
            if (r0 == 0) goto L3a
            X.1Frg r1 = (X.AbstractC2324251Frg) r1
            X.1Fsl r0 = r1.LJFF
            if (r0 == 0) goto L37
            X.1Fsk r0 = r0.LIZ
            if (r0 == 0) goto L37
            java.lang.String r0 = r0.LIZIZ
        L35:
            if (r0 != 0) goto L39
        L37:
            java.lang.String r0 = ""
        L39:
            return r0
        L3a:
            boolean r0 = r1 instanceof X.C2325391FtW
            if (r0 == 0) goto L37
            X.1FtW r1 = (X.C2325391FtW) r1
            X.1Fsa r0 = r1.LIZLLL
            java.lang.String r0 = r0.LJFF
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2324421Frx.LIZ():java.lang.String");
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJFF(boolean z) {
        this.LJIIJ = z;
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJIILJJIL(List<? extends InterfaceC1101290eei> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        int size = dataList.size();
        if (size <= 0) {
            return;
        }
        ((ArrayList) this.LJII).addAll(0, dataList);
        this.LJI.notifyItemRangeInserted(0, size);
    }

    @Override // X.InterfaceC2325401FtX
    public final List<InterfaceC1101290eei> LIZLLL(Function1<? super InterfaceC1101290eei, Boolean> find) {
        Intrinsics.checkNotNullParameter(find, "find");
        List<InterfaceC1101290eei> list = this.LJII;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (find.invoke(next).booleanValue()) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJ(InterfaceC1101290eei uiData) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        int size = this.LJII.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            if (Intrinsics.areEqual(((ArrayList) this.LJII).get(size), uiData)) {
                this.LJI.notifyItemChanged(size);
                return;
            } else if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJIIJ(InterfaceC1101290eei... dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        for (InterfaceC1101290eei interfaceC1101290eei : dataList) {
            int size = ((ArrayList) this.LJII).size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    if (Intrinsics.areEqual(((ArrayList) this.LJII).get(size), interfaceC1101290eei)) {
                        ((ArrayList) this.LJII).remove(size);
                        this.LJI.notifyItemRemoved(size);
                        break;
                    } else if (i >= 0) {
                        size = i;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJIIJJI(InterfaceC1101290eei... dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        int length = dataList.length;
        if (length <= 0) {
            return;
        }
        int size = ((ArrayList) this.LJII).size();
        for (InterfaceC1101290eei interfaceC1101290eei : dataList) {
            ((ArrayList) this.LJII).add(interfaceC1101290eei);
        }
        this.LJI.notifyItemRangeInserted(size, length);
    }

    public final void LJIILL(boolean z) {
        if (this.LJIIJJI == z) {
            return;
        }
        if (z) {
            View view = this.LIZJ;
            if (view != null) {
                view.setVisibility(0);
            }
            EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
            ecomModuleViewEvent.LJI = "scroll_to_bottom";
            ecomModuleViewEvent.LIZLLL = this.LJ.invoke();
            ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
            View view2 = this.LIZJ;
            if (view2 != null) {
                view2.getContext();
            }
            ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
        } else {
            View view3 = this.LIZJ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        this.LJIIJJI = z;
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJII(boolean z) {
        LLMRecyclerView lLMRecyclerView;
        RecyclerView.Adapter adapter;
        int itemCount;
        if (this.LJIIJ && (lLMRecyclerView = this.LIZIZ) != null && (adapter = lLMRecyclerView.getAdapter()) != null && (itemCount = adapter.getItemCount() - 1) >= 0) {
            if (z) {
                lLMRecyclerView.b = 0L;
                Runnable runnable = lLMRecyclerView.c;
                if (runnable != null) {
                    TimonTransmit.android_view_View_removeCallbacks(lLMRecyclerView, runnable);
                    lLMRecyclerView.c = null;
                }
                RecyclerView.LayoutManager layoutManager = lLMRecyclerView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.scrollToPosition(itemCount);
                }
            } else {
                if (!lLMRecyclerView.LJIJJLI()) {
                    return;
                }
                Runnable runnable2 = lLMRecyclerView.c;
                if (runnable2 != null) {
                    TimonTransmit.android_view_View_removeCallbacks(lLMRecyclerView, runnable2);
                    lLMRecyclerView.c = null;
                }
                RecyclerView.LayoutManager layoutManager2 = lLMRecyclerView.getLayoutManager();
                if (layoutManager2 != null) {
                    layoutManager2.scrollToPosition(itemCount);
                }
            }
            this.LJIIIZ = 0;
            LJIILL(false);
        }
    }

    @Override // X.InterfaceC2325401FtX
    public final void LIZJ(float f, boolean z) {
        LLMRecyclerView lLMRecyclerView;
        if (this.LJIIJ && (lLMRecyclerView = this.LIZIZ) != null) {
            lLMRecyclerView.LJJI(f, z);
        }
    }

    @Override // X.InterfaceC2325401FtX
    public final void LIZIZ(InterfaceC1101290eei uiData, Object payloads) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        int size = this.LJII.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            if (Intrinsics.areEqual(((ArrayList) this.LJII).get(size), uiData)) {
                this.LJI.notifyItemChanged(size, payloads);
                return;
            } else if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJI(InterfaceC1101290eei[] dataList, C2325351FtS target) {
        int size;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(target, "target");
        int length = dataList.length;
        if (length <= 0 || ((ArrayList) this.LJII).size() - 1 < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            if (Intrinsics.areEqual(((ArrayList) this.LJII).get(size), target)) {
                ((ArrayList) this.LJII).addAll(size, ArraysKt___ArraysJvmKt.asList(dataList));
                this.LJI.notifyItemRangeInserted(size, length);
                return;
            } else if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJIIIIZZ(InterfaceC1101290eei oldData, AbstractC2325061Fsz newData) {
        Intrinsics.checkNotNullParameter(oldData, "oldData");
        Intrinsics.checkNotNullParameter(newData, "newData");
        int size = ((ArrayList) this.LJII).size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            if (Intrinsics.areEqual(((ArrayList) this.LJII).get(size), oldData)) {
                ((ArrayList) this.LJII).set(size, newData);
                this.LJI.notifyItemChanged(size);
                return;
            } else if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    @Override // X.InterfaceC2325401FtX
    public final void LJIILIIL(InterfaceC1101290eei[] dataList, InterfaceC1101290eei target) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(target, "target");
        int length = dataList.length;
        if (length <= 0) {
            return;
        }
        int size = this.LJII.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (Intrinsics.areEqual(((ArrayList) this.LJII).get(size), target)) {
                    int i2 = size + 1;
                    ((ArrayList) this.LJII).addAll(i2, ArraysKt___ArraysJvmKt.asList(dataList));
                    this.LJI.notifyItemRangeInserted(i2, length);
                    return;
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        List<InterfaceC1101290eei> list = this.LJII;
        ((ArrayList) list).addAll(((ArrayList) list).size(), ArraysKt___ArraysJvmKt.asList(dataList));
        this.LJI.notifyItemRangeInserted(((ArrayList) this.LJII).size(), length);
    }

    public C2324421Frx(ShoppingGuideViewModel shoppingGuideViewModel, LLMRecyclerView lLMRecyclerView, View view, C2326421FvB handler, Function0 sessionIdGetter) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(sessionIdGetter, "sessionIdGetter");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = lLMRecyclerView;
        this.LIZJ = view;
        this.LIZLLL = handler;
        this.LJ = sessionIdGetter;
        this.LJI = new C2294641El1();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(296));
        this.LJIIJ = true;
    }
}
