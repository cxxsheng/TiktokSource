package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.album.utils.AvAlbumUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0QYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC676530QYu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MyMediaModel a;

    public RunnableC676530QYu(MyMediaModel myMediaModel) {
        this.a = myMediaModel;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Integer numValueOf;
        try {
            if (!AvAlbumUtilsKt.LIZJ(this.a.getFileLocalUriPath())) {
                return;
            }
            C1879610yu4 c1879610yu4 = C1879610yu4.LIZ;
            C1879610yu4.LIZJ(this.a.isVideoType(), this.a.getWidth(), this.a.getHeight(), this.a.getFileLocalUriPath(), new BaseDataSubscriber<Void>() { // from class: X.0Qdp
                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<Void> dataSource) {
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onNewResultImpl(DataSource<Void> dataSource) {
                }
            });
            boolean zIsVideoType = this.a.isVideoType();
            Bitmap bitmapLIZIZ = C1879610yu4.LIZIZ(this.a.getWidth(), this.a.getFileLocalUriPath(), this.a.getHeight(), this.a.getRotateDegree(), zIsVideoType, this.a.getMimeType());
            if (bitmapLIZIZ == null) {
                bitmapLIZIZ = c1879610yu4.LIZ(this.a.getFileLocalUriPath());
            }
            C1868270ybm c1868270ybm = C1868270ybm.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[fetchDecodedBitmap] source:");
            sb.append(this.a.getFileLocalUriPath());
            sb.append(" size:");
            Integer numValueOf2 = null;
            if (bitmapLIZIZ == null) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(bitmapLIZIZ.getWidth());
            }
            sb.append(numValueOf);
            sb.append('*');
            if (bitmapLIZIZ != null) {
                numValueOf2 = Integer.valueOf(bitmapLIZIZ.getHeight());
            }
            sb.append(numValueOf2);
            c1868270ybm.LIZ(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ut.BitmapUtils$fetchDecodedBitmap$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            C1868270ybm.LIZJ.LJII(e);
        }
    }
}
