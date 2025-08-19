package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.ColorUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0xYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1827920xYh extends RecyclerView.Adapter<C1827900xYf> {
    public List<EffectModel> a;
    public InterfaceC1827910xYg b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    public final void LLLLIL(boolean z) {
        ArrayList<EffectModel> arrayListLJ = C2182711ANu.LJ();
        this.a = arrayListLJ;
        arrayListLJ.get(2).isEnabled = !z;
        this.a.get(3).isEnabled = !z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new C1827900xYf(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1df8, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        int i2;
        C1827900xYf c1827900xYf = (C1827900xYf) viewHolder;
        EffectModel effectModel = (EffectModel) ((ArrayList) c1827900xYf.d.a).get(i);
        Drawable drawable = c1827900xYf.a.getResources().getDrawable(effectModel.imagePath);
        if (!effectModel.isEnabled) {
            i2 = NitaOptAB.OPEN_ALL;
        } else {
            i2 = 255;
        }
        if (i == 0) {
            int iDip2Px = (int) UIUtils.dip2Px(c1827900xYf.a.getContext(), 12.0f);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(c1827900xYf.itemView.getContext().getResources(), R.color.__res_0x7f06009d);
            c1827900xYf.a.setImageDrawable(drawable);
            c1827900xYf.a.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            c1827900xYf.a.setBackground(C674970QSu.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, 0));
        } else {
            c1827900xYf.a.setImageDrawable(null);
            c1827900xYf.a.setBackground(drawable);
        }
        SpannableString spannableString = new SpannableString(effectModel.name);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(ColorUtils.setAlphaComponent(-1, i2)), 0, spannableString.length(), 17);
        if (drawable != null) {
            drawable.setAlpha(i2);
        }
        c1827900xYf.b.setText(spannableString);
        if (i == c1827900xYf.d.c) {
            c1827900xYf.b.setSelected(true);
            View view = c1827900xYf.c;
            view.setBackground(view.getResources().getDrawable(R.drawable.__res_0x7f0805b4));
        } else {
            c1827900xYf.b.setSelected(false);
            c1827900xYf.c.setBackground(null);
        }
    }
}
