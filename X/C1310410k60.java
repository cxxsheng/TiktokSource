package X;

import android.graphics.Bitmap;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.BitmapUtilKt;

/* renamed from: X.0k60, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310410k60 {
    public static Bitmap LIZIZ(ViewGroup viewGroup) {
        Bitmap bitmapLIZIZ;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof TextureView) {
                    return BitmapUtilKt.LIZ((TextureView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Bitmap.Config.RGB_565);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof SurfaceView) {
                    return BitmapUtilKt.getConfigBitmap((SurfaceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Bitmap.Config.ARGB_8888);
                }
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) && (bitmapLIZIZ = LIZIZ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) != null) {
                    return bitmapLIZIZ;
                }
            }
            return null;
        }
        return null;
    }

    public static String LIZJ(Aweme aweme) {
        if (aweme != null) {
            User author = aweme.getAuthor();
            if (author != null && author.getAuthorSourceType() == 2) {
                Video video = aweme.getVideo();
                if (video != null) {
                    return video.getVideoId();
                }
                return null;
            }
            return aweme.getAid();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1309880k59 LIZ(X.InterfaceC1308480k2t r14, com.ss.android.ugc.aweme.feed.model.Aweme r15, boolean r16, android.graphics.Bitmap r17) {
        /*
            r3 = 0
            r4 = r14
            if (r4 != 0) goto L5
            return r3
        L5:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r1 = r4.LLIIJLIL()
            if (r1 != 0) goto Lc
            return r3
        Lc:
            long r9 = r4.getCurPosition()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r1.getVideoInfoProvider()
            long r11 = r0.getDuration()
            r0 = 1120403456(0x42c80000, float:100.0)
            float r13 = (float) r9
            float r13 = r13 * r0
            float r0 = (float) r11
            float r13 = r13 / r0
            r5 = r15
            if (r5 == 0) goto La7
            int r14 = r5.photosCurPos
        L23:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState r0 = r1.getPlayState()
            boolean r7 = r0.isPlaying()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState r0 = r1.getPlayState()
            boolean r8 = r0.isLoading()
            r2 = 2
            r1 = 1
            if (r5 == 0) goto L8e
            com.ss.android.ugc.aweme.profile.model.User r0 = r5.getAuthor()
            if (r0 == 0) goto L8e
            int r0 = r0.getAuthorSourceType()
            if (r0 != r2) goto L8e
            int r0 = r5.teenItemSourceType
            if (r0 != r2) goto L77
            com.ss.android.ugc.aweme.feed.model.Video r0 = r5.getVideo()
            if (r0 == 0) goto L77
            boolean r0 = r0.hasValidDash()
            if (r0 != r1) goto L77
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r4.LLIIJLIL()
            if (r0 == 0) goto Laa
            X.0k5T r0 = r0.getLegacy()
            if (r0 == 0) goto Laa
            X.0k8Z r0 = (X.C1312000k8Z) r0
            com.ss.android.ugc.aweme.video.simplayer.SimPlayer r0 = r0.LIZ
            X.13R3 r0 = r0.LJI
            if (r0 == 0) goto Laa
            java.lang.String r6 = r0.getVideoId()
        L6b:
            if (r6 == 0) goto Laa
            X.0k59 r3 = new X.0k59
            r15 = r17
            r16 = r16
            r3.<init>(r4, r5, r6, r7, r8, r9, r11, r13, r14, r15, r16)
            return r3
        L77:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r4.LLIIJLIL()
            if (r0 == 0) goto Laa
            X.0k5T r0 = r0.getLegacy()
            if (r0 == 0) goto Laa
            X.0k8Z r0 = (X.C1312000k8Z) r0
            com.ss.android.ugc.aweme.video.simplayer.SimPlayer r0 = r0.LIZ
            com.ss.android.ugc.playerkit.model.DashPlayInfo r0 = r0.LJFF
            if (r0 == 0) goto Laa
            java.lang.String r6 = r0.LJ
            goto L6b
        L8e:
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r4.LLIIJLIL()
            if (r0 == 0) goto Laa
            X.0k5T r0 = r0.getLegacy()
            if (r0 == 0) goto Laa
            X.0k8Z r0 = (X.C1312000k8Z) r0
            com.ss.android.ugc.aweme.video.simplayer.SimPlayer r0 = r0.LIZ
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r0 = r0.LIZLLL
            if (r0 == 0) goto Laa
            java.lang.String r6 = r0.getSourceId()
            goto L6b
        La7:
            r14 = 0
            goto L23
        Laa:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1310410k60.LIZ(X.0k2t, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, android.graphics.Bitmap):X.0k59");
    }
}
