package X;

import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443980nZR extends RecyclerView.ViewHolder {
    public String a;
    public final HSImageView b;
    public PreviewSimpleToolbarItem c;
    public final TextView d;
    public final TextView e;
    public final View f;
    public final TextView g;

    public final void h2(PreviewSimpleToolbarItem previewSimpleToolbarItem) {
        C1441520nVT.LIZJ().booleanValue();
        String strLJI = previewSimpleToolbarItem.LJI();
        if (strLJI != null) {
            this.itemView.setFocusable(true);
            this.itemView.setContentDescription(strLJI);
            if (previewSimpleToolbarItem.s.length() > 0) {
                this.itemView.setContentDescription(previewSimpleToolbarItem.s);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1443980nZR(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = "";
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zfa);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ukc);
    }

    public final void i2(PreviewSimpleToolbarItem previewSimpleToolbarItem) {
        boolean z;
        String str = previewSimpleToolbarItem.h.a;
        if (str == null) {
            str = "";
        }
        this.a = str;
        this.c = previewSimpleToolbarItem;
        C1444010nZU c1444010nZU = previewSimpleToolbarItem.n;
        HSImageView hSImageView = this.b;
        if (hSImageView != null) {
            int i = c1444010nZU.LIZIZ;
            ImageModel imageModel = c1444010nZU.LIZ;
            if (imageModel != null) {
                ImageUtil.loadImage(hSImageView, imageModel, C1621630sBy.LIZJ(32.0f), C1621630sBy.LIZJ(32.0f), c1444010nZU.LIZIZ, null);
            } else {
                String str2 = c1444010nZU.LIZJ;
                if (str2 != null) {
                    LiveImageUtils.LJIILJJIL(hSImageView, Uri.parse(str2));
                } else {
                    LiveImageUtils.LJIIJJI(this.b, i);
                }
            }
        }
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(previewSimpleToolbarItem.p);
        }
        boolean zLJII = previewSimpleToolbarItem.LJII();
        View view = this.f;
        if (view != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view, zLJII);
        }
        TextView textView2 = this.g;
        if (textView2 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(textView2, previewSimpleToolbarItem.A);
        }
        if (previewSimpleToolbarItem.x) {
            HSImageView hSImageView2 = this.b;
            if (hSImageView2 != null) {
                hSImageView2.setImageAlpha(255);
            }
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0621c7));
            }
        } else {
            HSImageView hSImageView3 = this.b;
            if (hSImageView3 != null) {
                hSImageView3.setImageAlpha(128);
            }
            TextView textView4 = this.d;
            if (textView4 != null) {
                textView4.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0621c8));
            }
        }
        int i2 = previewSimpleToolbarItem.u;
        TextView textView5 = this.e;
        if (textView5 != null) {
            if (i2 > 0) {
                z = true;
            } else {
                z = false;
            }
            UtilityKotlinExtentionsKt.LJJIFFI(textView5, z);
            textView5.setText(String.valueOf(i2));
        }
    }
}
