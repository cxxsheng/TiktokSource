package X;

import android.util.LruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.EncryptedVideoApiManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.BatchVideoInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.model.EncryptModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vaG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1752010vaG {
    public static final String LIZIZ(Message message) {
        return LJ(message, ".jpg");
    }

    public static final String LIZJ(Message message) {
        C1752000vaF c1752000vaFLJII;
        List<String> urlList;
        if (message == null) {
            return null;
        }
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        BaseContent baseContent = (BaseContent) contentObj;
        if (baseContent == null) {
            return null;
        }
        if (baseContent instanceof StoryPictureContent) {
            UrlModel url = ((StoryPictureContent) baseContent).getUrl("");
            if (url == null || (urlList = url.getUrlList()) == null || urlList.size() <= 0) {
                return null;
            }
            return urlList.get(0);
        }
        if (!(baseContent instanceof StoryVideoContent) || (c1752000vaFLJII = LJII(message)) == null) {
            return null;
        }
        return c1752000vaFLJII.LIZLLL();
    }

    public static final C1752000vaF LJII(Message message) {
        String tosKey;
        C1752000vaF videoPlayInfo;
        EncryptModel encryptModelLIZIZ;
        if (message != null) {
            Object contentObj = message.getContentObj();
            if ((contentObj != null || (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) && !(contentObj instanceof StoryVideoContent)) {
                contentObj = null;
            }
            StoryVideoContent storyVideoContent = (StoryVideoContent) contentObj;
            if (storyVideoContent != null) {
                String str = EncryptedVideoApiManager.LIZ;
                EncryptedVideoContent video = storyVideoContent.getVideo();
                if (video == null || (tosKey = video.getTosKey()) == null) {
                    tosKey = "";
                }
                boolean zLIZ = C015D.LIZ(Integer.valueOf(message.getMsgType()));
                IMModuleTag iMModuleTag = IMModuleTag.SAVE_VIDEO;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("EncryptedVideoApiManager getVideoUrlWithCached supportSecondTranscode ");
                sb.append(zLIZ);
                sb.append(" msgType ");
                sb.append(Integer.valueOf(message.getMsgType()));
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("EncryptedVideoApiManager tosKey is ");
                sb2.append(tosKey);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                BatchVideoInfoResponse batchVideoInfoResponse = (BatchVideoInfoResponse) ((LruCache) EncryptedVideoApiManager.LIZJ.getValue()).get(EncryptedVideoApiManager.LIZIZ(tosKey, zLIZ));
                if (batchVideoInfoResponse != null && (videoPlayInfo = batchVideoInfoResponse.getVideoPlayInfo()) != null && (encryptModelLIZIZ = videoPlayInfo.LIZIZ()) != null && !encryptModelLIZIZ.isExpired()) {
                    IMLog2.LJIIJ(iMModuleTag, "EncryptedVideoApiManager not expired cache hit", null);
                    videoPlayInfo.LJ = true;
                    return videoPlayInfo;
                }
            }
        }
        return null;
    }

    public static final String LIZLLL(Message message, String fileType) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        StringBuilder sb = StringBuilderCache.get();
        if (message == null || (strValueOf = message.getUuid()) == null) {
            strValueOf = String.valueOf(System.currentTimeMillis());
        }
        sb.append(strValueOf);
        sb.append(fileType);
        return StringBuilderCache.release(sb);
    }

    public static final String LJ(Message message, String fileType) {
        String strRelease;
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        String strLIZLLL = LIZLLL(message, fileType);
        String str = C0KV4.LIZ;
        if (str != null && strLIZLLL != null && C0KV4.LIZJ(str, strLIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(strLIZLLL);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        if (!C0KV4.LIZJ(str, strLIZLLL)) {
            return null;
        }
        return strRelease;
    }

    public static final String LIZ(String downloadUrl, String preFix) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(preFix, "preFix");
        String strHexDigest = Md5Utils.hexDigest(downloadUrl);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getFileDownloadPath, fileName ");
        sb.append(strHexDigest);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getFileDownloadPath, downloadUrl ");
        sb2.append(downloadUrl);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C0KV4.LIZ);
        sb3.append(preFix);
        sb3.append('_');
        sb3.append(strHexDigest);
        return StringBuilderCache.release(sb3);
    }

    public static final String LJFF(String str, C2353931GyS pictureProcessContext) {
        Intrinsics.checkNotNullParameter(pictureProcessContext, "pictureProcessContext");
        try {
            String str2 = pictureProcessContext.LJIIJ.LJ;
            if (str2 != null) {
                str2.length();
            }
            return "pic_decrypt_" + str2 + '_' + Md5Utils.hexDigest(str + '_' + pictureProcessContext.LIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.med.pro3.FileExtensionKt", "getPicDecryptFileName", "java/lang/Exception", ProfileManager.VERSION);
            return String.valueOf(System.currentTimeMillis());
        }
    }

    public static final String LJI(String str, C2353921GyR videoProcessContext) {
        String str2;
        Intrinsics.checkNotNullParameter(videoProcessContext, "videoProcessContext");
        StringBuilder sb = new StringBuilder("video_decrypt_");
        try {
            str2 = videoProcessContext.LJII + '_' + videoProcessContext.LIZ + '_' + Md5Utils.hexDigest(str) + ".mp4";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.med.pro3.FileExtensionKt", "getVideoDecryptFileName", "java/lang/Exception", ProfileManager.VERSION);
            str2 = System.currentTimeMillis() + ".mp4";
        }
        sb.append(str2);
        return sb.toString();
    }
}
