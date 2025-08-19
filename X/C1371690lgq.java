package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371690lgq extends RecyclerView.Adapter<C1371700lgr> {
    public static final /* synthetic */ int i = 0;
    public final IFormatLiveConvContentPlayerApi a;
    public final Function0<Unit> b;
    public final List<C2277641Dyh> c;
    public int d;
    public int e;
    public boolean f;
    public final List<C2277641Dyh> g;
    public C2277641Dyh h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.e;
    }

    public final C2277641Dyh LLLLIL() {
        int size = ((ArrayList) this.c).size();
        int i2 = this.d;
        if (i2 >= 0 && i2 < size) {
            return (C2277641Dyh) ((ArrayList) this.c).get(i2);
        }
        return null;
    }

    public final void updateData(List<C2277641Dyh> newList) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(newList, "newList");
        C2277641Dyh c2277641DyhLLLLIL = LLLLIL();
        this.f = false;
        ((ArrayList) this.c).clear();
        if (c2277641DyhLLLLIL != null) {
            ((ArrayList) this.c).add(c2277641DyhLLLLIL);
            List<C2277641Dyh> list = this.c;
            ArrayList arrayList = new ArrayList();
            for (Object obj : newList) {
                C2277641Dyh c2277641Dyh = (C2277641Dyh) obj;
                if (c2277641Dyh != null) {
                    strLIZLLL = c2277641Dyh.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (!Intrinsics.areEqual(strLIZLLL, c2277641DyhLLLLIL.LIZLLL())) {
                    arrayList.add(obj);
                }
            }
            ((ArrayList) list).addAll(arrayList);
            if (this.d == 0) {
                ALogger.i("FormatLivePreviewBgEditAdapter", "update select: notifyItemRangeChanged");
                int i2 = this.e;
                this.e = ((ArrayList) this.c).size();
                notifyItemRangeRemoved(1, i2 - 1);
                notifyItemRangeInserted(1, ((ArrayList) this.c).size() - 1);
                return;
            }
            ALogger.i("FormatLivePreviewBgEditAdapter", "update select: notifyDataSetChanged");
            this.e = ((ArrayList) this.c).size();
            notifyDataSetChanged();
            this.d = 0;
            return;
        }
        ALogger.i("FormatLivePreviewBgEditAdapter", "update noSelect: notifyDataSetChanged");
        ((ArrayList) this.c).addAll(newList);
        this.d = -1;
        this.e = ((ArrayList) this.c).size();
        notifyDataSetChanged();
    }

    public C1371690lgq(IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi, Function0<Unit> onItemSelectListener) {
        Intrinsics.checkNotNullParameter(onItemSelectListener, "onItemSelectListener");
        this.a = iFormatLiveConvContentPlayerApi;
        this.b = onItemSelectListener;
        this.c = new ArrayList();
        this.d = -1;
        this.g = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i2) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1239, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1371700lgr(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0122  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r10, int r11) {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1371690lgq.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
