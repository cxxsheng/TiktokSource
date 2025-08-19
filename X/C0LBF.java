package X;

import com.bytedance.android.ug.Log;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ISocialExpressService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0LBF, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LBF {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        String strMd5Hex = DigestUtils.md5Hex(str);
        if (strMd5Hex == null) {
            strMd5Hex = String.valueOf(System.currentTimeMillis());
        }
        sb.append(strMd5Hex);
        sb.append(".tmp");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(String str, boolean z) {
        String strRelease;
        String strSaveToSystemAlbumFile;
        ISocialExpressService iSocialExpressServiceSocialExpressService;
        boolean z2 = false;
        if (str == null) {
            return false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append("CloseFriendMoment");
            String path = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(path, "path");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CloseFriends_");
            String strMd5Hex = DigestUtils.md5Hex(path);
            if (strMd5Hex == null) {
                strMd5Hex = String.valueOf(System.currentTimeMillis());
            }
            sb2.append(strMd5Hex);
            sb2.append(".mp4");
            strRelease = StringBuilderCache.release(sb2);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(System.currentTimeMillis());
            sb3.append("CloseFriendMoment");
            String strRelease2 = StringBuilderCache.release(sb3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("CloseFriends_");
            String strMd5Hex2 = DigestUtils.md5Hex(strRelease2);
            if (strMd5Hex2 == null) {
                strMd5Hex2 = String.valueOf(System.currentTimeMillis());
            }
            sb4.append(strMd5Hex2);
            sb4.append(".png");
            strRelease = StringBuilderCache.release(sb4);
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("start copy ");
        sb5.append(str);
        sb5.append(" to ");
        sb5.append(strRelease);
        Log.d("CloseFriend.Download", StringBuilderCache.release(sb5));
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null && (iSocialExpressServiceSocialExpressService = iExternalService.socialExpressService()) != null) {
            strSaveToSystemAlbumFile = iSocialExpressServiceSocialExpressService.saveToSystemAlbumFile(str, strRelease, z);
        } else {
            strSaveToSystemAlbumFile = null;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("end copy: ");
        sb6.append(strSaveToSystemAlbumFile);
        Log.d("CloseFriend.Download", StringBuilderCache.release(sb6));
        if (strSaveToSystemAlbumFile == null || strSaveToSystemAlbumFile.length() == 0) {
            z2 = true;
        }
        return !z2;
    }
}
