package Y;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import io.reactivex.functions.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AFunctionS450S0100000_17 implements Function {
    public final int $t;
    public Object l0;

    public static final /* synthetic */ Object apply$0(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$1(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$10(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$3(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$4(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$5(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$6(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    public static final /* synthetic */ Object apply$9(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((Function1) aFunctionS450S0100000_17.l0).invoke(obj);
    }

    @Override // io.reactivex.functions.Function
    public final /* synthetic */ Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            case 2:
                return apply$2(this, obj);
            case 3:
                return apply$3(this, obj);
            case 4:
                return apply$4(this, obj);
            case 5:
                return apply$5(this, obj);
            case 6:
                return apply$6(this, obj);
            case 7:
                return apply$7(this, obj);
            case 8:
                return apply$8(this, obj);
            case 9:
                return apply$9(this, obj);
            case 10:
                return apply$10(this, obj);
            default:
                return null;
        }
    }

    public AFunctionS450S0100000_17(Function1 function, int i) {
        this.$t = i;
        Intrinsics.checkNotNullParameter(function, "function");
        this.l0 = function;
    }

    public AFunctionS450S0100000_17(VideoPublishEditModel videoPublishEditModel, int i) {
        this.$t = i;
        if (2 - i != 0) {
            this.l0 = videoPublishEditModel;
        } else {
            this.l0 = videoPublishEditModel;
        }
    }

    public static final Object apply$2(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        return ((VideoPublishEditModel) aFunctionS450S0100000_17.l0).getCoverPublishModel().getEffectTextModel().mergeCoverText((Bitmap) obj);
    }

    public static final Object apply$8(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return ((VideoPublishEditModel) aFunctionS450S0100000_17.l0).getCoverPublishModel().getEffectTextModel().mergeCoverText(bitmap);
    }

    public static final Object apply$7(AFunctionS450S0100000_17 aFunctionS450S0100000_17, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aFunctionS450S0100000_17.l0;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width != 0 && videoPublishEditModel.videoWidth() != 0) {
            int iVideoHeight = (videoPublishEditModel.videoHeight() * width) / videoPublishEditModel.videoWidth();
            int height2 = (int) ((bitmap.getHeight() - iVideoHeight) / 2.0f);
            if (height2 + iVideoHeight <= height) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, height2, width, iVideoHeight);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                return videoPublishEditModel.getCoverPublishModel().getEffectTextModel().mergeCoverText(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            }
            return bitmap;
        }
        return bitmap;
    }
}
