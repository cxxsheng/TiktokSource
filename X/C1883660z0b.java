package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;

/* renamed from: X.0z0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883660z0b {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(UrlModel urlModel, RemoteImageView remoteImageView) {
        if (remoteImageView != null && urlModel != null) {
            if (!CollectionUtils.isEmpty(urlModel.getUrlList())) {
                C1883630z0Y c1883630z0Y = new C1883670z0c(remoteImageView).LIZ;
                c1883630z0Y.LIZIZ = urlModel;
                C1883620z0X.LIZLLL(c1883630z0Y);
            } else {
                if (TextUtils.isEmpty(urlModel.getUri())) {
                    return;
                }
                C1883670z0c c1883670z0c = new C1883670z0c(remoteImageView);
                c1883670z0c.LIZ.LJI = Bitmap.Config.ARGB_8888;
                String uri = urlModel.getUri();
                C1883630z0Y c1883630z0Y2 = c1883670z0c.LIZ;
                c1883630z0Y2.LIZJ = uri;
                C1883620z0X.LIZLLL(c1883630z0Y2);
            }
        }
    }
}
