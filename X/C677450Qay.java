package X;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677450Qay extends RecyclerView.Adapter<C700770RUa> implements C0QTX {
    public final File[] a;
    public final InterfaceC677460Qaz b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.length;
    }

    @Override // X.C0QTX
    public final void onClick(int i) {
        int i2;
        if (i >= 0 && i < this.a.length && i != (i2 = this.c)) {
            notifyItemChanged(i2, Boolean.FALSE);
            this.c = i;
            InterfaceC677460Qaz interfaceC677460Qaz = this.b;
            String path = this.a[i].getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            interfaceC677460Qaz.LLLLIIL(path);
        }
    }

    public C677450Qay(File[] data, InterfaceC677460Qaz viewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = data;
        this.b = viewModel;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d21fe, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C700770RUa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(C700770RUa holder, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(holder, "holder");
        File file = this.a[i];
        if (i == this.c) {
            z = true;
        } else {
            z = false;
        }
        holder.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        EffectResourceStickerView effectResourceStickerView = holder.b;
        if (effectResourceStickerView != null) {
            effectResourceStickerView.getImageView().setImageDrawable(Drawable.createFromPath(file.getPath()));
        }
        EffectResourceStickerView effectResourceStickerView2 = holder.b;
        if (effectResourceStickerView2 != null) {
            C1369740ldh.LJI(effectResourceStickerView2, z);
        }
        if (i == this.c) {
            InterfaceC677460Qaz interfaceC677460Qaz = this.b;
            String path = this.a[i].getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            interfaceC677460Qaz.LLLLIIL(path);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C700770RUa holder = (C700770RUa) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        Object obj = payloads.get(0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        EffectResourceStickerView effectResourceStickerView = holder.b;
        if (effectResourceStickerView == null) {
            return;
        }
        C1369740ldh.LJI(effectResourceStickerView, zBooleanValue);
    }
}
