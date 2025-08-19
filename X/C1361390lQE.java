package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorSelectLayout;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;

/* renamed from: X.0lQE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1361390lQE {
    public int LIZ = -1;
    public ColorSelectLayout LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ BaseTextStickerInputLayoutV3 LIZLLL;

    public void LIZIZ() {
        ColorSelectLayout colorSelectLayout = this.LIZIZ;
        if (colorSelectLayout != null) {
            colorSelectLayout.setSelectColorView(this.LIZ);
        }
        TextStickerEditText mEditText = this.LIZLLL.getMEditText();
        if (mEditText != null) {
            mEditText.LIZJ(this.LIZ, this.LIZLLL.getMShade().LIZ);
        }
    }

    public C1361390lQE(BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3) {
        this.LIZLLL = baseTextStickerInputLayoutV3;
    }

    public void LIZ(View view) {
        ColorSelectLayout colorSelectLayout;
        if (view != null) {
            colorSelectLayout = (ColorSelectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d7__res_0x7f0a1f80);
        } else {
            colorSelectLayout = null;
        }
        this.LIZIZ = colorSelectLayout;
        if (colorSelectLayout != null) {
            final BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3 = this.LIZLLL;
            colorSelectLayout.setColorChangeListener(new InterfaceC1372180lhd() { // from class: X.0lQF
                @Override // X.InterfaceC1372180lhd
                public final void LIZ(int i) {
                    TextStickerEditText mEditText = baseTextStickerInputLayoutV3.getMEditText();
                    if (mEditText != null) {
                        mEditText.LIZJ(i, baseTextStickerInputLayoutV3.getMShade().LIZ);
                    }
                    baseTextStickerInputLayoutV3.getMColor().LIZ = i;
                    InterfaceC709600Rlj mTextStickerInputMobListener = baseTextStickerInputLayoutV3.getMTextStickerInputMobListener();
                    if (mTextStickerInputMobListener != null) {
                        mTextStickerInputMobListener.LJIILLIIL(i);
                    }
                    this.LIZJ = true;
                }
            });
        }
        LIZIZ();
    }
}
