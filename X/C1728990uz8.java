package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScrollPreloaderManager$scrollTrigger$1;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.UpdateInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.CustomRecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0uz8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728990uz8 {
    public final RecyclerView LIZ;
    public final AdapterController<Message> LIZIZ;
    public final Set<InterfaceC1728980uz7> LIZJ;
    public final LinearLayoutManager LIZLLL;
    public final RecyclerView.Adapter<?> LJ;
    public final Lazy LJFF;
    public long LJI;
    public final long LJII;
    public final Lazy LJIIIIZZ;
    public final ScrollPreloaderManager$scrollTrigger$1 LJIIIZ;
    public final C1729340uzh LJIIJ;

    public static Boolean LIZIZ(InterfaceC1728980uz7 interfaceC1728980uz7) {
        return Boolean.valueOf(interfaceC1728980uz7.LIZLLL());
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScrollPreloaderManager$scrollTrigger$1] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0uzh] */
    public C1728990uz8(CustomRecyclerView recyclerView, AdapterController controller) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = recyclerView;
        this.LIZIZ = controller;
        this.LIZJ = new LinkedHashSet();
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            this.LIZLLL = linearLayoutManager;
            RecyclerView.Adapter<?> adapter = recyclerView.getAdapter();
            if (adapter != null) {
                this.LJ = adapter;
                this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 675));
                this.LJI = Long.MAX_VALUE;
                this.LJII = Long.MIN_VALUE;
                this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(410));
                this.LJIIIZ = new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.root.preload.recyclerview.ScrollPreloaderManager$scrollTrigger$1
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                        List<Long> list = ImDropMonitor.LIZ;
                        ImDropMonitor.LJFF(ActionType.CHAT_LIST_SCROLL_OBSERVE, new ALambdaS178S0101000_34(this.a, i2, 17), null);
                    }
                };
                this.LJIIJ = new RecyclerView.AdapterDataObserver() { // from class: X.0uzh
                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onChanged() {
                        final C1728990uz8 c1728990uz8 = this.LIZ;
                        TimonTransmit.android_view_View_post(c1728990uz8.LIZ, new Runnable() { // from class: X.0uza
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set<InterfaceC1728980uz7> set = c1728990uz8.LIZJ;
                                ArrayList arrayList = new ArrayList();
                                for (InterfaceC1728980uz7 interfaceC1728980uz7 : set) {
                                    if (true ^ Intrinsics.areEqual(C1728990uz8.LIZIZ(interfaceC1728980uz7), Boolean.TRUE)) {
                                        arrayList.add(interfaceC1728980uz7);
                                    }
                                }
                                C1728990uz8 c1728990uz82 = c1728990uz8;
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1728980uz7 interfaceC1728980uz72 = (InterfaceC1728980uz7) it.next();
                                    c1728990uz82.getClass();
                                    interfaceC1728980uz72.LJ(true);
                                    c1728990uz82.LIZ(interfaceC1728980uz72.LIZJ(c1728990uz82.LJ).LIZIZ(c1728990uz82.LIZLLL.findFirstVisibleItemPosition(), c1728990uz82.LIZLLL.findLastVisibleItemPosition(), new UpdateInfo() { // from class: X.0uzn
                                        {
                                            UpdateInfo.UpdateType updateType = UpdateInfo.UpdateType.CHANGE;
                                        }
                                    }), interfaceC1728980uz72);
                                }
                            }
                        });
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeChanged(int i, int i2) {
                        C1728990uz8 c1728990uz8 = this.LIZ;
                        TimonTransmit.android_view_View_post(c1728990uz8.LIZ, new Runnable(i, i2) { // from class: X.0uzb
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set<InterfaceC1728980uz7> set = this.a.LIZJ;
                                ArrayList arrayList = new ArrayList();
                                for (InterfaceC1728980uz7 interfaceC1728980uz7 : set) {
                                    if (true ^ Intrinsics.areEqual(C1728990uz8.LIZIZ(interfaceC1728980uz7), Boolean.TRUE)) {
                                        arrayList.add(interfaceC1728980uz7);
                                    }
                                }
                                C1728990uz8 c1728990uz82 = this.a;
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1728980uz7 interfaceC1728980uz72 = (InterfaceC1728980uz7) it.next();
                                    c1728990uz82.getClass();
                                    interfaceC1728980uz72.LJ(true);
                                    c1728990uz82.LIZ(interfaceC1728980uz72.LIZJ(c1728990uz82.LJ).LIZIZ(c1728990uz82.LIZLLL.findFirstVisibleItemPosition(), c1728990uz82.LIZLLL.findLastVisibleItemPosition(), new UpdateInfo() { // from class: X.0uzq
                                        {
                                            UpdateInfo.UpdateType updateType = UpdateInfo.UpdateType.CHANGE;
                                        }
                                    }), interfaceC1728980uz72);
                                }
                            }
                        });
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeInserted(int i, int i2) {
                        C1728990uz8 c1728990uz8 = this.LIZ;
                        TimonTransmit.android_view_View_post(c1728990uz8.LIZ, new Runnable(i, i2) { // from class: X.0uzc
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set<InterfaceC1728980uz7> set = this.a.LIZJ;
                                ArrayList arrayList = new ArrayList();
                                for (InterfaceC1728980uz7 interfaceC1728980uz7 : set) {
                                    if (true ^ Intrinsics.areEqual(C1728990uz8.LIZIZ(interfaceC1728980uz7), Boolean.TRUE)) {
                                        arrayList.add(interfaceC1728980uz7);
                                    }
                                }
                                C1728990uz8 c1728990uz82 = this.a;
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1728980uz7 interfaceC1728980uz72 = (InterfaceC1728980uz7) it.next();
                                    c1728990uz82.getClass();
                                    interfaceC1728980uz72.LJ(true);
                                    c1728990uz82.LIZ(interfaceC1728980uz72.LIZJ(c1728990uz82.LJ).LIZIZ(c1728990uz82.LIZLLL.findFirstVisibleItemPosition(), c1728990uz82.LIZLLL.findLastVisibleItemPosition(), new UpdateInfo() { // from class: X.0uzo
                                        {
                                            UpdateInfo.UpdateType updateType = UpdateInfo.UpdateType.CHANGE;
                                        }
                                    }), interfaceC1728980uz72);
                                }
                            }
                        });
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeRemoved(int i, int i2) {
                        C1728990uz8 c1728990uz8 = this.LIZ;
                        TimonTransmit.android_view_View_post(c1728990uz8.LIZ, new Runnable(i, i2) { // from class: X.0uze
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set<InterfaceC1728980uz7> set = this.a.LIZJ;
                                ArrayList arrayList = new ArrayList();
                                for (InterfaceC1728980uz7 interfaceC1728980uz7 : set) {
                                    if (true ^ Intrinsics.areEqual(C1728990uz8.LIZIZ(interfaceC1728980uz7), Boolean.TRUE)) {
                                        arrayList.add(interfaceC1728980uz7);
                                    }
                                }
                                C1728990uz8 c1728990uz82 = this.a;
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1728980uz7 interfaceC1728980uz72 = (InterfaceC1728980uz7) it.next();
                                    c1728990uz82.getClass();
                                    interfaceC1728980uz72.LJ(true);
                                    c1728990uz82.LIZ(interfaceC1728980uz72.LIZJ(c1728990uz82.LJ).LIZIZ(c1728990uz82.LIZLLL.findFirstVisibleItemPosition(), c1728990uz82.LIZLLL.findLastVisibleItemPosition(), new UpdateInfo() { // from class: X.0uzr
                                        {
                                            UpdateInfo.UpdateType updateType = UpdateInfo.UpdateType.CHANGE;
                                        }
                                    }), interfaceC1728980uz72);
                                }
                            }
                        });
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
                    public final void onItemRangeMoved(int i, int i2, int i3) {
                        C1728990uz8 c1728990uz8 = this.LIZ;
                        TimonTransmit.android_view_View_post(c1728990uz8.LIZ, new Runnable(i, i3, i2) { // from class: X.0uzd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                Set<InterfaceC1728980uz7> set = this.a.LIZJ;
                                ArrayList arrayList = new ArrayList();
                                for (InterfaceC1728980uz7 interfaceC1728980uz7 : set) {
                                    if (true ^ Intrinsics.areEqual(C1728990uz8.LIZIZ(interfaceC1728980uz7), Boolean.TRUE)) {
                                        arrayList.add(interfaceC1728980uz7);
                                    }
                                }
                                C1728990uz8 c1728990uz82 = this.a;
                                Iterator it = arrayList.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1728980uz7 interfaceC1728980uz72 = (InterfaceC1728980uz7) it.next();
                                    c1728990uz82.getClass();
                                    interfaceC1728980uz72.LJ(true);
                                    c1728990uz82.LIZ(interfaceC1728980uz72.LIZJ(c1728990uz82.LJ).LIZIZ(c1728990uz82.LIZLLL.findFirstVisibleItemPosition(), c1728990uz82.LIZLLL.findLastVisibleItemPosition(), new UpdateInfo() { // from class: X.0uzp
                                        {
                                            UpdateInfo.UpdateType updateType = UpdateInfo.UpdateType.CHANGE;
                                        }
                                    }), interfaceC1728980uz72);
                                }
                            }
                        });
                    }
                };
                return;
            }
            throw new IllegalArgumentException("recyclerView未设置Adapter");
        }
        throw new IllegalArgumentException("目前支持LinearLayoutManager类型");
    }

    public final void LIZ(Pair<Integer, Integer> pair, InterfaceC1728980uz7 interfaceC1728980uz7) {
        if (pair == null) {
            interfaceC1728980uz7.LJ(false);
            return;
        }
        int iIntValue = pair.getFirst().intValue();
        int iIntValue2 = pair.getSecond().intValue();
        if (iIntValue > iIntValue2) {
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("begin ");
            sb.append(iIntValue);
            sb.append(" is larger than end ");
            sb.append(iIntValue2);
            sb.append(", \n layoutManager item count is ");
            sb.append(this.LIZLLL.getItemCount());
            sb.append(", \nadapter item count is ");
            sb.append(this.LJ.getItemCount());
            sb.append(" \nlayoutManager first item is ");
            sb.append(this.LIZLLL.findFirstVisibleItemPosition());
            sb.append(" \nlayoutManager last item is ");
            sb.append(this.LIZLLL.findLastVisibleItemPosition());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            interfaceC1728980uz7.LJ(false);
            return;
        }
        if (iIntValue == iIntValue2) {
            interfaceC1728980uz7.LJ(false);
        } else {
            interfaceC1728980uz7.LIZIZ(this.LIZIZ, pair, new C1728970uz6(this, interfaceC1728980uz7));
        }
    }
}
