package X;

import com.bytedance.lighten.core.Lighten;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.experiment.FirstVideoUseJpegOpt;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tKD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665180tKD {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:57:0x00aa A[PHI: r0
      0x00aa: PHI (r0v19 com.ss.android.ugc.aweme.base.model.UrlModel) = (r0v15 com.ss.android.ugc.aweme.base.model.UrlModel), (r0v25 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:52:0x009b, B:31:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r9) {
        /*
            r1 = 1
            if (r9 == 0) goto Lb1
            boolean r0 = r9.isCopyRightLongVideo()
            if (r0 != r1) goto Lb1
            r0 = 1
        La:
            java.lang.String r6 = "cover"
            r5 = 0
            if (r0 == 0) goto Lb4
            com.ss.android.ugc.aweme.feed.model.Video r0 = r9.getVideo()
            if (r0 == 0) goto Lae
            int r0 = r0.getHeight()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L1d:
            int r1 = X.C0G0D.LJI(r0)
            com.ss.android.ugc.aweme.feed.model.Video r0 = r9.getVideo()
            if (r0 == 0) goto Lac
            int r0 = r0.getWidth()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2f:
            int r0 = X.C0G0D.LJI(r0)
            r7 = 1
            if (r1 >= r0) goto L72
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r9.lvideoBrief
            if (r0 == 0) goto L62
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L62
            java.util.List<com.ss.ugc.aweme.LVideoCoverStruct> r0 = r0.thumbCoverList
            if (r0 == 0) goto L62
            java.util.Iterator r4 = r0.iterator()
        L47:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.ss.ugc.aweme.LVideoCoverStruct r0 = (com.ss.ugc.aweme.LVideoCoverStruct) r0
            long r1 = r0.style
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L47
        L5a:
            com.ss.ugc.aweme.LVideoCoverStruct r3 = (com.ss.ugc.aweme.LVideoCoverStruct) r3
            if (r3 == 0) goto L62
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.cover
            if (r0 != 0) goto Laa
        L62:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r9.getVideo()
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getOriginCover()
        L6c:
            LIZIZ(r5, r6)
            return
        L70:
            r3 = r5
            goto L5a
        L72:
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r9.lvideoBrief
            if (r0 == 0) goto L9d
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L9d
            java.util.List<com.ss.ugc.aweme.LVideoCoverStruct> r0 = r0.thumbCoverList
            if (r0 == 0) goto L9d
            java.util.Iterator r4 = r0.iterator()
        L82:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.ss.ugc.aweme.LVideoCoverStruct r0 = (com.ss.ugc.aweme.LVideoCoverStruct) r0
            long r1 = r0.style
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 == 0) goto L82
        L95:
            com.ss.ugc.aweme.LVideoCoverStruct r3 = (com.ss.ugc.aweme.LVideoCoverStruct) r3
            if (r3 == 0) goto L9d
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = r3.cover
            if (r0 != 0) goto Laa
        L9d:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r9.getVideo()
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getOriginCover()
            goto L6c
        La8:
            r3 = r5
            goto L95
        Laa:
            r5 = r0
            goto L6c
        Lac:
            r0 = r5
            goto L2f
        Lae:
            r0 = r5
            goto L1d
        Lb1:
            r0 = 0
            goto La
        Lb4:
            if (r9 == 0) goto Lc0
            com.ss.android.ugc.aweme.feed.model.Video r0 = r9.getVideo()
            if (r0 == 0) goto Lc0
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = r0.getOriginCover()
        Lc0:
            LIZIZ(r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1665180tKD.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    public static void LIZIZ(UrlModel urlModel, String name) {
        C2226908hE c2226908hELIZ;
        Intrinsics.checkNotNullParameter(name, "name");
        if (urlModel == null) {
            return;
        }
        if (FirstVideoUseJpegOpt.LIZ()) {
            c2226908hELIZ = C2227308hI.LIZIZ(urlModel, true);
        } else {
            c2226908hELIZ = C2227308hI.LIZ(urlModel);
        }
        Lighten.load(c2226908hELIZ).download(new AbstractC542220L8f() { // from class: X.0tPg
            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onCompleted(File file) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDownloadListener
            public final void onFailed(Throwable th) {
            }
        });
    }
}
