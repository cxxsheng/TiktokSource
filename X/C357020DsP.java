package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.collect.container.CollectYataQueryFrom;
import com.bytedance.android.shopping.collect.custom_view.CollectGoodsLinkedScrollView;
import com.bytedance.android.shopping.collect.repo.model.CollectParams;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DsP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357020DsP implements InterfaceC357530DtE {
    public Function0<YaTaInstance> LIZ;
    public CollectParams LIZIZ;
    public C357030DsQ LIZJ;
    public LifecycleOwner LIZLLL;
    public C357230Dsk LJ;
    public final C353080Dm3 LJFF = new C353080Dm3();

    @Override // X.InterfaceC357530DtE
    public final CollectParams LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC357530DtE
    public final LifecycleOwner getLifecycleOwner() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC357530DtE
    public final YaTaInstance LIZ() {
        Function0<YaTaInstance> function0 = this.LIZ;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    @Override // X.InterfaceC357530DtE
    public final void LIZIZ(CollectGoodsLinkedScrollView nestedScrollView) {
        YaTaInstance yaTaInstanceInvoke;
        int itemCount;
        LinearLayoutManager linearLayoutManager;
        RecyclerView.Adapter adapter;
        Intrinsics.checkNotNullParameter(nestedScrollView, "nestedScrollView");
        C357030DsQ c357030DsQ = this.LIZJ;
        if (c357030DsQ != null && !c357030DsQ.LIZJ) {
            Function0<YaTaInstance> function0 = c357030DsQ.LIZIZ;
            RecyclerView.LayoutManager layoutManager = null;
            if (function0 != null) {
                yaTaInstanceInvoke = function0.invoke();
            } else {
                yaTaInstanceInvoke = null;
            }
            if (C357000DsN.LIZ(yaTaInstanceInvoke)) {
                int iFindLastCompletelyVisibleItemPosition = 0;
                RecyclerView rv = nestedScrollView.getRv();
                if (rv != null && (adapter = rv.getAdapter()) != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                RecyclerView rv2 = nestedScrollView.getRv();
                if (rv2 != null) {
                    layoutManager = rv2.getLayoutManager();
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                    iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                }
                if (itemCount - iFindLastCompletelyVisibleItemPosition < 4) {
                    c357030DsQ.LIZ.Zk1(CollectYataQueryFrom.LOAD_MORE);
                }
            }
        }
    }

    public final void LIZLLL(Context context, CollectYataQueryFrom queryScene, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(queryScene, "queryScene");
        C357030DsQ c357030DsQ = this.LIZJ;
        if (c357030DsQ != null && queryScene == CollectYataQueryFrom.LOAD_MORE) {
            if (!z) {
                ECToast.showToast$default(ECToast.INSTANCE, context, "部分商品加载失败，请重试", 0, null, 8, null);
            }
            c357030DsQ.LIZJ = false;
        }
    }
}
