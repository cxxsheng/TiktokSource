package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648650PPo {
    public static final String LIZIZ() {
        String path;
        Context contextLJI = C1621630sBy.LJI();
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(contextLJI);
        if ((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || (path = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getPath()) == null) && (path = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(contextLJI).getPath()) == null) {
            "Required value was null.".toString();
            throw new IllegalArgumentException("Required value was null.");
        }
        return path;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00a9 A[PHI: r2 r7
      0x00a9: PHI (r2v2 int) = (r2v1 int), (r2v3 int) binds: [B:16:0x0091, B:18:0x00a7] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v2 java.lang.String) binds: [B:16:0x0091, B:18:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZJ(java.lang.String r12, java.lang.String r13) {
        /*
            r7 = r12
            java.lang.String r0 = "musicId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = LIZIZ()
            r1.<init>(r0)
            java.lang.String r6 = java.io.File.separator
            r1.append(r6)
            java.lang.String r5 = "lyrics"
            r1.append(r5)
            r1.append(r6)
            r1.append(r13)
            r1.append(r6)
            java.lang.String r2 = r1.toString()
            java.lang.String r4 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r4)
            java.io.File r3 = new java.io.File
            r3.<init>(r2)
            boolean r0 = r3.exists()
            if (r0 != 0) goto L6b
            boolean r0 = r3.mkdirs()
            if (r0 == 0) goto Lc0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = LIZIZ()
            r1.<init>(r0)
            r1.append(r6)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            X.0PPn r0 = new X.0PPn
            r0.<init>()
            io.reactivex.Single r1 = io.reactivex.Single.create(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Single r1 = r1.subscribeOn(r0)
            com.bytedance.android.livesdk.user.LiveEmptyObserver r0 = new com.bytedance.android.livesdk.user.LiveEmptyObserver
            r0.<init>()
            r1.subscribe(r0)
        L6b:
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r2)
            if (r7 == 0) goto Lb8
            int r0 = r7.length()
            r9 = 0
            r4 = 1
            if (r0 <= 0) goto Lb8
            r0 = 1
            r12 = 0
            if (r0 == 0) goto Lb8
            java.lang.String r8 = "/"
            r11 = 6
            r10 = r9
            int r2 = kotlin.text.StringsKt.lastIndexOf$default(r7, r8, r9, r10, r11, r12)
            java.lang.String r1 = "substring(...)"
            if (r2 < 0) goto Lb8
            int r0 = r7.length()
            int r0 = r0 - r4
            if (r2 != r0) goto La9
            int r0 = r7.length()
            int r0 = r0 - r4
            java.lang.String r7 = r7.substring(r9, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)
            java.lang.String r8 = "/"
            r11 = 6
            r10 = r9
            int r2 = kotlin.text.StringsKt.lastIndexOf$default(r7, r8, r9, r10, r11, r12)
            if (r2 < 0) goto Lb8
        La9:
            int r0 = r7.length()
            if (r2 >= r0) goto Lb8
            int r0 = r2 + 1
            java.lang.String r13 = r7.substring(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r1)
        Lb8:
            r3.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r3)
            return r0
        Lc0:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "mkdirs return false, dir="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SpeechFileUtils"
            com.bytedance.android.live.core.log.ALogger.e(r0, r1)
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C648650PPo.LIZJ(java.lang.String, java.lang.String):java.lang.String");
    }

    public static final C652110PbC LIZ(String songUrl, String path, LyricsDisplayConfig config) {
        Intrinsics.checkNotNullParameter(songUrl, "songUrl");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(config, "config");
        String strLIZJ = C652170PbI.LIZJ(path);
        String str = "";
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        String strLIZIZ = C652170PbI.LIZIZ(path);
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        return new C652110PbC(songUrl, strLIZJ, str, config);
    }
}
