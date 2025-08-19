package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EQi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2285291EQi {
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LIZ;
    public final InterfaceC2285341EQn LIZIZ;
    public int LIZJ;
    public final InterfaceC2285371EQq LIZLLL;
    public final InterfaceC2285421EQv LJ;
    public final C2285321EQl LJFF;

    public static void LIZ(String str) {
        RelationLog.i("NestedAdapterWrapper", str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1EQl, androidx.recyclerview.widget.RecyclerView$AdapterDataObserver] */
    public C2285291EQi(RecyclerView.Adapter adapter, C2285331EQm callback, InterfaceC2285361EQp viewTypeStorage, InterfaceC2285351EQo stableIdStorage) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(viewTypeStorage, "viewTypeStorage");
        Intrinsics.checkNotNullParameter(stableIdStorage, "stableIdStorage");
        this.LIZ = adapter;
        this.LIZIZ = callback;
        this.LIZJ = adapter.getItemCount();
        this.LIZLLL = viewTypeStorage.LIZIZ(this);
        this.LJ = stableIdStorage.LIZ();
        ?? r0 = new RecyclerView.AdapterDataObserver() { // from class: X.1EQl
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.getClass();
                C2285291EQi.LIZ("onChanged");
                C2285291EQi c2285291EQi = this.LIZ;
                c2285291EQi.LIZJ = c2285291EQi.LIZ.getItemCount();
                C2285291EQi c2285291EQi2 = this.LIZ;
                c2285291EQi2.LIZIZ.LIZIZ(c2285291EQi2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                C2285291EQi c2285291EQi = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeChanged: positionStart=");
                sb.append(i);
                sb.append(", itemCount=");
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                c2285291EQi.getClass();
                C2285291EQi.LIZ(strRelease);
                C2285291EQi c2285291EQi2 = this.LIZ;
                c2285291EQi2.LIZIZ.LIZLLL(c2285291EQi2, i, i2, null);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                C2285291EQi c2285291EQi = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeInserted: positionStart=");
                sb.append(i);
                sb.append(", itemCount=");
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                c2285291EQi.getClass();
                C2285291EQi.LIZ(strRelease);
                C2285291EQi c2285291EQi2 = this.LIZ;
                c2285291EQi2.LIZJ += i2;
                c2285291EQi2.LIZIZ.LJ(c2285291EQi2, i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                C2285291EQi c2285291EQi = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeRemoved: positionStart=");
                sb.append(i);
                sb.append(", itemCount=");
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                c2285291EQi.getClass();
                C2285291EQi.LIZ(strRelease);
                C2285291EQi c2285291EQi2 = this.LIZ;
                c2285291EQi2.LIZJ -= i2;
                c2285291EQi2.LIZIZ.LIZ(c2285291EQi2, i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                C2285291EQi c2285291EQi = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeMoved: fromPosition=");
                sb.append(i);
                sb.append(", toPosition=");
                sb.append(i2);
                sb.append(", itemCount=");
                sb.append(i3);
                String strRelease = StringBuilderCache.release(sb);
                c2285291EQi.getClass();
                C2285291EQi.LIZ(strRelease);
                C2285291EQi c2285291EQi2 = this.LIZ;
                c2285291EQi2.LIZIZ.LIZJ(c2285291EQi2, i, i2);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                C2285291EQi c2285291EQi = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeChanged: positionStart=");
                sb.append(i);
                sb.append(", itemCount=");
                sb.append(i2);
                sb.append(", payload=");
                sb.append(obj);
                String strRelease = StringBuilderCache.release(sb);
                c2285291EQi.getClass();
                C2285291EQi.LIZ(strRelease);
                C2285291EQi c2285291EQi2 = this.LIZ;
                c2285291EQi2.LIZIZ.LIZLLL(c2285291EQi2, i, i2, obj);
            }
        };
        this.LJFF = r0;
        adapter.registerAdapterDataObserver(r0);
    }
}
