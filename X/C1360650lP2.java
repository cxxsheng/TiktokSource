package X;

import Y.ACListenerS41S0200000_29;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lP2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1360650lP2 {
    public ImageView LIZ;
    public int LIZIZ = 2;
    public InterfaceC1360630lP0 LIZJ;
    public boolean LIZLLL;
    public final /* synthetic */ BaseTextStickerInputLayoutV3 LJ;

    public void LIZIZ() {
        LJ();
        TextStickerEditText mEditText = this.LJ.getMEditText();
        if (mEditText != null) {
            mEditText.setAligin(this.LIZIZ);
        }
    }

    public final void LIZJ() {
        String str = "center";
        if (this.LJ.getMAlign().LIZIZ != 2) {
            if (this.LJ.getMAlign().LIZIZ == 1) {
                str = "left";
            } else if (this.LJ.getMAlign().LIZIZ == 3) {
                str = "right";
            }
        }
        InterfaceC709600Rlj mTextStickerInputMobListener = this.LJ.getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            mTextStickerInputMobListener.LJIIJJI(str);
        }
    }

    public void LJ() {
        ImageView imageView = this.LIZ;
        if (imageView != null) {
            BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3 = this.LJ;
            int i = this.LIZIZ;
            if (i == 2) {
                imageView.setImageResource(R.drawable.__res_0x7f081c9e);
                imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f11058a));
            } else if (i == 1) {
                imageView.setImageResource(R.drawable.__res_0x7f081ca5);
                imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f11058c));
            } else {
                if (i != 3) {
                    return;
                }
                imageView.setImageResource(R.drawable.__res_0x7f081cab);
                imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f11058d));
            }
        }
    }

    public final void LIZLLL(int i) {
        this.LIZIZ = i;
        LIZIZ();
    }

    public C1360650lP2(BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3) {
        this.LJ = baseTextStickerInputLayoutV3;
    }

    public void LIZ(View view) {
        ImageView imageView;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ajm);
        } else {
            imageView = null;
        }
        this.LIZ = imageView;
        Intrinsics.checkNotNull(imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS41S0200000_29(this.LJ, this, 10));
        LIZIZ();
        C1362970lSm.LIZIZ(this.LIZ);
        C05U6.LIZ(this.LIZ);
    }
}
