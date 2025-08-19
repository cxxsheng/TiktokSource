package X;

import android.content.ContentUris;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Size;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bridge.IMusicDependService;
import com.ss.android.ugc.aweme.music.dependencies.MusicDependServiceImpl;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1DQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2259921DQt {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZIZ(String str) {
        IMusicDependService iMusicDependServiceLIZJ;
        long jLJIIJ;
        if (str == null) {
            return 0;
        }
        int[] iArr = new int[10];
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMusicDependService.class, false);
        if (serviceFromMap != null) {
            iMusicDependServiceLIZJ = (IMusicDependService) serviceFromMap;
        } else {
            iMusicDependServiceLIZJ = MusicDependServiceImpl.LIZJ();
        }
        if (iMusicDependServiceLIZJ.getAudioFileInfo(str, iArr) == 0) {
            return iArr[3];
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            jLJIIJ = -1;
        } else {
            jLJIIJ = FileMetaInfoQueryManager.LJIIJ(17, str);
        }
        return (int) jLJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0080 A[PHI: r1
      0x0080: PHI (r1v1 com.ss.android.ugc.aweme.base.model.UrlModel) = (r1v0 com.ss.android.ugc.aweme.base.model.UrlModel), (r1v5 com.ss.android.ugc.aweme.base.model.UrlModel) binds: [B:41:0x007d, B:25:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel r8) {
        /*
            r7 = 0
            if (r8 == 0) goto L26
            java.lang.String r3 = r8.getLocalPath()
        L7:
            r4 = 1
            if (r3 == 0) goto L24
            int r0 = r3.length()
            if (r0 == 0) goto L24
            r0 = 0
        L11:
            r5 = 0
            if (r0 != 0) goto L28
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r3)
            if (r0 == 0) goto L28
            long r1 = com.ss.android.ugc.tools.utils.FileUtils.LJIIJ(r3)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L28
            return r3
        L24:
            r0 = 1
            goto L11
        L26:
            r3 = r7
            goto L7
        L28:
            com.ss.android.ugc.music_legacy.MusicProviderConfig r2 = com.ss.android.ugc.music_legacy.MusicProviderConfig.getInstance()
            if (r8 == 0) goto L7c
            com.ss.android.ugc.aweme.music.model.Music r0 = r8.getMusic()
            if (r0 == 0) goto L7c
            com.ss.android.ugc.aweme.base.model.UrlModel r1 = r0.getPlayUrl()
        L38:
            com.ss.android.ugc.aweme.music.model.Music r0 = r8.getMusic()
            if (r0 == 0) goto L80
            java.lang.String r0 = r0.getMid()
        L42:
            r2.getClass()
            java.lang.String r3 = com.ss.android.ugc.music_legacy.MusicProviderConfig.LIZJ(r1, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L86
            boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r3)
            if (r0 == 0) goto L86
            long r1 = com.ss.android.ugc.tools.utils.FileUtils.LJIIJ(r3)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L86
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r1 = "music_panel_choose_music_use_local_path_check_audio_file"
            r0 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r2.getBooleanValue(r4, r1, r0, r4)
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.music.dependencies.IMusicExternalService r0 = com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt.LIZ()
            X.1DQm r0 = r0.LJ()
            if (r0 == 0) goto L82
            int r0 = r0.LJ(r3)
            if (r0 != 0) goto L82
        L7b:
            return r3
        L7c:
            r1 = r7
            if (r8 == 0) goto L80
            goto L38
        L80:
            r0 = r7
            goto L42
        L82:
            com.ss.android.ugc.tools.utils.FileUtils.LJIJI(r3)
            return r7
        L86:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2259921DQt.LIZJ(com.ss.android.ugc.aweme.music.new_model.MusicBuzModel):java.lang.String");
    }

    public static Bitmap LIZ(int i, int i2, long j, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j <= 0) {
            return null;
        }
        try {
            Uri uriWithAppendedId = ContentUris.withAppendedId(MediaStore.Audio.Albums.EXTERNAL_CONTENT_URI, j);
            Intrinsics.checkNotNullExpressionValue(uriWithAppendedId, "withAppendedId(...)");
            if (Build.VERSION.SDK_INT >= 29) {
                return context.getContentResolver().loadThumbnail(uriWithAppendedId, new Size(i, i2), null);
            }
            return MediaStore.Images.Thumbnails.getThumbnail(context.getContentResolver(), j, 1, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.uip.ut.mus62", "galbthu2id", "java/lang/Exception", ProfileManager.VERSION);
            C1DQS c1dqsLJIIJ = IMusicExternalServiceKt.LIZ().LJIIJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Local Video get Music Cover Crash, albumID:");
            sb.append(j);
            c1dqsLJIIJ.d(StringBuilderCache.release(sb));
            return null;
        }
    }
}
