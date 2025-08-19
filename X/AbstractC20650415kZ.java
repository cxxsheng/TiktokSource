package X;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15kZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20650415kZ {
    public Bitmap LIZ(ShareQrcodeConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return null;
    }

    public abstract ViewGroup LIZIZ(ShareQrcodeConfig shareQrcodeConfig);

    public abstract ViewGroup LIZJ(ShareQrcodeConfig shareQrcodeConfig);

    public abstract void LJ(ShareQrcodeConfig shareQrcodeConfig);

    public ViewGroup LIZLLL(ShareQrcodeConfig config, String viewType) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return LIZJ(config);
    }
}
