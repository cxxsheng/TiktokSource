package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.ChapterAbstractViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19V1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19V1 extends RecyclerView.Adapter<AbstractC21590819Ux<? extends C19UR>> {
    public final Context a;
    public List<C19UR> b;
    public C05GK c;
    public final Pair<Integer, Integer> d;
    public final C21590619Uv e;
    public final String f;
    public final long g;
    public final boolean h;
    public final boolean i;
    public boolean j;
    public boolean k;
    public final Set<Integer> l;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void LLLLIL() {
        int i = 0;
        for (Object obj : this.b) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C19UR c19ur = (C19UR) obj;
            if (c19ur instanceof C19UQ) {
                C19UQ c19uq = (C19UQ) c19ur;
                if (c19uq.LIZIZ(hashCode())) {
                    c19uq.LIZJ(hashCode(), false);
                    notifyItemChanged(i, 1);
                }
            }
            i = i2;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.get(i).LIZ().LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC21590819Ux holder = (AbstractC21590819Ux) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C19UR c19ur = this.b.get(i);
        C21590619Uv c21590619Uv = this.e;
        C05GK c05gk = this.c;
        int i2 = AbstractC21590819Ux.d;
        holder.h2(c19ur, c21590619Uv, i, c05gk, false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int iIntValue;
        int iIntValue2;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.a);
            C21590619Uv c21590619Uv = this.e;
            if (c21590619Uv != null && c21590619Uv.LIZ()) {
                i6 = R.layout.__res_0x7f0d0882;
            } else {
                i6 = R.layout.__res_0x7f0d0881;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i6, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new ChapterAbstractViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        String str = null;
        Aweme aweme = null;
        String str2 = null;
        if (this.h) {
            C19UD c19ud = C19UD.LIZ;
            C19UR c19ur = (C19UR) CollectionsKt___CollectionsKt.firstOrNull((List) this.b);
            if (c19ur != null) {
                aweme = c19ur.LIZ;
            }
            c19ud.getClass();
            if (C19UD.LJIIIZ(aweme)) {
                LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(this.a);
                C21590619Uv c21590619Uv2 = this.e;
                if (c21590619Uv2 != null && c21590619Uv2.LIZ()) {
                    i5 = R.layout.__res_0x7f0d0805;
                } else {
                    i5 = R.layout.__res_0x7f0d0804;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, i5, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C21590719Uw(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this);
            }
            LayoutInflater layoutInflaterFrom3 = LayoutInflater.from(this.a);
            C21590619Uv c21590619Uv3 = this.e;
            if (c21590619Uv3 != null && c21590619Uv3.LIZ()) {
                i4 = R.layout.__res_0x7f0d0802;
            } else {
                i4 = R.layout.__res_0x7f0d0801;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom3, i4, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            return new C21591019Uz(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this);
        }
        Pair<Integer, Integer> pair = this.d;
        if (pair != null) {
            iIntValue = pair.getFirst().intValue();
        } else {
            iIntValue = 0;
        }
        Pair<Integer, Integer> pair2 = this.d;
        if (pair2 != null) {
            iIntValue2 = pair2.getSecond().intValue();
        } else {
            iIntValue2 = 0;
        }
        if (iIntValue > iIntValue2) {
            LayoutInflater layoutInflaterFrom4 = LayoutInflater.from(this.a);
            C21590619Uv c21590619Uv4 = this.e;
            if (c21590619Uv4 != null && c21590619Uv4.LIZ()) {
                i3 = R.layout.__res_0x7f0d0914;
            } else {
                i3 = R.layout.__res_0x7f0d0913;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom4, i3, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            C21590619Uv c21590619Uv5 = this.e;
            if (c21590619Uv5 != null) {
                str2 = c21590619Uv5.LIZIZ;
            }
            return new C19V0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, str2, this.f, this.g, this);
        }
        LayoutInflater layoutInflaterFrom5 = LayoutInflater.from(this.a);
        C21590619Uv c21590619Uv6 = this.e;
        if (c21590619Uv6 != null && c21590619Uv6.LIZ()) {
            i2 = R.layout.__res_0x7f0d0916;
        } else {
            i2 = R.layout.__res_0x7f0d0915;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom5, i2, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        C21590619Uv c21590619Uv7 = this.e;
        if (c21590619Uv7 != null) {
            str = c21590619Uv7.LIZIZ;
        }
        return new C19V0(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, str, this.f, this.g, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        AbstractC21590819Ux holder = (AbstractC21590819Ux) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            C19UR c19ur = this.b.get(i);
            C21590619Uv c21590619Uv = this.e;
            C05GK c05gk = this.c;
            int i2 = AbstractC21590819Ux.d;
            holder.h2(c19ur, c21590619Uv, i, c05gk, false);
            return;
        }
        Object obj = payloads.get(0);
        if (Intrinsics.areEqual(obj, (Object) 0)) {
            holder.h2(this.b.get(i), this.e, i, this.c, true);
        } else if (Intrinsics.areEqual(obj, (Object) 1)) {
            holder.h2(this.b.get(i), this.e, i, this.c, false);
        } else {
            if (!Intrinsics.areEqual(obj, (Object) 2)) {
                return;
            }
            holder.m2(this.b.get(i), this.e, i);
        }
    }

    public C19V1(Context context, List<C19UR> chapterList, Pair<Integer, Integer> pair, C21590619Uv c21590619Uv, String str, long j, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chapterList, "chapterList");
        new ArrayList();
        this.a = context;
        this.b = chapterList;
        this.d = pair;
        this.e = c21590619Uv;
        this.f = str;
        this.g = j;
        this.h = z;
        this.i = z2;
        this.k = true;
        this.l = new LinkedHashSet();
    }
}
