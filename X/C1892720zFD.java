package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeHierarchy;
import com.facebook.drawee.view.DraweeHolder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imagepipeline.request.Postprocessor;

/* renamed from: X.0zFD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892720zFD {
    public final Context LIZ;
    public DraweeHolder<DraweeHierarchy> LIZJ;
    public Postprocessor LIZLLL;
    public Uri LJ;
    public ImageRequest.RequestLevel LJFF;
    public Drawable LJIIIIZZ;
    public ScalingUtils.ScaleType LJIIIZ;
    public ScalingUtils.ScaleType LJIIJ;
    public ScalingUtils.ScaleType LJIIJJI;
    public final ScalingUtils.ScaleType LJIIL;
    public ScalingUtils.ScaleType LJIILIIL;
    public RoundingParams LJIILJJIL;
    public boolean LJIILL;
    public ImageRequestBuilder LJIILLIIL;
    public ViewOnAttachStateChangeListenerC1892740zFF LIZIZ = null;
    public final int LJI = 300;
    public Drawable LJII = null;

    public C1892720zFD(Context context) {
        this.LIZ = context.getApplicationContext();
        ScalingUtils.ScaleType scaleType = ScalingUtils.ScaleType.FIT_CENTER;
        this.LJIIIZ = scaleType;
        this.LJIIJ = scaleType;
        this.LJIIIIZZ = null;
        this.LJIIJJI = scaleType;
        this.LJIIL = scaleType;
        this.LJIILIIL = scaleType;
        this.LJIILJJIL = null;
        this.LJIILL = false;
        this.LIZLLL = null;
        this.LIZJ = null;
        this.LJFF = null;
    }

    public static ScalingUtils.ScaleType LIZ(ImageView.ScaleType scaleType, ScalingUtils.ScaleType scaleType2) {
        switch (C846080X0x.LIZ[scaleType.ordinal()]) {
            case 1:
                return ScalingUtils.ScaleType.CENTER;
            case 2:
                return ScalingUtils.ScaleType.CENTER_CROP;
            case 3:
                return ScalingUtils.ScaleType.CENTER_INSIDE;
            case 4:
                return ScalingUtils.ScaleType.FIT_CENTER;
            case 5:
                return ScalingUtils.ScaleType.FIT_START;
            case 6:
                return ScalingUtils.ScaleType.FIT_END;
            case 7:
                return ScalingUtils.ScaleType.FIT_XY;
            case 8:
                return ScalingUtils.ScaleType.FOCUS_CROP;
            default:
                return scaleType2;
        }
    }
}
