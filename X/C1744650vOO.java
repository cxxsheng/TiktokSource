package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptPhotoMediaFileUploader;
import com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744650vOO extends EncryptCommonMediaFileUploader {
    public final EncryptPhotoMediaFileUploader LIZIZ = new EncryptPhotoMediaFileUploader();
    public final C1744670vOQ LIZJ = new C1744670vOQ();
    public UrlModel LIZLLL;
    public EncryptedVideoContent LJ;
    public String LJFF;
    public boolean LJI;
    public double LJII;
    public double LJIIIIZZ;

    public final void LIZLLL(C558620Lon c558620Lon, InterfaceC558370LoO interfaceC558370LoO) {
        IMModuleTag iMModuleTag = IMModuleTag.NEW_IM_MEDIA_SEND;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePhotoMediaFileUploader callbackWhenError ");
        sb.append(c558620Lon);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (!this.LJI && (interfaceC558370LoO instanceof InterfaceC1745060vP3) && interfaceC558370LoO != null) {
            interfaceC558370LoO.LIZJ(c558620Lon);
        }
        this.LJI = true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader
    public final void LIZIZ(C1744610vOK uploadContext, InterfaceC558370LoO uploadCallback) {
        C1744520vOB c1744520vOB;
        C1744490vO8 c1744490vO8;
        VideoParam videoParam;
        int height;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        IMLog.i("livePhoto/upload, doUploadFile");
        this.LIZIZ.LIZIZ(uploadContext, new C1744880vOl(this, uploadCallback));
        C1744480vO7 c1744480vO7 = uploadContext.LIZ;
        if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO7) != null && (c1744490vO8 = c1744520vOB.LJIILLIIL) != null && (videoParam = c1744490vO8.LJIIIIZZ) != null) {
            C1744520vOB c1744520vOB2 = new C1744520vOB();
            c1744520vOB2.LJIILL = StoryVideoContent.Companion.obtain(videoParam);
            c1744520vOB2.LJIIIZ = MediaHelper.INSTANCE.getAvailableUploadPath(videoParam, 2);
            c1744520vOB2.LJIILIIL = UGCMonitor.TYPE_VIDEO;
            c1744520vOB2.LJII = videoParam.getCheckPic();
            c1744520vOB2.LJIIL = 2;
            C1744490vO8 c1744490vO82 = new C1744490vO8();
            c1744490vO82.LJI = true;
            PhotoParam photoParam = c1744490vO82.LJII;
            int width = 0;
            if (photoParam != null) {
                height = photoParam.getHeight();
            } else {
                height = 0;
            }
            c1744490vO82.LIZLLL = height;
            PhotoParam photoParam2 = c1744490vO82.LJII;
            if (photoParam2 != null) {
                width = photoParam2.getWidth();
            }
            c1744490vO82.LIZJ = width;
            c1744520vOB2.LJIILLIIL = c1744490vO82;
            this.LIZJ.LIZIZ(new C1744610vOK(c1744520vOB2, uploadContext.LIZIZ), new C1744870vOk(this, uploadCallback));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.refactor.uploader.EncryptCommonMediaFileUploader, X.InterfaceC1745090vP6
    public final void LIZ(C1744610vOK uploadContext, InterfaceC558370LoO uploadCallback) {
        BaseContent baseContent;
        StoryPictureContent storyPictureContent;
        C1744520vOB c1744520vOB;
        C1744490vO8 c1744490vO8;
        VideoParam videoParam;
        C1744520vOB c1744520vOB2;
        Intrinsics.checkNotNullParameter(uploadContext, "uploadContext");
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        C1744480vO7 c1744480vO7 = uploadContext.LIZ;
        if ((c1744480vO7 instanceof C1744520vOB) && (c1744520vOB2 = (C1744520vOB) c1744480vO7) != null) {
            baseContent = c1744520vOB2.LJIILL;
        } else {
            baseContent = null;
        }
        if (baseContent instanceof StoryPictureContent) {
            storyPictureContent = (StoryPictureContent) baseContent;
        } else {
            storyPictureContent = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhoto/upload, LivePhotoMediaFileUploader uploadFile, content = ");
        sb.append(storyPictureContent);
        IMLog.i(StringBuilderCache.release(sb));
        if (storyPictureContent != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("livePhoto/upload, LivePhotoMediaFileUploader uploadFile, livePhotoVideo = ");
            sb2.append(storyPictureContent.getLivePhotoVideo());
            sb2.append(",  url = ");
            sb2.append(storyPictureContent.getUrl());
            IMLog.i(StringBuilderCache.release(sb2));
            if (storyPictureContent.getLivePhotoVideo() != null && storyPictureContent.getUrl() != null) {
                LJ(uploadCallback, storyPictureContent.getUrl(), storyPictureContent.getLivePhotoVideo());
                return;
            }
        }
        C1744480vO7 c1744480vO72 = uploadContext.LIZ;
        if ((c1744480vO72 instanceof C1744520vOB) && (c1744520vOB = (C1744520vOB) c1744480vO72) != null && (c1744490vO8 = c1744520vOB.LJIILLIIL) != null && (videoParam = c1744490vO8.LJIIIIZZ) != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("livePhoto/upload, LivePhotoMediaFileUploader uploadFile origin=");
            sb3.append(uploadContext.LIZ.LJIIIZ);
            sb3.append(" video=");
            sb3.append(videoParam.getVideoPath());
            IMLog.i(StringBuilderCache.release(sb3));
            if (IMExtensionsKt.isNonNullOrEmpty(uploadContext.LIZ.LJIIIZ) && IMExtensionsKt.isNonNullOrEmpty(videoParam.getVideoPath())) {
                IMLog.i("livePhoto/upload, LivePhotoMediaFileUploader not compile");
                LIZJ(uploadContext, uploadCallback);
            } else {
                IMLog.i("livePhoto/upload, LivePhotoMediaFileUploader compile not reach here");
                uploadCallback.LIZJ(null);
            }
        }
    }

    public final void LJ(InterfaceC558370LoO interfaceC558370LoO, UrlModel urlModel, EncryptedVideoContent encryptedVideoContent) {
        EncryptedVideoContent encryptedVideoContent2;
        InterfaceC1745060vP3 interfaceC1745060vP3;
        if (urlModel != null) {
            this.LIZLLL = urlModel;
        }
        if (encryptedVideoContent != null) {
            this.LJ = encryptedVideoContent;
        }
        UrlModel urlModel2 = this.LIZLLL;
        if (urlModel2 != null && (encryptedVideoContent2 = this.LJ) != null && (interfaceC558370LoO instanceof InterfaceC1745060vP3) && (interfaceC1745060vP3 = (InterfaceC1745060vP3) interfaceC558370LoO) != null) {
            interfaceC1745060vP3.LJII(this.LJFF, urlModel2, encryptedVideoContent2);
        }
    }
}
