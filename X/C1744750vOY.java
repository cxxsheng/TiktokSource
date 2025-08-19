package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import bytedance.io.BdFileSystem;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImImageSendCheckSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImPicUploadOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImageCompressConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.io.IOException;
import kotlin.Lazy;
import org.json.JSONException;

/* renamed from: X.0vOY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744750vOY extends C1745190vPG {
    public static final C1745030vP0 LJI = new AbstractC1744410vO0<C1744750vOY>() { // from class: X.0vP0
        @Override // X.AbstractC1744410vO0
        public final C1744750vOY LIZ() {
            return new C1744750vOY();
        }
    };
    public final LruCache<String, C1744920vOp> LJFF = new LruCache<>(20);

    public static C1744750vOY LJFF() {
        return LJI.LIZIZ();
    }

    public C1744750vOY() {
        this.LJ = "encode_thread";
    }

    public static boolean LJI(C1744920vOp c1744920vOp) {
        Boolean bool;
        if (c1744920vOp != null && (bool = c1744920vOp.LJFF) != null && bool.booleanValue()) {
            if (ImPicUploadOptExperiment.LIZ()) {
                if (!LJII(c1744920vOp.LIZJ) && !LJII(c1744920vOp.LIZ)) {
                    return false;
                }
                return true;
            }
            if (LJII(c1744920vOp.LIZLLL) && (LJII(c1744920vOp.LIZJ) || LJII(c1744920vOp.LIZ))) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJII(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (C1900090zR6.LJIILL(str)) {
            File file = new File(str);
            if (!file.isFile() || !file.exists()) {
                return false;
            }
            return true;
        }
        return BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(str));
    }

    public static void LIZJ(String str) throws JSONException, IOException {
        Lazy lazy = ImImageSendCheckSetting.LIZIZ;
        if (!((ImageCompressConfig) lazy.getValue()).isCheck() || !C1900090zR6.LIZ(str)) {
            return;
        }
        long jLJIIIIZZ = C1900090zR6.LJIIIIZZ(str);
        if (jLJIIIIZZ > 0 && jLJIIIIZZ < ((ImageCompressConfig) lazy.getValue()).getCheckSize()) {
            boolean zLIZ = C0LBS.LIZ(((ImageCompressConfig) lazy.getValue()).getAreaThreshold(), ((ImageCompressConfig) lazy.getValue()).getBlackThreshold(), str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isHeifBlackImage ");
            sb.append(zLIZ);
            sb.append(" path ");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("logStr ");
            sb2.append(strRelease);
            C559630LqQ.LIZIZ(StringBuilderCache.release(sb2));
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(jLJIIIIZZ, "heif_file_ize");
            c1849320y7D.LJI(Boolean.valueOf(zLIZ), "is_heif_black_image");
            c1849320y7D.LJJIFFI("logStr", strRelease);
            C1866710yZG.LJFF("im_image_heif_compress_error", c1849320y7D.builder());
        }
    }

    public final void LJIIIIZZ(String str, boolean z) {
        String strLJ;
        if (C1900090zR6.LIZ(str) && (strLJ = LJ(str, false)) != null && !TextUtils.isEmpty(strLJ)) {
            if (LJI(this.LJFF.get(strLJ))) {
                IMLog.i("PhotoEncodeManager-im-media", "preEncodePicture from cache");
                return;
            }
            IMLog.i("PhotoEncodeManager-im-media", "preEncodePicture PhotoEncodeItem");
            if (!this.LIZJ.containsKey(strLJ)) {
                LIZ(new C1744900vOn(str, false, z));
            }
        }
    }

    public static StoryPictureContent LIZIZ(PhotoParam photoParam, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("livePhoto/upload, buildStoryPictureContent photoParam=");
        sb.append(photoParam);
        sb.append(", isSendRaw=");
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        String availableUploadPath = MediaHelper.INSTANCE.getAvailableUploadPath(photoParam, 2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("livePhoto/upload, availableUploadPath = ");
        sb2.append(availableUploadPath);
        IMLog.i(StringBuilderCache.release(sb2));
        if (photoParam == null || (TextUtils.isEmpty(availableUploadPath) && photoParam.compileData == null)) {
            IMLog.i("livePhoto/upload, return");
            return null;
        }
        StoryPictureContent storyPictureContentObtain = StoryPictureContent.obtain(photoParam);
        storyPictureContentObtain.setSendRaw(z);
        if (C1744560vOF.LIZ() && C1745420vPd.LJIJI(photoParam.getWidth(), photoParam.getHeight())) {
            storyPictureContentObtain.setLongPic(true);
        }
        return storyPictureContentObtain;
    }

    public static String LJ(String str, boolean z) throws Throwable {
        if (str == null || TextUtils.isEmpty(str)) {
            return "";
        }
        if (!C1900090zR6.LJIILL(str)) {
            str = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), str);
        }
        String strLIZIZ = C0IF4.LIZIZ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("path=");
        sb.append(str);
        sb.append(", fileMd5=");
        sb.append(strLIZIZ);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(strLIZIZ)) {
            return "";
        }
        if (z) {
            return strLIZIZ;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strLIZIZ);
        sb2.append("_false");
        return StringBuilderCache.release(sb2);
    }

    public final void LIZLLL(String str, boolean z, boolean z2, InterfaceC1745100vP7 interfaceC1745100vP7) {
        if (!C1900090zR6.LIZ(str)) {
            interfaceC1745100vP7.onError("path is null or empty");
            return;
        }
        String strLJ = LJ(str, z);
        if (strLJ != null && !TextUtils.isEmpty(strLJ)) {
            C1744920vOp c1744920vOp = this.LJFF.get(strLJ);
            if (LJI(c1744920vOp)) {
                c1744920vOp.LJ = 0L;
                interfaceC1745100vP7.LIZ(c1744920vOp);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("encodePicture cacheFromMem ");
                sb.append(c1744920vOp.LIZJ);
                IMLog.i("PhotoEncodeManager-im-media", StringBuilderCache.release(sb));
                return;
            }
            if (this.LIZJ.containsKey(strLJ)) {
                RunnableC1744890vOm runnableC1744890vOm = this.LIZJ.get(strLJ);
                if (runnableC1744890vOm instanceof C1744900vOn) {
                    ((C1744900vOn) runnableC1744890vOm).h.add(interfaceC1745100vP7);
                    return;
                } else {
                    IMLog.LIZJ("encodeItemMap error");
                    interfaceC1745100vP7.onError("encodeItemMap error");
                    return;
                }
            }
            IMLog.i("PhotoEncodeManager-im-media", "encodePicture do encode");
            C1744900vOn c1744900vOn = new C1744900vOn(str, z, z2);
            c1744900vOn.h.add(interfaceC1745100vP7);
            LIZ(c1744900vOn);
            return;
        }
        interfaceC1745100vP7.onError("getValidEncodeCache error");
    }
}
