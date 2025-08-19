package X;

import com.facebook.common.logging.FLog;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0z2b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1884900z2b implements ImageOriginListener {
    public final List<ImageOriginListener> LIZ;

    public C1884900z2b(ImageOriginListener... imageOriginListenerArr) {
        ArrayList arrayList = new ArrayList(imageOriginListenerArr.length);
        this.LIZ = arrayList;
        Collections.addAll(arrayList, imageOriginListenerArr);
    }

    public final synchronized void LIZ(ImageOriginListener imageOriginListener) {
        ((ArrayList) this.LIZ).add(imageOriginListener);
    }

    public final synchronized void LIZIZ(C1884940z2f c1884940z2f) {
        ((ArrayList) this.LIZ).remove(c1884940z2f);
    }

    @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
    public final synchronized void onImageLoaded(String str, int i, boolean z) {
        int size = ((ArrayList) this.LIZ).size();
        for (int i2 = 0; i2 < size; i2++) {
            ImageOriginListener imageOriginListener = (ImageOriginListener) ((ArrayList) this.LIZ).get(i2);
            if (imageOriginListener != null) {
                try {
                    imageOriginListener.onImageLoaded(str, i, z);
                } catch (Exception e) {
                    FLog.e("ForwardingImageOriginListener", "InternalListener exception in onImageLoaded", e);
                }
            }
        }
    }
}
