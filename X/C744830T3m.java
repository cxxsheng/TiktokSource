package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C744830T3m {
    public TextStickerEditText.FillMode LIZ = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
    public ImageView LIZIZ;
    public boolean LIZJ;
    public final /* synthetic */ BaseTextStickerInputLayoutV3 LIZLLL;

    public void LIZIZ() {
        LJFF();
        TextStickerEditText mEditText = this.LIZLLL.getMEditText();
        if (mEditText != null) {
            mEditText.LIZJ(this.LIZLLL.getMColor().LIZ, this.LIZ);
        }
    }

    public final void LIZJ() {
        TextStickerEditText.FillMode fillMode = this.LIZ;
        int i = 0;
        if (fillMode != TextStickerEditText.FillMode.MODE_TEXT_COLOR) {
            if (fillMode == TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR) {
                i = 1;
            } else if (fillMode == TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR) {
                i = 2;
            } else if (fillMode == TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR) {
                i = 3;
            } else if (fillMode == TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR) {
                i = 4;
            }
        }
        InterfaceC709600Rlj mTextStickerInputMobListener = this.LIZLLL.getMTextStickerInputMobListener();
        if (mTextStickerInputMobListener != null) {
            mTextStickerInputMobListener.LIZ(i);
        }
    }

    public void LJFF() {
        ImageView imageView = this.LIZIZ;
        if (imageView != null) {
            BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3 = this.LIZLLL;
            boolean z = baseTextStickerInputLayoutV3.q;
            int i = C740480SuR.LIZ[this.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f118ae5));
                                if (z) {
                                    imageView.setImageResource(R.drawable.__res_0x7f080668);
                                    return;
                                } else {
                                    imageView.setImageResource(R.drawable.__res_0x7f081cb5);
                                    return;
                                }
                            }
                            return;
                        }
                        imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f118af6));
                        if (z) {
                            imageView.setImageResource(R.drawable.__res_0x7f080666);
                            return;
                        } else {
                            imageView.setImageResource(R.drawable.__res_0x7f081ca6);
                            return;
                        }
                    }
                    imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f118ae6));
                    if (z) {
                        imageView.setImageResource(R.drawable.__res_0x7f080664);
                        return;
                    } else {
                        imageView.setImageResource(R.drawable.__res_0x7f081c99);
                        return;
                    }
                }
                imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f118af9));
                if (z) {
                    imageView.setImageResource(R.drawable.__res_0x7f080667);
                    return;
                } else {
                    imageView.setImageResource(R.drawable.__res_0x7f081cac);
                    return;
                }
            }
            imageView.setContentDescription(baseTextStickerInputLayoutV3.getResources().getString(R.string.__res_0x7f118ae8));
            if (z) {
                imageView.setImageResource(R.drawable.__res_0x7f080665);
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f081ca0);
            }
        }
    }

    public C744830T3m(BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3) {
        this.LIZLLL = baseTextStickerInputLayoutV3;
    }

    public void LIZLLL(TextStickerEditText.FillMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == TextStickerEditText.FillMode.MODE_TEXT_NONE) {
            mode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
        }
        this.LIZ = mode;
        LIZIZ();
    }

    public void LIZ(View view) {
        ImageView imageView;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xz1);
        } else {
            imageView = null;
        }
        this.LIZIZ = imageView;
        if (imageView != null) {
            final BaseTextStickerInputLayoutV3 baseTextStickerInputLayoutV3 = this.LIZLLL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0lQG
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View v) {
                    TextStickerEditText.FillMode fillMode;
                    Intrinsics.checkNotNullParameter(v, "v");
                    baseTextStickerInputLayoutV3.LJIJ();
                    C744830T3m c744830T3m = this;
                    int i = C740480SuR.LIZ[c744830T3m.LIZ.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    fillMode = TextStickerEditText.FillMode.MODE_TEXT_COLOR;
                                } else {
                                    fillMode = TextStickerEditText.FillMode.MODE_TEXT_ALPHA_BG_COLOR;
                                }
                            } else {
                                fillMode = TextStickerEditText.FillMode.MODE_TEXT_RECTANGLE_BG_COLOR;
                            }
                        } else {
                            fillMode = TextStickerEditText.FillMode.MODE_TEXT_BG_COLOR;
                        }
                    } else {
                        fillMode = TextStickerEditText.FillMode.MODE_TEXT_STROKE_COLOR;
                    }
                    c744830T3m.LIZ = fillMode;
                    c744830T3m.LIZIZ();
                    this.LIZJ();
                    this.LIZJ = true;
                }
            });
        }
        LJFF();
        C1362970lSm.LIZJ(this.LIZIZ);
    }

    public void LJ(C1371380lgL c1371380lgL) {
        if (c1371380lgL == null) {
            return;
        }
        if (!c1371380lgL.LIZ()) {
            ImageView imageView = this.LIZIZ;
            Intrinsics.checkNotNull(imageView);
            imageView.setAlpha(0.34f);
            ImageView imageView2 = this.LIZIZ;
            Intrinsics.checkNotNull(imageView2);
            imageView2.setClickable(false);
            ImageView imageView3 = this.LIZIZ;
            Intrinsics.checkNotNull(imageView3);
            imageView3.setTag(Boolean.FALSE);
            return;
        }
        ImageView imageView4 = this.LIZIZ;
        Intrinsics.checkNotNull(imageView4);
        imageView4.setAlpha(1.0f);
        ImageView imageView5 = this.LIZIZ;
        Intrinsics.checkNotNull(imageView5);
        imageView5.setClickable(true);
        ImageView imageView6 = this.LIZIZ;
        Intrinsics.checkNotNull(imageView6);
        imageView6.setTag(Boolean.TRUE);
    }
}
