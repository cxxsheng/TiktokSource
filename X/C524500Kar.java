package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ShareToDailyChannel;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;

/* renamed from: X.0Kar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C524500Kar {
    public final Context LIZ;
    public final LiveSharePackage LIZIZ;
    public final ShareToDailyChannel LIZJ;

    public static final void LIZ(final CancellableContinuation cancellableContinuation, C524500Kar c524500Kar) {
        Object objFirstOrNull;
        ShareParams shareParams;
        IImageModel cover;
        List<String> urls;
        LiveSharePackage liveSharePackage = c524500Kar.LIZIZ;
        if (liveSharePackage != null && (shareParams = liveSharePackage.a) != null && (cover = shareParams.getCover()) != null && (urls = cover.getUrls()) != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls);
        } else {
            objFirstOrNull = null;
        }
        Lighten.load(objFirstOrNull).loadBitmap(new ImageLoadListener() { // from class: X.08wV
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onProgress(float f) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCanceled() {
                CancellableContinuation<Bitmap> cancellableContinuation2 = cancellableContinuation;
                Result.m1866constructorimpl(null);
                cancellableContinuation2.resumeWith(null);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                C1275970jCS.LIZ(bitmap);
                CancellableContinuation<Bitmap> cancellableContinuation2 = cancellableContinuation;
                Result.m1866constructorimpl(bitmap);
                cancellableContinuation2.resumeWith(bitmap);
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
                CancellableContinuation<Bitmap> cancellableContinuation2 = cancellableContinuation;
                Result.m1866constructorimpl(null);
                cancellableContinuation2.resumeWith(null);
            }
        });
    }

    public C524500Kar(Context context, LiveSharePackage liveSharePackage, ShareToDailyChannel shareChannel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shareChannel, "shareChannel");
        this.LIZ = context;
        this.LIZIZ = liveSharePackage;
        this.LIZJ = shareChannel;
    }
}
