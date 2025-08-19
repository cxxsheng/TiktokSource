package X;

import android.graphics.drawable.ColorDrawable;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;

/* renamed from: X.0k6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310760k6Z {
    public static void LIZ(SmartImageView smartImageView, UrlModel urlModel) {
        if (smartImageView == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        int[] iArrLIZ = C10K4.LIZ(CameraPositionSearchWaitTime.DEFAULT);
        if (iArrLIZ != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArrLIZ);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.callerId("AwemeViewHolder");
            lightenImageRequestBuilderLoad.LJIIZILJ = new ColorDrawable(UiExtKt.LJII(R.color.__res_0x7f060040));
            lightenImageRequestBuilderLoad.LJIJJ = new ColorDrawable(UiExtKt.LJII(R.color.__res_0x7f060040));
            lightenImageRequestBuilderLoad.display();
        }
    }
}
