package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;

/* renamed from: X.0SqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738010SqS {
    public ImageView LIZ;
    public boolean LIZIZ;
    public InterfaceC677890Qbg LIZJ;
    public final /* synthetic */ BaseTextStickerInputLayoutV3 LIZLLL;

    public final void LIZ() {
        ImageView imageView = this.LIZ;
        if (imageView != null) {
            imageView.setClickable(false);
        }
        ImageView imageView2 = this.LIZ;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f081c96);
        }
    }

    public C738010SqS(BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3) {
        this.LIZLLL = baseTextStickerInputLayoutV3;
    }

    public final void LIZIZ(boolean z) {
        this.LIZIZ = z;
        if (z) {
            ImageView imageView = this.LIZ;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f081c98);
                return;
            }
            return;
        }
        ImageView imageView2 = this.LIZ;
        if (imageView2 == null) {
            return;
        }
        imageView2.setImageResource(R.drawable.__res_0x7f081c95);
    }
}
