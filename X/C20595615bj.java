package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.broadcast.ui.LiveRoomCouponListFragment;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.15bj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20595615bj extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC20599215cJ a;
    public final InterfaceC20599115cI b;
    public View c;
    public boolean d;
    public InterfaceC20598915cG e;
    public InterfaceC20599015cH f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((C20596515bs) this.a).LIZIZ() + (this.d ? 1 : 0);
    }

    public final void LLLLIL(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getItemViewType() < 0) {
            return;
        }
        InterfaceC20599115cI interfaceC20599115cI = this.b;
        ((ArrayList) ((C20597015bx) interfaceC20599115cI).LIZIZ).get(viewHolder.getItemViewType());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        ((C20596515bs) this.a).LIZ(i);
        ((ArrayList) ((C20597015bx) this.b).LIZIZ).get(getItemViewType(i)).getClass();
        return -1L;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final boolean onFailedToRecycleView(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getItemViewType() == -1 || viewHolder.getItemViewType() == -2) {
            return false;
        }
        LLLLIL(viewHolder);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getItemViewType() == -1 || viewHolder.getItemViewType() == -2) {
            return;
        }
        LLLLIL(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getItemViewType() == -1 || viewHolder.getItemViewType() == -2) {
            return;
        }
        LLLLIL(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.getItemViewType() == -1 || viewHolder.getItemViewType() == -2) {
            return;
        }
        LLLLIL(viewHolder);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getItemViewType(int r7) {
        /*
            r6 = this;
            boolean r0 = r6.d
            r5 = -1
            if (r0 == 0) goto Lf
            int r0 = r6.getItemCount()
            int r0 = r0 + (-1)
            if (r7 != r0) goto Lf
            r0 = -2
            return r0
        Lf:
            X.15cJ r0 = r6.a
            X.15bs r0 = (X.C20596515bs) r0
            java.lang.Object r4 = r0.LIZ(r7)
            X.15cI r3 = r6.b
            java.lang.Class r2 = r4.getClass()
            X.15bx r3 = (X.C20597015bx) r3
            r3.getClass()
            java.util.List<java.lang.Class<?>> r0 = r3.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.indexOf(r2)
            if (r1 != r5) goto L4a
            r1 = 0
        L2d:
            java.util.List<java.lang.Class<?>> r0 = r3.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            if (r1 >= r0) goto L5e
            java.util.List<java.lang.Class<?>> r0 = r3.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.Class r0 = (java.lang.Class) r0
            boolean r0 = r0.isAssignableFrom(r2)
            if (r0 != 0) goto L4a
            int r1 = r1 + 1
            goto L2d
        L4a:
            if (r1 == r5) goto L5e
            X.15cI r0 = r6.b
            X.15bx r0 = (X.C20597015bx) r0
            java.util.List<X.11IN<?>> r0 = r0.LIZJ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r1)
            X.11IN r0 = (X.C11IN) r0
            r0.index()
            return r1
        L5e:
            com.bytedance.android.livesdk.livecommerce.multitype.BinderNotFoundException r1 = new com.bytedance.android.livesdk.livecommerce.multitype.BinderNotFoundException
            java.lang.Class r0 = r4.getClass()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20595615bj.getItemViewType(int):int");
    }

    public C20595615bj(C20596515bs c20596515bs, C20597015bx c20597015bx) {
        this.a = c20596515bs;
        this.b = c20597015bx;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        throw new IllegalAccessError("You should not call this method. Call RecyclerView.Adapter#onBindViewHolder(holder, position, payloads) instead.");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == -2 && this.e != null) {
            final TextView textView = ((C20597915c6) this.e).LIZ.mFooter;
            return new RecyclerView.ViewHolder(textView) { // from class: X.15cB
            };
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        AbstractC20596915bw abstractC20596915bw = (AbstractC20596915bw) ((ArrayList) ((C20597015bx) this.b).LIZIZ).get(i);
        abstractC20596915bw.getClass();
        return abstractC20596915bw.LIZIZ(layoutInflaterFrom, viewGroup);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        if (getItemViewType(i) == -1) {
            return;
        }
        if (getItemViewType(i) == -2) {
            InterfaceC20599015cH interfaceC20599015cH = this.f;
            if (interfaceC20599015cH != null) {
                C20598015c7 c20598015c7 = (C20598015c7) interfaceC20599015cH;
                if (c20598015c7.LIZ.getContext() != null) {
                    if (c20598015c7.LIZ.getViewModel().G) {
                        LiveRoomCouponListFragment liveRoomCouponListFragment = c20598015c7.LIZ;
                        liveRoomCouponListFragment.mFooter.setText(PluginResourcesKt.string(liveRoomCouponListFragment.getContext(), R.string.__res_0x7f112867));
                        final C20595515bi viewModel = c20598015c7.LIZ.getViewModel();
                        final C20598115c8 c20598115c8 = new C20598115c8(c20598015c7);
                        viewModel.getClass();
                        CoreRequests.LJ(viewModel.x, viewModel.y, viewModel.I, viewModel.H, new InterfaceC1902420zUr<C20596615bt>() { // from class: X.15bl
                            @Override // X.InterfaceC1902420zUr
                            public final void onError(Throwable th) {
                                LiveRoomCouponListFragment liveRoomCouponListFragment2 = ((C20598115c8) c20598115c8).LIZ.LIZ;
                                liveRoomCouponListFragment2.mFooter.setText(PluginResourcesKt.string(liveRoomCouponListFragment2.getContext(), R.string.__res_0x7f1128cc));
                            }

                            @Override // X.InterfaceC1902420zUr
                            public final void onSuccess(C20596615bt c20596615bt) {
                                C20596615bt c20596615bt2 = c20596615bt;
                                if (c20596615bt2.statusCode == 0) {
                                    C20595515bi c20595515bi = viewModel;
                                    c20595515bi.G = c20596615bt2.e;
                                    c20595515bi.H = c20596615bt2.d + 1;
                                    int size = ((ArrayList) c20595515bi.z.LIZ).size();
                                    C20597815c5 c20597815c5 = viewModel.z;
                                    c20597815c5.getClass();
                                    List<C0OPH> list2 = c20596615bt2.b;
                                    if (list2 != null) {
                                        Iterator<C0OPH> it = list2.iterator();
                                        while (it.hasNext()) {
                                            ((ArrayList) c20597815c5.LIZ).add(C0OP7.LIZIZ(it.next()));
                                        }
                                    }
                                    int size2 = c20596615bt2.b.size();
                                    C20595515bi c20595515bi2 = viewModel;
                                    if (c20595515bi2.k == null) {
                                        c20595515bi2.k = new MutableLiveData<>();
                                    }
                                    c20595515bi2.k.postValue(new Pair<>(Integer.valueOf(size), Integer.valueOf(size2)));
                                    LiveRoomCouponListFragment liveRoomCouponListFragment2 = ((C20598115c8) c20598115c8).LIZ.LIZ;
                                    liveRoomCouponListFragment2.mFooter.setText(PluginResourcesKt.string(liveRoomCouponListFragment2.getContext(), R.string.__res_0x7f1128cc));
                                }
                            }
                        });
                    } else {
                        LiveRoomCouponListFragment liveRoomCouponListFragment2 = c20598015c7.LIZ;
                        liveRoomCouponListFragment2.mFooter.setText(PluginResourcesKt.string(liveRoomCouponListFragment2.getContext(), R.string.__res_0x7f1128cc));
                    }
                }
            }
            this.c = viewHolder.itemView;
            return;
        }
        Object objLIZ = ((C20596515bs) this.a).LIZ(i);
        AbstractC20596915bw abstractC20596915bw = (AbstractC20596915bw) ((ArrayList) ((C20597015bx) this.b).LIZIZ).get(viewHolder.getItemViewType());
        ((C20596515bs) this.a).LIZIZ();
        abstractC20596915bw.LIZ(viewHolder, objLIZ);
    }
}
