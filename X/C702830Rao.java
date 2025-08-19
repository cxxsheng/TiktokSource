package X;

import com.bytedance.common.utility.Lists;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702830Rao {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final ArrayList<VideoSegment> LIZ(List<? extends MediaModel> medias) {
        Intrinsics.checkNotNullParameter(medias, "medias");
        return LIZIZ(medias, false, null, false, 14);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment LIZJ(com.ss.android.ugc.aweme.mediachoose.helper.MediaModel r6, java.util.Map r7) {
        /*
            com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment r5 = new com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment
            r5.<init>(r6)
            java.lang.String r0 = r6.getFileLocalUriPath()
            java.lang.Object r0 = r7.get(r0)
            if (r0 == 0) goto L54
            java.lang.String r0 = r6.getFileLocalUriPath()
            java.lang.Object r6 = r7.get(r0)
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r6 = (com.ss.android.vesdk.VEUtils.VEVideoFileInfo) r6
            if (r6 == 0) goto L53
            int r0 = r6.rotation
            int r0 = r0 % 180
            if (r0 == 0) goto L29
            int r1 = r6.height
            int r0 = r6.width
            r6.height = r0
            r6.width = r1
        L29:
            int r0 = r6.width
            r5.g = r0
            int r0 = r6.height
            r5.h = r0
            int r0 = r6.duration
            long r0 = (long) r0
            r5.c = r0
            long r3 = r5.LJ()
            long r1 = r5.c
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L43
            r5.LJIIJ(r1)
        L43:
            int r0 = r6.fps
            r5.f12382t = r0
            int r0 = r6.bitrate
            r5.u = r0
            int r0 = r6.keyFrameCount
            r5.v = r0
            int r0 = r6.codec
            r5.w = r0
        L53:
            return r5
        L54:
            java.lang.String r1 = r6.getFileLocalUriPath()
            java.lang.String r0 = "getFileLocalUriPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.ss.android.vesdk.VEUtils$VEVideoFileInfo r6 = X.C532680Ko3.LIZ(r1)
            if (r6 == 0) goto L53
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C702830Rao.LIZJ(com.ss.android.ugc.aweme.mediachoose.helper.MediaModel, java.util.Map):com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment");
    }

    public static ArrayList LIZIZ(List medias, boolean z, Map videoInfoCache, boolean z2, int i) {
        VideoSegment videoSegment;
        int i2 = 0;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            videoInfoCache = MapsKt__MapsKt.emptyMap();
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(medias, "medias");
        Intrinsics.checkNotNullParameter(videoInfoCache, "videoInfoCache");
        ArrayList arrayList = new ArrayList();
        if (Lists.notEmpty(medias)) {
            if (medias.size() == 1) {
                if (!z && !FileAdapterUtils.LJIJI((MediaModel) medias.get(0))) {
                    arrayList.add(LIZJ((MediaModel) medias.get(0), videoInfoCache));
                } else {
                    arrayList.add(new VideoSegment((MediaModel) medias.get(0)));
                    return arrayList;
                }
            } else {
                Iterator it = medias.iterator();
                while (it.hasNext()) {
                    int i3 = i2 + 1;
                    MediaModel mediaModel = (MediaModel) it.next();
                    if (z2 && videoInfoCache.get(mediaModel.getFileLocalUriPath()) != null) {
                        videoSegment = LIZJ(mediaModel, videoInfoCache);
                    } else {
                        videoSegment = new VideoSegment(mediaModel);
                    }
                    videoSegment.a = i2;
                    arrayList.add(videoSegment);
                    i2 = i3;
                }
            }
        }
        return arrayList;
    }
}
