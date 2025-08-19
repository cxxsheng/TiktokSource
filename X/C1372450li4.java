package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.textsticker.MomentTextStickerEditText;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0li4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372450li4 {
    public final TextStickerEditText LIZ;
    public final C1371600lgh LIZIZ;
    public ImageView LIZJ;
    public InterfaceC1372440li3 LIZLLL;
    public boolean LJ;

    public final void LIZ() {
        ImageView imageView = this.LIZJ;
        if (imageView != null) {
            C1795780wir.LIZ().LJIIIIZZ().LJIIIIZZ();
            int i = C1361430lQI.LIZ[this.LIZIZ.a.LJIIJ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                imageView.setContentDescription(this.LIZ.getResources().getString(R.string.__res_0x7f118ae5));
                                imageView.setImageResource(R.drawable.__res_0x7f080668);
                                return;
                            }
                            return;
                        }
                        imageView.setContentDescription(this.LIZ.getResources().getString(R.string.__res_0x7f118af6));
                        imageView.setImageResource(R.drawable.__res_0x7f080666);
                        return;
                    }
                    imageView.setContentDescription(this.LIZ.getResources().getString(R.string.__res_0x7f118ae6));
                    imageView.setImageResource(R.drawable.__res_0x7f080664);
                    return;
                }
                imageView.setContentDescription(this.LIZ.getResources().getString(R.string.__res_0x7f118af9));
                imageView.setImageResource(R.drawable.__res_0x7f080667);
                return;
            }
            imageView.setContentDescription(this.LIZ.getResources().getString(R.string.__res_0x7f118ae8));
            imageView.setImageResource(R.drawable.__res_0x7f080665);
        }
    }

    public C1372450li4(MomentTextStickerEditText mEditText, C1371600lgh mViewModel) {
        Intrinsics.checkNotNullParameter(mEditText, "mEditText");
        Intrinsics.checkNotNullParameter(mViewModel, "mViewModel");
        this.LIZ = mEditText;
        this.LIZIZ = mViewModel;
    }
}
