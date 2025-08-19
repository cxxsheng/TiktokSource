package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xto, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867490Xto {
    public static Triple LIZ(Aweme aweme) {
        Pair pairLIZIZ;
        Object objCreateFailure;
        Lazy<Double> lazy = SearchBaseVideoStaggerViewHolder.S;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!SearchIterationCodeSettings.LIZIZ("fix_stagger_dual_column_cover_ratio")) {
            pairLIZIZ = LIZJ(aweme);
        } else {
            pairLIZIZ = LIZIZ(aweme);
        }
        int iIntValue = ((Number) pairLIZIZ.getFirst()).intValue();
        int iIntValue2 = ((Number) pairLIZIZ.getSecond()).intValue();
        try {
            objCreateFailure = Float.valueOf(iIntValue2 / iIntValue);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.vie.sta6.vie.sea126", "hwrat1bvi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Float fValueOf = Float.valueOf(1.0f);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = fValueOf;
        }
        return new Triple(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Float.valueOf(((Number) objCreateFailure).floatValue()));
    }

    @JvmStatic
    public static Pair LIZIZ(Aweme aweme) {
        int iIntValue;
        int height;
        UrlModel cover;
        Integer height2;
        UrlModel cover2;
        Integer width;
        Video video = aweme.getVideo();
        int iIntValue2 = 0;
        if (video != null) {
            iIntValue = video.getWidth();
        } else {
            iIntValue = 0;
        }
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        } else {
            height = 0;
        }
        if (iIntValue == 0 || height == 0) {
            Video video3 = aweme.getVideo();
            if (video3 != null && (cover2 = video3.getCover()) != null && (width = cover2.getWidth()) != null) {
                iIntValue = width.intValue();
            } else {
                iIntValue = 0;
            }
            Video video4 = aweme.getVideo();
            if (video4 != null && (cover = video4.getCover()) != null && (height2 = cover.getHeight()) != null) {
                iIntValue2 = height2.intValue();
            }
            height = iIntValue2;
        }
        return new Pair(Integer.valueOf(iIntValue), Integer.valueOf(height));
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008d A[PHI: r1
      0x008d: PHI (r1v7 int) = (r1v6 int), (r1v9 int) binds: [B:40:0x008a, B:25:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0091  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r4) {
        /*
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            r2 = 0
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getIntelligentCover()
            if (r3 != 0) goto L21
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getResetCover()
            if (r3 != 0) goto L21
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getCover()
            if (r3 != 0) goto L21
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.base.model.UrlModel r3 = r0.getOriginCover()
        L21:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[whCoverRatio] cover w:"
            r1.append(r0)
            if (r3 == 0) goto L8f
            java.lang.Integer r0 = r3.getWidth()
        L30:
            r1.append(r0)
            java.lang.String r0 = " h:"
            r1.append(r0)
            if (r3 == 0) goto L3e
            java.lang.Integer r2 = r3.getHeight()
        L3e:
            r1.append(r2)
            r0 = 32
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 0
            if (r3 == 0) goto L64
            java.lang.Integer r0 = r3.getWidth()
            if (r0 == 0) goto L89
            int r1 = r0.intValue()
        L56:
            java.lang.Integer r0 = r3.getHeight()
            if (r0 == 0) goto L8d
            int r0 = r0.intValue()
        L60:
            if (r1 == 0) goto L64
            if (r0 != 0) goto L79
        L64:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L87
            int r1 = r0.getWidth()
        L6e:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L78
            int r2 = r0.getHeight()
        L78:
            r0 = r2
        L79:
            kotlin.Pair r2 = new kotlin.Pair
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.<init>(r1, r0)
            return r2
        L87:
            r1 = 0
            goto L6e
        L89:
            r1 = 0
            if (r3 == 0) goto L8d
            goto L56
        L8d:
            r0 = 0
            goto L60
        L8f:
            r0 = r2
            goto L30
        L91:
            r3 = r2
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C867490Xto.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):kotlin.Pair");
    }
}
