package X;

import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.AJProducerManager;

/* renamed from: X.0wOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1783100wOP {
    public ImageReader LIZ;
    public final int LIZIZ;
    public long LIZJ;
    public ImageReader.OnImageAvailableListener LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(super.toString());
        sb.append(",pid:");
        sb.append(this.LIZJ);
        sb.append(",reader:");
        sb.append(this.LIZ);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public C1783100wOP(long j, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            this.LIZ = ImageReader.newInstance(1, 1, 35, 2, 304L);
        } else {
            this.LIZ = ImageReader.newInstance(1, 1, 35, 2);
        }
        this.LIZIZ = i;
        this.LIZJ = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new:");
        sb.append(this);
        StringBuilderCache.release(sb);
    }

    public final void LIZ(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        ImageReader imageReader = this.LIZ;
        if (imageReader != null) {
            imageReader.setOnImageAvailableListener(onImageAvailableListener, handler);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setOnImageAvailableListener:");
            sb.append(this);
            sb.append(",handler:");
            sb.append(handler);
            StringBuilderCache.release(sb);
            if (onImageAvailableListener != null) {
                AJProducerManager.LIZ(onImageAvailableListener, 2);
            } else {
                AJProducerManager.LIZ(this.LIZLLL, 1);
            }
            this.LIZLLL = onImageAvailableListener;
        }
    }
}
