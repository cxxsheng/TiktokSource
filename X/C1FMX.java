package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import java.lang.ref.SoftReference;

/* renamed from: X.1FMX, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FMX extends QViewModel {
    public boolean a;
    public VideoItemParams b;
    public SoftReference<Bitmap> c;

    public final FeedParam Yk1() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null) {
            return interfaceC1659530tB6.getParamP();
        }
        return null;
    }

    public final Aweme getAweme() {
        VideoItemParams videoItemParams = this.b;
        if (videoItemParams != null) {
            return videoItemParams.getAweme();
        }
        return null;
    }

    public final void Zk1() {
        Bitmap bitmap;
        SoftReference<Bitmap> softReference = this.c;
        if (softReference != null && (bitmap = softReference.get()) != null && !bitmap.isRecycled()) {
            bitmap.recycle();
        }
        SoftReference<Bitmap> softReference2 = this.c;
        if (softReference2 != null) {
            softReference2.clear();
        }
    }
}
