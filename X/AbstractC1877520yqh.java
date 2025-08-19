package X;

import android.graphics.Bitmap;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1877520yqh implements InterfaceC1877530yqi {
    public InterfaceC1877530yqi LIZ;

    @Override // X.InterfaceC1877540yqj
    public final List<Bitmap> LIZ(CloseableAnimatedImage image, List<Bitmap> input) {
        List<Bitmap> listLIZ;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(input, "input");
        if (LIZIZ()) {
            return LIZJ(image, input);
        }
        InterfaceC1877530yqi interfaceC1877530yqi = this.LIZ;
        if (interfaceC1877530yqi == null || (listLIZ = interfaceC1877530yqi.LIZ(image, input)) == null) {
            return input;
        }
        return listLIZ;
    }
}
