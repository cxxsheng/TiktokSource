package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737600vD1 extends RecyclerView.ViewHolder {
    public final View a;
    public final DuxImageView b;
    public final View c;
    public final View d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1737600vD1(Context ctx, EmojiChooseParams params, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xrj);
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cjk);
        this.b = duxImageView;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vlh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oou);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_z);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1474605jB.LIZIZ(textView, ctx.getResources().getString(R.string.__res_0x7f117aa1));
        C1474605jB.LIZJ(duxImageView, ctx.getResources().getString(R.string.__res_0x7f117aa0));
        Drawable drawable = ContextCompat.getDrawable(ctx, R.drawable.__res_0x7f082ecc);
        if (params.lightDarkMode && TiktokSkinHelper.isNightMode()) {
            if (drawable != null) {
                DrawableCompat.wrap(drawable);
                Drawable drawableMutate = drawable.mutate();
                if (drawableMutate != null) {
                    DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f060098));
                }
            }
            if (duxImageView != null) {
                duxImageView.setImageDrawable(drawable);
            }
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f060098));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ContextCompat.getDrawable(ctx, R.drawable.__res_0x7f085731));
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ContextCompat.getDrawable(ctx, R.drawable.__res_0x7f08572f));
                return;
            }
            return;
        }
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate2 = drawable.mutate();
            if (drawableMutate2 != null) {
                DrawableCompat.setTint(drawableMutate2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f060192));
            }
        }
        if (duxImageView != null) {
            duxImageView.setImageDrawable(drawable);
        }
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f060192));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(ContextCompat.getDrawable(ctx, R.drawable.__res_0x7f085732));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(ContextCompat.getDrawable(ctx, R.drawable.__res_0x7f085730));
    }
}
