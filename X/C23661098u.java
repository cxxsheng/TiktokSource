package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.098u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23661098u extends RecyclerView.Adapter<C2320108wG> {
    public final InterfaceC2159208Rf a;
    public final ArrayList<C2306101F8j> b;
    public final List<C2306101F8j> c;
    public Boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final List LLLLIL() {
        ArrayList arrayList = new ArrayList(this.b);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        return arrayList;
    }

    public final void LLLLLJIL() {
        if (Intrinsics.areEqual(this.d, Boolean.TRUE)) {
            return;
        }
        LLLLLJLJLL(this.c);
    }

    public final void LLLLL() {
        Iterator<C2306101F8j> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ = false;
        }
        Iterator<C2306101F8j> it2 = this.c.iterator();
        while (it2.hasNext()) {
            it2.next().LIZIZ = false;
        }
    }

    public C23661098u(InterfaceC2159208Rf callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.b = new ArrayList<>();
        this.c = new ArrayList();
    }

    public final void LLLLLILLIL(List<C2306101F8j> newRecommendList) {
        Intrinsics.checkNotNullParameter(newRecommendList, "newRecommendList");
        this.b.clear();
        this.b.addAll(newRecommendList);
        notifyDataSetChanged();
        this.d = Boolean.FALSE;
    }

    public static void LLLLJI(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = ((ArrayList) list).iterator();
        HashSet hashSet = new HashSet();
        while (it.hasNext()) {
            String strLIZIZ = ((C2306101F8j) it.next()).LIZIZ();
            if (strLIZIZ != null && !hashSet.add(strLIZIZ)) {
                it.remove();
            }
        }
    }

    public final void LLLLLJLJLL(List<C2306101F8j> list) {
        ArrayList arrayList = (ArrayList) list;
        if (!arrayList.isEmpty()) {
            ArrayList<C2306101F8j> arrayList2 = this.b;
            if (arrayList.size() == arrayList2.size()) {
                Iterator it = arrayList.iterator();
                int i = 0;
                while (it.hasNext()) {
                    Object next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C2306101F8j c2306101F8j = (C2306101F8j) next;
                    C2306101F8j c2306101F8j2 = (C2306101F8j) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i);
                    if (c2306101F8j2 != null && Intrinsics.areEqual(c2306101F8j2.LIZIZ(), c2306101F8j.LIZIZ())) {
                        i = i2;
                    }
                }
                this.d = Boolean.TRUE;
                return;
            }
        }
        this.b.clear();
        this.b.addAll(arrayList);
        notifyDataSetChanged();
        this.d = (Boolean) C23659098s.LIZ(Boolean.valueOf(!arrayList.isEmpty()), Boolean.TRUE);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1f8e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C2320108wG(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C2320108wG holder = (C2320108wG) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C2306101F8j c2306101F8j = (C2306101F8j) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (c2306101F8j != null) {
            holder.getClass();
            holder.d = c2306101F8j;
            DuxTextView duxTextView = holder.b;
            String strLIZIZ = c2306101F8j.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            duxTextView.setText(strLIZIZ);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081f52);
            lightenImageRequestBuilderLoad.into(holder.c);
            lightenImageRequestBuilderLoad.display();
            this.a.LIZ(c2306101F8j, holder);
        }
    }

    public final void LLLLLIL(List<C2306101F8j> list, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (((ArrayList) list).isEmpty()) {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[RecommendFlashMobAdapter.kt setDefaultData], FlashMobRec, reason: list is null");
            return;
        }
        if (z || ((ArrayList) this.c).isEmpty()) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RecommendFlashMobAdapter.kt setDefaultData], FlashMobRec, frameRec=");
            sb.append(z);
            ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
            ((ArrayList) this.c).clear();
            ((ArrayList) this.c).addAll(list);
        }
        if (!z2) {
            ToolsLogUtil.d(C418520GMl.LIZIZ, "[RecommendFlashMobAdapter.kt setDefaultData], FlashMobRec, reason: needUpdate is false");
        } else if ((z && Intrinsics.areEqual(this.d, Boolean.TRUE)) || (this.b.isEmpty() && this.d == null)) {
            LLLLLJLJLL(list);
        }
    }
}
