package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.MultimediaSendLogger;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744670vOQ extends EncryptCommonMediaFileUploader {
    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader
    public final void LIZIZ(C1744610vOK uploadContext, InterfaceC558370LoO uploadCallback) {
        C1744520vOB c1744520vOB;
        StoryVideoContent storyVideoContent;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        IMLog2.LJIIJ(iMModuleTag, "EncryptVideoFileUploader uploadFile start ", null);
        C1744480vO7 c1744480vO7 = uploadContext.LIZ;
        if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO7) != null) {
            BaseContent baseContent = c1744520vOB.LJIILL;
            if (baseContent instanceof StoryVideoContent) {
                storyVideoContent = (StoryVideoContent) baseContent;
            } else {
                storyVideoContent = null;
            }
            String str = c1744480vO7.LJII;
            C1744490vO8 c1744490vO8 = ((C1744520vOB) c1744480vO7).LJIILLIIL;
            boolean z3 = false;
            if (c1744490vO8 != null) {
                z = c1744490vO8.LJ;
            } else {
                z = false;
            }
            String str2 = c1744480vO7.LJIIIZ;
            if (!C1900090zR6.LIZ(str2)) {
                if (uploadCallback instanceof InterfaceC579730Mhk) {
                    C558610Lom c558610Lom = new C558610Lom(1);
                    c558610Lom.LIZ(-7L);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("originPath checkFileExists! ");
                    sb.append(str2);
                    String strRelease = StringBuilderCache.release(sb);
                    C558620Lon c558620Lon = c558610Lom.LIZ;
                    c558620Lon.LIZJ = strRelease;
                    c558620Lon.LIZLLL = "EncryptVideoFileUploader-uploadFile";
                    uploadCallback.LIZJ(c558620Lon);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EncryptVideoFileUploader no file ");
                sb2.append(str2);
                C559630LqQ.LJFF(StringBuilderCache.release(sb2), false, false, false, 14);
                return;
            }
            if (!C1900090zR6.LIZ(str)) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("EncryptVideoFileUploader !checkFileExists checkPath ");
                sb3.append(str);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("EncryptVideoFileUploader compileVideoAndUpload originPath ");
                sb4.append(str2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
                Intrinsics.checkNotNull(str2);
                C1744490vO8 c1744490vO82 = c1744520vOB.LJIILLIIL;
                if (c1744490vO82 != null) {
                    z3 = c1744490vO82.LJI;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("EncryptVideoFileUploader compileVideoAndUpload rawVideoPath=");
                sb5.append(str2);
                sb5.append(" isNewEncrypt ");
                sb5.append(z3);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb5), null);
                c1744520vOB.LJI = System.currentTimeMillis();
                C21446018pb c21446018pb = C21446018pb.LIZ;
                Intrinsics.checkNotNull(storyVideoContent);
                Intrinsics.checkNotNull(uploadCallback, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.IVideoUploadCallback");
                c21446018pb.LIZ(str2, storyVideoContent, z3, (InterfaceC21446318pe) uploadCallback);
                return;
            }
            MultimediaSendLogger multimediaSendLogger = MultimediaSendLogger.LIZ;
            C1744590vOI c1744590vOI = new C1744590vOI(uploadContext);
            multimediaSendLogger.getClass();
            MultimediaSendLogger.LIZJ(c1744590vOI);
            if (C1900090zR6.LIZ(str) && C1900090zR6.LIZ(str2)) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("EncryptVideoFileUploader doRealUpload checkPath ");
                sb6.append(str);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb6), null);
                c1744520vOB.LJI = System.currentTimeMillis();
                C1744490vO8 c1744490vO83 = c1744520vOB.LJIILLIIL;
                if (c1744490vO83 != null) {
                    z2 = c1744490vO83.LJI;
                } else {
                    z2 = false;
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("EncryptVideoFileUploader originPath ");
                sb7.append(str2);
                sb7.append(" isNewEncrypt ");
                sb7.append(z2);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb7), null);
                C21446018pb c21446018pb2 = C21446018pb.LIZ;
                Intrinsics.checkNotNull(str);
                Intrinsics.checkNotNull(str2);
                Intrinsics.checkNotNull(uploadCallback, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.IVideoUploadCallback");
                c21446018pb2.LIZJ(str, str2, str2, z2, z, (InterfaceC21446318pe) uploadCallback);
                return;
            }
            C559630LqQ.LJFF("EncryptVideoFileUploader doRealUpload check checkPath and originPath", false, false, false, 14);
        }
    }
}
