package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.06qC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1772906qC extends BaseControllerListener<ImageInfo> {
    public final /* synthetic */ View LIZ;
    public final /* synthetic */ Context LIZIZ;

    public C1772906qC(SmartImageView smartImageView, Context context) {
        this.LIZ = smartImageView;
        this.LIZIZ = context;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        this.LIZ.setBackground(ContextCompat.getDrawable(this.LIZIZ, R.drawable.im_session_list_play_btn_bg));
    }
}
