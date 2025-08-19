package X;

import android.graphics.Bitmap;
import android.view.View;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1177670gdu extends C1177600gdn {
    public final SmartImageView LJI;

    @Override // X.C1177600gdn, X.InterfaceC1177850geC
    public final View getTargetView() {
        return this.LJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1177670gdu(SmartImageView targetView) {
        super(targetView);
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        this.LJI = targetView;
        LIZLLL(this, null, 6);
    }

    public static void LIZLLL(C1177670gdu c1177670gdu, UrlModel urlModel, int i) {
        boolean z;
        boolean z2 = true;
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) == 0) {
            z2 = false;
        }
        c1177670gdu.getClass();
        if (urlModel != null) {
            if (z2) {
                c1177670gdu.LJI.setVisibility(0);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            String urlKey = urlModel.getUrlKey();
            if (urlKey == null) {
                urlKey = "SmartImageScrollHolder";
            }
            lightenImageRequestBuilderLoad.callerId(urlKey);
            lightenImageRequestBuilderLoad.into(c1177670gdu.LJI);
            if (z) {
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            }
            lightenImageRequestBuilderLoad.display();
            return;
        }
        c1177670gdu.LJI.setImageDrawable(null);
        if (!z2) {
            return;
        }
        c1177670gdu.LJI.setVisibility(4);
    }
}
