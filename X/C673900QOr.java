package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.album.AlbumComposer;

/* renamed from: X.0QOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C673900QOr extends RecyclerView.ViewHolder {
    public final ImageView a;

    public C673900QOr(View view, int[] iArr, ShortVideoContext shortVideoContext) {
        AlbumComposer album;
        super(view);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qo2);
        this.a = imageView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2on_res_0x7f0aba5b);
        if (imageView != null) {
            if (iArr != null && iArr.length == 2) {
                int i = iArr[0];
                int i2 = iArr[1];
                if (i > 0 && i2 > 0) {
                    ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams = new ConstraintLayout.LayoutParams(i, i2);
                    } else {
                        layoutParams.width = i;
                        layoutParams.height = i2;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                } else {
                    return;
                }
            }
            Creation creation = shortVideoContext.U6;
            if (creation != null && (album = creation.getAlbum()) != null && album.getCustomCellConfig() != null) {
                ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
                if (layoutParams2 == null) {
                    layoutParams2 = new ConstraintLayout.LayoutParams(-1, -1);
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams2);
            }
        }
    }
}
