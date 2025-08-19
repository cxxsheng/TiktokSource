package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k1Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307660k1Z extends AbstractC1334170kiK {
    public Function1<? super Boolean, Unit> A;
    public final boolean v;
    public final HashMap<String, String> w;
    public final String x;
    public final ArrayList<TeenAlbumInfo> y = new ArrayList<>();
    public Function0<Unit> z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.y.size();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        if (!this.v) {
            super.onBindFooterViewHolder(viewHolder);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Function1<? super Boolean, Unit> function1;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C1334180kiL) && (function1 = this.A) != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Function1<? super Boolean, Unit> function1;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C1334180kiL) && (function1 = this.A) != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        if (this.v && viewGroup != null) {
            final View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d3624, (ViewGroup) null);
            return new RecyclerView.ViewHolder(viewInflate) { // from class: X.0k1c
            };
        }
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context = null;
        if (this.v) {
            if (viewGroup != null) {
                context = viewGroup.getContext();
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d361d, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1307680k1b(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        if (viewGroup != null) {
            context = viewGroup.getContext();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d361c, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1307670k1a(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0144 A[PHI: r2
      0x0144: PHI (r2v9 float) = (r2v8 float), (r2v10 float) binds: [B:60:0x013c, B:62:0x0142] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r18, int r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1307660k1Z.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public C1307660k1Z(String str, HashMap map, boolean z) {
        this.v = z;
        this.w = map;
        this.x = str;
        LLLLLJIL(R.string.__res_0x7f118857);
        this.b = UiExtKt.LJII(R.color.__res_0x7f060097);
    }
}
