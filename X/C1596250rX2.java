package X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rX2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1596250rX2 implements InterfaceC1596400rXH {
    @Override // X.InterfaceC1596400rXH
    public final boolean LIZJ(ITextPieceImage image) {
        Intrinsics.checkNotNullParameter(image, "image");
        if (image.getResourceType() == ITextPieceImage.ResourceType.NetWork) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1596400rXH
    public final Drawable LIZ(ITextPieceImage image, float f) {
        Intrinsics.checkNotNullParameter(image, "image");
        String strLJJL = ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJL(image.getImageModel());
        if (TextUtils.isEmpty(strLJJL)) {
            return null;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJJL);
        if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile == null) {
            C1591440rPH.LIZJ("NetWorkNormalImageLoader", image.getImageModel(), null);
            return null;
        }
        if (image.getScaleType() == ITextPieceImage.ScaleType.FIT_Y && bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight() > 0) {
            image.setWidth((int) ((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth() / bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight()) * image.getHeight()));
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, image.getWidth(), image.getHeight(), false);
        }
        return LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, image, f);
    }

    @Override // X.InterfaceC1596400rXH
    public final void LIZIZ(final ITextPieceImage image, final float f, final Function1<? super Drawable, Unit> callback) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final IImageModel imageModel = image.getImageModel();
        if (imageModel != null && imageModel.getUrls() != null && !imageModel.getUrls().isEmpty()) {
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(imageModel, new InterfaceC915670ZpK() { // from class: X.0rX9
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    if (bitmap == null) {
                        this.LIZ.getClass();
                        C1591440rPH.LIZJ("NetWorkNormalImageLoader", imageModel, null);
                        callback.invoke(null);
                        return;
                    }
                    Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
                    if (bitmapCopy == null) {
                        this.LIZ.getClass();
                        C1591440rPH.LIZJ("NetWorkNormalImageLoader", imageModel, null);
                        callback.invoke(null);
                        return;
                    }
                    if (image.getScaleType() == ITextPieceImage.ScaleType.FIT_Y && bitmap.getHeight() > 0) {
                        image.setWidth((int) ((bitmap.getWidth() / bitmap.getHeight()) * image.getHeight()));
                    }
                    C1596250rX2 c1596250rX2 = this.LIZ;
                    ITextPieceImage iTextPieceImage = image;
                    float f2 = f;
                    c1596250rX2.getClass();
                    callback.invoke(C1596250rX2.LIZLLL(bitmapCopy, iTextPieceImage, f2));
                }
            });
        } else {
            C1591440rPH.LIZLLL(imageModel, "NetWorkNormalImageLoader");
            callback.invoke(null);
        }
    }

    public static Drawable LIZLLL(Bitmap bitmap, ITextPieceImage iTextPieceImage, float f) {
        int width;
        int height;
        if (bitmap == null) {
            return null;
        }
        if (iTextPieceImage.getWidth() > 0) {
            width = iTextPieceImage.getWidth();
        } else if (iTextPieceImage.getScaleX() > 0.0f) {
            width = (int) (bitmap.getWidth() * iTextPieceImage.getScaleX());
        } else {
            int height2 = bitmap.getHeight();
            C1596230rX0.LIZIZ.getClass();
            int i = C1596230rX0.LIZJ;
            if (height2 > i) {
                width = (i * bitmap.getWidth()) / bitmap.getHeight();
            } else {
                width = bitmap.getWidth();
            }
        }
        if (iTextPieceImage.getHeight() > 0) {
            height = iTextPieceImage.getHeight();
        } else if (iTextPieceImage.getScaleY() > 0.0f) {
            height = (int) (bitmap.getHeight() * iTextPieceImage.getScaleY());
        } else {
            int height3 = bitmap.getHeight();
            C1596230rX0.LIZIZ.getClass();
            height = C1596230rX0.LIZJ;
            if (height3 <= height) {
                height = bitmap.getHeight();
            }
        }
        int iLIZ = (int) C1589320rLr.LIZ(width, f);
        int iLIZ2 = (int) C1589320rLr.LIZ(height, f);
        BitmapDrawable bitmapDrawable = new BitmapDrawable(C1621630sBy.LJIJI(), bitmap);
        bitmapDrawable.setBounds(0, 0, iLIZ, iLIZ2);
        return bitmapDrawable;
    }
}
