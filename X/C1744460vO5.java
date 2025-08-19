package X;

import Y.ACallableS109S0200000_12;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEditSaveOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vO5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744460vO5 implements InterfaceC1745130vPA {
    public final /* synthetic */ boolean LIZ;

    public C1744460vO5(boolean z) {
        this.LIZ = z;
    }

    @Override // X.InterfaceC1745130vPA
    public final void LIZ(C1744610vOK uploadContext) {
        boolean z;
        C515750K4k c515750K4k;
        VideoParam videoParam;
        String videoPath;
        C1744520vOB c1744520vOB;
        C1744490vO8 c1744490vO8;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        IMLog2.LJIIJ(iMModuleTag, "setMediaProcessCallback beforeMediaUpload", null);
        C1744450vO4 c1744450vO4 = C1744450vO4.LJFF;
        boolean z2 = this.LIZ;
        c1744450vO4.getClass();
        C1744480vO7 c1744480vO7 = uploadContext.LIZ;
        String str = c1744480vO7.LJ;
        if (c1744480vO7.LJFF && ImEditSaveOptExperiment.LIZ(str)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveMediaToAlbumIfNeed shootWay ");
            sb.append(str);
            sb.append(" !needSaveToAlbum ");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        C1744480vO7 c1744480vO72 = uploadContext.LIZ;
        String str2 = c1744480vO72.LJIIIZ;
        String str3 = c1744480vO72.LJIIIIZZ;
        boolean z3 = c1744480vO72.LJIIJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("saveMediaToAlbumIfNeed shootWay ");
        sb2.append(str);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("saveMediaToAlbumIfNeed uploadPath ");
        sb3.append(str3);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("saveMediaToAlbumIfNeed originPath ");
        sb4.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("saveMediaToAlbumIfNeed isVideo ");
        sb5.append(z2);
        sb5.append(" isLivePhoto ");
        sb5.append(z3);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb5), null);
        if (z3) {
            C1744480vO7 c1744480vO73 = uploadContext.LIZ;
            if ((c1744480vO73 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO73) != null && (c1744490vO8 = c1744520vOB.LJIILLIIL) != null) {
                videoParam = c1744490vO8.LJIIIIZZ;
            } else {
                videoParam = null;
            }
            String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(videoParam, 2);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("saveMediaToAlbumIfNeed livePhotoImagePath ");
            sb6.append(str2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb6), null);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("saveMediaToAlbumIfNeed livePhotoVideoPath ");
            if (videoParam != null) {
                videoPath = videoParam.getVideoPath();
            } else {
                videoPath = null;
            }
            sb7.append(videoPath);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb7), null);
            c515750K4k = new C515750K4k(null, str2, availableUploadPath, z2, true);
        } else {
            c515750K4k = new C515750K4k(str2, null, null, z2, false);
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.IM_MEDIA;
        IMLog2.LJIIJ(iMModuleTag2, "saveImMediaToAlbum start", null);
        if (!C20806016Nb.LIZIZ()) {
            IMLog2.LJIIJ(iMModuleTag2, "saveImMediaToAlbum !hasSaveMediaPermission", null);
        } else {
            Task.call(new ACallableS109S0200000_12(c515750K4k, 15), ImThreadManager.LJFF());
        }
    }
}
