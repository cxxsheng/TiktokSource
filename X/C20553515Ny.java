package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.music.view.MusicPlayingAnimationView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20553515Ny extends RecyclerView.ViewHolder {
    public final DuxImageView a;
    public final DuxImageView b;
    public final MusicPlayingAnimationView c;
    public final TextView d;
    public final TextView e;
    public final DuxTextView f;
    public boolean g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20553515Ny(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l_1_res_0x7f0a5304);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l___res_0x7f0a5338);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l___res_0x7f0a5339);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (MusicPlayingAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mei);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.meh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cqf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    public final void h2(C20553615Nz itemState) {
        int i;
        Intrinsics.checkNotNullParameter(itemState, "itemState");
        boolean z = itemState.LIZJ;
        boolean z2 = itemState.LIZLLL;
        this.g = itemState.LIZIZ;
        int i2 = R.color.__res_0x7f060156;
        int i3 = 0;
        if (z) {
            this.a.setVisibility(8);
            this.b.setVisibility(8);
            this.c.setVisibility(0);
            this.f.setVisibility(0);
            this.c.LIZ();
        } else if (z2) {
            this.a.setVisibility(8);
            this.b.setVisibility(0);
            this.c.setVisibility(8);
            this.f.setVisibility(8);
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f082ba8);
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060156));
                Intrinsics.checkNotNullExpressionValue(drawableMutate, "also(...)");
                RotatingDrawable rotatingDrawable = new RotatingDrawable(drawableMutate);
                rotatingDrawable.start();
                this.b.setImageDrawable(rotatingDrawable);
            }
        } else {
            this.a.setVisibility(0);
            this.b.setVisibility(8);
            this.c.setVisibility(8);
            DuxTextView duxTextView = this.f;
            if (!this.g) {
                i3 = 8;
            }
            duxTextView.setVisibility(i3);
            DuxImageView duxImageView = this.a;
            if (this.g) {
                i = R.drawable.__res_0x7f08310c;
            } else {
                i = R.drawable.__res_0x7f08310b;
            }
            duxImageView.setImageResource(i);
        }
        TextView textView = this.d;
        Context context = this.itemView.getContext();
        if (!this.g) {
            i2 = R.color.TextReverse;
        }
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
    }
}
