package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.RecCoverTitleBean;
import com.ss.android.ugc.gamora.editor.cover.title.widget.RecTextViewWithImg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05BU, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05BU extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final Function3<Integer, RecCoverTitleBean, Boolean, Unit> b;
    public final C744050T0m c;
    public final List<RecCoverTitleBean> d;
    public final List<Long> e;
    public int f;
    public Function1<? super RecCoverTitleBean, Unit> g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 1 : 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return LLLLJI();
    }

    public final int LLLLJI() {
        return ((ArrayList) this.d).size() + 1;
    }

    public final void LLLLIL(List<RecCoverTitleBean> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = (ArrayList) this.d;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }

    public final void LLLLL(String content, StaggeredGridLayoutManager manager) {
        Object next;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (content.length() == 0) {
            return;
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((RecCoverTitleBean) next).getContent(), content)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) this.d, next);
        if (iIndexOf != -1) {
            int i = this.f;
            this.f = iIndexOf + 1;
            if (1 <= i && i < LLLLJI()) {
                notifyItemChanged(i);
            }
            int iLLLLJI = LLLLJI();
            int i2 = this.f;
            if (1 <= i2 && i2 < iLLLLJI) {
                notifyItemChanged(i2);
                manager.scrollToPositionWithOffset(this.f, (int) C05BW.LIZIZ(this.a, 32.0f));
            }
        } else {
            this.f = -1;
            notifyDataSetChanged();
        }
        Function1<? super RecCoverTitleBean, Unit> function1 = this.g;
        if (function1 != null) {
            function1.invoke(next);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d033e, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.TextView");
            return new C1263604qF(this, (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        RecTextViewWithImg recTextViewWithImg = new RecTextViewWithImg(this.a, null, 6);
        RecyclerView.LayoutParams layoutParams = new RecyclerView.LayoutParams(-2, -2);
        ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) C05BW.LIZIZ(this.a, 48.0f);
        int iLIZIZ = (int) C05BW.LIZIZ(this.a, 20.0f);
        recTextViewWithImg.setPadding(iLIZIZ, 0, iLIZIZ, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recTextViewWithImg, layoutParams);
        return new C1243804n3(this, recTextViewWithImg);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        InterfaceC743950T0c interfaceC743950T0c;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < LLLLJI()) {
            if (holder instanceof C1243804n3) {
                C1243804n3 c1243804n3 = (C1243804n3) holder;
                c1243804n3.a.getTextView().setText(c1243804n3.b.a.getString(R.string.__res_0x7f11737a));
                c1243804n3.a.getImgView().setBackgroundResource(R.drawable.__res_0x7f0806c9);
                c1243804n3.a.setBackgroundResource(R.drawable.__res_0x7f0805b5);
                return;
            }
            if (!(holder instanceof C1263604qF) || i == 0) {
                return;
            }
            RecCoverTitleBean bean = (RecCoverTitleBean) ((ArrayList) this.d).get(i - 1);
            C1263604qF c1263604qF = (C1263604qF) holder;
            c1263604qF.getClass();
            Intrinsics.checkNotNullParameter(bean, "bean");
            if (i == c1263604qF.b.f) {
                c1263604qF.a.setBackgroundResource(R.drawable.__res_0x7f0805b6);
            } else {
                c1263604qF.a.setBackgroundResource(R.drawable.__res_0x7f0805b5);
            }
            c1263604qF.a.setText(bean.getContent());
            if (((ArrayList) c1263604qF.b.e).contains(Long.valueOf(bean.getId()))) {
                return;
            }
            ((ArrayList) c1263604qF.b.e).add(Long.valueOf(bean.getId()));
            C744050T0m c744050T0m = c1263604qF.b.c;
            if (c744050T0m == null || (interfaceC743950T0c = c744050T0m.LJIIJJI) == null) {
                return;
            }
            interfaceC743950T0c.LJIIJ(i, bean.getId(), bean.getContent());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C05BU(Context mContext, Function3<? super Integer, ? super RecCoverTitleBean, ? super Boolean, Unit> itemClick, C744050T0m c744050T0m) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(itemClick, "itemClick");
        this.a = mContext;
        this.b = itemClick;
        this.c = c744050T0m;
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = -1;
    }
}
