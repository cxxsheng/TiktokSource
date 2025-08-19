package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoadListener;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.imagepipeline.request.Postprocessor;

/* renamed from: X.0B3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C286290B3w {
    public final IImageModel LIZ;
    public Postprocessor LIZLLL;
    public ImageLoadListener LJ;
    public boolean LJFF;
    public int LIZIZ = -1;
    public int LIZJ = -1;
    public boolean LJI = new SettingKey<Boolean>() { // from class: X.0B3x
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue().booleanValue();

    public C286290B3w(IImageModel iImageModel) {
        this.LIZ = iImageModel;
    }

    public final void LIZ(HSImageView hSImageView) {
        ImageLoader.LJIIL(hSImageView, this.LIZ, null, 300, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, true);
    }
}
